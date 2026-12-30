package org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.mixin;

import com.tacz.guns.entity.EntityKineticBullet;
import com.tacz.guns.resource.pojo.data.gun.BulletData;
import com.tacz.guns.resource.pojo.data.gun.GunData;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.EverythingBulletCarrier;
import org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.TebFireContext;
import org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.TebNbtUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Taczの発射弾エンティティ(EntityKineticBullet)に、収納アイテムを保持するフィールドを
 * 追加する。発射時のammo ItemStackから収納アイテムNBTを読み取り、ネットワーク同期
 * (writeSpawnData/readSpawnData)し、getDamageに収納アイテムの攻撃力を加算する。
 */
@Mixin(EntityKineticBullet.class)
public abstract class EntityKineticBulletMixin implements EverythingBulletCarrier {

    @Unique
    private ItemStack teb$containedItem = ItemStack.EMPTY;

    @Override
    public ItemStack teb$getContainedItem() {
        return this.teb$containedItem;
    }

    @Override
    public void teb$setContainedItem(ItemStack stack) {
        this.teb$containedItem = stack;
    }

    @Inject(
            method = "<init>(Lnet/minecraft/world/entity/EntityType;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/resources/ResourceLocation;Lnet/minecraft/resources/ResourceLocation;Lnet/minecraft/resources/ResourceLocation;ZLcom/tacz/guns/resource/pojo/data/gun/GunData;Lcom/tacz/guns/resource/pojo/data/gun/BulletData;)V",
            at = @At("RETURN"),
            remap = false
    )
    private void teb$captureContainedItem(EntityType<?> type, Level level, LivingEntity shooter, ItemStack ammoStack,
                                           ResourceLocation ammoId, ResourceLocation gunId, ResourceLocation gunDisplayId,
                                           boolean tracer, GunData gunData, BulletData bulletData, CallbackInfo ci) {
        // ここで渡されるammoStackは実は「銃本体」のItemStackであり、実際に消費された
        // 弾薬のItemStackではない(Taczは弾薬の識別をammoId文字列だけで行っており、
        // 実際にインベントリから取り出した弾薬本体はここには渡されない)。そのため、
        // AbstractGunItemMixinが取り出し時に捕捉したものをTebFireContext経由で受け取る。
        ItemStack actualAmmo = TebFireContext.consumeLastExtractedAmmo();
        ItemStack contained = TebNbtUtil.readContainedItem(actualAmmo);
        if (!contained.isEmpty()) {
            this.teb$containedItem = contained;
        }
    }

    @Inject(method = "writeSpawnData", at = @At("RETURN"), remap = false)
    private void teb$writeSpawnData(FriendlyByteBuf buf, CallbackInfo ci) {
        buf.writeItem(this.teb$containedItem);
    }

    @Inject(method = "readSpawnData", at = @At("RETURN"), remap = false)
    private void teb$readSpawnData(FriendlyByteBuf buf, CallbackInfo ci) {
        this.teb$containedItem = buf.readItem();
    }

    @Inject(method = "getDamage", at = @At("RETURN"), cancellable = true, remap = false)
    private void teb$addContainedItemDamage(Vec3 vec3, CallbackInfoReturnable<Float> cir) {
        if (!this.teb$containedItem.isEmpty()) {
            cir.setReturnValue(cir.getReturnValueF() + TebNbtUtil.getAttackDamage(this.teb$containedItem));
        }
    }
}
