package net.yirmiri.fishy_fiesta.common.worldgen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public record BoulderFeatureConfig(BlockState block, float size) implements FeatureConfiguration {
    public static final Codec<BoulderFeatureConfig> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    BlockState.CODEC.fieldOf("block").forGetter(cfg -> cfg.block),
                    Codec.floatRange(1.0F, 16.0F).fieldOf("size").forGetter(config -> config.size)
                    ).apply(instance, BoulderFeatureConfig::new)
    );
}
