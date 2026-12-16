package net.yirmiri.fishy_fiesta.common.worldgen.feature;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.material.Fluids;
import net.yirmiri.fishy_fiesta.common.block.nature.ThermalVentBlock;

public class HydrothermalVentFeature extends Feature<HydrothermalVentFeatureConfig> {
    public HydrothermalVentFeature() {
        super(HydrothermalVentFeatureConfig.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<HydrothermalVentFeatureConfig> ctx) {
        HydrothermalVentFeatureConfig config = ctx.config();
        BlockPos pos = ctx.origin();
        RandomSource random = ctx.random();
        WorldGenLevel level = ctx.level();
        pos = pos.below(random.nextInt(3));

        if (!level.getFluidState(pos).is(Fluids.WATER)) return false;

        createThermalVent(config.block(), config.ventBlock(), level, pos.below(), ctx.random(), config.height(), config.baseRadius());

        return true;
    }

    private static void createThermalVent(BlockState block, BlockState ventBlock, WorldGenLevel level, BlockPos pos, RandomSource random, int height, float baseRadius) {
        int newHeight = height + random.nextInt(4);
        float newBaseRadius = baseRadius + random.nextFloat();

        createSpire(block, ventBlock, level, pos, newBaseRadius, newHeight, random, true);

        if (random.nextFloat() < 0.4F) { //chance for bonus vent
            int dx = (2 + random.nextInt(2)) * (random.nextBoolean() ? 1 : -1);
            int dz = (2 + random.nextInt(2)) * (random.nextBoolean() ? 1 : -1);
            BlockPos offsetPos = pos.offset(dx, 0, dz);

            int secondaryHeight = Math.max(8, newHeight - (2 + random.nextInt(2)));
            float secondaryRadius = newBaseRadius - (1.0F + random.nextFloat());

            createSpire(block, ventBlock, level, offsetPos, secondaryRadius, secondaryHeight, random, true);
        }
    }

    private static void createSpire(BlockState block, BlockState ventBlock, WorldGenLevel level, BlockPos pos, float baseRadius, int totalHeight, RandomSource random, boolean placeVent) {
        float northFactor = 0.85F + random.nextFloat() * 0.3F;
        float southFactor = 0.85F + random.nextFloat() * 0.3F;
        float eastFactor  = 0.85F + random.nextFloat() * 0.3F;
        float westFactor  = 0.85F + random.nextFloat() * 0.3F;

        int baseLayerRadius = Math.round(baseRadius);
        int pointHeight = 2 + random.nextInt(2);

        for (int dx = -baseLayerRadius; dx <= baseLayerRadius; dx++) {
            for (int dz = -baseLayerRadius; dz <= baseLayerRadius; dz++) {
                double dist = Math.sqrt(dx * dx + dz * dz);
                if (dist <= baseRadius) {
                    BlockPos below = pos.offset(dx, -1, dz);
                    if (!level.getBlockState(below).isAir() && level.getBlockState(below).isFaceSturdy(level, pos, Direction.UP) && level.getBlockState(below).getBlock() != Blocks.WATER) {
                        level.setBlock(pos.offset(dx, 0, dz), block.getBlock().defaultBlockState(), 3);
                    }
                }
            }
        }

        for (int y = 1; y < totalHeight - pointHeight; y++) {
            float progress = (float) y / totalHeight;
            float radius = baseRadius * (1.0F - progress);
            if (radius < 0.5F) radius = 0.5F;

            int layerRadius = Math.round(radius);

            for (int dx = -layerRadius; dx <= layerRadius; dx++) {
                for (int dz = -layerRadius; dz <= layerRadius; dz++) {
                    float sideMultiplier = 1.0F;
                    if (dz < 0) sideMultiplier *= northFactor;
                    if (dz > 0) sideMultiplier *= southFactor;
                    if (dx < 0) sideMultiplier *= eastFactor;
                    if (dx > 0) sideMultiplier *= westFactor;

                    if (Math.sqrt(dx * dx + dz * dz) <= radius * sideMultiplier) {
                        level.setBlock(pos.offset(dx, y, dz), block.getBlock().defaultBlockState(), 3);
                    }
                }
            }
        }

        BlockPos pointPos = pos.offset(0, totalHeight - pointHeight, 0);
        level.setBlock(pointPos, block.getBlock().defaultBlockState(), 3);

        if (pointHeight == 3) {
            BlockPos middleTipPos = pointPos.above();
            level.setBlock(middleTipPos, block.getBlock().defaultBlockState(), 3);
            BlockPos ventPos = middleTipPos.above();

            if (placeVent) {
                level.setBlock(ventPos, ventBlock.getBlock().defaultBlockState().setValue(ThermalVentBlock.WATERLOGGED, true), 3);
            }

        } else {
            if (placeVent) {
                level.setBlock(pointPos.above(), ventBlock.getBlock().defaultBlockState().setValue(ThermalVentBlock.WATERLOGGED, true), 3);
            }
        }
    }
}