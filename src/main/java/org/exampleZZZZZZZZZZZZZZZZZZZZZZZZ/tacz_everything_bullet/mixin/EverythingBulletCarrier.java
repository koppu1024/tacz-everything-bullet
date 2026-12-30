package org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.mixin;

import net.minecraft.world.item.ItemStack;

/**
 * {@link EntityKineticBulletMixin}がTaczの{@code EntityKineticBullet}へ実際に
 * 追加する収納アイテムの読み書き口。{@link EntityBulletRendererMixin}等、別のMixinから
 * 弾エンティティの収納アイテムを参照するためのダックタイピング用インターフェース。
 */
public interface EverythingBulletCarrier {

    ItemStack teb$getContainedItem();

    void teb$setContainedItem(ItemStack stack);
}
