package net.yirmiri.fishy_fiesta.common.worldgen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public record UnderwaterPatchFeatureConfig(BlockState block, boolean tall) implements FeatureConfiguration {
    public static final Codec<UnderwaterPatchFeatureConfig> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    BlockState.CODEC.fieldOf("block").forGetter(cfg -> cfg.block),
                    Codec.BOOL.fieldOf("tall").forGetter(cfg -> cfg.tall)
            ).apply(instance, UnderwaterPatchFeatureConfig::new)
    );
}
