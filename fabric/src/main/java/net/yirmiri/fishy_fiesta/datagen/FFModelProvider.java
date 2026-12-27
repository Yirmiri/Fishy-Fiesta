package net.yirmiri.fishy_fiesta.datagen;

import net.azurune.runiclib.RunicLib;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.blockstates.Condition;
import net.minecraft.data.models.blockstates.MultiPartGenerator;
import net.minecraft.data.models.blockstates.Variant;
import net.minecraft.data.models.blockstates.VariantProperties;
import net.minecraft.data.models.model.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

import java.util.Optional;

public class FFModelProvider extends FabricModelProvider {
    public FFModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators generator) {
        generator.family(FFBlocks.RIVER_ROCKS.get());
        generator.family(FFBlocks.MUCKTUFF.get());

        for (DyeColor colors : DyeColor.values()) {
            generator.family(FFBlocks.getDyedRiverRocks(colors.getId()).get());
            generator.family(FFBlocks.getDyedMucktuff(colors.getId()).get());
        }

        generator.family(FFBlocks.PITCH_BLOCK.get());

        BlockModelGenerators.BlockFamilyProvider pitchBricks = generator.family(FFBlocks.PITCH_BRICKS.get());
        pitchBricks.stairs(FFBlocks.PITCH_BRICK_STAIRS.get());
        pitchBricks.slab(FFBlocks.PITCH_BRICK_SLAB.get());

        BlockModelGenerators.BlockFamilyProvider bluepetra = generator.family(FFBlocks.BLUEPETRA.get());
        bluepetra.stairs(FFBlocks.BLUEPETRA_STAIRS.get());
        bluepetra.slab(FFBlocks.BLUEPETRA_SLAB.get());
        bluepetra.wall(FFBlocks.BLUEPETRA_WALL.get());

        BlockModelGenerators.BlockFamilyProvider polishedBluepetra = generator.family(FFBlocks.POLISHED_BLUEPETRA.get());
        polishedBluepetra.stairs(FFBlocks.POLISHED_BLUEPETRA_STAIRS.get());
        polishedBluepetra.slab(FFBlocks.POLISHED_BLUEPETRA_SLAB.get());
        polishedBluepetra.wall(FFBlocks.POLISHED_BLUEPETRA_WALL.get());

        BlockModelGenerators.BlockFamilyProvider bluepetraBricks = generator.family(FFBlocks.BLUEPETRA_BRICKS.get());
        bluepetraBricks.stairs(FFBlocks.BLUEPETRA_BRICK_STAIRS.get());
        bluepetraBricks.slab(FFBlocks.BLUEPETRA_BRICK_SLAB.get());
        bluepetraBricks.wall(FFBlocks.BLUEPETRA_BRICK_WALL.get());

        BlockModelGenerators.BlockFamilyProvider coldThermalslate = generator.family(FFBlocks.COLD_THERMOSLATE.get());
        coldThermalslate.stairs(FFBlocks.COLD_THERMOSLATE_STAIRS.get());
        coldThermalslate.slab(FFBlocks.COLD_THERMOSLATE_SLAB.get());
        coldThermalslate.wall(FFBlocks.COLD_THERMOSLATE_WALL.get());

        BlockModelGenerators.BlockFamilyProvider warmThermalslate = generator.family(FFBlocks.WARM_THERMOSLATE.get());
        warmThermalslate.stairs(FFBlocks.WARM_THERMOSLATE_STAIRS.get());
        warmThermalslate.slab(FFBlocks.WARM_THERMOSLATE_SLAB.get());
        warmThermalslate.wall(FFBlocks.WARM_THERMOSLATE_WALL.get());

        generator.family(FFBlocks.DUNE_SAND.get());
        generator.family(FFBlocks.CRACKED_BLUEPETRA_BRICKS.get());

        BlockModelGenerators.BlockFamilyProvider coldThermalslateBricks = generator.family(FFBlocks.COLD_THERMOSLATE_BRICKS.get());
        coldThermalslateBricks.stairs(FFBlocks.COLD_THERMOSLATE_BRICK_STAIRS.get());
        coldThermalslateBricks.slab(FFBlocks.COLD_THERMOSLATE_BRICK_SLAB.get());
        coldThermalslateBricks.wall(FFBlocks.COLD_THERMOSLATE_BRICK_WALL.get());

        BlockModelGenerators.BlockFamilyProvider warmThermalslateBricks = generator.family(FFBlocks.WARM_THERMOSLATE_BRICKS.get());
        warmThermalslateBricks.stairs(FFBlocks.WARM_THERMOSLATE_BRICK_STAIRS.get());
        warmThermalslateBricks.slab(FFBlocks.WARM_THERMOSLATE_BRICK_SLAB.get());
        warmThermalslateBricks.wall(FFBlocks.WARM_THERMOSLATE_BRICK_WALL.get());

        generator.family(FFBlocks.SILVER_PEARL_BLOCK.get());
        generator.family(FFBlocks.MURKY_PEARL_BLOCK.get());
        generator.family(FFBlocks.ROSE_PEARL_BLOCK.get());

        createRoe(generator, FFBlocks.COD_ROE.get());
        createRoe(generator, FFBlocks.SALMON_ROE.get());
        createRoe(generator, FFBlocks.PUFFERFISH_ROE.get());
        createRoe(generator, FFBlocks.TROPICAL_FISH_ROE.get());
        createRoe(generator, FFBlocks.MACKEREL_ROE.get());
        createRoe(generator, FFBlocks.SACABAMBASPIS_ROE.get());
        createRoe(generator, FFBlocks.GOLDFISH_ROE.get());
        createRoe(generator, FFBlocks.TETRA_ROE.get());
        createRoe(generator, FFBlocks.BASS_ROE.get());
        createRoe(generator, FFBlocks.RED_SNAPPER_ROE.get());
        createRoe(generator, FFBlocks.CARBONFIN_ROE.get());
        createRoe(generator, FFBlocks.AMEFISH_ROE.get());
        createRoe(generator, FFBlocks.CARP_ROE.get());
        createRoe(generator, FFBlocks.SANDFISH_ROE.get());
        createRoe(generator, FFBlocks.SILVER_FISH_ROE.get());
        createRoe(generator, FFBlocks.TILAPIA_ROE.get());
        createRoe(generator, FFBlocks.MAGMAFIN_ROE.get());
        createRoe(generator, FFBlocks.SLIMEFISH_ROE.get());
        createRoe(generator, FFBlocks.STRATUSPAWN_ROE.get());
        createRoe(generator, FFBlocks.CUMULONIMBASS_ROE.get());
        createRoe(generator, FFBlocks.FUR_BEARING_TROUT_ROE.get());
        createRoe(generator, FFBlocks.HERRING_ROE.get());
        createRoe(generator, FFBlocks.RED_HERRING_ROE.get());

        generator.createTrivialCube(FFBlocks.ILMENITE_BLOCK.get());
        generator.createTrivialCube(FFBlocks.RAW_ILMENITE_BLOCK.get());
        generator.createTrivialCube(FFBlocks.ILMENITE_ORE.get());
        generator.createTrivialCube(FFBlocks.ILMENITE_GRATE.get());

        BlockModelGenerators.BlockFamilyProvider cutIlmenite = generator.family(FFBlocks.CUT_ILMENITE.get());
        cutIlmenite.stairs(FFBlocks.CUT_ILMENITE_STAIRS.get());
        cutIlmenite.slab(FFBlocks.CUT_ILMENITE_SLAB.get());

        generator.createMultiface(FFBlocks.BARNACLES.get());

        generator.createTrivialCube(FFBlocks.CLOUD_BLOCK.get());
        generator.createTrivialCube(FFBlocks.RAINY_CLOUD_BLOCK.get());
        generator.createTrivialCube(FFBlocks.STORMY_CLOUD_BLOCK.get());

        generator.createWeightedPressurePlate(FFBlocks.PERCEPTIVE_PRESSURE_PLATE.get(), FFBlocks.ILMENITE_BLOCK.get());
        generator.createDoor(FFBlocks.ILMENITE_DOOR.get());
        generator.createOrientableTrapdoor(FFBlocks.ILMENITE_TRAPDOOR.get());
        generator.createSimpleFlatItemModel(FFBlocks.ILMENITE_LADDER.get());

        createAnglingTable(generator);
        createBars(generator, FFBlocks.ILMENITE_BARS.get());

        BlockModelGenerators.BlockFamilyProvider ilmeniteTiles = generator.family(FFBlocks.ILMENITE_TILES.get());
        ilmeniteTiles.stairs(FFBlocks.ILMENITE_TILE_STAIRS.get());
        ilmeniteTiles.slab(FFBlocks.ILMENITE_TILE_SLAB.get());

        BlockModelGenerators.BlockFamilyProvider ilmeniteBricks = generator.family(FFBlocks.ILMENITE_BRICKS.get());
        ilmeniteBricks.stairs(FFBlocks.ILMENITE_BRICK_STAIRS.get());
        ilmeniteBricks.slab(FFBlocks.ILMENITE_BRICK_SLAB.get());

        generator.createTrivialCube(FFBlocks.ILMENITE_LAMP.get());
        generator.createAxisAlignedPillarBlock(FFBlocks.ILMENITE_PILLAR.get(), TexturedModel.COLUMN);
        generator.createTrivialCube(FFBlocks.CHISELED_ILMENITE.get());

        BlockModelGenerators.BlockFamilyProvider polishedPrismarine = generator.family(FFBlocks.PRISTINE_PRISMARINE.get());
        polishedPrismarine.stairs(FFBlocks.PRISTINE_PRISMARINE_STAIRS.get());
        polishedPrismarine.slab(FFBlocks.PRISTINE_PRISMARINE_SLAB.get());

        BlockModelGenerators.BlockFamilyProvider prismarineTiles = generator.family(FFBlocks.PRISMARINE_TILES.get());
        prismarineTiles.stairs(FFBlocks.PRISMARINE_TILE_STAIRS.get());
        prismarineTiles.slab(FFBlocks.PRISMARINE_TILE_SLAB.get());
        prismarineTiles.wall(FFBlocks.PRISMARINE_TILE_WALL.get());

        BlockModelGenerators.BlockFamilyProvider polishedDarkPrismarine = generator.family(FFBlocks.PRISTINE_DARK_PRISMARINE.get());
        polishedDarkPrismarine.stairs(FFBlocks.PRISTINE_DARK_PRISMARINE_STAIRS.get());
        polishedDarkPrismarine.slab(FFBlocks.PRISTINE_DARK_PRISMARINE_SLAB.get());

        BlockModelGenerators.BlockFamilyProvider darkPrismarineTiles = generator.family(FFBlocks.DARK_PRISMARINE_TILES.get());
        darkPrismarineTiles.stairs(FFBlocks.DARK_PRISMARINE_TILE_STAIRS.get());
        darkPrismarineTiles.slab(FFBlocks.DARK_PRISMARINE_TILE_SLAB.get());
        darkPrismarineTiles.wall(FFBlocks.DARK_PRISMARINE_TILE_WALL.get());

        BlockModelGenerators.BlockFamilyProvider darkPrismarineBricks = generator.family(FFBlocks.DARK_PRISMARINE_BRICKS.get());
        darkPrismarineBricks.stairs(FFBlocks.DARK_PRISMARINE_BRICK_STAIRS.get());
        darkPrismarineBricks.slab(FFBlocks.DARK_PRISMARINE_BRICK_SLAB.get());

        generator.createTrivialCube(FFBlocks.CHISELED_PRISMARINE.get());
        generator.createTrivialCube(FFBlocks.CHISELED_DARK_PRISMARINE.get());

        generator.createActiveRail(FFBlocks.DISTURBANCE_RAIL.get());

        BlockModelGenerators.BlockFamilyProvider solestite = generator.family(FFBlocks.SOLESTITE.get());
        solestite.stairs(FFBlocks.SOLESTITE_STAIRS.get());
        solestite.slab(FFBlocks.SOLESTITE_SLAB.get());
        solestite.wall(FFBlocks.SOLESTITE_WALL.get());

        BlockModelGenerators.BlockFamilyProvider solestiteBricks = generator.family(FFBlocks.SOLESTITE_BRICKS.get());
        solestiteBricks.stairs(FFBlocks.SOLESTITE_BRICK_STAIRS.get());
        solestiteBricks.slab(FFBlocks.SOLESTITE_BRICK_SLAB.get());

        BlockModelGenerators.BlockFamilyProvider darkSolestite = generator.family(FFBlocks.DARK_SOLESTITE.get());
        darkSolestite.stairs(FFBlocks.DARK_SOLESTITE_STAIRS.get());
        darkSolestite.slab(FFBlocks.DARK_SOLESTITE_SLAB.get());

        BlockModelGenerators.BlockFamilyProvider polishedSolestite = generator.family(FFBlocks.PRISTINE_SOLESTITE.get());
        polishedSolestite.stairs(FFBlocks.PRISTINE_SOLESTITE_STAIRS.get());
        polishedSolestite.slab(FFBlocks.PRISTINE_SOLESTITE_SLAB.get());

        BlockModelGenerators.BlockFamilyProvider solestiteTiles = generator.family(FFBlocks.SOLESTITE_TILES.get());
        solestiteTiles.stairs(FFBlocks.SOLESTITE_TILE_STAIRS.get());
        solestiteTiles.slab(FFBlocks.SOLESTITE_TILE_SLAB.get());
        solestiteTiles.wall(FFBlocks.SOLESTITE_TILE_WALL.get());

        BlockModelGenerators.BlockFamilyProvider polishedDarkSolestite = generator.family(FFBlocks.PRISTINE_DARK_SOLESTITE.get());
        polishedDarkSolestite.stairs(FFBlocks.PRISTINE_DARK_SOLESTITE_STAIRS.get());
        polishedDarkSolestite.slab(FFBlocks.PRISTINE_DARK_SOLESTITE_SLAB.get());

        BlockModelGenerators.BlockFamilyProvider darkSolestiteTiles = generator.family(FFBlocks.DARK_SOLESTITE_TILES.get());
        darkSolestiteTiles.stairs(FFBlocks.DARK_SOLESTITE_TILE_STAIRS.get());
        darkSolestiteTiles.slab(FFBlocks.DARK_SOLESTITE_TILE_SLAB.get());
        darkSolestiteTiles.wall(FFBlocks.DARK_SOLESTITE_TILE_WALL.get());

        BlockModelGenerators.BlockFamilyProvider darkSolestiteBricks = generator.family(FFBlocks.DARK_SOLESTITE_BRICKS.get());
        darkSolestiteBricks.stairs(FFBlocks.DARK_SOLESTITE_BRICK_STAIRS.get());
        darkSolestiteBricks.slab(FFBlocks.DARK_SOLESTITE_BRICK_SLAB.get());

        generator.createTrivialCube(FFBlocks.CHISELED_SOLESTITE.get());
        generator.createTrivialCube(FFBlocks.CHISELED_DARK_SOLESTITE.get());

        generator.createDoublePlant(FFBlocks.SCARLET_ROTALA.get(), BlockModelGenerators.TintState.NOT_TINTED);
//        generator.createTrivialCube(FFBlocks.SCARLET_MOSS_BLOCK.get());
//        generator.createCrossBlockWithDefaultItem(FFBlocks.SCARLET_SEAGRASS.get(), BlockModelGenerators.TintState.NOT_TINTED);
//        generator.createDoublePlant(FFBlocks.TALL_SCARLET_SEAGRASS.get(), BlockModelGenerators.TintState.NOT_TINTED);
//
//        generator.createGrowingPlant(FFBlocks.SCARLET_KELP.get(), FFBlocks.SCARLET_KELP_PLANT.get(), BlockModelGenerators.TintState.NOT_TINTED);
//        generator.skipAutoItemBlock(FFBlocks.SCARLET_KELP_PLANT.get());

        generator.createTrivialCube(FFBlocks.SOL_LANTERN.get());
    }

    @Override
    public void generateItemModels(ItemModelGenerators generator) {
        generator.generateFlatItem(FFItems.SOLESTITE_SHARD.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.ILMENITE_ARROW.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.NOVAJELLY_ARROW.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SILVER_KEY.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.MURKY_KEY.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.ROSE_KEY.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.TETRA.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.COOKED_TETRA.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.TETRA_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.TETRA_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFBlocks.TETRA_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.STEELTIDE_MATTOCK.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(FFItems.PILLAR_CORAL_FAN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SUN_CORAL_FAN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.HAMMER_CORAL_FAN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.FLOWER_CORAL_FAN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.LEAF_CORAL_FAN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.DEAD_PILLAR_CORAL_FAN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.DEAD_SUN_CORAL_FAN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.DEAD_HAMMER_CORAL_FAN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.DEAD_FLOWER_CORAL_FAN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.DEAD_LEAF_CORAL_FAN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.ILMENITE_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.ILMENITE_WATER_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.ILMENITE_LAVA_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.ILMENITE_POWDER_SNOW_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.ILMENITE_MILK_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.RAW_ILMENITE.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.ILMENITE_INGOT.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.ILMENITE_NUGGET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.CROWN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.MACKEREL_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFBlocks.CLAM.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SILVER_PEARL.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.MURKY_PEARL.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.ROSE_PEARL.get(), ModelTemplates.FLAT_ITEM);
        //generator.generateFlatItem(FFItems.DRZEUS.get(), ModelTemplates.FLAT_ITEM);
        //generator.generateFlatItem(FFItems.DRZEUS_BUCKET.get(), ModelTemplates.FLAT_ITEM);
//        generator.generateFlatItem(FFItems.DRZEUS_SPAWN_EGG.get(),
//                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFItems.GOLDFISH.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.COOKED_GOLDFISH.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.GOLDFISH_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.GOLDFISH_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFBlocks.SILVER_PEARL_LANTERN.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFBlocks.MURKY_PEARL_LANTERN.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFBlocks.ROSE_PEARL_LANTERN.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.WAVE_ARMOR_TRIM_SMITHING_TEMPLATE.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SELENE_ARMOR_TRIM_SMITHING_TEMPLATE.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.REEF_ARMOR_TRIM_SMITHING_TEMPLATE.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.MEANDER_BANNER_PATTERN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.LUNARY_BANNER_PATTERN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.UNIVERSE_BANNER_PATTERN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFBlocks.COD_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFBlocks.SALMON_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFBlocks.PUFFERFISH_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFBlocks.TROPICAL_FISH_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFBlocks.MACKEREL_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFBlocks.GOLDFISH_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
        //generator.generateFlatItem(FFBlocks.SACABAMBASPIS_ROE.get().asItem(), ModelTemplates.FLAT_ITEM); // has evil override
        generator.generateFlatItem(FFItems.COOKED_ROE.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.IRON_HOOK.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.GOLDEN_HOOK.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.ILMENITE_HOOK.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.STEELTIDE_HOOK.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.EMERALD_HOOK.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.OBSIDIAN_HOOK.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.ANTIQUE_HOOK.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SHARP_MOLDING_TEMPLATE.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.CLOCKWORK_MOLDING_TEMPLATE.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.RADIANT_MOLDING_TEMPLATE.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.ANCHOR_MOLDING_TEMPLATE.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.VENTO_MOLDING_TEMPLATE.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.COPPER_HOOK.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.PEARL_HOOK.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.BASS.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.COOKED_BASS.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.BASS_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.BASS_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFBlocks.BASS_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.TILAPIA.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.COOKED_TILAPIA.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.TILAPIA_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.TILAPIA_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFBlocks.TILAPIA_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.RED_SNAPPER.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.COOKED_RED_SNAPPER.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.RED_SNAPPER_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.RED_SNAPPER_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFBlocks.RED_SNAPPER_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.CARBONFIN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.CARBONFIN_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.CARBONFIN_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFItems.COOKED_SILVER_FISH.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SILVER_FISH.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SILVER_FISH_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SILVER_FISH_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFBlocks.SILVER_FISH_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFBlocks.CARBONFIN_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.AMEFISH.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.AMEFISH_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.AMEFISH_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFBlocks.AMEFISH_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.CARP.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.COOKED_CARP.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.CARP_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.CARP_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFBlocks.CARP_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SANDFISH.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SANDFISH_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SANDFISH_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFBlocks.SANDFISH_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.DEBUG_HOOK.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.KINDLEFIN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.PINEAPPLE_SLICE.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.WAVETIDE_POTTERY_SHERD.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SEA_OTTER_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFItems.SEA_URCHIN_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SEA_URCHIN_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFItems.CELESTIAL_POTTERY_SHERD.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.ICON_ITEM.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.BOTTLED_MESSAGE.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.MESSAGE_IN_A_BOTTLE.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.QUARTZFIN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.ANIMA_SOLA.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.MAGMAFIN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.BONE_FISH.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.ILMENITE_BOOTS.get(), ModelTemplates.FLAT_ITEM);
//        generator.generateFlatItem(FFItems.ILMENITE_LEGGINGS.get(), ModelTemplates.FLAT_ITEM);
//        generator.generateFlatItem(FFItems.ILMENITE_CHESTPLATE.get(), ModelTemplates.FLAT_ITEM);
//        generator.generateFlatItem(FFItems.ILMENITE_HELMET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.NOVAJELLY.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.NOVAJELLY_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.NOVAJELLY_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFItems.COOKED_SANDFISH.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.MAGMAFIN_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.MAGMAFIN_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFBlocks.MAGMAFIN_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SLIMEFISH.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SLIMEFISH_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SLIMEFISH_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFBlocks.SLIMEFISH_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.CUMULONIMBASS.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.CUMULONIMBASS_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.CUMULONIMBASS_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFBlocks.CUMULONIMBASS_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.STRATUSPAWN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.STRATUSPAWN_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.STRATUSPAWN_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFBlocks.STRATUSPAWN_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.GET_BAITED.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.ILMENITE_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(FFItems.ILMENITE_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(FFItems.ILMENITE_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(FFItems.ILMENITE_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(FFItems.ILMENITE_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(FFItems.FUR_BEARING_TROUT.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.COOKED_FUR_BEARING_TROUT.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.FUR_BEARING_TROUT_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.FUR_BEARING_TROUT_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFBlocks.FUR_BEARING_TROUT_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
//        generator.generateFlatItem(FFItems.SWORDFISH.get(), ModelTemplates.FLAT_ITEM);
//        generator.generateFlatItem(FFItems.SWORDFISH_BUCKET.get(), ModelTemplates.FLAT_ITEM);
//        generator.generateFlatItem(FFItems.SWORDFISH_SPAWN_EGG.get(),
//                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFItems.HERRING.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.COOKED_HERRING.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.HERRING_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.HERRING_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFBlocks.HERRING_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.RED_HERRING.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.RED_HERRING_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.RED_HERRING_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFBlocks.RED_HERRING_ROE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.AMBIENCE_DISC_SIREN.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.MUSIC_DISC_CHA.get().asItem(), ModelTemplates.FLAT_ITEM);
        //generator.generateFlatItem(FFItems.MUSIC_DISC_PROPEL.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.MUSIC_DISC_PUFFER.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.AMBIENCE_DISC_ARRHYTHMIA.get().asItem(), ModelTemplates.FLAT_ITEM);
        //generator.generateFlatItem(FFBlocks.SCARLET_KELP.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.RAINBOW_TROUT.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.RAINBOW_TROUT_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.RAINBOW_TROUT_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFItems.PARROTFISH.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.PARROTFISH_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.PARROTFISH_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFItems.BLUEGILL.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.COOKED_BLUEGILL.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.BLUEGILL_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.BLUEGILL_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFItems.CROWNFISH.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.CROWNFISH_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.CROWNFISH_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFItems.RAZORBACK.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.COOKED_RAZORBACK.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.RAZORBACK_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.RAZORBACK_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFItems.OARFISH_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
    }

    private void createRoe(BlockModelGenerators generator, Block block) {
        generator.skipAutoItemBlock(block);

        ResourceLocation modelLocation = ModelLocationUtils.getModelLocation(block);

        new ModelTemplate(Optional.of(RunicLib.customid(FishyFiesta.MOD_ID, "block/template_roe")), Optional.empty(),
                TextureSlot.ALL).create(modelLocation, new TextureMapping().put(TextureSlot.ALL, modelLocation), generator.modelOutput);

        generator.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(block, modelLocation));
    }

    private void createBars(BlockModelGenerators generator, Block block) {
        ResourceLocation r = ModelLocationUtils.getModelLocation(block, "_post_ends");
        ResourceLocation r2 = ModelLocationUtils.getModelLocation(block, "_post");
        ResourceLocation r3 = ModelLocationUtils.getModelLocation(block, "_cap");
        ResourceLocation r4 = ModelLocationUtils.getModelLocation(block, "_cap_alt");
        ResourceLocation r5 = ModelLocationUtils.getModelLocation(block, "_side");
        ResourceLocation r6 = ModelLocationUtils.getModelLocation(block, "_side_alt");
        generator.blockStateOutput.accept(MultiPartGenerator.multiPart(block).with(Variant.variant().with(VariantProperties.MODEL, r)).with(Condition.condition().term(BlockStateProperties.NORTH, false).term(BlockStateProperties.EAST, false).term(BlockStateProperties.SOUTH, false).term(BlockStateProperties.WEST, false), Variant.variant().with(VariantProperties.MODEL, r2)).with(Condition.condition().term(BlockStateProperties.NORTH, true).term(BlockStateProperties.EAST, false).term(BlockStateProperties.SOUTH, false).term(BlockStateProperties.WEST, false), Variant.variant().with(VariantProperties.MODEL, r3)).with(Condition.condition().term(BlockStateProperties.NORTH, false).term(BlockStateProperties.EAST, true).term(BlockStateProperties.SOUTH, false).term(BlockStateProperties.WEST, false), Variant.variant().with(VariantProperties.MODEL, r3).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)).with(Condition.condition().term(BlockStateProperties.NORTH, false).term(BlockStateProperties.EAST, false).term(BlockStateProperties.SOUTH, true).term(BlockStateProperties.WEST, false), Variant.variant().with(VariantProperties.MODEL, r4)).with(Condition.condition().term(BlockStateProperties.NORTH, false).term(BlockStateProperties.EAST, false).term(BlockStateProperties.SOUTH, false).term(BlockStateProperties.WEST, true), Variant.variant().with(VariantProperties.MODEL, r4).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)).with(Condition.condition().term(BlockStateProperties.NORTH, true), Variant.variant().with(VariantProperties.MODEL, r5)).with(Condition.condition().term(BlockStateProperties.EAST, true), Variant.variant().with(VariantProperties.MODEL, r5).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)).with(Condition.condition().term(BlockStateProperties.SOUTH, true), Variant.variant().with(VariantProperties.MODEL, r6)).with(Condition.condition().term(BlockStateProperties.WEST, true), Variant.variant().with(VariantProperties.MODEL, r6).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)));
        generator.createSimpleFlatItemModel(block);
    }

    private void createAnglingTable(BlockModelGenerators generator) {
        //TextureMapping textureMapping = (new TextureMapping()).put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(FFBlocks.ANGLING_TABLE.get(), "_front")).put(TextureSlot.DOWN, TextureMapping.getBlockTexture(FFBlocks.ANGLING_TABLE.get(), "_bottom")).put(TextureSlot.UP, TextureMapping.getBlockTexture(FFBlocks.ANGLING_TABLE.get(), "_top")).put(TextureSlot.NORTH, TextureMapping.getBlockTexture(FFBlocks.ANGLING_TABLE.get(), "_front")).put(TextureSlot.SOUTH, TextureMapping.getBlockTexture(FFBlocks.ANGLING_TABLE.get(), "_front")).put(TextureSlot.EAST, TextureMapping.getBlockTexture(FFBlocks.ANGLING_TABLE.get(), "_side")).put(TextureSlot.WEST, TextureMapping.getBlockTexture(FFBlocks.ANGLING_TABLE.get(), "_side"));
        //generator.blockStateOutput.accept(generator.createSimpleBlock(FFBlocks.ANGLING_TABLE.get(), ModelTemplates.CUBE.create(FFBlocks.ANGLING_TABLE.get(), textureMapping, generator.modelOutput)));
    }
}
