package com.example.infiniteliquid.blockentity;

import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.items.ItemStackHandler;

/** The three machine slots and the rules for what may go in them. */
public class GeneratorInventory extends ItemStackHandler {
    public static final int TEMPLATE_SLOT = 0;
    public static final int EMPTY_SLOT = 1;
    public static final int OUTPUT_SLOT = 2;
    public static final int SIZE = 3;

    public GeneratorInventory() {
        super(SIZE);
    }

    /**
     * True only if the stack is the registered bucket of the fluid it holds.
     * This rejects fish buckets, powder snow and fluid tanks, which would
     * otherwise let players copy something other than a plain liquid bucket.
     */
    public static boolean isFluidBucket(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        Item item = stack.getItem();
        if (item instanceof BucketItem bucket) {
            Fluid fluid = bucket.getFluid();
            return fluid != Fluids.EMPTY && fluid.getBucket() == item;
        }
        // Fluid buckets that do not extend BucketItem (for example Forge milk).
        return FluidUtil.getFluidContained(stack)
                .filter(contained -> !contained.isEmpty())
                .map(FluidStack::getFluid)
                .map(fluid -> fluid.getBucket() == item)
                .orElse(false);
    }

    @Override
    public boolean isItemValid(int slot, ItemStack stack) {
        return switch (slot) {
            case TEMPLATE_SLOT -> isFluidBucket(stack);
            case EMPTY_SLOT -> stack.is(Items.BUCKET);
            default -> false; // nobody may insert into the output
        };
    }
}
