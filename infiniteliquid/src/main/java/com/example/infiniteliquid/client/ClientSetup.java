package com.example.infiniteliquid.client;

import com.example.infiniteliquid.InfiniteLiquidMod;
import com.example.infiniteliquid.registry.ModMenuTypes;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

/** Loaded only on the physical client, so dedicated servers never touch screen classes. */
@Mod.EventBusSubscriber(modid = InfiniteLiquidMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> MenuScreens.register(
                ModMenuTypes.GENERATOR.get(), InfiniteLiquidGeneratorScreen::new));
    }
}
