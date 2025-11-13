package net.yirmiri.fishy_fiesta.core.init;

import net.azurune.runiclib.RunicLib;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.yirmiri.fishy_fiesta.FishyFiesta;

public class FFFeatureKeys {
    public static class ConfiguredFeatures {
        //NATURE
        public static final ResourceKey<ConfiguredFeature<?, ?>> RED_MOSS_PATCH_BONEMEAL = createKey("red_mos_patch_bonemeal");

        public static ResourceKey<ConfiguredFeature<?, ?>> createKey(String id) {
            return ResourceKey.create(Registries.CONFIGURED_FEATURE, RunicLib.customid(FishyFiesta.MOD_ID, id));
        }
    }

    public static class PlacedFeatures {
        //MISC
        public static final ResourceKey<PlacedFeature> COLD_THERMAL_VENT = createKey("cold_thermal_vent");
        public static final ResourceKey<PlacedFeature> DISK_RIVER_ROCKS = createKey("disk_river_rocks");
        public static final ResourceKey<PlacedFeature> DUNE_SLOPE = createKey("dune_slope");
        public static final ResourceKey<PlacedFeature> ORE_MOSSY_SANDSTONE = createKey("ore_mossy_sandstone");

        //NATURE
        public static final ResourceKey<PlacedFeature> RED_KELP_WARM = createKey("red_kelp_warm");
        public static final ResourceKey<PlacedFeature> RED_KELP_TALL = createKey("red_kelp_tall");
        public static final ResourceKey<PlacedFeature> RED_SEAGRASS_NORMAL = createKey("red_seagrass_normal");
        public static final ResourceKey<PlacedFeature> RED_SEAGRASS_WARM = createKey("red_seagrass_warm");
        public static final ResourceKey<PlacedFeature> RED_MOSS_CARPET = createKey("red_moss_carpet");

        //BOULDERS
        public static final ResourceKey<PlacedFeature> SANDSTONE_BOULDER = createKey("sandstone_boulder");
        public static final ResourceKey<PlacedFeature> BLUEPETRA_BOULDER = createKey("bluepetra_boulder");
        public static final ResourceKey<PlacedFeature> LARGE_BLUEPETRA_BOULDER = createKey("large_bluepetra_boulder");
        public static final ResourceKey<PlacedFeature> EXTRA_BLUEPETRA_BOULDER = createKey("extra_bluepetra_boulder");

        public static ResourceKey<PlacedFeature> createKey(String id) {
            return ResourceKey.create(Registries.PLACED_FEATURE, RunicLib.customid(FishyFiesta.MOD_ID, id));
        }
    }
}
