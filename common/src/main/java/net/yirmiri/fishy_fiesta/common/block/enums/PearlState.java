package net.yirmiri.fishy_fiesta.common.block.enums;

import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

public enum PearlState implements StringRepresentable {
    NONE("none", null),
    SILVER("silver", FFItems.SILVER_PEARL.get().getDefaultInstance()),
    MURKY("murky", FFItems.MURKY_PEARL.get().getDefaultInstance()),
    ROSE("rose", FFItems.ROSE_PEARL.get().getDefaultInstance()),
    ;

    private final String id;
    private final ItemStack stack;

    PearlState(String id, ItemStack stack) {
        this.id = id;
        this.stack = stack;
    }

    public String toString() {
        return this.id;
    }

    public String getSerializedName() {
        return this.id;
    }

    public ItemStack getStack() {
        return this.stack;
    }
}
