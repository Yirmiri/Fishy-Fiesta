package net.yirmiri.fishy_fiesta.core.init;

import net.azurune.runiclib.RunicLib;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.yirmiri.fishy_fiesta.FishyFiesta;

public class FFFeatureKeys {
    public static class PlacedFeatures {
        //BOULDERS
        public static final ResourceKey<PlacedFeature> BLUEPETRA_BOULDER = createKey("bluepetra_boulder");
        public static final ResourceKey<PlacedFeature> LARGE_BLUEPETRA_BOULDER = createKey("large_bluepetra_boulder");

        //MISC
        public static final ResourceKey<PlacedFeature> DISK_RIVER_ROCKS = createKey("disk_river_rocks");

        public static ResourceKey<PlacedFeature> createKey(String id) {
            return ResourceKey.create(Registries.PLACED_FEATURE, RunicLib.customid(FishyFiesta.MOD_ID, id));
        }
    }
}
