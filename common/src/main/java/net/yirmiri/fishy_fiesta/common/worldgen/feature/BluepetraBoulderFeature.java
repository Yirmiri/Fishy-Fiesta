package net.yirmiri.fishy_fiesta.common.worldgen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

public class BluepetraBoulderFeature extends Feature<BluepetraBoulderFeatureConfig> {
    public BluepetraBoulderFeature() {
        super(BluepetraBoulderFeatureConfig.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<BluepetraBoulderFeatureConfig> context) {
        BluepetraBoulderFeatureConfig config = context.config();
        BlockPos pos = context.origin();
        RandomSource random = context.random();
        WorldGenLevel world = context.level();

        pos = pos.below(random.nextInt(3));
        float size = config.size + (random.nextFloat() - 0.5f);

        createSphere(world, pos, size);
        createSphere(world, pos.offset(random.nextInt(2), -random.nextInt(2), random.nextInt(2)), size - random.nextFloat());
        createSphere(world, pos.offset(-random.nextInt(3), -random.nextInt(2), random.nextInt(2)), size - random.nextFloat());
        createSphere(world, pos.offset(-random.nextInt(2), -random.nextInt(2), -random.nextInt(3)), size - random.nextFloat());

        return true;
    }

    public void createSphere(WorldGenLevel world, BlockPos pos, float radius) {
        for (float i = -radius; i <= radius; i++) {
            for (float j = -radius; j <= radius; j++) {
                for (float k = -radius; k <= radius; k++) {
                    if (Math.sqrt(i * i + j * j + k * k) <= radius + 0.5f) {
                        world.setBlock(pos.offset((int) i, (int) j, (int) k), FFBlocks.BLUEPETRA.get().defaultBlockState(), 3);
                    }
                }
            }
        }
    }
}
