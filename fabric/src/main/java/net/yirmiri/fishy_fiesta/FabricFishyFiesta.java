package net.yirmiri.fishy_fiesta;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import net.yirmiri.fishy_fiesta.common.entity.fish.amefish.AmefishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.bass.BassEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.bluegill.BluegillEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.carbonfin.CarbonfinEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.carp.CarpEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.crownfish.CrownfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.cumulonimbass.CumulonimbassEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.fur_bearing_trout.FurBearingTroutEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.goldfish.GoldfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.herring.HerringEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.mackerel.MackerelEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.magmafin.MagmafinEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.oarfish.OarfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.parrotfish.ParrotfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.rainbow_trout.RainbowTroutEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.razorback.RazorbackEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.herring.red_herring.RedHerringEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.red_snapper.RedSnapperEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.sacabambaspis.SacabambaspisEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.sandfish.SandfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.silver_fish.SilverFishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.slimefish.SlimefishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.stratuspawn.StratuspawnEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.swordfish.SwordfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.tetra.TetraEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.tilapia.TilapiaEntity;
import net.yirmiri.fishy_fiesta.common.entity.misc.novajelly.NovajellyEntity;
import net.yirmiri.fishy_fiesta.common.entity.misc.sea_otter.SeaOtterEntity;
import net.yirmiri.fishy_fiesta.common.entity.misc.sea_urchin.SeaUrchinEntity;
import net.yirmiri.fishy_fiesta.common.networking.BottleMessageWritePayload;
import net.yirmiri.fishy_fiesta.common.networking.PineapplePayload;
import net.yirmiri.fishy_fiesta.common.networking.UltrakillReferencePayload;
import net.yirmiri.fishy_fiesta.core.init.FFFeatureKeys;
import net.yirmiri.fishy_fiesta.core.init.FFPayloads;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFBiomes;
import net.yirmiri.fishy_fiesta.core.registry.FFEntities;
import net.yirmiri.fishy_fiesta.core.registry.FFRegistries;

public class FabricFishyFiesta implements ModInitializer {
    
    @Override
    public void onInitialize() {
        FishyFiesta.init();
        FFRegistries.loadRegistries();
        FFBiomes.loadSurfaceRules();

        //DEFAULT ATTRIBUTES
        FabricDefaultAttributeRegistry.register(FFEntities.MACKEREL.get(), MackerelEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.SACABAMBASPIS.get(), SacabambaspisEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.GOLDFISH.get(), GoldfishEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.TETRA.get(), GoldfishEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.BASS.get(), BassEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.RED_SNAPPER.get(), RedSnapperEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.CARBONFIN.get(), CarbonfinEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.AMEFISH.get(), AmefishEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.CARP.get(), CarpEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.SANDFISH.get(), SandfishEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.SEA_OTTER.get(), SeaOtterEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.SEA_URCHIN.get(), SeaUrchinEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.NOVAJELLY.get(), NovajellyEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.SILVER_FISH.get(), SilverFishEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.TILAPIA.get(), TilapiaEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.MAGMAFIN.get(), MagmafinEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.SLIMEFISH.get(), MagmafinEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.CUMULONIMBASS.get(), CumulonimbassEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.STRATUSPAWN.get(), StratuspawnEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.FUR_BEARING_TROUT.get(), FurBearingTroutEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.SWORDFISH.get(), SwordfishEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.HERRING.get(), HerringEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.RED_HERRING.get(), RedHerringEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.RAINBOW_TROUT.get(), RainbowTroutEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.PARROTFISH.get(), ParrotfishEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.BLUEGILL.get(), BluegillEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.CROWNFISH.get(), CrownfishEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.RAZORBACK.get(), RazorbackEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.OARFISH.get(), OarfishEntity.createAttributes());

        //ENTITY SPAWNS
        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.MACKEREL_SPAWNS_IN), MobCategory.WATER_AMBIENT,
                FFEntities.MACKEREL.get(), 4, 2, 6);
        SpawnPlacements.register(FFEntities.MACKEREL.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MackerelEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.GOLDFISH_SPAWNS_IN), MobCategory.WATER_AMBIENT,
                FFEntities.GOLDFISH.get(), 2, 1, 2);
        SpawnPlacements.register(FFEntities.GOLDFISH.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, GoldfishEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.TETRA_SPAWNS_IN), MobCategory.WATER_AMBIENT,
                FFEntities.TETRA.get(), 3, 6, 12);
        SpawnPlacements.register(FFEntities.TETRA.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, TetraEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.BASS_SPAWNS_IN), MobCategory.WATER_AMBIENT,
                FFEntities.BASS.get(), 3, 2, 3);
        SpawnPlacements.register(FFEntities.BASS.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, BassEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.RED_SNAPPER_SPAWNS_IN), MobCategory.WATER_AMBIENT,
                FFEntities.RED_SNAPPER.get(), 4, 2, 4);
        SpawnPlacements.register(FFEntities.RED_SNAPPER.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, RedSnapperEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD), MobCategory.WATER_AMBIENT,
                FFEntities.CARBONFIN.get(), 3, 2, 4);
        SpawnPlacements.register(FFEntities.CARBONFIN.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, CarbonfinEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD), MobCategory.WATER_AMBIENT,
                FFEntities.AMEFISH.get(), 2, 1, 3);
        SpawnPlacements.register(FFEntities.AMEFISH.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, AmefishEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.CARP_SPAWNS_IN), MobCategory.WATER_AMBIENT,
                FFEntities.CARP.get(), 3, 2, 4);
        SpawnPlacements.register(FFEntities.CARP.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, CarpEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.SANDFISH_SPAWNS_IN), MobCategory.WATER_AMBIENT,
                FFEntities.SANDFISH.get(), 4, 1, 1);
        SpawnPlacements.register(FFEntities.SANDFISH.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, SandfishEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD), MobCategory.UNDERGROUND_WATER_CREATURE,
                FFEntities.NOVAJELLY.get(), 2, 2, 4);
        SpawnPlacements.register(FFEntities.NOVAJELLY.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, NovajellyEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD), MobCategory.WATER_AMBIENT,
                FFEntities.SILVER_FISH.get(), 2, 1, 1);
        SpawnPlacements.register(FFEntities.SILVER_FISH.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, SilverFishEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.TILAPIA_SPAWNS_IN), MobCategory.WATER_AMBIENT,
                FFEntities.TILAPIA.get(), 3, 2, 4);
        SpawnPlacements.register(FFEntities.TILAPIA.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, TilapiaEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.MAGMAFIN_SPAWNS_IN), MobCategory.WATER_AMBIENT,
                FFEntities.MAGMAFIN.get(), 3, 1, 3);
        SpawnPlacements.register(FFEntities.MAGMAFIN.get(), SpawnPlacementTypes.IN_LAVA, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MagmafinEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD), MobCategory.WATER_AMBIENT,
                FFEntities.SLIMEFISH.get(), 2, 1, 3);
        SpawnPlacements.register(FFEntities.SLIMEFISH.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, SlimefishEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD), MobCategory.WATER_AMBIENT,
                FFEntities.CUMULONIMBASS.get(), 2, 2, 3);
        SpawnPlacements.register(FFEntities.CUMULONIMBASS.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, CumulonimbassEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD), MobCategory.WATER_AMBIENT,
                FFEntities.STRATUSPAWN.get(), 4, 3, 5);
        SpawnPlacements.register(FFEntities.STRATUSPAWN.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, StratuspawnEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.FUR_BEARING_TROUT_SPAWNS_IN), MobCategory.WATER_AMBIENT,
                FFEntities.FUR_BEARING_TROUT.get(), 4, 2, 4);
        SpawnPlacements.register(FFEntities.FUR_BEARING_TROUT.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, FurBearingTroutEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.HERRING_SPAWNS_IN), MobCategory.WATER_AMBIENT,
                FFEntities.HERRING.get(), 4, 3, 6);
        SpawnPlacements.register(FFEntities.HERRING.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, HerringEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.RAINBOW_TROUT_SPAWNS_IN), MobCategory.WATER_AMBIENT,
                FFEntities.RAINBOW_TROUT.get(), 4, 2, 4);
        SpawnPlacements.register(FFEntities.RAINBOW_TROUT.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, RainbowTroutEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.PARROTFISH_SPAWNS_IN), MobCategory.WATER_AMBIENT,
                FFEntities.PARROTFISH.get(), 3, 1, 2);
        SpawnPlacements.register(FFEntities.PARROTFISH.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ParrotfishEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.BLUEGILL_SPAWNS_IN), MobCategory.WATER_AMBIENT,
                FFEntities.BLUEGILL.get(), 4, 3, 6);
        SpawnPlacements.register(FFEntities.BLUEGILL.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, BluegillEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD), MobCategory.WATER_AMBIENT,
                FFEntities.CROWNFISH.get(), 1, 1, 1);
        SpawnPlacements.register(FFEntities.CROWNFISH.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, CrownfishEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.RAZORBACK_SPAWNS_IN), MobCategory.WATER_AMBIENT,
                FFEntities.RAZORBACK.get(), 4, 2, 5);
        SpawnPlacements.register(FFEntities.RAZORBACK.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, RazorbackEntity::canSpawn);

        BiomeModifications.addSpawn(BiomeSelectors.tag(FFTags.BiomeT.OARFISH_SPAWNS_IN), MobCategory.WATER_AMBIENT,
                FFEntities.OARFISH.get(), 2, 1, 2);
        SpawnPlacements.register(FFEntities.OARFISH.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, OarfishEntity::canSpawn);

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

        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OCEAN), GenerationStep.Decoration.UNDERGROUND_ORES,
                FFFeatureKeys.PlacedFeatures.ORE_ILMENITE_BURIED);

        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OCEAN), GenerationStep.Decoration.UNDERGROUND_ORES,
                FFFeatureKeys.PlacedFeatures.ORE_ILMENITE_SMALL);

        BiomeModifications.addFeature(BiomeSelectors.tag(FFTags.BiomeT.TEPID_TETRITE_GENERATES_IN), GenerationStep.Decoration.UNDERGROUND_ORES,
                FFFeatureKeys.PlacedFeatures.ORE_TEPID_TETRITE);

        BiomeModifications.addFeature(BiomeSelectors.tag(FFTags.BiomeT.CLEMENT_TETRITE_GENERATES_IN), GenerationStep.Decoration.UNDERGROUND_ORES,
                FFFeatureKeys.PlacedFeatures.ORE_CLEMENT_TETRITE);

        BiomeModifications.addFeature(BiomeSelectors.tag(FFTags.BiomeT.ALGID_TETRITE_GENERATES_IN), GenerationStep.Decoration.UNDERGROUND_ORES,
                FFFeatureKeys.PlacedFeatures.ORE_ALGID_TETRITE);

        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD), GenerationStep.Decoration.UNDERGROUND_ORES,
                FFFeatureKeys.PlacedFeatures.ORE_MURKY_TETRITE);

        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OCEAN), GenerationStep.Decoration.UNDERGROUND_ORES,
                FFFeatureKeys.PlacedFeatures.ORE_MUCKTUFF);

        BiomeModifications.addFeature(BiomeSelectors.tag(FFTags.BiomeT.COPPER_ORE_NODE_GENERATES_IN), GenerationStep.Decoration.UNDERGROUND_ORES,
                FFFeatureKeys.PlacedFeatures.ORE_NODE_COPPER);

        BiomeModifications.addFeature(BiomeSelectors.tag(FFTags.BiomeT.BROMELIAD_GENERATES_IN), GenerationStep.Decoration.VEGETAL_DECORATION,
                FFFeatureKeys.PlacedFeatures.PATCH_BROMELIAD);

        BiomeModifications.addFeature(BiomeSelectors.tag(FFTags.BiomeT.VIOLA_BELLS_GENERATES_IN), GenerationStep.Decoration.VEGETAL_DECORATION,
                FFFeatureKeys.PlacedFeatures.PATCH_VIOLA_BELLS);

        BiomeModifications.addFeature(BiomeSelectors.tag(FFTags.BiomeT.SCARLET_ROTALA_GENERATES_IN), GenerationStep.Decoration.VEGETAL_DECORATION,
                FFFeatureKeys.PlacedFeatures.PATCH_SCARLET_ROTALA);

//        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.MUSHROOM_FIELDS), GenerationStep.Decoration.VEGETAL_DECORATION,
//                FFFeatureKeys.PlacedFeatures.PATCH_MYCELIUM_INCLINATA);

        BiomeModifications.addFeature(BiomeSelectors.tag(FFTags.BiomeT.COLD_THERMAL_VENT_GENERATES_IN), GenerationStep.Decoration.UNDERGROUND_ORES,
                FFFeatureKeys.PlacedFeatures.ORE_PITCH_BLOCK);

        //NETWORKING (CLIENT)
        PayloadTypeRegistry.playS2C().register(PineapplePayload.ID, PineapplePayload.CODEC);
        PayloadTypeRegistry.playS2C().register(UltrakillReferencePayload.ID, UltrakillReferencePayload.CODEC);

        //NETWORKING (SERVER)
        PayloadTypeRegistry.playC2S().register(BottleMessageWritePayload.ID, BottleMessageWritePayload.CODEC);

        //SERVER PLAY
        ServerPlayNetworking.registerGlobalReceiver(BottleMessageWritePayload.ID, ((payload, context) -> FFPayloads.Server.bottleMessageWrite(payload, context.player())));
    }
}
