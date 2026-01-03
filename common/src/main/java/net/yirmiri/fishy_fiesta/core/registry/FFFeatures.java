package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.worldgen.feature.*;

import java.util.function.Supplier;

public class FFFeatures {
    //MISC
    public static final Supplier<Feature<?>> HYDROTHERMAL_VENT = register("hydrothermal_vent", HydrothermalVentFeature::new);
    public static final Supplier<Feature<?>> DUNE_SLOPE = register("dune_slope", DuneSlopeFeature::new);

    //NATURE
    public static final Supplier<Feature<?>> RED_SEAGRASS = register("red_seagrass", RedSeagrassFeature::new);
    public static final Supplier<Feature<?>> RED_KELP = register("red_kelp", RedKelpFeature::new);
    public static final Supplier<Feature<?>> RED_KELP_TALL = register("red_kelp_tall", RedKelpTallFeature::new);
    public static final Supplier<Feature<?>> RED_MOSS_CARPET = register("red_moss_carpet", RedMossCarpetFeature::new);

    //BOULDER
    public static final Supplier<Feature<?>> SANDSTONE_BOULDER = register("sandstone_boulder", SandstoneBoulderFeature::new);
    public static final Supplier<Feature<?>> BLUEPETRA_BOULDER = register("bluepetra_boulder", BluepetraBoulderFeature::new);
    public static final Supplier<Feature<?>> LARGE_BLUEPETRA_BOULDER = register("large_bluepetra_boulder", BluepetraBoulderFeature::new);

    public static Supplier<Feature<?>> register(String id, Supplier<Feature<?>> supplier) {
        return RLServices.REGISTRY.register(BuiltInRegistries.FEATURE, FishyFiesta.MOD_ID, id, supplier);
    }

    public static void loadFeatures() {
    }
}
