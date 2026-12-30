package org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.recipe;

import com.tacz.guns.api.item.IGun;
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
 * 第1段階: everything銃(素) + 任意のTaczの銃 を1個ずつ(順不同)クラフトすると、
 * everything銃自身に元の銃のItemStackがまるごと記憶される。
 */
public class BindGunRecipe extends CustomRecipe {

    public BindGunRecipe(ResourceLocation id, CraftingBookCategory category) {
        super(id, category);
    }

    @Override
    public boolean matches(CraftingContainer container, Level level) {
        ItemStack everythingGun = ItemStack.EMPTY;
        ItemStack gun = ItemStack.EMPTY;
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
            if (stack.getItem() instanceof EverythingGunItem && !TebNbtUtil.hasBaseGun(stack)) {
                if (!everythingGun.isEmpty()) {
                    return false;
                }
                everythingGun = stack;
            } else if (IGun.getIGunOrNull(stack) != null) {
                if (!gun.isEmpty()) {
                    return false;
                }
                gun = stack;
            } else {
                return false;
            }
        }
        return filled == 2 && !everythingGun.isEmpty() && !gun.isEmpty();
    }

    @Override
    public ItemStack assemble(CraftingContainer container, RegistryAccess registryAccess) {
        ItemStack everythingGun = ItemStack.EMPTY;
        ItemStack gun = ItemStack.EMPTY;
        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack stack = container.getItem(i);
            if (stack.isEmpty()) {
                continue;
            }
            if (stack.getItem() instanceof EverythingGunItem) {
                everythingGun = stack;
            } else {
                gun = stack;
            }
        }
        if (everythingGun.isEmpty() || gun.isEmpty()) {
            return ItemStack.EMPTY;
        }
        ItemStack result = everythingGun.copy();
        result.setCount(1);
        TebNbtUtil.writeBaseGun(result, gun);
        return result;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.BIND_GUN_SERIALIZER.get();
    }
}
