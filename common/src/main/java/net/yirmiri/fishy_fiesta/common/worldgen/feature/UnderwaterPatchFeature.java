package net.yirmiri.fishy_fiesta.common.worldgen.feature;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.TallSeagrassBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.yirmiri.fishy_fiesta.common.block.nature.UnderwaterTallFlowerBlock;
import net.yirmiri.fishy_fiesta.common.block.nature.ViolaBellsBlock;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

public class UnderwaterPatchFeature extends Feature<UnderwaterPatchFeatureConfig> {
    public UnderwaterPatchFeature() {
        super(UnderwaterPatchFeatureConfig.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<UnderwaterPatchFeatureConfig> cfg) {
        RandomSource random = cfg.random();
        WorldGenLevel worldgenlevel = cfg.level();
        BlockPos blockpos = cfg.origin();

        boolean flag = false;

        for (int l = 0; l < 12; l++) {
            int i = random.nextInt(5) - random.nextInt(5);
            int j = random.nextInt(5) - random.nextInt(5);
            int k = worldgenlevel.getHeight(Heightmap.Types.OCEAN_FLOOR, blockpos.getX() + i, blockpos.getZ() + j);
            BlockPos blockpos1 = new BlockPos(blockpos.getX() + i, k, blockpos.getZ() + j);

            if (worldgenlevel.getBlockState(blockpos1).is(Blocks.WATER)) {
                BlockState blockstate = cfg.config().block().getBlock().defaultBlockState().setValue(BlockStateProperties.WATERLOGGED, true);

                if (cfg.config().block().is(FFBlocks.VIOLA_BELLS.get())) {
                    blockstate.setValue(ViolaBellsBlock.GRAVEL, worldgenlevel.getBlockState(blockpos1.below()).is(Blocks.GRAVEL));
                }

                if (blockstate.canSurvive(worldgenlevel, blockpos1)) {
                    if (cfg.config().tall()) {
                        worldgenlevel.setBlock(blockpos1, blockstate, 2);
                        worldgenlevel.setBlock(blockpos1.above(), blockstate.setValue(UnderwaterTallFlowerBlock.HALF, DoubleBlockHalf.UPPER), 2);
                    } else {
                        worldgenlevel.setBlock(blockpos1, blockstate, 2);
                    }
                }
                flag = true;
            }
        }
        return flag;
    }
}
