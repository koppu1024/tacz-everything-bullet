package org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet;

import net.minecraft.world.item.ItemStack;

/**
 * EntityKineticBulletMixinがTaczのEntityKineticBulletへ実際に追加する収納アイテムの
 * 読み書き口。EntityBulletRendererMixin等、別のMixinから弾エンティティの収納アイテムを
 * 参照するためのダックタイピング用インターフェース。
 *
 * Mixin設定(tacz_everything_bullet.mixins.json)の"package"配下(mixinパッケージ)は
 * Mixin専用として扱われ、通常のコードから直接参照(cast等)すると
 * IllegalClassLoadErrorで他MODごと巻き込んでクラッシュするため、このインターフェースは
 * 意図的にmixinパッケージの外に置いている。
 */
public interface EverythingBulletCarrier {

    ItemStack teb$getContainedItem();

    void teb$setContainedItem(ItemStack stack);
}
