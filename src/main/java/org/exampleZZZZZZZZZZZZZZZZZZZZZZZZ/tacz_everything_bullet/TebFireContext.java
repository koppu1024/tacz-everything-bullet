package org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet;

import net.minecraft.world.item.ItemStack;

/**
 * Taczの発射処理は、実際にプレイヤーのインベントリから取り出した弾薬ItemStackを
 * EntityKineticBulletのコンストラクタへは渡さない(渡されるのは銃本体のItemStackで、
 * 弾薬の識別はammoId(ResourceLocation)のみで行われる)。そのため、インベントリから
 * 弾薬を実際に取り出す瞬間({@code AbstractGunItem.findAndExtractInventoryAmmo}内の
 * {@code IItemHandler.extractItem}呼び出し、AbstractGunItemMixinでRedirectしている)
 * から、弾エンティティが生成される瞬間(EntityKineticBulletMixin)まで、同一スレッド内の
 * 同期的な呼び出しチェーンを前提に、取り出した実際の弾薬ItemStackをここに一時保持して
 * 橋渡しする。
 *
 * 読み取り時に必ずクリアするため、ショットガン系の1トリガーで複数弾を発射する銃では
 * 2発目以降は収納アイテムが反映されない(既知の制限)。
 */
public final class TebFireContext {

    private static ItemStack lastExtractedAmmo = ItemStack.EMPTY;

    private TebFireContext() {
    }

    public static void setLastExtractedAmmo(ItemStack stack) {
        lastExtractedAmmo = stack;
    }

    public static ItemStack consumeLastExtractedAmmo() {
        ItemStack result = lastExtractedAmmo;
        lastExtractedAmmo = ItemStack.EMPTY;
        return result;
    }
}
