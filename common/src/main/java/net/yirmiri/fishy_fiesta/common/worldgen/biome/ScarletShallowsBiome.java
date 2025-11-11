package net.yirmiri.fishy_fiesta.common.worldgen.biome;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BiomeDefaultFeatures;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.sounds.Musics;
import net.minecraft.world.level.biome.*;
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.yirmiri.fishy_fiesta.common.util.FFFeaturePlacements;

public class ScarletShallowsBiome {
    public static Biome create(BootstrapContext<Biome> ctx) {
        MobSpawnSettings.Builder spawns = new MobSpawnSettings.Builder();
        HolderGetter<PlacedFeature> placedFeatures = ctx.lookup(Registries.PLACED_FEATURE);
        HolderGetter<ConfiguredWorldCarver<?>> worldCarvers = ctx.lookup(Registries.CONFIGURED_CARVER);

        //SPAWNS
        BiomeDefaultFeatures.caveSpawns(spawns);
        FFFeaturePlacements.redOceanSpawns(spawns);

        //GENERATION
        BiomeGenerationSettings.Builder generation = new BiomeGenerationSettings.Builder(placedFeatures, worldCarvers);

        BiomeDefaultFeatures.addDefaultCarversAndLakes(generation);
        BiomeDefaultFeatures.addDefaultUndergroundVariety(generation);
        BiomeDefaultFeatures.addDefaultOres(generation);
        BiomeDefaultFeatures.addDefaultSoftDisks(generation);
        //BiomeDefaultFeatures.addWaterTrees(generation);
        BiomeDefaultFeatures.addDefaultFlowers(generation);
        BiomeDefaultFeatures.addDefaultGrass(generation);
        BiomeDefaultFeatures.addDefaultMushrooms(generation);
        BiomeDefaultFeatures.addDefaultExtraVegetation(generation);
        //BiomeDefaultFeatures.addDefaultSeagrass(generation);
        //FFFeaturePlacements.addSeagrassWarm(generation);
        //FFFeaturePlacements.addAllKelp(generation);

        //EFFECTS
        BiomeSpecialEffects effects = new BiomeSpecialEffects.Builder()
                .fogColor(12638463)
                .grassColorOverride(0xb6c453)
                .foliageColorOverride(0xa2b328)
                .waterColor(0x55bdb6)
                .waterFogColor(0x1b4c49)
                .skyColor(0x7484fb)
                .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
                .backgroundMusic(Musics.UNDER_WATER)
                .build();

        return new Biome.BiomeBuilder()
                .hasPrecipitation(true)
                .temperature(0.5F)
                .downfall(0.5F)
                .specialEffects(effects)
                .mobSpawnSettings(spawns.build())
                .generationSettings(generation.build())
                .build();
    }
}
