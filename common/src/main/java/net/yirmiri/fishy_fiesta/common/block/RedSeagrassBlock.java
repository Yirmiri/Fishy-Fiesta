package net.yirmiri.fishy_fiesta.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SeagrassBlock;
import net.minecraft.world.level.block.TallSeagrassBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

public class RedSeagrassBlock extends SeagrassBlock {
    public RedSeagrassBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource source, BlockPos pos, BlockState state) {
        BlockState blockstate = FFBlocks.TALL_RED_SEAGRASS.get().defaultBlockState();
        BlockState blockstate1 = blockstate.setValue(TallSeagrassBlock.HALF, DoubleBlockHalf.UPPER);
        BlockPos blockpos = pos.above();
        if (level.getBlockState(blockpos).is(Blocks.WATER)) {
            level.setBlock(pos, blockstate, 2);
            level.setBlock(blockpos, blockstate1, 2);
        }
    }
}
