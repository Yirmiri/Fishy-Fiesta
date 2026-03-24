package net.yirmiri.fishy_fiesta.common.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.yirmiri.fishy_fiesta.core.registry.FFBlockEntities;

public class FishPlaqueBlockEntity extends BlockEntity {
    public FishPlaqueBlockEntity(BlockPos pos, BlockState state) {
        super(FFBlockEntities.FISH_PLAQUE.get(), pos, state);
    }

    public enum FishType {
        NONE,
        COD,
        SALMON
    }

    private FishType fishType = FishType.NONE;
    private ItemStack stack = ItemStack.EMPTY;

    public void setFishType(FishType type) {
        this.fishType = type;
    }

    public FishType getFishType() {
        return fishType;
    }

    public ItemStack setStack(ItemStack newStack) {
        this.stack = newStack;
        return newStack;
    }

    public ItemStack getStack() {
        return stack;
    }
}//todo add itemstack function
