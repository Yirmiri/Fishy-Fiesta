package net.yirmiri.fishy_fiesta.common.worldgen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public record OreNodeFeatureConfig(BlockState block, BlockState misc_block, BlockState ore, BlockState raw_block,
                                   float size, float misc_chance, float ore_chance, float raw_chance) implements FeatureConfiguration {
    public static final Codec<OreNodeFeatureConfig> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    BlockState.CODEC.fieldOf("block").forGetter(cfg -> cfg.block),
                    BlockState.CODEC.fieldOf("misc_block").forGetter(cfg -> cfg.misc_block),
                    BlockState.CODEC.fieldOf("ore").forGetter(cfg -> cfg.ore),
                    BlockState.CODEC.fieldOf("raw_block").forGetter(cfg -> cfg.raw_block),
                    Codec.floatRange(1.0F, 16.0F).fieldOf("size").forGetter(config -> config.size),
                    Codec.floatRange(0.0F, 1.0F).fieldOf("misc_chance").forGetter(cfg -> cfg.misc_chance),
                    Codec.floatRange(0.0F, 1.0F).fieldOf("ore_chance").forGetter(cfg -> cfg.ore_chance),
                    Codec.floatRange(0.0F, 1.0F).fieldOf("raw_chance").forGetter(cfg -> cfg.raw_chance)
                    ).apply(instance, OreNodeFeatureConfig::new)
    );
}