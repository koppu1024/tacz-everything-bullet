package org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.item.EverythingBulletItem;
import org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.item.EverythingGunItem;
import org.exampleZZZZZZZZZZZZZZZZZZZZZZZZ.tacz_everything_bullet.recipe.ModRecipes;

@Mod(Tacz_everything_bullet.MODID)
public class Tacz_everything_bullet {

    public static final String MODID = "tacz_everything_bullet";

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final RegistryObject<Item> EVERYTHING_BULLET = ITEMS.register("everything_bullet",
            () -> new EverythingBulletItem(new Item.Properties()));

    public static final RegistryObject<Item> EVERYTHING_GUN = ITEMS.register("everything_gun",
            () -> new EverythingGunItem(new Item.Properties()));

    public static final RegistryObject<CreativeModeTab> MAIN_TAB = CREATIVE_MODE_TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(net.minecraft.network.chat.Component.translatable("itemGroup.tacz_everything_bullet.main"))
                    .icon(() -> EVERYTHING_BULLET.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(EVERYTHING_BULLET.get());
                        output.accept(EVERYTHING_GUN.get());
                    })
                    .build());

    public Tacz_everything_bullet() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
        ModRecipes.RECIPE_SERIALIZERS.register(modEventBus);
    }
}
