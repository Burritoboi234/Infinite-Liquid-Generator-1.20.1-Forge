package com.example.infiniteliquid.registry;

import com.example.infiniteliquid.InfiniteLiquidMod;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, InfiniteLiquidMod.MOD_ID);

    public static final RegistryObject<Item> INFINITE_LIQUID_GENERATOR =
            ITEMS.register("infinite_liquid_generator", () -> new BlockItem(
                    ModBlocks.INFINITE_LIQUID_GENERATOR.get(), new Item.Properties()));
}
