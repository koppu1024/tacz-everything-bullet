package org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.recipe;

import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.Tacz_everything_bullet;

public final class ModRecipes {

    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, Tacz_everything_bullet.MODID);

    public static final RegistryObject<RecipeSerializer<InfuseAmmoRecipe>> INFUSE_AMMO_SERIALIZER =
            RECIPE_SERIALIZERS.register("infuse_ammo",
                    () -> new SimpleCraftingRecipeSerializer<>(InfuseAmmoRecipe::new));

    public static final RegistryObject<RecipeSerializer<BindGunRecipe>> BIND_GUN_SERIALIZER =
            RECIPE_SERIALIZERS.register("bind_gun",
                    () -> new SimpleCraftingRecipeSerializer<>(BindGunRecipe::new));

    public static final RegistryObject<RecipeSerializer<CombineGunBonusRecipe>> COMBINE_GUN_BONUS_SERIALIZER =
            RECIPE_SERIALIZERS.register("combine_gun_bonus",
                    () -> new SimpleCraftingRecipeSerializer<>(CombineGunBonusRecipe::new));

    private ModRecipes() {
    }
}
