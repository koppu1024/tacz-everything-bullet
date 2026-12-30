package org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.recipe;

import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.TebNbtUtil;
import org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.item.EverythingGunItem;

/**
 * 第2段階: [元の銃を記憶したeverything銃] + [任意のアイテム] を1個ずつ(順不同)
 * クラフトすると、記憶していた元の銃そのものが出力される。その銃には組み合わせた
 * アイテムの情報が注入され、ダメージ・装弾数へのボーナスと見た目変化が
 * (AbstractGunItemMixin/AttachmentDataUtilsMixin/GunItemRendererWrapperMixin経由で)
 * 反映されるようになる。
 */
public class CombineGunBonusRecipe extends CustomRecipe {

    public CombineGunBonusRecipe(ResourceLocation id, CraftingBookCategory category) {
        super(id, category);
    }

    @Override
    public boolean matches(CraftingContainer container, Level level) {
        ItemStack everythingGun = ItemStack.EMPTY;
        ItemStack bonusItem = ItemStack.EMPTY;
        int filled = 0;
        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack stack = container.getItem(i);
            if (stack.isEmpty()) {
                continue;
            }
            filled++;
            if (filled > 2) {
                return false;
            }
            if (stack.getItem() instanceof EverythingGunItem && TebNbtUtil.hasBaseGun(stack)) {
                if (!everythingGun.isEmpty()) {
                    return false;
                }
                everythingGun = stack;
            } else {
                if (!bonusItem.isEmpty()) {
                    return false;
                }
                bonusItem = stack;
            }
        }
        return filled == 2 && !everythingGun.isEmpty() && !bonusItem.isEmpty();
    }

    @Override
    public ItemStack assemble(CraftingContainer container, RegistryAccess registryAccess) {
        ItemStack everythingGun = ItemStack.EMPTY;
        ItemStack bonusItem = ItemStack.EMPTY;
        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack stack = container.getItem(i);
            if (stack.isEmpty()) {
                continue;
            }
            if (stack.getItem() instanceof EverythingGunItem) {
                everythingGun = stack;
            } else {
                bonusItem = stack;
            }
        }
        if (everythingGun.isEmpty() || bonusItem.isEmpty()) {
            return ItemStack.EMPTY;
        }
        ItemStack baseGun = TebNbtUtil.readBaseGun(everythingGun);
        if (baseGun.isEmpty()) {
            return ItemStack.EMPTY;
        }
        ItemStack result = baseGun.copy();
        TebNbtUtil.writeGunBonusItem(result, bonusItem);
        return result;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.COMBINE_GUN_BONUS_SERIALIZER.get();
    }
}
