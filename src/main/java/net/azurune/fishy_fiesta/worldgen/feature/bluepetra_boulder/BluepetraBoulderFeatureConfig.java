package net.azurune.fishy_fiesta.worldgen.feature.bluepetra_boulder;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.gen.feature.FeatureConfig;

public class BluepetraBoulderFeatureConfig implements FeatureConfig {
    protected final float size;
    public static final Codec<BluepetraBoulderFeatureConfig> CODEC = RecordCodecBuilder.create((instance) ->
                    instance.group(
                            Codec.floatRange(1, 10).fieldOf("size")
                                    .forGetter((placer) -> placer.size)
            ).apply(instance, BluepetraBoulderFeatureConfig::new)

    );

    public BluepetraBoulderFeatureConfig(float size) {
        this.size = size;
    }
}
