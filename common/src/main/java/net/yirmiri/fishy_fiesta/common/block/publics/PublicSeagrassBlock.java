package net.yirmiri.fishy_fiesta.common.block.publics;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;

public class PublicSeagrassBlock extends SeagrassBlock implements BonemealableBlock {
    private final Block tallBlock;

    public PublicSeagrassBlock(Block tallBlock, Properties properties) {
        super(properties);
        this.tallBlock = tallBlock;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource source, BlockPos pos, BlockState state) {
        BlockState blockstate = tallBlock.defaultBlockState();
        BlockState blockstate1 = blockstate.setValue(TallSeagrassBlock.HALF, DoubleBlockHalf.UPPER);
        BlockPos blockpos = pos.above();
        if (level.getBlockState(blockpos).is(Blocks.WATER)) {
            level.setBlock(pos, blockstate, 2);
            level.setBlock(blockpos, blockstate1, 2);
        }
    }
}
