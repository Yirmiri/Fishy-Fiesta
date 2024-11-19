package net.azurune.fishy_fiesta.worldgen;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.worldgen.feature.bluepetra_boulder.BluepetraBoulderFeature;
import net.azurune.fishy_fiesta.worldgen.feature.bluepetra_boulder.BluepetraBoulderFeatureConfig;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.FeatureConfig;

public class FFFeatureTypes {
    public static final Feature<BluepetraBoulderFeatureConfig> BLUEPETRA_BOULDER = register("bluepetra_boulder", new BluepetraBoulderFeature(BluepetraBoulderFeatureConfig.CODEC));
    private static <C extends FeatureConfig, F extends Feature<C>> F register(String name, F feature) {
        return Registry.register(Registries.FEATURE, Identifier.of(FishyFiesta.MOD_ID, name), feature);
    }

    public static void loadFeatures() {
    }
}
