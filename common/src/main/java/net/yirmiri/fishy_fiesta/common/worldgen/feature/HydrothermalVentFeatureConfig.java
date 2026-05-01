package net.yirmiri.fishy_fiesta.common.worldgen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public record HydrothermalVentFeatureConfig(BlockState block, BlockState ventBlock, int height, float baseRadius) implements FeatureConfiguration {
    public static final Codec<HydrothermalVentFeatureConfig> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            BlockState.CODEC.fieldOf("block").forGetter(cfg -> cfg.block),
            BlockState.CODEC.fieldOf("vent_block").forGetter(cfg -> cfg.ventBlock),
            Codec.intRange(1, 32).fieldOf("height").forGetter(config -> config.height),
            Codec.floatRange(1.0F, 32.0F).fieldOf("baseRadius").forGetter(config -> config.baseRadius)
    ).apply(instance, HydrothermalVentFeatureConfig::new));
}
