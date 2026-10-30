package net.yirmiri.fishy_fiesta.common.worldgen.feature;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.yirmiri.fishy_fiesta.common.block.nature.ClamBlock;
import net.yirmiri.fishy_fiesta.common.block.enums.PearlState;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

public class SingleClamFeature extends Feature<NoneFeatureConfiguration> {
    public SingleClamFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        BlockPos pos = ctx.origin();
        LevelAccessor level = ctx.level();
        BlockState posBelow = level.getBlockState(pos.below());

        if (level.getBiome(pos).is(BiomeTags.IS_DEEP_OCEAN) && posBelow.is(BlockTags.SAND) && level.getBlockState(pos).is(Blocks.WATER)) {
            level.setBlock(pos, FFBlocks.CLAM.get().defaultBlockState()
                    .setValue(ClamBlock.WATERLOGGED, true)
                    .setValue(ClamBlock.PEARL_STATE, PearlState.SILVER), 2);
            return true;
        } else return false;
    }
}
