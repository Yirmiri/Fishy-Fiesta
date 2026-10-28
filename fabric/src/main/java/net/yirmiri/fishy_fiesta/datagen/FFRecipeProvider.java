package net.yirmiri.fishy_fiesta.datagen;

import com.google.common.collect.ImmutableList;
import net.azurune.runiclib.RunicLib;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.*;
import net.minecraft.data.recipes.packs.VanillaRecipeProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.world.level.block.Blocks;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

public class FFRecipeProvider extends FabricRecipeProvider {
    public FFRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void buildRecipes(RecipeOutput exporter) {
        crafting(exporter);
        smelting(exporter);
        miscRecipes(exporter);
    }

    public void crafting(RecipeOutput exporter) {
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, FFBlocks.ANGLING_TABLE.get(), 1)
                .define('#', ItemTags.PLANKS).define('@', FFItems.ILMENITE_INGOT.get())
                .pattern("@@")
                .pattern("##")
                .pattern("##")
                .unlockedBy(getHasName(FFItems.ILMENITE_INGOT.get()), has(FFItems.ILMENITE_INGOT.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.ANGLING_TABLE.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FFBlocks.RIVER_ROCKS.get(), 4)
                .define('#', Items.GRAVEL).define('@', ItemTags.STONE_CRAFTING_MATERIALS)
                .pattern("#@")
                .pattern("@#")
                .unlockedBy(getHasName(Items.GRAVEL), has(Items.GRAVEL))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.RIVER_ROCKS.get())));

        for (DyeColor colors : DyeColor.values()) {
            createEightDyeRecipe(FFBlocks.getDyedRiverRocks(colors.getId()).get(), FFBlocks.RIVER_ROCKS.get(), DyeItem.byColor(colors).getDyeColor())
                    .unlockedBy(getHasName(FFBlocks.RIVER_ROCKS.get()), has(FFBlocks.RIVER_ROCKS.get()))
                    .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.getDyedRiverRocks(colors.getId()).get()) + "_from_dye"));
        }

        polished(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.PITCH_BRICKS.get(), FFBlocks.PITCH_BLOCK.get());

        stairBuilder(FFBlocks.PITCH_BRICK_STAIRS.get(), Ingredient.of(FFBlocks.PITCH_BRICKS.get()))
                .unlockedBy(getHasName(FFBlocks.PITCH_BRICKS.get()), has(FFBlocks.PITCH_BRICKS.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.PITCH_BRICK_SLAB.get(), Ingredient.of(FFBlocks.PITCH_BRICKS.get()))
                .unlockedBy(getHasName(FFBlocks.PITCH_BRICKS.get()), has(FFBlocks.PITCH_BRICKS.get())).save(exporter);

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.PITCH_BRICK_STAIRS.get(), FFBlocks.PITCH_BLOCK.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.PITCH_BRICK_SLAB.get(), FFBlocks.PITCH_BLOCK.get(), 2);

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.PITCH_BRICK_STAIRS.get(), FFBlocks.PITCH_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.PITCH_BRICK_SLAB.get(), FFBlocks.PITCH_BRICKS.get(), 2);

        stairBuilder(FFBlocks.BLUEPETRA_STAIRS.get(), Ingredient.of(FFBlocks.BLUEPETRA.get()))
                .unlockedBy(getHasName(FFBlocks.BLUEPETRA.get()), has(FFBlocks.BLUEPETRA.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_SLAB.get(), Ingredient.of(FFBlocks.BLUEPETRA.get()))
                .unlockedBy(getHasName(FFBlocks.BLUEPETRA.get()), has(FFBlocks.BLUEPETRA.get())).save(exporter);

        wall(exporter, RecipeCategory.DECORATIONS, FFBlocks.BLUEPETRA_WALL.get(), FFBlocks.BLUEPETRA.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_STAIRS.get(), FFBlocks.BLUEPETRA.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_SLAB.get(), FFBlocks.BLUEPETRA.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_WALL.get(), FFBlocks.BLUEPETRA.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.POLISHED_BLUEPETRA.get(), FFBlocks.BLUEPETRA.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.POLISHED_BLUEPETRA_STAIRS.get(), FFBlocks.BLUEPETRA.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.POLISHED_BLUEPETRA_SLAB.get(), FFBlocks.BLUEPETRA.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.POLISHED_BLUEPETRA_WALL.get(), FFBlocks.BLUEPETRA.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_BRICKS.get(), FFBlocks.BLUEPETRA.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_BRICK_STAIRS.get(), FFBlocks.BLUEPETRA.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_BRICK_SLAB.get(), FFBlocks.BLUEPETRA.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_BRICK_WALL.get(), FFBlocks.BLUEPETRA.get());

        polished(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.POLISHED_BLUEPETRA.get(), FFBlocks.BLUEPETRA.get());

        stairBuilder(FFBlocks.POLISHED_BLUEPETRA_STAIRS.get(), Ingredient.of(FFBlocks.POLISHED_BLUEPETRA.get()))
                .unlockedBy(getHasName(FFBlocks.POLISHED_BLUEPETRA.get()), has(FFBlocks.POLISHED_BLUEPETRA.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.POLISHED_BLUEPETRA_SLAB.get(), Ingredient.of(FFBlocks.POLISHED_BLUEPETRA.get()))
                .unlockedBy(getHasName(FFBlocks.POLISHED_BLUEPETRA.get()), has(FFBlocks.POLISHED_BLUEPETRA.get())).save(exporter);

        wall(exporter, RecipeCategory.DECORATIONS, FFBlocks.POLISHED_BLUEPETRA_WALL.get(), FFBlocks.POLISHED_BLUEPETRA.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.POLISHED_BLUEPETRA_STAIRS.get(), FFBlocks.POLISHED_BLUEPETRA.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.POLISHED_BLUEPETRA_SLAB.get(), FFBlocks.POLISHED_BLUEPETRA.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.POLISHED_BLUEPETRA_WALL.get(), FFBlocks.POLISHED_BLUEPETRA.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_BRICKS.get(), FFBlocks.POLISHED_BLUEPETRA.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_BRICK_STAIRS.get(), FFBlocks.POLISHED_BLUEPETRA.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_BRICK_SLAB.get(), FFBlocks.POLISHED_BLUEPETRA.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_BRICK_WALL.get(), FFBlocks.POLISHED_BLUEPETRA.get());

        polished(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_BRICKS.get(), FFBlocks.POLISHED_BLUEPETRA.get());

        stairBuilder(FFBlocks.BLUEPETRA_BRICK_STAIRS.get(), Ingredient.of(FFBlocks.BLUEPETRA_BRICKS.get()))
                .unlockedBy(getHasName(FFBlocks.BLUEPETRA_BRICKS.get()), has(FFBlocks.BLUEPETRA_BRICKS.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_BRICK_SLAB.get(), Ingredient.of(FFBlocks.BLUEPETRA_BRICKS.get()))
                .unlockedBy(getHasName(FFBlocks.BLUEPETRA_BRICKS.get()), has(FFBlocks.BLUEPETRA_BRICKS.get())).save(exporter);

        wall(exporter, RecipeCategory.DECORATIONS, FFBlocks.BLUEPETRA_BRICK_WALL.get(), FFBlocks.BLUEPETRA_BRICKS.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_BRICK_STAIRS.get(), FFBlocks.BLUEPETRA_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_BRICK_SLAB.get(), FFBlocks.BLUEPETRA_BRICKS.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_BRICK_WALL.get(), FFBlocks.BLUEPETRA_BRICKS.get());

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FFBlocks.COLD_THERMOSLATE.get(), 4)
                .define('#', FFBlocks.WARM_THERMOSLATE.get()).define('@', Items.COBBLED_DEEPSLATE)
                .pattern("#@")
                .pattern("@#")
                .unlockedBy(getHasName(FFBlocks.WARM_THERMOSLATE.get()), has(FFBlocks.WARM_THERMOSLATE.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.COLD_THERMOSLATE.get())));

        stairBuilder(FFBlocks.COLD_THERMOSLATE_STAIRS.get(), Ingredient.of(FFBlocks.COLD_THERMOSLATE.get()))
                .unlockedBy(getHasName(FFBlocks.COLD_THERMOSLATE.get()), has(FFBlocks.COLD_THERMOSLATE.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.COLD_THERMOSLATE_SLAB.get(), Ingredient.of(FFBlocks.COLD_THERMOSLATE.get()))
                .unlockedBy(getHasName(FFBlocks.COLD_THERMOSLATE.get()), has(FFBlocks.COLD_THERMOSLATE.get())).save(exporter);

        wall(exporter, RecipeCategory.DECORATIONS, FFBlocks.COLD_THERMOSLATE_WALL.get(), FFBlocks.COLD_THERMOSLATE.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.COLD_THERMOSLATE_STAIRS.get(), FFBlocks.COLD_THERMOSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.COLD_THERMOSLATE_SLAB.get(), FFBlocks.COLD_THERMOSLATE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.COLD_THERMOSLATE_WALL.get(), FFBlocks.COLD_THERMOSLATE.get());

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FFBlocks.COLD_THERMOSLATE_VENT.get(), 4)
                .define('#', FFBlocks.COLD_THERMOSLATE.get()).define('@', Items.FIRE_CHARGE)
                .pattern("# #")
                .pattern("#@#")
                .pattern("###")
                .unlockedBy(getHasName(FFBlocks.COLD_THERMOSLATE.get()), has(FFBlocks.COLD_THERMOSLATE.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.COLD_THERMOSLATE_VENT.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FFBlocks.WARM_THERMOSLATE.get(), 4)
                .define('#', FFBlocks.COLD_THERMOSLATE.get()).define('@', Items.BLACKSTONE)
                .pattern("#@")
                .pattern("@#")
                .unlockedBy(getHasName(FFBlocks.COLD_THERMOSLATE.get()), has(FFBlocks.COLD_THERMOSLATE.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.WARM_THERMOSLATE.get())));

        stairBuilder(FFBlocks.WARM_THERMOSLATE_STAIRS.get(), Ingredient.of(FFBlocks.WARM_THERMOSLATE.get()))
                .unlockedBy(getHasName(FFBlocks.WARM_THERMOSLATE.get()), has(FFBlocks.WARM_THERMOSLATE.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.WARM_THERMOSLATE_SLAB.get(), Ingredient.of(FFBlocks.WARM_THERMOSLATE.get()))
                .unlockedBy(getHasName(FFBlocks.WARM_THERMOSLATE.get()), has(FFBlocks.WARM_THERMOSLATE.get())).save(exporter);

        wall(exporter, RecipeCategory.DECORATIONS, FFBlocks.WARM_THERMOSLATE_WALL.get(), FFBlocks.WARM_THERMOSLATE.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.WARM_THERMOSLATE_STAIRS.get(), FFBlocks.WARM_THERMOSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.WARM_THERMOSLATE_SLAB.get(), FFBlocks.WARM_THERMOSLATE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.WARM_THERMOSLATE_WALL.get(), FFBlocks.WARM_THERMOSLATE.get());

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FFBlocks.WARM_THERMOSLATE_VENT.get(), 4)
                .define('#', FFBlocks.WARM_THERMOSLATE.get()).define('@', Items.FIRE_CHARGE)
                .pattern("# #")
                .pattern("#@#")
                .pattern("###")
                .unlockedBy(getHasName(FFBlocks.WARM_THERMOSLATE.get()), has(FFBlocks.WARM_THERMOSLATE.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.WARM_THERMOSLATE_VENT.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Blocks.SANDSTONE, 1)
                .define('#', FFBlocks.DUNE_SAND.get())
                .pattern("##")
                .pattern("##")
                .unlockedBy(getHasName(FFBlocks.DUNE_SAND.get()), has(FFBlocks.DUNE_SAND.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(Blocks.SANDSTONE) + "_from_dune_sand"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, FFBlocks.MOSSY_SANDSTONE.get(), 1)
                .requires(Blocks.SANDSTONE).requires(Items.SEAGRASS).unlockedBy(getHasName(Items.SEAGRASS), has(Items.SEAGRASS)).save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, FFBlocks.MOSSY_CHISELED_SANDSTONE.get(), 1)
                .requires(Blocks.CHISELED_SANDSTONE).requires(Items.SEAGRASS).unlockedBy(getHasName(Items.SEAGRASS), has(Items.SEAGRASS)).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FFBlocks.DUNE_SAND_LAYER.get(), 6)
                .define('#', FFBlocks.DUNE_SAND.get())
                .pattern("###")
                .unlockedBy(getHasName(FFBlocks.DUNE_SAND.get()), has(FFBlocks.DUNE_SAND.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.DUNE_SAND_LAYER.get())));

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.COLD_THERMOSLATE_BRICKS.get(), FFBlocks.COLD_THERMOSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.COLD_THERMOSLATE_BRICK_STAIRS.get(), FFBlocks.COLD_THERMOSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.COLD_THERMOSLATE_BRICK_SLAB.get(), FFBlocks.COLD_THERMOSLATE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.COLD_THERMOSLATE_BRICK_WALL.get(), FFBlocks.COLD_THERMOSLATE.get());

        polished(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.COLD_THERMOSLATE_BRICKS.get(), FFBlocks.COLD_THERMOSLATE.get());

        stairBuilder(FFBlocks.COLD_THERMOSLATE_BRICK_STAIRS.get(), Ingredient.of(FFBlocks.COLD_THERMOSLATE_BRICKS.get()))
                .unlockedBy(getHasName(FFBlocks.COLD_THERMOSLATE_BRICKS.get()), has(FFBlocks.COLD_THERMOSLATE_BRICKS.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.COLD_THERMOSLATE_BRICK_SLAB.get(), Ingredient.of(FFBlocks.COLD_THERMOSLATE_BRICKS.get()))
                .unlockedBy(getHasName(FFBlocks.COLD_THERMOSLATE_BRICKS.get()), has(FFBlocks.COLD_THERMOSLATE_BRICKS.get())).save(exporter);

        wall(exporter, RecipeCategory.DECORATIONS, FFBlocks.COLD_THERMOSLATE_BRICK_WALL.get(), FFBlocks.COLD_THERMOSLATE_BRICKS.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.COLD_THERMOSLATE_BRICK_STAIRS.get(), FFBlocks.COLD_THERMOSLATE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.COLD_THERMOSLATE_BRICK_SLAB.get(), FFBlocks.COLD_THERMOSLATE_BRICKS.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.COLD_THERMOSLATE_BRICK_WALL.get(), FFBlocks.COLD_THERMOSLATE_BRICKS.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.WARM_THERMOSLATE_BRICKS.get(), FFBlocks.WARM_THERMOSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.WARM_THERMOSLATE_BRICK_STAIRS.get(), FFBlocks.WARM_THERMOSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.WARM_THERMOSLATE_BRICK_SLAB.get(), FFBlocks.WARM_THERMOSLATE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.WARM_THERMOSLATE_BRICK_WALL.get(), FFBlocks.WARM_THERMOSLATE.get());

        polished(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.WARM_THERMOSLATE_BRICKS.get(), FFBlocks.WARM_THERMOSLATE.get());

        stairBuilder(FFBlocks.WARM_THERMOSLATE_BRICK_STAIRS.get(), Ingredient.of(FFBlocks.WARM_THERMOSLATE_BRICKS.get()))
                .unlockedBy(getHasName(FFBlocks.WARM_THERMOSLATE_BRICKS.get()), has(FFBlocks.WARM_THERMOSLATE_BRICKS.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.WARM_THERMOSLATE_BRICK_SLAB.get(), Ingredient.of(FFBlocks.WARM_THERMOSLATE_BRICKS.get()))
                .unlockedBy(getHasName(FFBlocks.WARM_THERMOSLATE_BRICKS.get()), has(FFBlocks.WARM_THERMOSLATE_BRICKS.get())).save(exporter);

        wall(exporter, RecipeCategory.DECORATIONS, FFBlocks.WARM_THERMOSLATE_BRICK_WALL.get(), FFBlocks.WARM_THERMOSLATE_BRICKS.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.WARM_THERMOSLATE_BRICK_STAIRS.get(), FFBlocks.WARM_THERMOSLATE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.WARM_THERMOSLATE_BRICK_SLAB.get(), FFBlocks.WARM_THERMOSLATE_BRICKS.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.WARM_THERMOSLATE_BRICK_WALL.get(), FFBlocks.WARM_THERMOSLATE_BRICKS.get());

        offerPearlLanternRecipe(exporter, FFBlocks.SILVER_PEARL_LANTERN.get(), FFItems.SILVER_PEARL.get());
        offerPearlLanternRecipe(exporter, FFBlocks.MURKY_PEARL_LANTERN.get(), FFItems.MURKY_PEARL.get());
        offerPearlLanternRecipe(exporter, FFBlocks.ROSE_PEARL_LANTERN.get(), FFItems.ROSE_PEARL.get());

        offerSeaGlassRecipe(exporter, FFBlocks.SILVER_SEA_GLASS.get(), FFItems.SILVER_PEARL.get());
        offerSeaGlassRecipe(exporter, FFBlocks.MURKY_SEA_GLASS.get(), FFItems.MURKY_PEARL.get());
        offerSeaGlassRecipe(exporter, FFBlocks.ROSE_SEA_GLASS.get(), FFItems.ROSE_PEARL.get());

        offerKeyRecipe(exporter, FFItems.SILVER_KEY.get(), FFItems.SILVER_PEARL.get());
        offerKeyRecipe(exporter, FFItems.MURKY_KEY.get(), FFItems.MURKY_PEARL.get());
        offerKeyRecipe(exporter, FFItems.ROSE_KEY.get(), FFItems.ROSE_PEARL.get());

        createTrimDupe(FFItems.WAVE_ARMOR_TRIM_SMITHING_TEMPLATE.get(), FFBlocks.BLUEPETRA.get())
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.WAVE_ARMOR_TRIM_SMITHING_TEMPLATE.get())));

        createTrimDupe(FFItems.SELENE_ARMOR_TRIM_SMITHING_TEMPLATE.get(), FFItems.SILVER_PEARL.get())
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.SELENE_ARMOR_TRIM_SMITHING_TEMPLATE.get())));

        createTrimDupe(FFItems.REEF_ARMOR_TRIM_SMITHING_TEMPLATE.get(), FFBlocks.CLEMENT_TETRITE.get())
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.REEF_ARMOR_TRIM_SMITHING_TEMPLATE.get())));

        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.SILVER_PEARL_BLOCK.get(), FFItems.SILVER_PEARL.get());
        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.MURKY_PEARL_BLOCK.get(), FFItems.MURKY_PEARL.get());
        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.ROSE_PEARL_BLOCK.get(), FFItems.ROSE_PEARL.get());

        nineBlockStorageRecipes(exporter, RecipeCategory.MISC, FFItems.ILMENITE_INGOT.get(), RecipeCategory.BUILDING_BLOCKS, FFBlocks.ILMENITE_BLOCK.get());
        nineBlockStorageRecipes(exporter, RecipeCategory.MISC, FFItems.RAW_ILMENITE.get(), RecipeCategory.BUILDING_BLOCKS, FFBlocks.RAW_ILMENITE_BLOCK.get());

        polished(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.CUT_ILMENITE.get(), FFBlocks.ILMENITE_BLOCK.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.CUT_ILMENITE.get(), FFBlocks.ILMENITE_BLOCK.get(), 4);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.CUT_ILMENITE_STAIRS.get(), FFBlocks.CUT_ILMENITE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.CUT_ILMENITE_SLAB.get(), FFBlocks.CUT_ILMENITE.get(), 2);

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.ILMENITE_GRATE.get(), FFBlocks.ILMENITE_BLOCK.get(), 4);

        stairBuilder(FFBlocks.CUT_ILMENITE_STAIRS.get(), Ingredient.of(FFBlocks.CUT_ILMENITE.get()))
                .unlockedBy(getHasName(FFBlocks.CUT_ILMENITE.get()), has(FFBlocks.CUT_ILMENITE.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.CUT_ILMENITE_SLAB.get(), Ingredient.of(FFBlocks.CUT_ILMENITE.get()))
                .unlockedBy(getHasName(FFBlocks.CUT_ILMENITE.get()), has(FFBlocks.CUT_ILMENITE.get())).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FFBlocks.ILMENITE_CHAIN.get(), 1)
                .define('#', FFItems.ILMENITE_INGOT.get()).define('@', FFItems.ILMENITE_NUGGET.get())
                .pattern("@")
                .pattern("#")
                .pattern("@")
                .unlockedBy(getHasName(FFItems.ILMENITE_INGOT.get()), has(FFItems.ILMENITE_INGOT.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.ILMENITE_CHAIN.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FFItems.ILMENITE_BUCKET.get(), 1)
                .define('#', FFItems.ILMENITE_INGOT.get())
                .pattern("# #")
                .pattern(" # ")
                .unlockedBy(getHasName(FFItems.ILMENITE_INGOT.get()), has(FFItems.ILMENITE_INGOT.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.ILMENITE_BUCKET.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FFBlocks.TEPID_TETRITE.get(), 4)
                .define('#', Blocks.SAND).define('@', FFBlocks.CLEMENT_TETRITE.get())
                .pattern("#@")
                .pattern("@#")
                .unlockedBy(getHasName(FFBlocks.CLEMENT_TETRITE.get()), has(FFBlocks.CLEMENT_TETRITE.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.TEPID_TETRITE.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FFBlocks.ALGID_TETRITE.get(), 4)
                .define('#', Blocks.GRAVEL).define('@', FFBlocks.CLEMENT_TETRITE.get())
                .pattern("#@")
                .pattern("@#")
                .unlockedBy(getHasName(FFBlocks.CLEMENT_TETRITE.get()), has(FFBlocks.CLEMENT_TETRITE.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.ALGID_TETRITE.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FFBlocks.CLEMENT_TETRITE.get(), 4)
                .define('#', FFBlocks.ALGID_TETRITE.get()).define('@', FFBlocks.TEPID_TETRITE.get())
                .pattern("#@")
                .pattern("@#")
                .unlockedBy(getHasName(FFBlocks.ALGID_TETRITE.get()), has(FFBlocks.ALGID_TETRITE.get()))
                .unlockedBy(getHasName(FFBlocks.TEPID_TETRITE.get()), has(FFBlocks.TEPID_TETRITE.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.CLEMENT_TETRITE.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FFBlocks.MURKY_TETRITE.get(), 4)
                .define('#', Blocks.COBBLESTONE).define('@', FFBlocks.CLEMENT_TETRITE.get())
                .pattern("#@")
                .pattern("@#")
                .unlockedBy(getHasName(FFBlocks.CLEMENT_TETRITE.get()), has(FFBlocks.CLEMENT_TETRITE.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.MURKY_TETRITE.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FFBlocks.VALVE.get(), 2)
                .define('#', FFItems.ILMENITE_INGOT.get()).define('@', FFItems.ILMENITE_NUGGET.get())
                .pattern("#@#")
                .pattern("@ @")
                .pattern("#@#")
                .unlockedBy(getHasName(FFItems.ILMENITE_INGOT.get()), has(FFItems.ILMENITE_INGOT.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.VALVE.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FFBlocks.ILMENITE_GRATE.get(), 4)
                .define('#', FFBlocks.ILMENITE_BLOCK.get())
                .pattern(" # ")
                .pattern("# #")
                .pattern(" # ")
                .unlockedBy(getHasName(FFBlocks.ILMENITE_BLOCK.get()), has(FFBlocks.ILMENITE_BLOCK.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.ILMENITE_GRATE.get())));

        createGenericHook(FFItems.IRON_HOOK.get(), Items.IRON_INGOT)
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.IRON_HOOK.get())));

        createGenericHook(FFItems.GOLDEN_HOOK.get(), Items.GOLD_INGOT)
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.GOLDEN_HOOK.get())));

        createGenericHook(FFItems.ILMENITE_HOOK.get(), FFItems.ILMENITE_INGOT.get())
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.ILMENITE_HOOK.get())));

        createGenericHook(FFItems.EMERALD_HOOK.get(), Items.EMERALD)
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.EMERALD_HOOK.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, FFItems.COPPER_HOOK.get(), 1)
                .define('#', Items.COPPER_INGOT).define('@', Items.AMETHYST_SHARD)
                .pattern("  @")
                .pattern("@ #")
                .pattern("## ")
                .unlockedBy(getHasName(Items.COPPER_INGOT), has(Items.COPPER_INGOT))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.COPPER_HOOK.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, FFItems.PEARL_HOOK.get(), 1)
                .define('#', FFItems.SILVER_PEARL.get()).define('@', FFItems.MURKY_PEARL.get()).define('!', FFItems.ROSE_PEARL.get())
                .pattern("  !")
                .pattern("! #")
                .pattern("#@ ")
                .unlockedBy(getHasName(FFItems.ROSE_PEARL.get()), has(FFItems.ROSE_PEARL.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.PEARL_HOOK.get())));

        createGenericHook(FFItems.ANTIQUE_HOOK.get(), Items.IRON_NUGGET).group("corroded_hook")
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.ANTIQUE_HOOK.get()) + "_from_iron_nugget"));

        createGenericHook(FFItems.ANTIQUE_HOOK.get(), Items.GOLD_NUGGET).group("corroded_hook")
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.ANTIQUE_HOOK.get()) + "_from_gold_nugget"));

        createGenericHook(FFItems.ANTIQUE_HOOK.get(), FFItems.ILMENITE_NUGGET.get()).group("corroded_hook")
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.ANTIQUE_HOOK.get()) + "_from_ilmenite_nugget"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, FFBlocks.BARNACLES.get(), 4)
                .requires(Blocks.TUFF)
                .unlockedBy(getHasName(Blocks.TUFF), has(Blocks.TUFF))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, FFBlocks.ILMENITE_BARS.get(), 16)
                .define('#', FFItems.ILMENITE_INGOT.get())
                .pattern("###")
                .pattern("###")
                .unlockedBy(getHasName(FFItems.ILMENITE_INGOT.get()), has(FFItems.ILMENITE_INGOT.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.ILMENITE_BARS.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, FFItems.MOON_DIAL.get(), 1)
                .define('#', FFItems.ILMENITE_INGOT.get()).define('@', Items.REDSTONE)
                .define('1', FFTags.ItemT.PEARLS)
                .pattern(" # ")
                .pattern("#@#")
                .pattern(" 1 ")
                .unlockedBy(getHasName(FFItems.ILMENITE_INGOT.get()), has(FFItems.ILMENITE_INGOT.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.MOON_DIAL.get())));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, FFItems.ILMENITE_NUGGET.get(), 9)
                .requires(FFItems.ILMENITE_INGOT.get())
                .unlockedBy(getHasName(FFItems.ILMENITE_INGOT.get()), has(FFItems.ILMENITE_INGOT.get()))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, FFItems.ILMENITE_INGOT.get(), 1)
                .requires(FFItems.ILMENITE_NUGGET.get()).requires(FFItems.ILMENITE_NUGGET.get()).requires(FFItems.ILMENITE_NUGGET.get())
                .requires(FFItems.ILMENITE_NUGGET.get()).requires(FFItems.ILMENITE_NUGGET.get()).requires(FFItems.ILMENITE_NUGGET.get())
                .requires(FFItems.ILMENITE_NUGGET.get()).requires(FFItems.ILMENITE_NUGGET.get()).requires(FFItems.ILMENITE_NUGGET.get())
                .unlockedBy(getHasName(FFItems.ILMENITE_NUGGET.get()), has(FFItems.ILMENITE_NUGGET.get()))
                .save(exporter, "_from_nugget");

        pressurePlate(exporter, FFBlocks.PERCEPTIVE_PRESSURE_PLATE.get(), FFItems.ILMENITE_INGOT.get());
        doorBuilder(FFBlocks.ILMENITE_DOOR.get(), Ingredient.of(FFItems.ILMENITE_INGOT.get())).unlockedBy(getHasName(FFItems.ILMENITE_INGOT.get()), has(FFItems.ILMENITE_INGOT.get())).save(exporter);
        twoByTwoPacker(exporter, RecipeCategory.REDSTONE, FFBlocks.ILMENITE_TRAPDOOR.get(), FFItems.ILMENITE_INGOT.get());

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, FFBlocks.ILMENITE_LADDER.get(), 3)
                .define('#', FFItems.ILMENITE_NUGGET.get())
                .pattern("# #")
                .pattern("###")
                .pattern("# #")
                .unlockedBy(getHasName(FFItems.ILMENITE_NUGGET.get()), has(FFItems.ILMENITE_NUGGET.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.ILMENITE_LADDER.get())));

        polished(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.ILMENITE_BRICKS.get(), FFBlocks.CUT_ILMENITE.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.ILMENITE_BRICKS.get(), FFBlocks.CUT_ILMENITE.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.ILMENITE_BRICK_STAIRS.get(), FFBlocks.ILMENITE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.ILMENITE_BRICK_SLAB.get(), FFBlocks.ILMENITE_BRICKS.get(), 2);

        stairBuilder(FFBlocks.ILMENITE_BRICK_STAIRS.get(), Ingredient.of(FFBlocks.ILMENITE_BRICKS.get()))
                .unlockedBy(getHasName(FFBlocks.ILMENITE_BRICKS.get()), has(FFBlocks.ILMENITE_BRICKS.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.ILMENITE_BRICK_SLAB.get(), Ingredient.of(FFBlocks.ILMENITE_BRICKS.get()))
                .unlockedBy(getHasName(FFBlocks.ILMENITE_BRICKS.get()), has(FFBlocks.ILMENITE_BRICKS.get())).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, FFBlocks.ILMENITE_LAMP.get(), 1)
                .define('#', FFItems.ILMENITE_INGOT.get()).define('@', Items.PRISMARINE_CRYSTALS)
                .pattern("#@#")
                .pattern("@@@")
                .pattern("#@#")
                .unlockedBy(getHasName(FFItems.ILMENITE_INGOT.get()), has(FFItems.ILMENITE_INGOT.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.ILMENITE_LAMP.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, FFBlocks.ILMENITE_PILLAR.get(), 2)
                .define('#', FFBlocks.CUT_ILMENITE.get())
                .pattern("#")
                .pattern("#")
                .unlockedBy(getHasName(FFBlocks.CUT_ILMENITE.get()), has(FFBlocks.CUT_ILMENITE.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.ILMENITE_PILLAR.get())));

        chiseled(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.CHISELED_ILMENITE.get(), FFBlocks.CUT_ILMENITE_SLAB.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.ILMENITE_PILLAR.get(), FFBlocks.CUT_ILMENITE.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.CHISELED_ILMENITE.get(), FFBlocks.CUT_ILMENITE.get(), 1);

        polished(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.ILMENITE_TILES.get(), FFBlocks.ILMENITE_BRICKS.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.ILMENITE_TILES.get(), FFBlocks.ILMENITE_BRICKS.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.ILMENITE_TILE_STAIRS.get(), FFBlocks.ILMENITE_TILES.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.ILMENITE_TILE_SLAB.get(), FFBlocks.ILMENITE_TILES.get(), 2);

        stairBuilder(FFBlocks.ILMENITE_TILE_STAIRS.get(), Ingredient.of(FFBlocks.ILMENITE_TILES.get()))
                .unlockedBy(getHasName(FFBlocks.ILMENITE_TILES.get()), has(FFBlocks.ILMENITE_TILES.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.ILMENITE_TILE_SLAB.get(), Ingredient.of(FFBlocks.ILMENITE_TILES.get()))
                .unlockedBy(getHasName(FFBlocks.ILMENITE_TILES.get()), has(FFBlocks.ILMENITE_TILES.get())).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, FFItems.ILMENITE_BOOTS.get(), 1)
                .define('#', FFItems.ILMENITE_INGOT.get())
                .pattern("# #")
                .pattern("# #")
                .unlockedBy(getHasName(FFItems.ILMENITE_INGOT.get()), has(FFItems.ILMENITE_INGOT.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.ILMENITE_BOOTS.get())));

//        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, FFItems.ILMENITE_LEGGINGS.get(), 1)
//                .define('#', FFItems.ILMENITE_INGOT.get())
//                .pattern("###")
//                .pattern("# #")
//                .pattern("# #")
//                .unlockedBy(getHasName(FFItems.ILMENITE_INGOT.get()), has(FFItems.ILMENITE_INGOT.get()))
//                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.ILMENITE_LEGGINGS.get())));
//
//        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, FFItems.ILMENITE_CHESTPLATE.get(), 1)
//                .define('#', FFItems.ILMENITE_INGOT.get())
//                .pattern("# #")
//                .pattern("###")
//                .pattern("###")
//                .unlockedBy(getHasName(FFItems.ILMENITE_INGOT.get()), has(FFItems.ILMENITE_INGOT.get()))
//                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.ILMENITE_CHESTPLATE.get())));
//
//        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, FFItems.ILMENITE_HELMET.get(), 1)
//                .define('#', FFItems.ILMENITE_INGOT.get())
//                .pattern("###")
//                .pattern("# #")
//                .unlockedBy(getHasName(FFItems.ILMENITE_INGOT.get()), has(FFItems.ILMENITE_INGOT.get()))
//                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.ILMENITE_HELMET.get())));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.GLOW_INK_SAC, 2)
                .requires(FFItems.NOVAJELLY.get()).requires(Items.INK_SAC)
                .unlockedBy(getHasName(FFItems.NOVAJELLY.get()), has(FFItems.NOVAJELLY.get())).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, FFItems.NOVAJELLY_TORCH.get(), 4)
                .define('X', Ingredient.of(Items.COAL, Items.CHARCOAL)).define('#', Items.STICK).define('S', FFItems.NOVAJELLY.get())
                .pattern("S")
                .pattern("X")
                .pattern("#")
                .unlockedBy(getHasName(FFItems.NOVAJELLY.get()), has(FFItems.NOVAJELLY.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.NOVAJELLY_TORCH.get())));

//        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, FFBlocks.SHOCKER.get(), 1)
//                .define('#', FFItems.ILMENITE_INGOT.get()).define('@', ItemTags.STONE_CRAFTING_MATERIALS).define('!', Items.REDSTONE)
//                .define('$', FFItems.NOVAJELLY.get())
//                .pattern("@#@")
//                .pattern("$!$")
//                .pattern("@#@")
//                .unlockedBy(getHasName(FFItems.ILMENITE_INGOT.get()), has(FFItems.ILMENITE_INGOT.get()))
//                .unlockedBy(getHasName(FFItems.NOVAJELLY.get()), has(FFItems.NOVAJELLY.get()))
//                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.SHOCKER.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, FFBlocks.NOVAJELLY_CANDLE.get(), 3)
                .define('X', Items.STRING).define('#', FFItems.ILMENITE_INGOT.get()).define('S', FFItems.NOVAJELLY.get())
                .pattern(" X ")
                .pattern("#S#")
                .pattern(" # ")
                .unlockedBy(getHasName(FFItems.NOVAJELLY.get()), has(FFItems.NOVAJELLY.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.NOVAJELLY_CANDLE.get())));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.BONE_MEAL, 3).group("bonemeal")
                .requires(FFItems.BONE_FISH.get())
                .unlockedBy(getHasName(FFItems.BONE_FISH.get()), has(FFItems.BONE_FISH.get())).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, FFItems.ILMENITE_ARROW.get(), 3)
                .define('#', Items.FEATHER).define('X', FFItems.ILMENITE_INGOT.get()).define('!', FFItems.ILMENITE_NUGGET.get())
                .pattern("X")
                .pattern("!")
                .pattern("#")
                .unlockedBy(getHasName(FFItems.ILMENITE_INGOT.get()), has(FFItems.ILMENITE_INGOT.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.ILMENITE_ARROW.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, FFItems.NOVAJELLY_ARROW.get(), 6)
                .define('#', Items.ARROW).define('X', FFItems.NOVAJELLY.get())
                .pattern(" # ")
                .pattern("#X#")
                .pattern(" # ")
                .unlockedBy(getHasName(FFItems.NOVAJELLY.get()), has(FFItems.NOVAJELLY.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.NOVAJELLY_ARROW.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, FFBlocks.FISH_PLAQUE.get(), 1)
                .define('#', ItemTags.PLANKS).define('X', FFItems.ILMENITE_NUGGET.get())
                .pattern("X#X")
                .unlockedBy(getHasName(FFItems.ILMENITE_NUGGET.get()), has(FFItems.ILMENITE_NUGGET.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.FISH_PLAQUE.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, FFBlocks.DISTURBANCE_RAIL.get(), 6)
                .define('#', FFItems.ILMENITE_INGOT.get()).define('X', FFItems.NOVAJELLY.get()).define('!', Items.REDSTONE)
                .pattern("#!#")
                .pattern("#X#")
                .pattern("#!#")
                .unlockedBy(getHasName(FFItems.NOVAJELLY.get()), has(FFItems.NOVAJELLY.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.DISTURBANCE_RAIL.get())));

        polished(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISMARINE_TILES.get(), Blocks.PRISMARINE_BRICKS);

        stairBuilder(FFBlocks.PRISMARINE_TILE_STAIRS.get(), Ingredient.of(FFBlocks.PRISMARINE_TILES.get()))
                .unlockedBy(getHasName(FFBlocks.PRISMARINE_TILES.get()), has(FFBlocks.PRISMARINE_TILES.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISMARINE_TILE_SLAB.get(), Ingredient.of(FFBlocks.PRISMARINE_TILES.get()))
                .unlockedBy(getHasName(FFBlocks.PRISMARINE_TILES.get()), has(FFBlocks.PRISMARINE_TILES.get())).save(exporter);

        wall(exporter, RecipeCategory.DECORATIONS, FFBlocks.PRISMARINE_TILE_WALL.get(), FFBlocks.PRISMARINE_TILES.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISMARINE_TILES.get(), Blocks.PRISMARINE_BRICKS);

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISMARINE_TILE_STAIRS.get(), FFBlocks.PRISMARINE_TILES.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISMARINE_TILE_SLAB.get(), FFBlocks.PRISMARINE_TILES.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISMARINE_TILE_WALL.get(), FFBlocks.PRISMARINE_TILES.get());

        polished(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_PRISMARINE_TILES.get(), FFBlocks.DARK_PRISMARINE_BRICKS.get());

        stairBuilder(FFBlocks.DARK_PRISMARINE_TILE_STAIRS.get(), Ingredient.of(FFBlocks.DARK_PRISMARINE_TILES.get()))
                .unlockedBy(getHasName(FFBlocks.DARK_PRISMARINE_TILES.get()), has(FFBlocks.DARK_PRISMARINE_TILES.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_PRISMARINE_TILE_SLAB.get(), Ingredient.of(FFBlocks.DARK_PRISMARINE_TILES.get()))
                .unlockedBy(getHasName(FFBlocks.DARK_PRISMARINE_TILES.get()), has(FFBlocks.DARK_PRISMARINE_TILES.get())).save(exporter);

        wall(exporter, RecipeCategory.DECORATIONS, FFBlocks.DARK_PRISMARINE_TILE_WALL.get(), FFBlocks.DARK_PRISMARINE_TILES.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_PRISMARINE_TILES.get(), FFBlocks.DARK_PRISMARINE_BRICKS.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_PRISMARINE_TILE_STAIRS.get(), FFBlocks.DARK_PRISMARINE_TILES.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_PRISMARINE_TILE_SLAB.get(), FFBlocks.DARK_PRISMARINE_TILES.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_PRISMARINE_TILE_WALL.get(), FFBlocks.DARK_PRISMARINE_TILES.get());

        stairBuilder(FFBlocks.PRISTINE_PRISMARINE_STAIRS.get(), Ingredient.of(FFBlocks.PRISTINE_PRISMARINE.get()))
                .unlockedBy(getHasName(FFBlocks.PRISTINE_PRISMARINE.get()), has(FFBlocks.PRISTINE_PRISMARINE.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISTINE_PRISMARINE_SLAB.get(), Ingredient.of(FFBlocks.PRISTINE_PRISMARINE.get()))
                .unlockedBy(getHasName(FFBlocks.PRISTINE_PRISMARINE.get()), has(FFBlocks.PRISTINE_PRISMARINE.get())).save(exporter);

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISTINE_PRISMARINE_STAIRS.get(), FFBlocks.PRISTINE_PRISMARINE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISTINE_PRISMARINE_SLAB.get(), FFBlocks.PRISTINE_PRISMARINE.get(), 2);

        stairBuilder(FFBlocks.PRISTINE_DARK_PRISMARINE_STAIRS.get(), Ingredient.of(FFBlocks.PRISTINE_DARK_PRISMARINE.get()))
                .unlockedBy(getHasName(FFBlocks.PRISTINE_DARK_PRISMARINE.get()), has(FFBlocks.PRISTINE_DARK_PRISMARINE.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISTINE_DARK_PRISMARINE_SLAB.get(), Ingredient.of(FFBlocks.PRISTINE_DARK_PRISMARINE.get()))
                .unlockedBy(getHasName(FFBlocks.PRISTINE_DARK_PRISMARINE.get()), has(FFBlocks.PRISTINE_DARK_PRISMARINE.get())).save(exporter);

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISTINE_DARK_PRISMARINE_STAIRS.get(), FFBlocks.PRISTINE_DARK_PRISMARINE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISTINE_DARK_PRISMARINE_SLAB.get(), FFBlocks.PRISTINE_DARK_PRISMARINE.get(), 2);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_PRISMARINE_BRICKS.get(), 8)
                .define('#', Blocks.PRISMARINE_BRICKS).define('!', Items.BLACK_DYE)
                .pattern("###")
                .pattern("#!#")
                .pattern("###")
                .unlockedBy(getHasName(Blocks.PRISMARINE_BRICKS), has(Blocks.PRISMARINE_BRICKS))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.DARK_PRISMARINE_BRICKS.get())));

        stairBuilder(FFBlocks.DARK_PRISMARINE_BRICK_STAIRS.get(), Ingredient.of(FFBlocks.DARK_PRISMARINE_BRICKS.get()))
                .unlockedBy(getHasName(FFBlocks.DARK_PRISMARINE_BRICKS.get()), has(FFBlocks.DARK_PRISMARINE_BRICKS.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_PRISMARINE_BRICK_SLAB.get(), Ingredient.of(FFBlocks.DARK_PRISMARINE_BRICKS.get()))
                .unlockedBy(getHasName(FFBlocks.DARK_PRISMARINE_BRICKS.get()), has(FFBlocks.DARK_PRISMARINE_BRICKS.get())).save(exporter);

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, Blocks.PRISMARINE_BRICKS, Blocks.PRISMARINE);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_PRISMARINE_BRICKS.get(), Blocks.DARK_PRISMARINE);

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_PRISMARINE_BRICK_STAIRS.get(), FFBlocks.DARK_PRISMARINE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_PRISMARINE_BRICK_SLAB.get(), FFBlocks.DARK_PRISMARINE_BRICKS.get(), 2);

//        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISMARINE_PILLAR.get(), 2)
//                .define('#', FFBlocks.PRISTINE_PRISMARINE.get())
//                .pattern("#")
//                .pattern("#")
//                .unlockedBy(getHasName(FFBlocks.PRISTINE_PRISMARINE.get()), has(FFBlocks.PRISTINE_PRISMARINE.get()))
//                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.PRISMARINE_PILLAR.get())));

        chiseled(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.CHISELED_PRISMARINE.get(), FFBlocks.PRISTINE_PRISMARINE_SLAB.get());
        //stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISMARINE_PILLAR.get(), FFBlocks.PRISTINE_PRISMARINE.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.CHISELED_PRISMARINE.get(), FFBlocks.PRISTINE_PRISMARINE.get(), 1);

//        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_PRISMARINE_PILLAR.get(), 2)
//                .define('#', FFBlocks.PRISTINE_DARK_PRISMARINE.get())
//                .pattern("#")
//                .pattern("#")
//                .unlockedBy(getHasName(FFBlocks.PRISTINE_DARK_PRISMARINE.get()), has(FFBlocks.PRISTINE_DARK_PRISMARINE.get()))
//                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.DARK_PRISMARINE_PILLAR.get())));

        chiseled(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.CHISELED_DARK_PRISMARINE.get(), FFBlocks.PRISTINE_DARK_PRISMARINE_SLAB.get());
        //stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_PRISMARINE_PILLAR.get(), FFBlocks.PRISTINE_DARK_PRISMARINE.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.CHISELED_DARK_PRISMARINE.get(), FFBlocks.PRISTINE_DARK_PRISMARINE.get(), 1);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, FFBlocks.DEEP_SEA_LANTERN.get(), 1)
                .define('#', Items.PRISMARINE_SHARD).define('@', Items.PRISMARINE_CRYSTALS).define('!', Items.BLACK_DYE)
                .pattern("#@#")
                .pattern("@!@")
                .pattern("#@#")
                .unlockedBy(getHasName(Items.PRISMARINE_SHARD), has(Items.PRISMARINE_SHARD))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.DEEP_SEA_LANTERN.get())));

        polished(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.SOLESTITE_TILES.get(), FFBlocks.SOLESTITE_BRICKS.get());

        stairBuilder(FFBlocks.SOLESTITE_TILE_STAIRS.get(), Ingredient.of(FFBlocks.SOLESTITE_TILES.get()))
                .unlockedBy(getHasName(FFBlocks.SOLESTITE_TILES.get()), has(FFBlocks.SOLESTITE_TILES.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.SOLESTITE_TILE_SLAB.get(), Ingredient.of(FFBlocks.SOLESTITE_TILES.get()))
                .unlockedBy(getHasName(FFBlocks.SOLESTITE_TILES.get()), has(FFBlocks.SOLESTITE_TILES.get())).save(exporter);

        wall(exporter, RecipeCategory.DECORATIONS, FFBlocks.SOLESTITE_TILE_WALL.get(), FFBlocks.SOLESTITE_TILES.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.SOLESTITE_TILES.get(), FFBlocks.SOLESTITE_BRICKS.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.SOLESTITE_TILE_STAIRS.get(), FFBlocks.SOLESTITE_TILES.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.SOLESTITE_TILE_SLAB.get(), FFBlocks.SOLESTITE_TILES.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.SOLESTITE_TILE_WALL.get(), FFBlocks.SOLESTITE_TILES.get());

        polished(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_SOLESTITE_TILES.get(), FFBlocks.DARK_SOLESTITE_BRICKS.get());

        stairBuilder(FFBlocks.DARK_SOLESTITE_TILE_STAIRS.get(), Ingredient.of(FFBlocks.DARK_SOLESTITE_TILES.get()))
                .unlockedBy(getHasName(FFBlocks.DARK_SOLESTITE_TILES.get()), has(FFBlocks.DARK_SOLESTITE_TILES.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_SOLESTITE_TILE_SLAB.get(), Ingredient.of(FFBlocks.DARK_SOLESTITE_TILES.get()))
                .unlockedBy(getHasName(FFBlocks.DARK_SOLESTITE_TILES.get()), has(FFBlocks.DARK_SOLESTITE_TILES.get())).save(exporter);

        wall(exporter, RecipeCategory.DECORATIONS, FFBlocks.DARK_SOLESTITE_TILE_WALL.get(), FFBlocks.DARK_SOLESTITE_TILES.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_SOLESTITE_TILES.get(), FFBlocks.DARK_SOLESTITE_BRICKS.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_SOLESTITE_TILE_STAIRS.get(), FFBlocks.DARK_SOLESTITE_TILES.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_SOLESTITE_TILE_SLAB.get(), FFBlocks.DARK_SOLESTITE_TILES.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_SOLESTITE_TILE_WALL.get(), FFBlocks.DARK_SOLESTITE_TILES.get());

        stairBuilder(FFBlocks.PRISTINE_SOLESTITE_STAIRS.get(), Ingredient.of(FFBlocks.PRISTINE_SOLESTITE.get()))
                .unlockedBy(getHasName(FFBlocks.PRISTINE_SOLESTITE.get()), has(FFBlocks.PRISTINE_SOLESTITE.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISTINE_SOLESTITE_SLAB.get(), Ingredient.of(FFBlocks.PRISTINE_SOLESTITE.get()))
                .unlockedBy(getHasName(FFBlocks.PRISTINE_SOLESTITE.get()), has(FFBlocks.PRISTINE_SOLESTITE.get())).save(exporter);

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISTINE_SOLESTITE_STAIRS.get(), FFBlocks.PRISTINE_SOLESTITE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISTINE_SOLESTITE_SLAB.get(), FFBlocks.PRISTINE_SOLESTITE.get(), 2);

        stairBuilder(FFBlocks.PRISTINE_DARK_SOLESTITE_STAIRS.get(), Ingredient.of(FFBlocks.PRISTINE_DARK_SOLESTITE.get()))
                .unlockedBy(getHasName(FFBlocks.PRISTINE_DARK_SOLESTITE.get()), has(FFBlocks.PRISTINE_DARK_SOLESTITE.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISTINE_DARK_SOLESTITE_SLAB.get(), Ingredient.of(FFBlocks.PRISTINE_DARK_SOLESTITE.get()))
                .unlockedBy(getHasName(FFBlocks.PRISTINE_DARK_SOLESTITE.get()), has(FFBlocks.PRISTINE_DARK_SOLESTITE.get())).save(exporter);

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISTINE_DARK_SOLESTITE_STAIRS.get(), FFBlocks.PRISTINE_DARK_SOLESTITE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISTINE_DARK_SOLESTITE_SLAB.get(), FFBlocks.PRISTINE_DARK_SOLESTITE.get(), 2);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_SOLESTITE_BRICKS.get(), 8)
                .define('#', FFBlocks.SOLESTITE_BRICKS.get()).define('!', Items.BLACK_DYE)
                .pattern("###")
                .pattern("#!#")
                .pattern("###")
                .unlockedBy(getHasName(FFBlocks.SOLESTITE_BRICKS.get()), has(FFBlocks.SOLESTITE_BRICKS.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.DARK_SOLESTITE_BRICKS.get())));

        stairBuilder(FFBlocks.DARK_SOLESTITE_BRICK_STAIRS.get(), Ingredient.of(FFBlocks.DARK_SOLESTITE_BRICKS.get()))
                .unlockedBy(getHasName(FFBlocks.DARK_SOLESTITE_BRICKS.get()), has(FFBlocks.DARK_SOLESTITE_BRICKS.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_SOLESTITE_BRICK_SLAB.get(), Ingredient.of(FFBlocks.DARK_SOLESTITE_BRICKS.get()))
                .unlockedBy(getHasName(FFBlocks.DARK_SOLESTITE_BRICKS.get()), has(FFBlocks.DARK_SOLESTITE_BRICKS.get())).save(exporter);

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.SOLESTITE_BRICKS.get(), FFBlocks.SOLESTITE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_SOLESTITE_BRICKS.get(), FFBlocks.DARK_SOLESTITE.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_SOLESTITE_BRICK_STAIRS.get(), FFBlocks.DARK_SOLESTITE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_SOLESTITE_BRICK_SLAB.get(), FFBlocks.DARK_SOLESTITE_BRICKS.get(), 2);

//        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, FFBlocks.SOLESTITE_PILLAR.get(), 2)
//                .define('#', FFBlocks.PRISTINE_SOLESTITE.get())
//                .pattern("#")
//                .pattern("#")
//                .unlockedBy(getHasName(FFBlocks.PRISTINE_SOLESTITE.get()), has(FFBlocks.PRISTINE_SOLESTITE.get()))
//                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.SOLESTITE_PILLAR.get())));

        chiseled(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.CHISELED_SOLESTITE.get(), FFBlocks.PRISTINE_SOLESTITE_SLAB.get());
        //stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.SOLESTITE_PILLAR.get(), FFBlocks.PRISTINE_SOLESTITE.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.CHISELED_SOLESTITE.get(), FFBlocks.PRISTINE_SOLESTITE.get(), 1);

//        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_SOLESTITE_PILLAR.get(), 2)
//                .define('#', FFBlocks.PRISTINE_DARK_SOLESTITE.get())
//                .pattern("#")
//                .pattern("#")
//                .unlockedBy(getHasName(FFBlocks.PRISTINE_DARK_SOLESTITE.get()), has(FFBlocks.PRISTINE_DARK_SOLESTITE.get()))
//                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.DARK_SOLESTITE_PILLAR.get())));

        chiseled(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.CHISELED_DARK_SOLESTITE.get(), FFBlocks.PRISTINE_DARK_SOLESTITE_SLAB.get());
        //stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_SOLESTITE_PILLAR.get(), FFBlocks.PRISTINE_DARK_SOLESTITE.get(), 1);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.CHISELED_DARK_SOLESTITE.get(), FFBlocks.PRISTINE_DARK_SOLESTITE.get(), 1);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, FFBlocks.LUA_LANTERN.get(), 1)
                .define('#', FFItems.SOLESTITE_SHARD.get()).define('@', FFItems.SOLESTITE_CRYSTALS.get()).define('!', Items.BLACK_DYE)
                .pattern("#@#")
                .pattern("@!@")
                .pattern("#@#")
                .unlockedBy(getHasName(FFItems.SOLESTITE_SHARD.get()), has(FFItems.SOLESTITE_SHARD.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.LUA_LANTERN.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, FFBlocks.SOL_LANTERN.get(), 1)
                .define('#', FFItems.SOLESTITE_SHARD.get()).define('@', FFItems.SOLESTITE_CRYSTALS.get())
                .pattern("#@#")
                .pattern("@@@")
                .pattern("#@#")
                .unlockedBy(getHasName(FFItems.SOLESTITE_SHARD.get()), has(FFItems.SOLESTITE_SHARD.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.SOL_LANTERN.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, FFBlocks.SOLESTITE.get(), 1)
                .define('#', FFItems.SOLESTITE_SHARD.get())
                .pattern("##")
                .pattern("##")
                .unlockedBy(getHasName(FFItems.SOLESTITE_SHARD.get()), has(FFItems.SOLESTITE_SHARD.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.SOLESTITE.get())));

        stairBuilder(FFBlocks.SOLESTITE_STAIRS.get(), Ingredient.of(FFBlocks.SOLESTITE.get()))
                .unlockedBy(getHasName(FFBlocks.SOLESTITE.get()), has(FFBlocks.SOLESTITE.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.SOLESTITE_SLAB.get(), Ingredient.of(FFBlocks.SOLESTITE.get()))
                .unlockedBy(getHasName(FFBlocks.SOLESTITE.get()), has(FFBlocks.SOLESTITE.get())).save(exporter);

        wallBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.SOLESTITE_WALL.get(), Ingredient.of(FFBlocks.SOLESTITE.get()))
                .unlockedBy(getHasName(FFBlocks.SOLESTITE.get()), has(FFBlocks.SOLESTITE.get())).save(exporter);

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.SOLESTITE_STAIRS.get(), FFBlocks.SOLESTITE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.SOLESTITE_SLAB.get(), FFBlocks.SOLESTITE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.SOLESTITE_WALL.get(), FFBlocks.SOLESTITE.get());

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, FFBlocks.SOLESTITE_BRICKS.get(), 1)
                .define('#', FFItems.SOLESTITE_SHARD.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .unlockedBy(getHasName(FFItems.SOLESTITE_SHARD.get()), has(FFItems.SOLESTITE_SHARD.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.SOLESTITE_BRICKS.get())));

        stairBuilder(FFBlocks.SOLESTITE_BRICK_STAIRS.get(), Ingredient.of(FFBlocks.SOLESTITE_BRICKS.get()))
                .unlockedBy(getHasName(FFBlocks.SOLESTITE_BRICKS.get()), has(FFBlocks.SOLESTITE_BRICKS.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.SOLESTITE_BRICK_SLAB.get(), Ingredient.of(FFBlocks.SOLESTITE_BRICKS.get()))
                .unlockedBy(getHasName(FFBlocks.SOLESTITE_BRICKS.get()), has(FFBlocks.SOLESTITE_BRICKS.get())).save(exporter);

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.SOLESTITE_BRICK_STAIRS.get(), FFBlocks.SOLESTITE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.SOLESTITE_BRICK_SLAB.get(), FFBlocks.SOLESTITE_BRICKS.get(), 2);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_SOLESTITE.get(), 1)
                .define('#', FFItems.SOLESTITE_SHARD.get()).define('@', Items.BLACK_DYE)
                .pattern("###")
                .pattern("#@#")
                .pattern("###")
                .unlockedBy(getHasName(FFItems.SOLESTITE_SHARD.get()), has(FFItems.SOLESTITE_SHARD.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.DARK_SOLESTITE.get())));

        stairBuilder(FFBlocks.DARK_SOLESTITE_STAIRS.get(), Ingredient.of(FFBlocks.DARK_SOLESTITE.get()))
                .unlockedBy(getHasName(FFBlocks.DARK_SOLESTITE.get()), has(FFBlocks.DARK_SOLESTITE.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_SOLESTITE_SLAB.get(), Ingredient.of(FFBlocks.DARK_SOLESTITE.get()))
                .unlockedBy(getHasName(FFBlocks.DARK_SOLESTITE.get()), has(FFBlocks.DARK_SOLESTITE.get())).save(exporter);

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_SOLESTITE_STAIRS.get(), FFBlocks.DARK_SOLESTITE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.DARK_SOLESTITE_SLAB.get(), FFBlocks.DARK_SOLESTITE.get(), 2);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FFBlocks.MUCKTUFF.get(), 4)
                .define('#', Ingredient.of(Items.MUD, Items.CLAY)).define('@', Items.TUFF)
                .pattern("#@")
                .pattern("@#")
                .unlockedBy(getHasName(Items.TUFF), has(Items.TUFF))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.MUCKTUFF.get())));

        for (DyeColor colors : DyeColor.values()) {
            createEightDyeRecipe(FFBlocks.getDyedMucktuff(colors.getId()).get(), FFBlocks.MUCKTUFF.get(), DyeItem.byColor(colors).getDyeColor())
                    .unlockedBy(getHasName(FFBlocks.MUCKTUFF.get()), has(FFBlocks.MUCKTUFF.get()))
                    .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.getDyedMucktuff(colors.getId()).get()) + "_from_dye"));
        }

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, FFItems.ILMENITE_SWORD.get(), 1)
                .define('#', FFItems.ILMENITE_INGOT.get()).define('@', FFItems.ILMENITE_NUGGET.get())
                .pattern("#")
                .pattern("#")
                .pattern("@")
                .unlockedBy(getHasName(FFItems.ILMENITE_INGOT.get()), has(FFItems.ILMENITE_INGOT.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.ILMENITE_SWORD.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, FFItems.ILMENITE_PICKAXE.get(), 1)
                .define('#', FFItems.ILMENITE_INGOT.get()).define('@', FFItems.ILMENITE_NUGGET.get())
                .pattern("###")
                .pattern(" @ ")
                .pattern(" @ ")
                .unlockedBy(getHasName(FFItems.ILMENITE_INGOT.get()), has(FFItems.ILMENITE_INGOT.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.ILMENITE_PICKAXE.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, FFItems.ILMENITE_HOE.get(), 1)
                .define('#', FFItems.ILMENITE_INGOT.get()).define('@', FFItems.ILMENITE_NUGGET.get())
                .pattern("##")
                .pattern(" @")
                .pattern(" @")
                .unlockedBy(getHasName(FFItems.ILMENITE_INGOT.get()), has(FFItems.ILMENITE_INGOT.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.ILMENITE_HOE.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, FFItems.ILMENITE_AXE.get(), 1)
                .define('#', FFItems.ILMENITE_INGOT.get()).define('@', FFItems.ILMENITE_NUGGET.get())
                .pattern("##")
                .pattern("#@")
                .pattern(" @")
                .unlockedBy(getHasName(FFItems.ILMENITE_INGOT.get()), has(FFItems.ILMENITE_INGOT.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.ILMENITE_AXE.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, FFItems.ILMENITE_SHOVEL.get(), 1)
                .define('#', FFItems.ILMENITE_INGOT.get()).define('@', FFItems.ILMENITE_NUGGET.get())
                .pattern("#")
                .pattern("@")
                .pattern("@")
                .unlockedBy(getHasName(FFItems.ILMENITE_INGOT.get()), has(FFItems.ILMENITE_INGOT.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.ILMENITE_SHOVEL.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, FFBlocks.ILMENITE_SCAFFOLDING.get(), 8)
                .define('@', FFItems.ILMENITE_INGOT.get()).define('#', Blocks.SCAFFOLDING)
                .pattern("###")
                .pattern("#@#")
                .pattern("###")
                .unlockedBy(getHasName(FFItems.ILMENITE_INGOT.get()), has(FFItems.ILMENITE_INGOT.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.ILMENITE_SCAFFOLDING.get())));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.MAGENTA_DYE, 1).group("magenta_dye")
                .requires(FFBlocks.VIOLA_BELLS.get().asItem())
                .unlockedBy(getHasName(FFBlocks.VIOLA_BELLS.get().asItem()), has(FFBlocks.VIOLA_BELLS.get().asItem())).save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.PURPLE_DYE, 1).group("purple_dye")
                .requires(FFBlocks.BROMELIAD.get().asItem())
                .unlockedBy(getHasName(FFBlocks.BROMELIAD.get().asItem()), has(FFBlocks.BROMELIAD.get().asItem())).save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.RED_DYE, 2).group("red_dye")
                .requires(FFBlocks.SCARLET_ROTALA.get().asItem())
                .unlockedBy(getHasName(FFBlocks.SCARLET_ROTALA.get().asItem()), has(FFBlocks.SCARLET_ROTALA.get().asItem())).save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, FFBlocks.SCARLET_MOSS_CARPET.get(), 3)
                .define('#', FFBlocks.SCARLET_MOSS_BLOCK.get())
                .pattern("##")
                .unlockedBy(getHasName(FFBlocks.SCARLET_MOSS_BLOCK.get()), has(FFBlocks.SCARLET_MOSS_BLOCK.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.SCARLET_MOSS_CARPET.get())));
    }

    public static <T extends AbstractCookingRecipe> void cookRecipes(RecipeOutput exporter, String m, RecipeSerializer<T> s, AbstractCookingRecipe.Factory<T> f, int time) {
        simpleCookingRecipe(exporter, m, s, f, time, FFItems.MACKEREL.get(), FFItems.COOKED_MACKEREL.get(), 0.35F);
        simpleCookingRecipe(exporter, m, s, f, time, FFItems.BASS.get(), FFItems.COOKED_BASS.get(), 0.35F);
        simpleCookingRecipe(exporter, m, s, f, time, FFItems.RED_SNAPPER.get(), FFItems.COOKED_RED_SNAPPER.get(), 0.35F);
        simpleCookingRecipe(exporter, m, s, f, time, FFItems.CARP.get(), FFItems.COOKED_CARP.get(), 0.35F);
        simpleCookingRecipe(exporter, m, s, f, time, FFItems.SANDFISH.get(), FFItems.COOKED_SANDFISH.get(), 0.35F);
        simpleCookingRecipe(exporter, m, s, f, time, FFItems.TETRA.get(), FFItems.COOKED_TETRA.get(), 0.35F);
        simpleCookingRecipe(exporter, m, s, f, time, FFItems.TILAPIA.get(), FFItems.COOKED_TILAPIA.get(), 0.35F);
        simpleCookingRecipe(exporter, m, s, f, time, FFItems.FUR_BEARING_TROUT.get(), FFItems.COOKED_FUR_BEARING_TROUT.get(), 0.35F);
        simpleCookingRecipe(exporter, m, s, f, time, FFItems.GOLDFISH.get(), FFItems.COOKED_GOLDFISH.get(), 0.35F);
        simpleCookingRecipe(exporter, m, s, f, time, FFItems.SACABAMBASPIS.get(), FFItems.COOKED_SACABAMBASPIS.get(), 0.35F);
        simpleCookingRecipe(exporter, m, s, f, time, FFItems.SILVER_FISH.get(), FFItems.COOKED_SILVER_FISH.get(), 0.35F);
        groupedCookingRecipe("herring", exporter, m, s, f, time, FFItems.HERRING.get(), FFItems.COOKED_HERRING.get(), 0.35F);
        groupedCookingRecipe("herring", exporter, m, s, f, time, FFItems.RED_HERRING.get(), FFItems.COOKED_HERRING.get(), 0.35F);
        simpleCookingRecipe(exporter, m, s, f, time, FFBlocks.SCARLET_KELP.get(), Items.DRIED_KELP, 0.1F);

        roeCookingRecipe(exporter, m, s, f, time, FFBlocks.COD_ROE.get(), FFItems.COOKED_ROE.get(), 0.35F);
        roeCookingRecipe(exporter, m, s, f, time, FFBlocks.SALMON_ROE.get(), FFItems.COOKED_ROE.get(), 0.35F);
        roeCookingRecipe(exporter, m, s, f, time, FFBlocks.TROPICAL_FISH_ROE.get(), FFItems.COOKED_ROE.get(), 0.35F);
        roeCookingRecipe(exporter, m, s, f, time, FFBlocks.PUFFERFISH_ROE.get(), FFItems.COOKED_ROE.get(), 0.35F);
        roeCookingRecipe(exporter, m, s, f, time, FFBlocks.MACKEREL_ROE.get(), FFItems.COOKED_ROE.get(), 0.35F);
        roeCookingRecipe(exporter, m, s, f, time, FFBlocks.GOLDFISH_ROE.get(), FFItems.COOKED_ROE.get(), 0.35F);
        roeCookingRecipe(exporter, m, s, f, time, FFBlocks.SACABAMBASPIS_ROE.get(), FFItems.COOKED_ROE.get(), 0.35F);
        roeCookingRecipe(exporter, m, s, f, time, FFBlocks.BASS_ROE.get(), FFItems.COOKED_ROE.get(), 0.35F);
        roeCookingRecipe(exporter, m, s, f, time, FFBlocks.TETRA_ROE.get(), FFItems.COOKED_ROE.get(), 0.35F);
        roeCookingRecipe(exporter, m, s, f, time, FFBlocks.RED_SNAPPER_ROE.get(), FFItems.COOKED_ROE.get(), 0.35F);
        roeCookingRecipe(exporter, m, s, f, time, FFBlocks.CARP_ROE.get(), FFItems.COOKED_ROE.get(), 0.35F);
        roeCookingRecipe(exporter, m, s, f, time, FFBlocks.SANDFISH_ROE.get(), FFItems.COOKED_ROE.get(), 0.35F);
        roeCookingRecipe(exporter, m, s, f, time, FFBlocks.SILVER_FISH_ROE.get(), FFItems.COOKED_ROE.get(), 0.35F);
        roeCookingRecipe(exporter, m, s, f, time, FFBlocks.CARBONFIN_ROE.get(), FFItems.COOKED_ROE.get(), 0.35F);
        roeCookingRecipe(exporter, m, s, f, time, FFBlocks.AMEFISH_ROE.get(), FFItems.COOKED_ROE.get(), 0.35F);
        roeCookingRecipe(exporter, m, s, f, time, FFBlocks.TILAPIA_ROE.get(), FFItems.COOKED_ROE.get(), 0.35F);
        roeCookingRecipe(exporter, m, s, f, time, FFBlocks.MAGMAFIN_ROE.get(), FFItems.COOKED_ROE.get(), 0.35F);
        roeCookingRecipe(exporter, m, s, f, time, FFBlocks.SLIMEFISH_ROE.get(), FFItems.COOKED_ROE.get(), 0.35F);
        roeCookingRecipe(exporter, m, s, f, time, FFBlocks.CUMULONIMBASS_ROE.get(), FFItems.COOKED_ROE.get(), 0.35F);
        roeCookingRecipe(exporter, m, s, f, time, FFBlocks.STRATUSPAWN_ROE.get(), FFItems.COOKED_ROE.get(), 0.35F);
        roeCookingRecipe(exporter, m, s, f, time, FFBlocks.FUR_BEARING_TROUT_ROE.get(), FFItems.COOKED_ROE.get(), 0.35F);
    }

    public void smelting(RecipeOutput exporter) {
        cookRecipes(exporter, "smelting", RecipeSerializer.SMELTING_RECIPE, SmeltingRecipe::new, 200);
        cookRecipes(exporter, "smoking", RecipeSerializer.SMOKING_RECIPE, SmokingRecipe::new, 100);
        cookRecipes(exporter, "campfire_cooking", RecipeSerializer.CAMPFIRE_COOKING_RECIPE, CampfireCookingRecipe::new, 600);

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(FFBlocks.BLUEPETRA_BRICKS.get()), RecipeCategory.BUILDING_BLOCKS, FFBlocks.CRACKED_BLUEPETRA_BRICKS.get(),
                0.1F, 200).unlockedBy(getHasName(FFBlocks.BLUEPETRA_BRICKS.get()), has(FFBlocks.BLUEPETRA_BRICKS.get())).save(exporter);

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(Blocks.PRISMARINE), RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISTINE_PRISMARINE.get(),
                0.1F, 200).unlockedBy(getHasName(Blocks.PRISMARINE), has(Blocks.PRISMARINE)).save(exporter);

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(Blocks.DARK_PRISMARINE), RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISTINE_DARK_PRISMARINE.get(),
                0.1F, 200).unlockedBy(getHasName(Blocks.DARK_PRISMARINE), has(Blocks.DARK_PRISMARINE)).save(exporter);

        final ImmutableList<ItemLike> ILMENITE_SMELTABLES = ImmutableList.of(FFBlocks.ILMENITE_ORE.get(), FFItems.RAW_ILMENITE.get());
        oreSmelting(exporter, ILMENITE_SMELTABLES, RecipeCategory.MISC, FFItems.ILMENITE_INGOT.get(), 0.4F, 200, "ilmenite");
        oreBlasting(exporter, ILMENITE_SMELTABLES, RecipeCategory.MISC, FFItems.ILMENITE_INGOT.get(), 0.4F, 100, "ilmenite");

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(FFItems.IRON_HOOK.get()), RecipeCategory.MISC, Items.IRON_NUGGET,
                0.1F, 200).unlockedBy(getHasName(FFItems.IRON_HOOK.get()), has(FFItems.IRON_HOOK.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, "iron_nugget_from_iron_hook"));

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(FFItems.GOLDEN_HOOK.get()), RecipeCategory.MISC, Items.GOLD_NUGGET,
                        0.1F, 200).unlockedBy(getHasName(FFItems.GOLDEN_HOOK.get()), has(FFItems.GOLDEN_HOOK.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, "gold_nugget_from_golden_hook"));

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(FFBlocks.SOLESTITE.get()), RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISTINE_SOLESTITE.get(),
                0.1F, 200).unlockedBy(getHasName(FFBlocks.SOLESTITE.get()), has(FFBlocks.SOLESTITE.get())).save(exporter);

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(FFBlocks.DARK_SOLESTITE.get()), RecipeCategory.BUILDING_BLOCKS, FFBlocks.PRISTINE_DARK_SOLESTITE.get(),
                0.1F, 200).unlockedBy(getHasName(FFBlocks.DARK_SOLESTITE.get()), has(FFBlocks.DARK_SOLESTITE.get())).save(exporter);
    }

    public void miscRecipes(RecipeOutput exporter) {
        fishyTrims().forEach(trimTemplate -> trimSmithing(exporter, trimTemplate.template(), trimTemplate.id()));
    }

    public static <T extends AbstractCookingRecipe> void roeCookingRecipe(RecipeOutput recipeOutput, String cookingMethod, RecipeSerializer<T> cookingSerializer, AbstractCookingRecipe.Factory<T> recipeFactory, int cookingTime, ItemLike material, ItemLike result, float experience) {
        SimpleCookingRecipeBuilder var10000 = SimpleCookingRecipeBuilder.generic(Ingredient.of(material), RecipeCategory.FOOD, result, experience, (cookingTime / 2), cookingSerializer, recipeFactory).unlockedBy(getHasName(material), has(material));
        var10000.group("cooked_roe").save(recipeOutput, getItemName(result) + "_from_" + cookingMethod + "_from_" + getItemName(material));
    }

    public static <T extends AbstractCookingRecipe> void groupedCookingRecipe(String group, RecipeOutput recipeOutput, String cookingMethod, RecipeSerializer<T> cookingSerializer, AbstractCookingRecipe.Factory<T> recipeFactory, int cookingTime, ItemLike material, ItemLike result, float experience) {
        SimpleCookingRecipeBuilder var10000 = SimpleCookingRecipeBuilder.generic(Ingredient.of(material), RecipeCategory.FOOD, result, experience, (cookingTime / 2), cookingSerializer, recipeFactory).unlockedBy(getHasName(material), has(material));
        var10000.group(group).save(recipeOutput, getItemName(result) + "_from_" + cookingMethod + "_from_" + getItemName(material));
    }

    public static ShapedRecipeBuilder createTrimDupe(ItemLike output, ItemLike ingredient) {
        return ShapedRecipeBuilder.shaped(RecipeCategory.MISC, output, 2)
                .define('#', ingredient).define('!', output).define('@', Items.DIAMOND)
                .pattern("@!@")
                .pattern("@#@")
                .pattern("@@@")
                .unlockedBy(getHasName(ingredient), has(ingredient));
    }

    public static ShapedRecipeBuilder createGenericHook(ItemLike output, ItemLike ingredient) {
        return ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, output, 1)
                .define('#', ingredient)
                .pattern("  #")
                .pattern("# #")
                .pattern("## ")
                .unlockedBy(getHasName(ingredient), has(ingredient));
    }

    public static ShapedRecipeBuilder createEightDyeRecipe(ItemLike output, ItemLike ingredient, DyeColor color) {
        return ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, output, 8)
                .define('#', ingredient).define('@', DyeItem.byColor(color))
                .pattern("###")
                .pattern("#@#")
                .pattern("###")
                .unlockedBy(getHasName(ingredient), has(ingredient));
    }

    public void offerPearlLanternRecipe(RecipeOutput exporter, ItemLike output, Item input) {
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, output, 8)
                .define('P', input).define('#', FFItems.ILMENITE_INGOT.get())
                .pattern(" P ")
                .pattern("P#P")
                .pattern(" # ")
                .unlockedBy(getHasName(input), has(input))
                .save(exporter);
    }

    public void offerKeyRecipe(RecipeOutput exporter, ItemLike output, Item input) {
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, output, 1)
                .define('#', input)
                .pattern(" # ")
                .pattern(" # ")
                .pattern("## ")
                .unlockedBy(getHasName(input), has(input))
                .save(exporter);
    }

    public void offerSeaGlassRecipe(RecipeOutput exporter, ItemLike output, Item input) {
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, output, 24)
                .define('@', Items.GLASS).define('#', input)
                .pattern("@@@")
                .pattern("@#@")
                .pattern("@@@")
                .unlockedBy(getHasName(input), has(input))
                .save(exporter);
    }

    public static Stream<VanillaRecipeProvider.TrimTemplate> fishyTrims() {
        return Stream.of(
                FFItems.WAVE_ARMOR_TRIM_SMITHING_TEMPLATE.get(),
                FFItems.SELENE_ARMOR_TRIM_SMITHING_TEMPLATE.get(),
                FFItems.REEF_ARMOR_TRIM_SMITHING_TEMPLATE.get()
        ).map(item -> new VanillaRecipeProvider.TrimTemplate(item, RunicLib.customid(FishyFiesta.MOD_ID, getItemName(item) + "_smithing_trim")));
    }
}