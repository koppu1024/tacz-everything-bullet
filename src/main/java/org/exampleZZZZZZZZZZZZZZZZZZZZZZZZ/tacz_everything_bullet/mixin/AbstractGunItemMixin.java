package org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.mixin;

import com.tacz.guns.api.item.gun.AbstractGunItem;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.TebFireContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * findAndExtractInventoryAmmoはプレイヤーの実際のインベントリから弾薬ItemStackを
 * IItemHandler.extractItemで取り出すが、その戻り値(実際に消費された弾薬本体、NBT込み)は
 * EntityKineticBulletのコンストラクタへは渡されない(渡されるのは銃本体のItemStack)。
 * ここでextractItemの呼び出しをRedirectし、実際に取り出された弾薬をTebFireContextへ
 * 一時保存することで、EntityKineticBulletMixin側で読み取れるようにする。
 */
@Mixin(AbstractGunItem.class)
public abstract class AbstractGunItemMixin {

    @Redirect(
            method = "findAndExtractInventoryAmmo",
            at = @At(value = "INVOKE", target = "Lnet/minecraftforge/items/IItemHandler;extractItem(IIZ)Lnet/minecraft/world/item/ItemStack;"),
            remap = false
    )
    private ItemStack teb$captureExtractedAmmo(IItemHandler handler, int slot, int amount, boolean simulate) {
        ItemStack extracted = handler.extractItem(slot, amount, simulate);
        if (!simulate && !extracted.isEmpty()) {
            TebFireContext.setLastExtractedAmmo(extracted);
        }
        return extracted;
    }
}
