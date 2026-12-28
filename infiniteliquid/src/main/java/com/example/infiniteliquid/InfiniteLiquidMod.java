package com.example.infiniteliquid;

import com.example.infiniteliquid.registry.ModBlockEntities;
import com.example.infiniteliquid.registry.ModBlocks;
import com.example.infiniteliquid.registry.ModItems;
import com.example.infiniteliquid.registry.ModMenuTypes;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(InfiniteLiquidMod.MOD_ID)
public class InfiniteLiquidMod {
    public static final String MOD_ID = "infinite_liquid_generator";

    public InfiniteLiquidMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModBlocks.BLOCKS.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModBlockEntities.BLOCK_ENTITIES.register(modBus);
        ModMenuTypes.MENUS.register(modBus);

        modBus.addListener(this::addCreativeItems);
    }

    private void addCreativeItems(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.accept(ModItems.INFINITE_LIQUID_GENERATOR);
        }
    }
}
