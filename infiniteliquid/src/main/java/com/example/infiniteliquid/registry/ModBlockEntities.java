package com.example.infiniteliquid.registry;

import com.example.infiniteliquid.InfiniteLiquidMod;
import com.example.infiniteliquid.blockentity.InfiniteLiquidGeneratorBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, InfiniteLiquidMod.MOD_ID);

    public static final RegistryObject<BlockEntityType<InfiniteLiquidGeneratorBlockEntity>> GENERATOR =
            BLOCK_ENTITIES.register("infinite_liquid_generator", () -> BlockEntityType.Builder
                    .of(InfiniteLiquidGeneratorBlockEntity::new, ModBlocks.INFINITE_LIQUID_GENERATOR.get())
                    .build(null));
}
