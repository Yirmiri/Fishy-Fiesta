package net.yirmiri.fishy_fiesta.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;

public class WeatherCloudBlock extends CloudBlock {
    private final float rainAmount;

    public WeatherCloudBlock(BlockState baseState, float rainAmount, Properties properties) {
        super(baseState, properties);
        this.rainAmount = rainAmount;
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        BlockPos.MutableBlockPos checkPos = new BlockPos.MutableBlockPos();

        for (int i = 1; i <= 8; i++) {
            checkPos.set(pos.getX(), pos.getY() - i, pos.getZ());

            if (!level.getBlockState(checkPos).isAir()) {
                level.getBlockState(checkPos).getBlock().handlePrecipitation(level.getBlockState(checkPos), level, checkPos, Biome.Precipitation.RAIN);
                break;
            }
        }
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextFloat() > rainAmount) return;

        BlockPos.MutableBlockPos checkPos = new BlockPos.MutableBlockPos();

        for (int i = 1; i <= 8; i++) {
            checkPos.set(pos.getX(), pos.getY() - i, pos.getZ());

            if (!level.getBlockState(checkPos).isAir()) {
                for (int p = 0; p < random.nextInt(2) + 1; p++) {
                    double offset = (random.nextDouble() - 0.5) * 1.2;

                    level.addParticle(ParticleTypes.FALLING_WATER, pos.getX() + 0.5 + offset, pos.getY(), pos.getZ() + 0.5 + offset,
                            (random.nextDouble() - 0.5) * 0.02, -0.15 - random.nextDouble() * 0.1, (random.nextDouble() - 0.5) * 0.02);
                }
                break;
            }
        }
    }
}
