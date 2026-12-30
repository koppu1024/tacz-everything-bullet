package org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.TebNbtUtil;

import java.util.List;

/**
 * 元となる銃をクラフトで紐付けるための中間アイテム(第1段階)。
 * [everything銃(素)] + [任意のTaczの銃] をクラフトすると、この同じアイテムに
 * 元の銃のItemStackがまるごと記憶される({@link org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.recipe.BindGunRecipe}参照)。
 * さらにそれ+任意のアイテムをクラフトすると、記憶していた銃そのものに攻撃力・装弾数の
 * ボーナスと見た目変化が注入された状態で出力される
 * ({@link org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.recipe.CombineGunBonusRecipe}参照)。
 */
public class EverythingGunItem extends Item {

    public EverythingGunItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
        ItemStack baseGun = TebNbtUtil.readBaseGun(stack);
        if (!baseGun.isEmpty()) {
            tooltip.add(Component.translatable("item.tacz_everything_bullet.everything_gun.base_gun", baseGun.getHoverName())
                    .withStyle(ChatFormatting.GRAY));
        }
    }
}
