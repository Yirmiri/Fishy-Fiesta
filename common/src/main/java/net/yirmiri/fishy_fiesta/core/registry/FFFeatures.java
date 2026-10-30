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
    public static final Supplier<Feature<?>> SINGLE_CLAM = register("single_clam", SingleClamFeature::new);

    //NATURE
    public static final Supplier<Feature<?>> UNDERWATER_PATCH = register("underwater_patch", UnderwaterPatchFeature::new);

    //BOULDER
    public static final Supplier<Feature<?>> BOULDER = register("boulder", BoulderFeature::new);
    public static final Supplier<Feature<?>> ORE_NODE = register("ore_node", OreNodeFeature::new);

    public static Supplier<Feature<?>> register(String id, Supplier<Feature<?>> supplier) {
        return RLServices.REGISTRY.register(BuiltInRegistries.FEATURE, FishyFiesta.MOD_ID, id, supplier);
    }

    public static void load() {
    }
}
