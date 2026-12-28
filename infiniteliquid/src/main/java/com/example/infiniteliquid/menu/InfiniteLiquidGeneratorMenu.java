package com.example.infiniteliquid.menu;

import com.example.infiniteliquid.blockentity.GeneratorInventory;
import com.example.infiniteliquid.blockentity.InfiniteLiquidGeneratorBlockEntity;
import com.example.infiniteliquid.registry.ModBlocks;
import com.example.infiniteliquid.registry.ModMenuTypes;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;

public class InfiniteLiquidGeneratorMenu extends AbstractContainerMenu {
    private static final int MACHINE_END = GeneratorInventory.SIZE; // 3
    private static final int MAIN_END = MACHINE_END + 27;           // 30
    private static final int HOTBAR_END = MAIN_END + 9;             // 39

    private final ContainerData data;
    private final ContainerLevelAccess access;

    /** Client side. Contents arrive through the normal menu synchronisation. */
    public InfiniteLiquidGeneratorMenu(int containerId, Inventory playerInventory) {
        this(containerId, playerInventory, new GeneratorInventory(), new SimpleContainerData(1),
                ContainerLevelAccess.NULL, () -> {});
    }

    /** Server side. */
    public InfiniteLiquidGeneratorMenu(int containerId, Inventory playerInventory, IItemHandler machine,
                                       ContainerData data, ContainerLevelAccess access, Runnable markDirty) {
        super(ModMenuTypes.GENERATOR.get(), containerId);
        checkContainerDataCount(data, 1);
        this.data = data;
        this.access = access;

        addSlot(new MachineSlot(machine, GeneratorInventory.TEMPLATE_SLOT, 35, 35, markDirty));
        addSlot(new MachineSlot(machine, GeneratorInventory.EMPTY_SLOT, 71, 35, markDirty));
        addSlot(new MachineSlot(machine, GeneratorInventory.OUTPUT_SLOT, 134, 35, markDirty));

        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                addSlot(new Slot(playerInventory, column + row * 9 + 9, 8 + column * 18, 84 + row * 18));
            }
        }
        for (int column = 0; column < 9; column++) {
            addSlot(new Slot(playerInventory, column, 8 + column * 18, 142));
        }

        addDataSlots(data);
    }

    /** Progress arrow width in pixels, 0 to 24. */
    public int getScaledProgress() {
        return data.get(0) * 24 / InfiniteLiquidGeneratorBlockEntity.PROCESS_TICKS;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = slots.get(index);
        if (!slot.hasItem()) {
            return ItemStack.EMPTY;
        }
        ItemStack stack = slot.getItem();
        ItemStack original = stack.copy();

        boolean moved;
        if (index < MACHINE_END) {
            moved = moveItemStackTo(stack, MACHINE_END, HOTBAR_END, true);
        } else if (GeneratorInventory.isFluidBucket(stack)
                && moveItemStackTo(stack, GeneratorInventory.TEMPLATE_SLOT,
                        GeneratorInventory.TEMPLATE_SLOT + 1, false)) {
            moved = true;
        } else if (stack.is(Items.BUCKET)
                && moveItemStackTo(stack, GeneratorInventory.EMPTY_SLOT,
                        GeneratorInventory.EMPTY_SLOT + 1, false)) {
            moved = true;
        } else if (index < MAIN_END) {
            moved = moveItemStackTo(stack, MAIN_END, HOTBAR_END, false);
        } else {
            moved = moveItemStackTo(stack, MACHINE_END, MAIN_END, false);
        }

        if (!moved) {
            return ItemStack.EMPTY;
        }
        if (stack.isEmpty()) {
            slot.set(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }
        slot.onTake(player, stack);
        return original;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(access, player, ModBlocks.INFINITE_LIQUID_GENERATOR.get());
    }

    /** Marks the block entity for saving when a stack is changed in place. */
    private static class MachineSlot extends SlotItemHandler {
        private final Runnable markDirty;

        MachineSlot(IItemHandler handler, int index, int x, int y, Runnable markDirty) {
            super(handler, index, x, y);
            this.markDirty = markDirty;
        }

        @Override
        public void setChanged() {
            super.setChanged();
            markDirty.run();
        }
    }
}
