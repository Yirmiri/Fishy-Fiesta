package net.azurune.fishy_fiesta.worldgen;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.PlacedFeature;

public class FFFeatures {
    public static class ConfiguredFeatures {
        public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_TEPID_TETRITE = of("ore_tepid_tetrite");
        public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_CLEMENT_TETRITE = of("ore_clement_tetrite");
        public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_ALGID_TETRITE = of("ore_algid_tetrite");
        public static final RegistryKey<ConfiguredFeature<?, ?>> ORE_MURKY_TETRITE = of("ore_murky_tetrite");

        public static RegistryKey<ConfiguredFeature<?, ?>> of(String id) {
            return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(FishyFiesta.MOD_ID, id));
        }
    }

    public static class PlacedFeatures {
        public static final RegistryKey<PlacedFeature> ORE_TEPID_TETRITE = of("ore_tepid_tetrite");
        public static final RegistryKey<PlacedFeature> ORE_CLEMENT_TETRITE = of("ore_clement_tetrite");
        public static final RegistryKey<PlacedFeature> ORE_ALGID_TETRITE = of("ore_algid_tetrite");
        public static final RegistryKey<PlacedFeature> ORE_MURKY_TETRITE = of("ore_murky_tetrite");
        public static final RegistryKey<PlacedFeature> BLUEPETRA_BOULDER = of("bluepetra_boulder");
        public static final RegistryKey<PlacedFeature> LARGE_BLUEPETRA_BOULDER = of("large_bluepetra_boulder");

        public static RegistryKey<PlacedFeature> of(String id) {
            return RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of(FishyFiesta.MOD_ID, id));
        }
    }
}
