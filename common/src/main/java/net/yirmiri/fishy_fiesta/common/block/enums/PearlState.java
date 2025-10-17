package net.yirmiri.fishy_fiesta.common.block.enums;

import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

import java.util.function.Supplier;

public enum PearlState implements StringRepresentable {
    NONE("none", () -> ItemStack.EMPTY),
    SILVER("silver", () -> new ItemStack(FFItems.SILVER_PEARL.get())),
    MURKY("murky", () -> new ItemStack(FFItems.MURKY_PEARL.get())),
    ROSE("rose", () -> new ItemStack(FFItems.ROSE_PEARL.get())),
    ;

    private final String id;
    private final Supplier<ItemStack> stack;

    PearlState(String id, Supplier<ItemStack> stack) {
        this.id = id;
        this.stack = stack;
    }

    public String toString() {
        return this.id;
    }

    public String getSerializedName() {
        return this.id;
    }

    public Supplier<ItemStack> getStack() {
        return this.stack;
    }
}
