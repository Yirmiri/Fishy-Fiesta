package net.azurune.fishy_fiesta.block.interfaces;

import net.azurune.fishy_fiesta.util.FFProperties;
import net.minecraft.block.BlockState;
import net.minecraft.block.FluidDrainable;
import net.minecraft.block.FluidFillable;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public interface Lavaloggable extends FluidDrainable, FluidFillable {
    default boolean canFillWithFluid(@Nullable PlayerEntity player, BlockView world, BlockPos pos, BlockState state, Fluid fluid) {
        return fluid == Fluids.LAVA;
    }

    default ItemStack tryDrainFluid(@Nullable PlayerEntity player, WorldAccess world, BlockPos pos, BlockState state) {
        if (state.get(FFProperties.BlockP.LAVALOGGED)) {
            world.setBlockState(pos, state.with(FFProperties.BlockP.LAVALOGGED, false), 3);
            if (!state.canPlaceAt(world, pos)) {
                world.breakBlock(pos, true);
            }

            return new ItemStack(Items.LAVA_BUCKET);
        } else {
            return ItemStack.EMPTY;
        }
    }

    default boolean tryFillWithFluid(WorldAccess world, BlockPos pos, BlockState state, FluidState fluidState) {
        if (!(Boolean)state.get(FFProperties.BlockP.LAVALOGGED) && fluidState.getFluid() == Fluids.LAVA) {
            if (!world.isClient()) {
                world.setBlockState(pos, state.with(FFProperties.BlockP.LAVALOGGED, true), 3);
                world.scheduleFluidTick(pos, fluidState.getFluid(), fluidState.getFluid().getTickRate(world));
            }
            return true;
        } else {
            return false;
        }
    }

    default Optional<SoundEvent> getBucketFillSound() {
        return Fluids.LAVA.getBucketFillSound();
    }
}
