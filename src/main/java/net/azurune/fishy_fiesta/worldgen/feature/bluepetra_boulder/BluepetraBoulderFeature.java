package net.azurune.fishy_fiesta.worldgen.feature.bluepetra_boulder;

import com.mojang.serialization.Codec;
import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.registry.FFBlocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class BluepetraBoulderFeature extends Feature<BluepetraBoulderFeatureConfig> {
    public BluepetraBoulderFeature(Codec<BluepetraBoulderFeatureConfig> configCodec) {
        super(configCodec);
    }

    @Override
    public boolean generate(FeatureContext<BluepetraBoulderFeatureConfig> context) {
        BluepetraBoulderFeatureConfig config = context.getConfig();
        BlockPos pos = context.getOrigin();
        Random random = context.getRandom();
        pos = pos.down(random.nextBetween(-1, 2));
        float size = config.size + (random.nextFloat()-0.5f);
        createSphere(context, pos, size);
        createSphere(context, pos.add(random.nextBetween(0, 2), random.nextBetween(-1, 0), random.nextBetween(0, 1)), size - random.nextFloat());
        createSphere(context, pos.add(random.nextBetween(-2, 0), random.nextBetween(-1, 0), random.nextBetween(0, 1)), size - random.nextFloat());
        createSphere(context, pos.add(random.nextBetween(-1, 0), random.nextBetween(-1, 0), random.nextBetween(-2, 0)), size - random.nextFloat());
        return true;
    }

    public void createSphere(FeatureContext<BluepetraBoulderFeatureConfig> context, BlockPos pos, float radius) {
        for (float i = -radius; i <= radius; i++) {
            for (float j = -radius; j <= radius; j++) {
                for (float k = -radius; k <= radius; k++) {
                    if (Math.sqrt(i*i + j*j + k*k) <= radius + 0.5f) {
                        context.getWorld().setBlockState(pos.add((int) i, (int) j, (int) k), FFBlocks.BLUEPETRA.getDefaultState(), 3);
                    }
                }
            }
        }
    }
}
