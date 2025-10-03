package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.Services;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.worldgen.feature.BluepetraBoulderFeature;

import java.util.function.Supplier;

public class FFFeatures {
    //BOULDER
    public static final Supplier<Feature<?>> BLUEPETRA_BOULDER = register("bluepetra_boulder", BluepetraBoulderFeature::new);
    public static final Supplier<Feature<?>> LARGE_BLUEPETRA_BOULDER = register("large_bluepetra_boulder", BluepetraBoulderFeature::new);

    public static Supplier<Feature<?>> register(String id, Supplier<Feature<?>> supplier) {
        return Services.REGISTRY.register(BuiltInRegistries.FEATURE, FishyFiesta.MOD_ID, id, supplier);
    }

    public static void loadFeatures() {
    }
}
