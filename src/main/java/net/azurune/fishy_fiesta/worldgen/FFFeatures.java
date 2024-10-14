package net.azurune.fishy_fiesta.worldgen;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.PlacedFeature;

public class FFFeatures {
    public static class ConfiguredFeatures {
        public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_TEPID_TETRITE = createKey("ore_tepid_tetrite");
        public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_CLEMENT_TETRITE = createKey("ore_clement_tetrite");
        public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_ALGID_TETRITE = createKey("ore_algid_tetrite");
        public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_MURKY_TETRITE = createKey("ore_murky_tetrite");

        public static RegistryKey<ConfiguredFeature<?, ?>> createKey(String id) {
            return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(FishyFiesta.MOD_ID, id));
        }
    }
//TODO: TETRITE BLOBS
    public static class PlacedFeatures {
        public static final RegistryKey<PlacedFeature> ORE_TEPID_TETRITE = createKey("ore_tepid_tetrite");
        public static final RegistryKey<PlacedFeature> ORE_CLEMENT_TETRITE = createKey("ore_clement_tetrite");
        public static final RegistryKey<PlacedFeature> ORE_ALGID_TETRITE = createKey("ore_algid_tetrite");
        public static final RegistryKey<PlacedFeature> ORE_MURKY_TETRITE = createKey("ore_murky_tetrite");

        public static RegistryKey<PlacedFeature> createKey(String id) {
            return RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of(FishyFiesta.MOD_ID, id));
        }
    }
}
