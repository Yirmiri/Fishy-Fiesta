package net.yirmiri.fishy_fiesta.common.worldgen.feature;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

public class SandstoneBoulderFeature extends Feature<BluepetraBoulderFeatureConfig> {
    public SandstoneBoulderFeature() {
        super(BluepetraBoulderFeatureConfig.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<BluepetraBoulderFeatureConfig> ctx) {
        BluepetraBoulderFeatureConfig config = ctx.config();
        BlockPos pos = ctx.origin();
        RandomSource random = ctx.random();
        WorldGenLevel level = ctx.level();

        pos = pos.below(random.nextInt(3));
        float size = config.size + (random.nextFloat() - 0.5f);

        createSphere(level, pos, size);
        createSphere(level, pos.offset(random.nextInt(2), -random.nextInt(2), random.nextInt(2)), size - random.nextFloat());
        createSphere(level, pos.offset(-random.nextInt(3), -random.nextInt(2), random.nextInt(2)), size - random.nextFloat());
        createSphere(level, pos.offset(-random.nextInt(2), -random.nextInt(2), -random.nextInt(3)), size - random.nextFloat());

        return true;
    }

    public void createSphere(WorldGenLevel world, BlockPos pos, float radius) {
        for (float i = -radius; i <= radius; i++) {
            for (float j = -radius; j <= radius; j++) {
                for (float k = -radius; k <= radius; k++) {
                    BlockPos currentPos = pos.offset((int) i, (int) j, (int) k);
                    if (Math.sqrt(i * i + j * j + k * k) <= radius + 0.5f) {
                        world.setBlock(currentPos, Blocks.SANDSTONE.defaultBlockState(), 3);

                        BlockPos posUp = currentPos.above();
                        if (world.getBlockState(posUp).is(Blocks.WATER)) {
                            world.setBlock(posUp, FFBlocks.RED_MOSS_CARPET.get().defaultBlockState().setValue(BlockStateProperties.WATERLOGGED, true), 3);
                        }
                    }
                }
            }
        }
    }
}
