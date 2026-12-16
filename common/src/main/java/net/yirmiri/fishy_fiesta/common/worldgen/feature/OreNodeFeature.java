package net.yirmiri.fishy_fiesta.common.worldgen.feature;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.material.Fluids;

public class OreNodeFeature extends Feature<OreNodeFeatureConfig> {
    public OreNodeFeature() {
        super(OreNodeFeatureConfig.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<OreNodeFeatureConfig> ctx) {
        OreNodeFeatureConfig config = ctx.config();
        BlockPos pos = ctx.origin();
        RandomSource random = ctx.random();
        WorldGenLevel level = ctx.level();

        if (!level.getFluidState(pos).is(Fluids.WATER)) return false;

        float size = config.size() + (random.nextFloat() - 0.5F);

        createSphere(level, pos, size, config, random);
        createSphere(level, pos.offset(random.nextInt(2), -random.nextInt(2), random.nextInt(2)), size - random.nextFloat(), config, random);
        createSphere(level, pos.offset(-random.nextInt(3), -random.nextInt(2), random.nextInt(2)), size - random.nextFloat(), config, random);
        createSphere(level, pos.offset(-random.nextInt(2), -random.nextInt(2), -random.nextInt(3)), size - random.nextFloat(), config, random);

        return true;
    }

    public void createSphere(WorldGenLevel level, BlockPos pos, float radius, OreNodeFeatureConfig config, RandomSource random) {
        for (float i = -radius; i <= radius; i++) {
            for (float j = -radius; j <= radius; j++) {
                for (float k = -radius; k <= radius; k++) {
                    if (Math.sqrt(i * i + j * j + k * k) <= radius + 0.5F) {
                        BlockPos target = pos.offset((int) i, (int) j, (int) k);
                        float roll = random.nextFloat();

                        if (roll < config.raw_chance()) {
                            level.setBlock(target, config.raw_block(), 2);
                        } else if (roll < config.raw_chance() + config.ore_chance()) {
                            level.setBlock(target, config.ore(), 2);
                        } else if (roll < config.raw_chance() + config.ore_chance() + config.misc_chance()) {
                            level.setBlock(target, config.misc_block(), 2);
                        } else {
                            level.setBlock(target, config.block(), 2);
                        }
                    }
                }
            }
        }
    }
}