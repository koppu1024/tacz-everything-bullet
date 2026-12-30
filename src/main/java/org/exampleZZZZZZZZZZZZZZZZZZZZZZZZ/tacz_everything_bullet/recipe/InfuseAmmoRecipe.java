package org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.recipe;

import com.tacz.guns.api.item.IAmmo;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.TebNbtUtil;
import org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.item.EverythingBulletItem;

/**
 * 収納済みのeverything弾1個 + Taczの弾薬(未注入のもの)1個をクラフトグリッドに
 * 1個ずつ置くと、その弾薬に収納アイテム情報を注入した状態で出力する(順不同)。
 * 出力NBTが入力依存のため、vanillaのShapelessRecipeでは表現できずCustomRecipeとする。
 */
public class InfuseAmmoRecipe extends CustomRecipe {

    public InfuseAmmoRecipe(ResourceLocation id, CraftingBookCategory category) {
        super(id, category);
    }

    @Override
    public boolean matches(CraftingContainer container, Level level) {
        ItemStack bullet = ItemStack.EMPTY;
        ItemStack ammo = ItemStack.EMPTY;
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
            if (stack.getItem() instanceof EverythingBulletItem && TebNbtUtil.hasContainedItem(stack)) {
                if (!bullet.isEmpty()) {
                    return false;
                }
                bullet = stack;
            } else if (IAmmo.getIAmmoOrNull(stack) != null && !TebNbtUtil.hasContainedItem(stack)) {
                if (!ammo.isEmpty()) {
                    return false;
                }
                ammo = stack;
            } else {
                return false;
            }
        }
        return filled == 2 && !bullet.isEmpty() && !ammo.isEmpty();
    }

    @Override
    public ItemStack assemble(CraftingContainer container, RegistryAccess registryAccess) {
        ItemStack bullet = ItemStack.EMPTY;
        ItemStack ammo = ItemStack.EMPTY;
        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack stack = container.getItem(i);
            if (stack.isEmpty()) {
                continue;
            }
            if (stack.getItem() instanceof EverythingBulletItem) {
                bullet = stack;
            } else {
                ammo = stack;
            }
        }
        if (bullet.isEmpty() || ammo.isEmpty()) {
            return ItemStack.EMPTY;
        }
        ItemStack result = ammo.copy();
        result.setCount(1);
        TebNbtUtil.writeContainedItem(result, TebNbtUtil.readContainedItem(bullet));
        return result;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.INFUSE_AMMO_SERIALIZER.get();
    }
}
