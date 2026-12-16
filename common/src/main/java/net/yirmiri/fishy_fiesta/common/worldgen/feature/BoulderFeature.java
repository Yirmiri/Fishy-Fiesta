package net.yirmiri.fishy_fiesta.common.worldgen.feature;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.material.Fluids;

public class BoulderFeature extends Feature<BoulderFeatureConfig> {
    public BoulderFeature() {
        super(BoulderFeatureConfig.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<BoulderFeatureConfig> ctx) {
        BoulderFeatureConfig config = ctx.config();
        BlockPos pos = ctx.origin();
        RandomSource random = ctx.random();
        WorldGenLevel level = ctx.level();
        BlockState block = config.block();

        if (!level.getFluidState(pos).is(Fluids.WATER)) return false;

        pos = pos.below(random.nextInt(3));
        float size = config.size() + (random.nextFloat() - 0.5F);

        createSphere(level, pos, size, block);
        createSphere(level, pos.offset(random.nextInt(2), -random.nextInt(2), random.nextInt(2)), size - random.nextFloat(), block);
        createSphere(level, pos.offset(-random.nextInt(3), -random.nextInt(2), random.nextInt(2)), size - random.nextFloat(), block);
        createSphere(level, pos.offset(-random.nextInt(2), -random.nextInt(2), -random.nextInt(3)), size - random.nextFloat(), block);

        return true;
    }

    public void createSphere(WorldGenLevel world, BlockPos pos, float radius, BlockState block) {
        for (float i = -radius; i <= radius; i++) {
            for (float j = -radius; j <= radius; j++) {
                for (float k = -radius; k <= radius; k++) {
                    if (Math.sqrt(i * i + j * j + k * k) <= radius + 0.5F) {
                        world.setBlock(pos.offset((int) i, (int) j, (int) k), block.getBlock().defaultBlockState(), 3);
                    }
                }
            }
        }
    }
}
