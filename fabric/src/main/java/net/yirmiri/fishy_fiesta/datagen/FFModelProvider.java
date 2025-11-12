package net.yirmiri.fishy_fiesta.datagen;

import net.azurune.runiclib.RunicLib;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.model.ModelTemplate;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.data.models.model.TextureMapping;
import net.minecraft.data.models.model.TexturedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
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

        for (DyeColor colors : DyeColor.values()) {
            generator.family(FFBlocks.getDyedRiverRocks(colors.getId()).get());
        }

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

        generator.createCrossBlockWithDefaultItem(FFBlocks.DEAD_SEAGRASS.get(), BlockModelGenerators.TintState.NOT_TINTED);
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

        createTallSeagrass(generator);
        generator.createTrivialBlock(FFBlocks.RED_SEAGRASS.get(), TexturedModel.SEAGRASS);
        generator.createSimpleFlatItemModel(FFBlocks.RED_SEAGRASS.get().asItem());

        generator.createGrowingPlant(FFBlocks.RED_KELP.get(), FFBlocks.RED_KELP_PLANT.get(), BlockModelGenerators.TintState.NOT_TINTED);
        generator.createSimpleFlatItemModel(FFBlocks.RED_KELP.get().asItem());
        generator.skipAutoItemBlock(FFBlocks.RED_KELP_PLANT.get());

        generator.family(FFBlocks.RED_MOSS_BLOCK.get());
        //generator.createFullAndCarpetBlocks(FFBlocks.RED_MOSS_BLOCK.get(), FFBlocks.RED_MOSS_CARPET.get());

        BlockModelGenerators.BlockFamilyProvider redMossyCobblestone = generator.family(FFBlocks.RED_MOSSY_COBBLESTONE.get());
        redMossyCobblestone.stairs(FFBlocks.RED_MOSSY_COBBLESTONE_STAIRS.get());
        redMossyCobblestone.slab(FFBlocks.RED_MOSSY_COBBLESTONE_SLAB.get());
        redMossyCobblestone.wall(FFBlocks.RED_MOSSY_COBBLESTONE_WALL.get());

        BlockModelGenerators.BlockFamilyProvider redMossyStoneBricks = generator.family(FFBlocks.RED_MOSSY_STONE_BRICKS.get());
        redMossyStoneBricks.stairs(FFBlocks.RED_MOSSY_STONE_BRICK_STAIRS.get());
        redMossyStoneBricks.slab(FFBlocks.RED_MOSSY_STONE_BRICK_SLAB.get());
        redMossyStoneBricks.fullBlock(FFBlocks.INFESTED_RED_MOSSY_STONE_BRICKS.get(), ModelTemplates.CUBE_ALL);
    }

    @Override
    public void generateItemModels(ItemModelGenerators generator) {
        generator.generateFlatItem(FFItems.CROWN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.GOLDEN_HOOK.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.IRON_HOOK.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.MACKEREL.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.COOKED_MACKEREL.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.MACKEREL_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.MACKEREL_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFBlocks.CLAM.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SILVER_PEARL.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.MURKY_PEARL.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.ROSE_PEARL.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SACABAMBASPIS.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SACABAMBASPIS_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.SACABAMBASPIS_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFItems.GOLDFISH.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.GOLDFISH_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.GOLDFISH_SPAWN_EGG.get(),
                new ModelTemplate(Optional.of(RunicLib.customid("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(FFBlocks.SILVER_PEARL_LANTERN.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFBlocks.MURKY_PEARL_LANTERN.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFBlocks.ROSE_PEARL_LANTERN.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFBlocks.BLUEPETRA_STATUE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.WAVE_ARMOR_TRIM_SMITHING_TEMPLATE.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(FFItems.MEANDER_BANNER_PATTERN.get(), ModelTemplates.FLAT_ITEM);
    }

    private void createTallSeagrass(BlockModelGenerators generator) {
        ResourceLocation resourceLocation = generator.createSuffixedVariant(FFBlocks.TALL_RED_SEAGRASS.get(), "_top", ModelTemplates.SEAGRASS, TextureMapping::defaultTexture);
        ResourceLocation resourceLocation2 = generator.createSuffixedVariant(FFBlocks.TALL_RED_SEAGRASS.get(), "_bottom", ModelTemplates.SEAGRASS, TextureMapping::defaultTexture);
        generator.createDoubleBlock(FFBlocks.TALL_RED_SEAGRASS.get(), resourceLocation, resourceLocation2);
    }
}
