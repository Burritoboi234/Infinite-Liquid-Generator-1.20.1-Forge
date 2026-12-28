package com.example.infiniteliquid.registry;

import com.example.infiniteliquid.InfiniteLiquidMod;
import com.example.infiniteliquid.block.InfiniteLiquidGeneratorBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, InfiniteLiquidMod.MOD_ID);

    public static final RegistryObject<Block> INFINITE_LIQUID_GENERATOR =
            BLOCKS.register("infinite_liquid_generator", () -> new InfiniteLiquidGeneratorBlock(
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.METAL)
                            .strength(5.0F, 1200.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.METAL)));
}
