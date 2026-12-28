package com.example.infiniteliquid.blockentity;

import com.example.infiniteliquid.menu.InfiniteLiquidGeneratorMenu;
import com.example.infiniteliquid.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class InfiniteLiquidGeneratorBlockEntity extends BlockEntity implements MenuProvider {
    public static final int PROCESS_TICKS = 40; // 2 seconds

    private final GeneratorInventory inventory = new GeneratorInventory() {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }
    };

    private int progress;

    private final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            return index == 0 ? progress : 0;
        }

        @Override
        public void set(int index, int value) {
            if (index == 0) {
                progress = value;
            }
        }

        @Override
        public int getCount() {
            return 1;
        }
    };

    public InfiniteLiquidGeneratorBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.GENERATOR.get(), pos, state);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state,
                                  InfiniteLiquidGeneratorBlockEntity generator) {
        if (!generator.canProcess()) {
            if (generator.progress != 0) {
                generator.progress = 0;
                generator.setChanged();
            }
            return;
        }

        generator.progress++;
        if (generator.progress >= PROCESS_TICKS) {
            generator.progress = 0;
            generator.fillBucket();
        }
        generator.setChanged();
    }

    private boolean canProcess() {
        ItemStack template = inventory.getStackInSlot(GeneratorInventory.TEMPLATE_SLOT);
        if (!GeneratorInventory.isFluidBucket(template)
                || !inventory.getStackInSlot(GeneratorInventory.EMPTY_SLOT)
                        .is(net.minecraft.world.item.Items.BUCKET)) {
            return false;
        }
        ItemStack output = inventory.getStackInSlot(GeneratorInventory.OUTPUT_SLOT);
        return output.isEmpty()
                || (ItemStack.isSameItemSameTags(output, template)
                        && output.getCount() < output.getMaxStackSize());
    }

    /** Only called after canProcess() succeeded in the same tick. */
    private void fillBucket() {
        // copyWithCount leaves the original bucket completely untouched.
        ItemStack result = inventory.getStackInSlot(GeneratorInventory.TEMPLATE_SLOT).copyWithCount(1);
        ItemStack output = inventory.getStackInSlot(GeneratorInventory.OUTPUT_SLOT);
        if (!output.isEmpty()) {
            result.setCount(output.getCount() + 1);
        }
        inventory.extractItem(GeneratorInventory.EMPTY_SLOT, 1, false);
        inventory.setStackInSlot(GeneratorInventory.OUTPUT_SLOT, result);
    }

    public void dropContents() {
        if (level == null) {
            return;
        }
        for (int slot = 0; slot < inventory.getSlots(); slot++) {
            Containers.dropItemStack(level, worldPosition.getX(), worldPosition.getY(),
                    worldPosition.getZ(), inventory.getStackInSlot(slot));
            inventory.setStackInSlot(slot, ItemStack.EMPTY);
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.put("Inventory", inventory.serializeNBT());
        tag.putInt("Progress", progress);
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        if (tag.contains("Inventory")) {
            inventory.deserializeNBT(tag.getCompound("Inventory"));
        }
        progress = tag.getInt("Progress");
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("container.infinite_liquid_generator.infinite_liquid_generator");
    }

    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new InfiniteLiquidGeneratorMenu(containerId, playerInventory, inventory, data,
                ContainerLevelAccess.create(level, worldPosition), this::setChanged);
    }
}
