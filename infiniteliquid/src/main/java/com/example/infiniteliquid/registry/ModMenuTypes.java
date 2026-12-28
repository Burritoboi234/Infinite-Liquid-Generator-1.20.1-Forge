package com.example.infiniteliquid.registry;

import com.example.infiniteliquid.InfiniteLiquidMod;
import com.example.infiniteliquid.menu.InfiniteLiquidGeneratorMenu;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(ForgeRegistries.MENU_TYPES, InfiniteLiquidMod.MOD_ID);

    public static final RegistryObject<MenuType<InfiniteLiquidGeneratorMenu>> GENERATOR =
            MENUS.register("infinite_liquid_generator",
                    () -> new MenuType<>(InfiniteLiquidGeneratorMenu::new, FeatureFlags.DEFAULT_FLAGS));
}
