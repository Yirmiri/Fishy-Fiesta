package net.yirmiri.fishy_fiesta.datagen;

import net.azurune.runiclib.RunicLib;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

import java.util.concurrent.CompletableFuture;

public class FFRecipeProvider extends FabricRecipeProvider {
    public FFRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void buildRecipes(RecipeOutput exporter) {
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

        createGenericHook(FFItems.IRON_HOOK.get(), Items.IRON_INGOT)
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.IRON_HOOK.get())));

        createGenericHook(FFItems.GOLDEN_HOOK.get(), Items.GOLD_INGOT)
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFItems.GOLDEN_HOOK.get())));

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

        cookRecipes(exporter, "smoking", RecipeSerializer.SMOKING_RECIPE, SmokingRecipe::new, 100);
        cookRecipes(exporter, "campfire_cooking", RecipeSerializer.CAMPFIRE_COOKING_RECIPE, CampfireCookingRecipe::new, 600);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FFBlocks.COLD_THERMALSLATE.get(), 4)
                .define('#', FFBlocks.WARM_THERMALSLATE.get()).define('@', Items.COBBLED_DEEPSLATE)
                .pattern("#@")
                .pattern("@#")
                .unlockedBy(getHasName(FFBlocks.WARM_THERMALSLATE.get()), has(FFBlocks.WARM_THERMALSLATE.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.COLD_THERMALSLATE.get())));

        stairBuilder(FFBlocks.COLD_THERMALSLATE_STAIRS.get(), Ingredient.of(FFBlocks.COLD_THERMALSLATE.get()))
                .unlockedBy(getHasName(FFBlocks.COLD_THERMALSLATE.get()), has(FFBlocks.COLD_THERMALSLATE.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.COLD_THERMALSLATE_SLAB.get(), Ingredient.of(FFBlocks.COLD_THERMALSLATE.get()))
                .unlockedBy(getHasName(FFBlocks.COLD_THERMALSLATE.get()), has(FFBlocks.COLD_THERMALSLATE.get())).save(exporter);

        wall(exporter, RecipeCategory.DECORATIONS, FFBlocks.COLD_THERMALSLATE_WALL.get(), FFBlocks.COLD_THERMALSLATE.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.COLD_THERMALSLATE_STAIRS.get(), FFBlocks.COLD_THERMALSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.COLD_THERMALSLATE_SLAB.get(), FFBlocks.COLD_THERMALSLATE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.COLD_THERMALSLATE_WALL.get(), FFBlocks.COLD_THERMALSLATE.get());

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FFBlocks.COLD_THERMALSLATE_VENT.get(), 4)
                .define('#', FFBlocks.COLD_THERMALSLATE.get()).define('@', Items.FIRE_CHARGE)
                .pattern("# #")
                .pattern("#@#")
                .pattern("###")
                .unlockedBy(getHasName(FFBlocks.COLD_THERMALSLATE.get()), has(FFBlocks.COLD_THERMALSLATE.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.COLD_THERMALSLATE_VENT.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FFBlocks.WARM_THERMALSLATE.get(), 4)
                    .define('#', FFBlocks.COLD_THERMALSLATE.get()).define('@', Items.BLACKSTONE)
                .pattern("#@")
                .pattern("@#")
                .unlockedBy(getHasName(FFBlocks.COLD_THERMALSLATE.get()), has(FFBlocks.COLD_THERMALSLATE.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.WARM_THERMALSLATE.get())));

        stairBuilder(FFBlocks.WARM_THERMALSLATE_STAIRS.get(), Ingredient.of(FFBlocks.WARM_THERMALSLATE.get()))
                .unlockedBy(getHasName(FFBlocks.WARM_THERMALSLATE.get()), has(FFBlocks.WARM_THERMALSLATE.get())).save(exporter);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, FFBlocks.WARM_THERMALSLATE_SLAB.get(), Ingredient.of(FFBlocks.WARM_THERMALSLATE.get()))
                .unlockedBy(getHasName(FFBlocks.WARM_THERMALSLATE.get()), has(FFBlocks.WARM_THERMALSLATE.get())).save(exporter);

        wall(exporter, RecipeCategory.DECORATIONS, FFBlocks.WARM_THERMALSLATE_WALL.get(), FFBlocks.WARM_THERMALSLATE.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.WARM_THERMALSLATE_STAIRS.get(), FFBlocks.WARM_THERMALSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.WARM_THERMALSLATE_SLAB.get(), FFBlocks.WARM_THERMALSLATE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.WARM_THERMALSLATE_WALL.get(), FFBlocks.WARM_THERMALSLATE.get());

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FFBlocks.WARM_THERMALSLATE_VENT.get(), 4)
                .define('#', FFBlocks.WARM_THERMALSLATE.get()).define('@', Items.FIRE_CHARGE)
                .pattern("# #")
                .pattern("#@#")
                .pattern("###")
                .unlockedBy(getHasName(FFBlocks.WARM_THERMALSLATE.get()), has(FFBlocks.WARM_THERMALSLATE.get()))
                .save(exporter, RunicLib.customid(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.WARM_THERMALSLATE_VENT.get())));
    }

    public static <T extends AbstractCookingRecipe> void cookRecipes(RecipeOutput output, String cookingMethod, RecipeSerializer<T> serializer, AbstractCookingRecipe.Factory<T> factory, int cookingTime) {
        simpleCookingRecipe(output, cookingMethod, serializer, factory, cookingTime, FFItems.MACKEREL.get(), FFItems.COOKED_MACKEREL.get(), 0.35F);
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
                .pattern("###");
    }
}