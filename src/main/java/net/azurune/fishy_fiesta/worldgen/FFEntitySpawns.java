package net.azurune.fishy_fiesta.worldgen;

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
                SpawnGroup.WATER_AMBIENT, FFEntities.MACKEREL, 3, 2, 4);
        SpawnRestriction.register(FFEntities.MACKEREL, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, WaterCreatureEntity::canSpawn);

        //GOLDFISH
        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.GOLDFISH_SPAWNS_IN),
                SpawnGroup.WATER_AMBIENT, FFEntities.GOLDFISH, 2, 1, 1);
        SpawnRestriction.register(FFEntities.GOLDFISH, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, WaterCreatureEntity::canSpawn);

        //JUNE SUCKER
        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.JUNE_SUCKER_SPAWNS_IN),
                SpawnGroup.WATER_AMBIENT, FFEntities.JUNE_SUCKER, 4, 2, 4);
        SpawnRestriction.register(FFEntities.JUNE_SUCKER, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, WaterCreatureEntity::canSpawn);

        //SHRIMP
        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.SHRIMP_SPAWNS_IN),
                SpawnGroup.WATER_AMBIENT, FFEntities.SHRIMP, 10, 6, 12);
        SpawnRestriction.register(FFEntities.SHRIMP, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, WaterCreatureEntity::canSpawn);

        //SACABAMBASPIS
        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.SACABAMBASPIS_SPAWNS_IN),
                SpawnGroup.WATER_AMBIENT, FFEntities.SACABAMBASPIS, 4, 2, 4);
        SpawnRestriction.register(FFEntities.SACABAMBASPIS, SpawnLocationTypes.IN_WATER, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, WaterCreatureEntity::canSpawn);
    }
}
