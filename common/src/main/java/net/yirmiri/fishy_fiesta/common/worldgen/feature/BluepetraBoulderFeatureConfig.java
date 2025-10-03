package net.yirmiri.fishy_fiesta.common.worldgen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public class BluepetraBoulderFeatureConfig implements FeatureConfiguration {
    public final float size;

    public static final Codec<BluepetraBoulderFeatureConfig> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(Codec.floatRange(1.0F, 10.0F).fieldOf("size").forGetter(config -> config.size)).apply(instance, BluepetraBoulderFeatureConfig::new)
    );

    public BluepetraBoulderFeatureConfig(float size) {
        this.size = size;
    }
}
