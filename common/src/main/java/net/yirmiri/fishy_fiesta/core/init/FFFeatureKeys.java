package net.yirmiri.fishy_fiesta.core.init;

import net.azurune.runiclib.RunicLib;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.yirmiri.fishy_fiesta.FishyFiesta;

public class FFFeatureKeys {
    public static class ConfiguredFeatures {

        public static ResourceKey<ConfiguredFeature<?, ?>> createKey(String id) {
            return ResourceKey.create(Registries.CONFIGURED_FEATURE, RunicLib.customid(FishyFiesta.MOD_ID, id));
        }
    }

    public static class PlacedFeatures {
        //MISC
        public static final ResourceKey<PlacedFeature> COLD_THERMAL_VENT = createKey("cold_thermal_vent");
        public static final ResourceKey<PlacedFeature> DISK_RIVER_ROCKS = createKey("disk_river_rocks");
        public static final ResourceKey<PlacedFeature> DUNE_SLOPE = createKey("dune_slope");

        //NATURE
        public static final ResourceKey<PlacedFeature> PATCH_BROMELIAD = createKey("patch_bromeliad");
        public static final ResourceKey<PlacedFeature> PATCH_VIOLA_BELLS = createKey("patch_viola_bells");
        public static final ResourceKey<PlacedFeature> PATCH_SCARLET_ROTALA = createKey("patch_scarlet_rotala");
        //public static final ResourceKey<PlacedFeature> PATCH_MYCELIUM_INCLINATA = createKey("patch_mycelium_inclinata");

        //ORE
        public static final ResourceKey<PlacedFeature> ORE_ILMENITE_BURIED = createKey("ore_ilmenite_buried");
        public static final ResourceKey<PlacedFeature> ORE_ILMENITE_SMALL = createKey("ore_ilmenite_small");
        public static final ResourceKey<PlacedFeature> ORE_TEPID_TETRITE = createKey("ore_tepid_tetrite");
        public static final ResourceKey<PlacedFeature> ORE_CLEMENT_TETRITE = createKey("ore_clement_tetrite");
        public static final ResourceKey<PlacedFeature> ORE_ALGID_TETRITE = createKey("ore_algid_tetrite");
        public static final ResourceKey<PlacedFeature> ORE_MURKY_TETRITE = createKey("ore_murky_tetrite");
        public static final ResourceKey<PlacedFeature> ORE_MUCKTUFF = createKey("ore_mucktuff");
        public static final ResourceKey<PlacedFeature> ORE_PITCH_BLOCK = createKey("ore_pitch_block");

        //BOULDERS
        public static final ResourceKey<PlacedFeature> BLUEPETRA_BOULDER = createKey("bluepetra_boulder");
        public static final ResourceKey<PlacedFeature> LARGE_BLUEPETRA_BOULDER = createKey("large_bluepetra_boulder");
        public static final ResourceKey<PlacedFeature> EXTRA_BLUEPETRA_BOULDER = createKey("extra_bluepetra_boulder");
        public static final ResourceKey<PlacedFeature> ORE_NODE_COPPER = createKey("ore_node_copper");

        public static ResourceKey<PlacedFeature> createKey(String id) {
            return ResourceKey.create(Registries.PLACED_FEATURE, RunicLib.customid(FishyFiesta.MOD_ID, id));
        }
    }
}
