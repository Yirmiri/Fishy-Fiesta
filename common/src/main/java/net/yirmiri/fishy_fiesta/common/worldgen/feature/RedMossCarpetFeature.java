package net.yirmiri.fishy_fiesta.common.worldgen.feature;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.yirmiri.fishy_fiesta.common.block.WaterloggedLayerBlock;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

public class RedMossCarpetFeature extends Feature<NoneFeatureConfiguration> {
    public RedMossCarpetFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        WorldGenLevel level = ctx.level();
        BlockPos origin = ctx.origin();
        RandomSource random = ctx.random();

        int radius = 6;
        double maxDistSq = radius * radius;
        double innerDistSq = maxDistSq * 0.7;

        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                if (!(dx * dx + dz * dz > innerDistSq && random.nextFloat() > 0.4F)) {
                    int x = origin.getX() + dx;
                    int z = origin.getZ() + dz;
                    int y = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, x, z);
                    pos.set(x, y, z);

                    if (level.getBlockState(pos).is(Blocks.WATER) && level.getBlockState(pos.below()).isCollisionShapeFullBlock(level, pos.below())) {
                        level.setBlock(pos, FFBlocks.RED_MOSS_CARPET.get().defaultBlockState().setValue(WaterloggedLayerBlock.WATERLOGGED, true), 2);
                    }
                }
            }
        }
        return true;
    }
}
