package org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.mixin;

import com.tacz.guns.resource.pojo.data.gun.GunData;
import com.tacz.guns.util.AttachmentDataUtils;
import net.minecraft.world.item.ItemStack;
import org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.TebNbtUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 銃の装弾数(AttachmentDataUtils.getAmmoCountWithAttachmentが最終的な装弾数の
 * 算出に使われている)に、everything銃で注入したボーナスアイテムの攻撃力の分だけ
 * 上乗せする。
 */
@Mixin(AttachmentDataUtils.class)
public abstract class AttachmentDataUtilsMixin {

    @Inject(method = "getAmmoCountWithAttachment", at = @At("RETURN"), cancellable = true, remap = false)
    private static void teb$addGunBonusAmmoCount(ItemStack gunStack, GunData gunData, CallbackInfoReturnable<Integer> cir) {
        ItemStack bonusItem = TebNbtUtil.readGunBonusItem(gunStack);
        if (!bonusItem.isEmpty()) {
            int bonus = Math.round(TebNbtUtil.getAttackDamage(bonusItem));
            cir.setReturnValue(cir.getReturnValueI() + bonus);
        }
    }
}
