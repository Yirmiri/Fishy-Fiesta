package net.yirmiri.fishy_fiesta.common.worldgen.feature;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.yirmiri.fishy_fiesta.common.block.WaterloggedLayerBlock;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

public class DuneSlopeFeature extends Feature<NoneFeatureConfiguration> {
    public DuneSlopeFeature() {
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

                    if (level.getBlockState(pos).is(Blocks.WATER) && level.getBlockState(pos.below()).isCollisionShapeFullBlock(level, pos.below()) && computeLayers(level, pos, random) > 0) {
                        level.setBlock(pos, FFBlocks.DUNE_SAND_LAYER.get().defaultBlockState()
                                .setValue(WaterloggedLayerBlock.LAYERS, computeLayers(level, pos, random))
                                .setValue(WaterloggedLayerBlock.WATERLOGGED, true), 2);
                    }
                }
            }
        }
        return true;
    }

    private int computeLayers(LevelAccessor world, BlockPos pos, RandomSource random) {
        int slopeBonus = 0;

        for (Direction dir : Direction.Plane.HORIZONTAL) {
            BlockPos neighbor = pos.relative(dir);

            int neighborY = world.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, neighbor.getX(), neighbor.getZ());
            int currentY = pos.getY();

            if (neighborY > currentY) {
                slopeBonus++;
            }
        }
        return Mth.clamp(1 + random.nextInt(2) + slopeBonus, 1, 3);
    }
}
