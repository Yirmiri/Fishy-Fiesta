package net.yirmiri.fishy_fiesta;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import net.yirmiri.fishy_fiesta.common.entity.fish.goldfish.GoldfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.mackerel.MackerelEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.sacabambaspis.SacabambaspisEntity;
import net.yirmiri.fishy_fiesta.core.init.FFFeatureKeys;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFBiomes;
import net.yirmiri.fishy_fiesta.core.registry.FFEntities;
import net.yirmiri.fishy_fiesta.core.registry.FFRegistries;

public class FabricFishyFiesta implements ModInitializer {
    
    @Override
    public void onInitialize() {
        FishyFiesta.init();
        FFRegistries.loadRegistries();
        FishyFiesta.loadBiomePlacements();
        FishyFiesta.loadSurfaceRules();

        //DEFAULT ATTRIBUTES
        FabricDefaultAttributeRegistry.register(FFEntities.MACKEREL.get(), MackerelEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.SACABAMBASPIS.get(), SacabambaspisEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.GOLDFISH.get(), GoldfishEntity.createAttributes());

        //ENTITY SPAWNS
        //SpawnPlacements.register(FFEntities.MACKEREL.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MackerelEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.MACKEREL_SPAWNS_IN),
                MobCategory.WATER_AMBIENT, FFEntities.MACKEREL.get(), 3, 2, 4);
        SpawnPlacements.register(FFEntities.MACKEREL.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MackerelEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.GOLDFISH_SPAWNS_IN),
                MobCategory.WATER_AMBIENT, FFEntities.GOLDFISH.get(), 2, 1, 1);
        SpawnPlacements.register(FFEntities.GOLDFISH.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, GoldfishEntity::canSpawn);

        //BIOME MODIFICATIONS
        BiomeModifications.addFeature(BiomeSelectors.tag(FFTags.BiomeT.COLD_THERMAL_VENT_GENERATES_IN), GenerationStep.Decoration.UNDERGROUND_ORES,
                FFFeatureKeys.PlacedFeatures.COLD_THERMAL_VENT);

        BiomeModifications.addFeature(BiomeSelectors.tag(FFTags.BiomeT.BLUEPETRA_BOULDER_GENERATES_IN), GenerationStep.Decoration.UNDERGROUND_ORES,
                FFFeatureKeys.PlacedFeatures.BLUEPETRA_BOULDER);

        BiomeModifications.addFeature(BiomeSelectors.tag(FFTags.BiomeT.LARGE_BLUEPETRA_BOULDER_GENERATES_IN), GenerationStep.Decoration.UNDERGROUND_ORES,
                FFFeatureKeys.PlacedFeatures.LARGE_BLUEPETRA_BOULDER);

        BiomeModifications.addFeature(BiomeSelectors.tag(FFTags.BiomeT.EXTRA_BLUEPETRA_BOULDER_GENERATES_IN), GenerationStep.Decoration.UNDERGROUND_ORES,
                FFFeatureKeys.PlacedFeatures.EXTRA_BLUEPETRA_BOULDER);

        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_RIVER), GenerationStep.Decoration.TOP_LAYER_MODIFICATION,
                FFFeatureKeys.PlacedFeatures.DISK_RIVER_ROCKS);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(FFBiomes.DUNES), GenerationStep.Decoration.VEGETAL_DECORATION,
                FFFeatureKeys.PlacedFeatures.DUNE_SLOPE);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(FFBiomes.SCARLET_SHALLOWS), GenerationStep.Decoration.VEGETAL_DECORATION,
                FFFeatureKeys.PlacedFeatures.RED_KELP_WARM);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(FFBiomes.SCARLET_SHALLOWS), GenerationStep.Decoration.VEGETAL_DECORATION,
                FFFeatureKeys.PlacedFeatures.RED_KELP_TALL);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(FFBiomes.SCARLET_SHALLOWS), GenerationStep.Decoration.VEGETAL_DECORATION,
                FFFeatureKeys.PlacedFeatures.RED_SEAGRASS_NORMAL);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(FFBiomes.SCARLET_SHALLOWS), GenerationStep.Decoration.VEGETAL_DECORATION,
                FFFeatureKeys.PlacedFeatures.RED_SEAGRASS_WARM);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(FFBiomes.SCARLET_SHALLOWS), GenerationStep.Decoration.TOP_LAYER_MODIFICATION,
                FFFeatureKeys.PlacedFeatures.ORE_MOSSY_SANDSTONE);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(FFBiomes.SCARLET_SHALLOWS), GenerationStep.Decoration.VEGETAL_DECORATION,
                FFFeatureKeys.PlacedFeatures.RED_MOSS_CARPET);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(FFBiomes.SCARLET_SHALLOWS), GenerationStep.Decoration.UNDERGROUND_ORES,
                FFFeatureKeys.PlacedFeatures.SANDSTONE_BOULDER);
    }
}
