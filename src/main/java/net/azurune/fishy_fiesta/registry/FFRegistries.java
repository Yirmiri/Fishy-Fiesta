package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.entities.novajelly.NovajellyEntity;
import net.azurune.fishy_fiesta.util.FFTags;
import net.azurune.fishy_fiesta.worldgen.FFFeatures;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.passive.FishEntity;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.world.gen.GenerationStep;

import static net.minecraft.block.ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE;

public class FFRegistries {
    public static void loadMiscRegistries() {
        registerAttributes();
        registerCompostables();
        registerBiomeModifications();
    }

    public static void registerBiomeModifications() { //TODO: ADD TETRITE BLOBS
//        BiomeModifications.addFeature(BiomeSelectors.tag(FFTags.BiomeT.TEPID_TETRITE_GENERATES_IN),
//                GenerationStep.Feature.UNDERGROUND_ORES, FFFeatures.PlacedFeatures.ORE_TEPID_TETRITE);
//
//        BiomeModifications.addFeature(BiomeSelectors.tag(FFTags.BiomeT.CLEMENT_TETRITE_GENERATES_IN),
//                GenerationStep.Feature.UNDERGROUND_ORES, FFFeatures.PlacedFeatures.ORE_CLEMENT_TETRITE);
//
//        BiomeModifications.addFeature(BiomeSelectors.tag(FFTags.BiomeT.ALGID_TETRITE_GENERATES_IN),
//                GenerationStep.Feature.UNDERGROUND_ORES, FFFeatures.PlacedFeatures.ORE_ALGID_TETRITE);
//
//        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
//                GenerationStep.Feature.UNDERGROUND_ORES, FFFeatures.PlacedFeatures.ORE_MURKY_TETRITE);

        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OCEAN),
                GenerationStep.Feature.UNDERGROUND_ORES, FFFeatures.PlacedFeatures.BLUEPETRA_BOULDER);
        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_DEEP_OCEAN),
                GenerationStep.Feature.UNDERGROUND_ORES, FFFeatures.PlacedFeatures.LARGE_BLUEPETRA_BOULDER);
    }

    private static void registerCompostables() {
        ITEM_TO_LEVEL_INCREASE_CHANCE.put(FFItems.CLUMP_OF_MOSS.asItem(), 0.16f); //65 / 4 = 16.5 (4 clump of moss = 1 moss block)
    }

    private static void registerAttributes() {
        FabricDefaultAttributeRegistry.register(FFEntities.MACKEREL, FishEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.GOLDFISH, FishEntity.createFishAttributes().add(EntityAttributes.GENERIC_MAX_HEALTH, 6.0F).add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.6F));
        FabricDefaultAttributeRegistry.register(FFEntities.JUNE_SUCKER, FishEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.SHRIMP, FishEntity.createFishAttributes().add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, -1.0F));
        FabricDefaultAttributeRegistry.register(FFEntities.SACABAMBASPIS, FishEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.RED_SNAPPER, FishEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.TETRA, FishEntity.createFishAttributes().add(EntityAttributes.GENERIC_MAX_HEALTH, 2.0F).add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, -1.0F));
        FabricDefaultAttributeRegistry.register(FFEntities.CROWNFISH, FishEntity.createFishAttributes().add(EntityAttributes.GENERIC_MAX_HEALTH, 6.0F).add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.4F).add(EntityAttributes.GENERIC_ARMOR, 4.0f));
        FabricDefaultAttributeRegistry.register(FFEntities.MOSSFIN, FishEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.RAINBOW_TROUT, FishEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.NOVAJELLY, NovajellyEntity.createNovajellyAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.CARP, FishEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.PARROTFISH, FishEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.SILVER_FISH, FishEntity.createFishAttributes().add(EntityAttributes.GENERIC_MAX_HEALTH, 5.0F).add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.5F).add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, -2.0f));
        FabricDefaultAttributeRegistry.register(FFEntities.KOI, FishEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.HECTORFISH, FishEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.BASS, FishEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.CORNETFISH, FishEntity.createFishAttributes().add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 1.2f));
        FabricDefaultAttributeRegistry.register(FFEntities.OARFISH, FishEntity.createFishAttributes().add(EntityAttributes.GENERIC_ARMOR, 3.0f).add(EntityAttributes.GENERIC_MAX_HEALTH, 10.0f).add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.6f));
        FabricDefaultAttributeRegistry.register(FFEntities.RAZORBACK, FishEntity.createFishAttributes());
    }
}
