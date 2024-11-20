package net.azurune.fishy_fiesta.worldgen;

import net.azurune.fishy_fiesta.entities.fish.crownfish.CrownfishEntity;
import net.azurune.fishy_fiesta.entities.fish.parrotfish.ParrotfishEntity;
import net.azurune.fishy_fiesta.entities.fish.sacabambaspis.SacabambaspisEntity;
import net.azurune.fishy_fiesta.entities.fish.silver_fish.SilverFishEntity;
import net.azurune.fishy_fiesta.entities.novajelly.NovajellyEntity;
import net.azurune.fishy_fiesta.registry.FFEntities;
import net.azurune.fishy_fiesta.util.FFTags;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnLocationTypes;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.mob.WaterCreatureEntity;
import net.minecraft.world.Heightmap;

public class FFEntitySpawns {
    public static void loadSpawns() {
        //MACKEREL
        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.MACKEREL_SPAWNS_IN),
                SpawnGroup.WATER_AMBIENT, FFEntities.MACKEREL, 2, 2, 4);
        SpawnRestriction.register(FFEntities.MACKEREL, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, WaterCreatureEntity::canSpawn);

        //GOLDFISH
        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.GOLDFISH_SPAWNS_IN),
                SpawnGroup.WATER_AMBIENT, FFEntities.GOLDFISH, 3, 1, 1);
        SpawnRestriction.register(FFEntities.GOLDFISH, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, WaterCreatureEntity::canSpawn);

        //JUNE SUCKER
        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.JUNE_SUCKER_SPAWNS_IN),
                SpawnGroup.WATER_AMBIENT, FFEntities.JUNE_SUCKER, 6, 4, 8);
        SpawnRestriction.register(FFEntities.JUNE_SUCKER, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, WaterCreatureEntity::canSpawn);

        //SHRIMP
        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.SHRIMP_SPAWNS_IN),
                SpawnGroup.WATER_AMBIENT, FFEntities.SHRIMP, 7, 8, 16);
        SpawnRestriction.register(FFEntities.SHRIMP, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, WaterCreatureEntity::canSpawn);

        //SACABAMBASPIS
        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.SACABAMBASPIS_SPAWNS_IN),
                SpawnGroup.WATER_AMBIENT, FFEntities.SACABAMBASPIS, 4, 2, 4);
        SpawnRestriction.register(FFEntities.SACABAMBASPIS, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, SacabambaspisEntity::canSpawn);

        //TETRA
        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.TETRA_SPAWNS_IN),
                SpawnGroup.WATER_AMBIENT, FFEntities.TETRA, 8, 8, 12);
        SpawnRestriction.register(FFEntities.TETRA, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, WaterCreatureEntity::canSpawn);

        //RED SNAPPER
        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.RED_SNAPPER_SPAWNS_IN),
                SpawnGroup.WATER_AMBIENT, FFEntities.RED_SNAPPER, 10, 2, 4);
        SpawnRestriction.register(FFEntities.RED_SNAPPER, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, WaterCreatureEntity::canSpawn);

        //CROWNFISH
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(),
                SpawnGroup.WATER_AMBIENT, FFEntities.CROWNFISH, 2, 1, 1);
        SpawnRestriction.register(FFEntities.CROWNFISH, SpawnLocationTypes.IN_WATER, Heightmap.Type.OCEAN_FLOOR, CrownfishEntity::canSpawn);

        //MOSSFIN
        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.MOSSFIN_SPAWNS_IN),
                SpawnGroup.WATER_AMBIENT, FFEntities.MOSSFIN, 16, 4, 8);
        SpawnRestriction.register(FFEntities.MOSSFIN, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, WaterCreatureEntity::canSpawn);

        //RAINBOW TROUT
        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.RAINBOW_TROUT_SPAWNS_IN),
                SpawnGroup.WATER_AMBIENT, FFEntities.RAINBOW_TROUT, 6, 4, 6);
        SpawnRestriction.register(FFEntities.RAINBOW_TROUT, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, WaterCreatureEntity::canSpawn);

        //NOVAJELLY
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(),
                SpawnGroup.UNDERGROUND_WATER_CREATURE, FFEntities.NOVAJELLY, 4, 2, 4);
        SpawnRestriction.register(FFEntities.NOVAJELLY, SpawnLocationTypes.IN_WATER, Heightmap.Type.OCEAN_FLOOR, NovajellyEntity::canSpawn);

        //PARROTFISH
        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.PARROTFISH_SPAWNS_IN),
                SpawnGroup.WATER_AMBIENT, FFEntities.PARROTFISH, 3, 2, 3);
        SpawnRestriction.register(FFEntities.PARROTFISH, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, ParrotfishEntity::canSpawn);

        //SILVER FISH
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(),
                SpawnGroup.WATER_AMBIENT, FFEntities.SILVER_FISH, 3, 1, 2);
        SpawnRestriction.register(FFEntities.SILVER_FISH, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, SilverFishEntity::canSpawn);

        //HECTORFISH
        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.HECTORFISH_SPAWNS_IN),
                SpawnGroup.WATER_AMBIENT, FFEntities.HECTORFISH, 3, 1, 3);
        SpawnRestriction.register(FFEntities.HECTORFISH, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, WaterCreatureEntity::canSpawn);

        //KOI
        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.KOI_SPAWNS_IN),
                SpawnGroup.WATER_AMBIENT, FFEntities.KOI, 6, 4, 8);
        SpawnRestriction.register(FFEntities.KOI, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, WaterCreatureEntity::canSpawn);

        //BASS
        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.BASS_SPAWNS_IN),
                SpawnGroup.WATER_AMBIENT, FFEntities.BASS, 8, 1, 3);
        SpawnRestriction.register(FFEntities.BASS, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, WaterCreatureEntity::canSpawn);

        //OARFISH
        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.OARFISH_SPAWNS_IN),
                SpawnGroup.WATER_AMBIENT, FFEntities.OARFISH, 1, 1, 1);
        SpawnRestriction.register(FFEntities.OARFISH, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, WaterCreatureEntity::canSpawn);

        //CORNETFISH
        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.CORNETFISH_SPAWNS_IN),
                SpawnGroup.WATER_AMBIENT, FFEntities.CORNETFISH, 2, 2, 4);
        SpawnRestriction.register(FFEntities.CORNETFISH, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, WaterCreatureEntity::canSpawn);

        //RAZORBACK
        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.RAZORBACK_SPAWNS_IN),
                SpawnGroup.WATER_AMBIENT, FFEntities.RAZORBACK, 6, 1, 4);
        SpawnRestriction.register(FFEntities.RAZORBACK, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, WaterCreatureEntity::canSpawn);
    }
}
