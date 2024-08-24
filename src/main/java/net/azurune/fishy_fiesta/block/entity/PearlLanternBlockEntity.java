package net.azurune.fishy_fiesta.block.entity;

import net.azurune.fishy_fiesta.block.PearlLanternBlock;
import net.azurune.fishy_fiesta.registry.FFBlockEntities;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class PearlLanternBlockEntity extends BlockEntity {
    public PearlLanternBlockEntity(BlockPos pos, BlockState state) {
        super(FFBlockEntities.PEARL_LANTERN, pos, state);
    }

    public static void tick(World world, BlockPos pos, BlockState state, PearlLanternBlockEntity blockEntity) {
        PearlLanternBlock.lightLevelFromMoonPhase(world, state, pos);
    }
}
