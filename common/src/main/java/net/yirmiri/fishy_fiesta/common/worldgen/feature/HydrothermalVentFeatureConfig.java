package net.yirmiri.fishy_fiesta.common.worldgen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public record HydrothermalVentFeatureConfig(BlockState block, BlockState ventBlock) implements FeatureConfiguration {
    public static final Codec<HydrothermalVentFeatureConfig> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            BlockState.CODEC.fieldOf("block").forGetter(cfg -> cfg.block),
            BlockState.CODEC.fieldOf("vent_block").forGetter(cfg -> cfg.ventBlock)
    ).apply(instance, HydrothermalVentFeatureConfig::new));
}
