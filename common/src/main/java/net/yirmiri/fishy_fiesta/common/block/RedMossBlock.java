package net.yirmiri.fishy_fiesta.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.MossBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.yirmiri.fishy_fiesta.core.init.FFFeatureKeys;

public class RedMossBlock extends MossBlock {
    public RedMossBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        level.registryAccess().registry(Registries.CONFIGURED_FEATURE).flatMap((holder) -> holder.getHolder(
                FFFeatureKeys.ConfiguredFeatures.RED_MOSS_PATCH_BONEMEAL)).ifPresent((holder) -> holder.value()
                .place(level, level.getChunkSource().getGenerator(), random, pos.above()));
    }
}
