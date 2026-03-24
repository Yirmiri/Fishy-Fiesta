package net.yirmiri.fishy_fiesta.common.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.yirmiri.fishy_fiesta.core.registry.FFBlockEntities;

public class ValveBlockEntity extends BlockEntity {
    public ValveBlockEntity(BlockPos pos, BlockState state) {
        super(FFBlockEntities.VALVE.get(), pos, state);
    }

    public static void tick(Level world, BlockPos pos, BlockState state, ValveBlockEntity blockEntity) {
    }
}
