package net.azurune.fishy_fiesta.datagen;

import net.azurune.fishy_fiesta.registry.FFBlocks;
import net.azurune.fishy_fiesta.registry.FFItems;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.block.Blocks;
import net.minecraft.data.server.recipe.CookingRecipeJsonBuilder;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.*;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;

import java.util.concurrent.CompletableFuture;

public class FFRecipeProvider extends FabricRecipeProvider {
    public FFRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> future) {
        super(output, future);
    }

    @Override
    public void generate(RecipeExporter exporter) {
        offerFoodCookingRecipe(exporter, "furnace", RecipeSerializer.SMELTING, SmeltingRecipe::new, 200,
                FFItems.MACKEREL, FFItems.COOKED_MACKEREL, 0.35F);

        offerFoodCookingRecipe(exporter, "smoker", RecipeSerializer.SMOKING, SmokingRecipe::new, 100,
                FFItems.MACKEREL, FFItems.COOKED_MACKEREL, 0.35F);

        offerFoodCookingRecipe(exporter, "campfire", RecipeSerializer.CAMPFIRE_COOKING, CampfireCookingRecipe::new, 600,
                FFItems.MACKEREL, FFItems.COOKED_MACKEREL, 0F);

        offerReversibleCompactingRecipes(exporter, RecipeCategory.MISC, FFItems.SILVER_PEARL, RecipeCategory.DECORATIONS, FFBlocks.SILVER_PEARL_BLOCK, "silver_pearl_block", "silver_pearl_block", "silver_pearl_from_block", "silver_pearl");
        offerReversibleCompactingRecipes(exporter, RecipeCategory.MISC, FFItems.MURKY_PEARL, RecipeCategory.DECORATIONS, FFBlocks.MURKY_PEARL_BLOCK, "murky_pearl_block", "murky_pearl_block", "murky_pearl_from_block", "murky_pearl");
        offerReversibleCompactingRecipes(exporter, RecipeCategory.MISC, FFItems.ROSE_PEARL, RecipeCategory.DECORATIONS, FFBlocks.ROSE_PEARL_BLOCK, "rose_pearl_block", "rose_pearl_block", "rose_pearl_from_block", "rose_pearl");

        offerPearlLanternRecipe(FFBlocks.SILVER_PEARL_LANTERN, FFItems.SILVER_PEARL);
        offerPearlLanternRecipe(FFBlocks.MURKY_PEARL_LANTERN, FFItems.MURKY_PEARL);
        offerPearlLanternRecipe(FFBlocks.ROSE_PEARL_LANTERN, FFItems.ROSE_PEARL);

        offerFoodCookingRecipe(exporter, "furnace", RecipeSerializer.SMELTING, SmeltingRecipe::new, 200,
                FFItems.SHRIMP, FFItems.FRIED_SHRIMP, 0.35F);

        offerFoodCookingRecipe(exporter, "smoker", RecipeSerializer.SMOKING, SmokingRecipe::new, 100,
                FFItems.SHRIMP, FFItems.FRIED_SHRIMP, 0.35F);

        offerFoodCookingRecipe(exporter, "campfire", RecipeSerializer.CAMPFIRE_COOKING, CampfireCookingRecipe::new, 600,
                FFItems.SHRIMP, FFItems.FRIED_SHRIMP, 0F);

        offerFoodCookingRecipe(exporter, "furnace", RecipeSerializer.SMELTING, SmeltingRecipe::new, 200,
                FFItems.JUNE_SUCKER, FFItems.COOKED_JUNE_SUCKER, 0.35F);

        offerFoodCookingRecipe(exporter, "smoker", RecipeSerializer.SMOKING, SmokingRecipe::new, 100,
                FFItems.JUNE_SUCKER, FFItems.COOKED_JUNE_SUCKER, 0.35F);

        offerFoodCookingRecipe(exporter, "campfire", RecipeSerializer.CAMPFIRE_COOKING, CampfireCookingRecipe::new, 600,
                FFItems.JUNE_SUCKER, FFItems.COOKED_JUNE_SUCKER, 0F);

        offerFoodCookingRecipe(exporter, "furnace", RecipeSerializer.SMELTING, SmeltingRecipe::new, 200,
                FFItems.RED_SNAPPER, FFItems.COOKED_RED_SNAPPER, 0.35F);

        offerFoodCookingRecipe(exporter, "smoker", RecipeSerializer.SMOKING, SmokingRecipe::new, 100,
                FFItems.RED_SNAPPER, FFItems.COOKED_RED_SNAPPER, 0.35F);

        offerFoodCookingRecipe(exporter, "campfire", RecipeSerializer.CAMPFIRE_COOKING, CampfireCookingRecipe::new, 600,
                FFItems.RED_SNAPPER, FFItems.COOKED_RED_SNAPPER, 0F);

        createTwoByTwoRecipe(Blocks.MOSS_BLOCK, 1, Ingredient.ofItems(FFItems.CLUMP_OF_MOSS));

        offerFoodCookingRecipe(exporter, "furnace", RecipeSerializer.SMELTING, SmeltingRecipe::new, 200,
                FFItems.RAINBOW_TROUT, FFItems.COOKED_RAINBOW_TROUT, 0.35F);

        offerFoodCookingRecipe(exporter, "smoker", RecipeSerializer.SMOKING, SmokingRecipe::new, 100,
                FFItems.RAINBOW_TROUT, FFItems.COOKED_RAINBOW_TROUT, 0.35F);

        offerFoodCookingRecipe(exporter, "campfire", RecipeSerializer.CAMPFIRE_COOKING, CampfireCookingRecipe::new, 600,
                FFItems.RAINBOW_TROUT, FFItems.COOKED_RAINBOW_TROUT, 0F);

        offerFoodCookingRecipe(exporter, "furnace", RecipeSerializer.SMELTING, SmeltingRecipe::new, 200,
                FFItems.CARP, FFItems.COOKED_CARP, 0.35F);

        offerFoodCookingRecipe(exporter, "smoker", RecipeSerializer.SMOKING, SmokingRecipe::new, 100,
                FFItems.CARP, FFItems.COOKED_CARP, 0.35F);

        offerFoodCookingRecipe(exporter, "campfire", RecipeSerializer.CAMPFIRE_COOKING, CampfireCookingRecipe::new, 600,
                FFItems.CARP, FFItems.COOKED_CARP, 0F);

        offerFoodCookingRecipe(exporter, "furnace", RecipeSerializer.SMELTING, SmeltingRecipe::new, 200,
                FFItems.BASS, FFItems.COOKED_BASS, 0.35F);

        offerFoodCookingRecipe(exporter, "smoker", RecipeSerializer.SMOKING, SmokingRecipe::new, 100,
                FFItems.BASS, FFItems.COOKED_BASS, 0.35F);

        offerFoodCookingRecipe(exporter, "campfire", RecipeSerializer.CAMPFIRE_COOKING, CampfireCookingRecipe::new, 600,
                FFItems.BASS, FFItems.COOKED_BASS, 0F);

        offerJunkSmeltingRecipe(RecipeCategory.MISC, exporter, Items.IRON_INGOT, FFItems.IRON_CAN, "iron_can");
        offerJunkSmeltingRecipe(RecipeCategory.MISC, exporter, Items.COPPER_INGOT, FFItems.COPPER_CAN, "copper_can");

        createONERecipe(RecipeCategory.BUILDING_BLOCKS, FFItems.CLUMP_OF_MOSS, 4, Ingredient.ofItems(Blocks.MOSS_BLOCK));
        createONERecipe(RecipeCategory.MISC, Items.BRICK, 4, Ingredient.ofItems(FFItems.CERAMIC_SHARDS));

        offerJunkSmeltingRecipe(RecipeCategory.BUILDING_BLOCKS, exporter, Items.GLASS, FFItems.BRITTLE_BOTTLE, "brittle_bottle");
        offerJunkSmeltingRecipe(RecipeCategory.MISC, exporter, Items.AMETHYST_SHARD, FFItems.ANCIENT_GADGET, "ancient_gadget");
        offerJunkSmeltingRecipe(RecipeCategory.MISC, exporter, Items.GOLD_INGOT, FFItems.FRAGMENTED_UTENSIL, "fragmented_utensil");
        offerJunkSmeltingRecipe(RecipeCategory.BUILDING_BLOCKS, exporter, Items.GLASS, FFItems.STAINED_LENS, "stained_lens");
        offerJunkSmeltingRecipe(RecipeCategory.MISC, exporter, Items.REDSTONE, FFItems.ANOMALOUS_DEVICE, "anomalous_device");
        offerJunkSmeltingRecipe(RecipeCategory.MISC, exporter, Items.EMERALD, FFItems.EMERALD_AMULET, "emerald_amulet");

        createTrimDupeRecipe(FFItems.WAVE_ARMOR_TRIM_SMITHING_TEMPLATE, Ingredient.ofItems(FFItems.SILVER_PEARL));

        offerJunkSmeltingRecipe(RecipeCategory.MISC, exporter, Items.GOLD_INGOT, FFItems.SHATTERED_PIKE, "shattered_pike");
        offerJunkSmeltingRecipe(RecipeCategory.MISC, exporter, Items.CRYING_OBSIDIAN, FFItems.FRACTURED_BLADE, "fractured_blade");
        offerJunkSmeltingRecipe(RecipeCategory.MISC, exporter, Items.PRISMARINE, FFItems.FRAGMENTED_STAFF, "fragmented_staff");

        createStairsRecipe(FFBlocks.BLUEPETRA_STAIRS,
                Ingredient.ofItems(FFBlocks.BLUEPETRA))
                .criterion(hasItem(FFBlocks.BLUEPETRA), conditionsFromItem(FFBlocks.BLUEPETRA))
                .offerTo(exporter, Identifier.of(getRecipeName(FFBlocks.BLUEPETRA_STAIRS)));

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_SLAB,
                Ingredient.ofItems(FFBlocks.BLUEPETRA))
                .criterion(hasItem(FFBlocks.BLUEPETRA), conditionsFromItem(FFBlocks.BLUEPETRA))
                .offerTo(exporter, Identifier.of(getRecipeName(FFBlocks.BLUEPETRA_SLAB)));

        getWallRecipe(RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_WALL,
                Ingredient.ofItems(FFBlocks.BLUEPETRA))
                .criterion(hasItem(FFBlocks.BLUEPETRA), conditionsFromItem(FFBlocks.BLUEPETRA))
                .offerTo(exporter, Identifier.of(getRecipeName(FFBlocks.BLUEPETRA_WALL)));

        offerStonecuttingRecipe(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_STAIRS, FFBlocks.BLUEPETRA, 1);
        offerStonecuttingRecipe(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_SLAB, FFBlocks.BLUEPETRA, 2);
        offerStonecuttingRecipe(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_WALL, FFBlocks.BLUEPETRA, 1);

        createFourForFourWendysMealRecipe(FFBlocks.POLISHED_BLUEPETRA,
                Ingredient.ofItems(FFBlocks.BLUEPETRA))
                .criterion(hasItem(FFBlocks.BLUEPETRA), conditionsFromItem(FFBlocks.BLUEPETRA))
                .offerTo(exporter, Identifier.of(getRecipeName(FFBlocks.POLISHED_BLUEPETRA)));

        createStairsRecipe(FFBlocks.POLISHED_BLUEPETRA_STAIRS,
                Ingredient.ofItems(FFBlocks.POLISHED_BLUEPETRA))
                .criterion(hasItem(FFBlocks.POLISHED_BLUEPETRA), conditionsFromItem(FFBlocks.POLISHED_BLUEPETRA))
                .offerTo(exporter, Identifier.of(getRecipeName(FFBlocks.POLISHED_BLUEPETRA_STAIRS)));

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, FFBlocks.POLISHED_BLUEPETRA_SLAB,
                Ingredient.ofItems(FFBlocks.POLISHED_BLUEPETRA))
                .criterion(hasItem(FFBlocks.POLISHED_BLUEPETRA), conditionsFromItem(FFBlocks.POLISHED_BLUEPETRA))
                .offerTo(exporter, Identifier.of(getRecipeName(FFBlocks.POLISHED_BLUEPETRA_SLAB)));

        offerStonecuttingRecipe(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.POLISHED_BLUEPETRA, FFBlocks.BLUEPETRA, 1);
        offerStonecuttingRecipe(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.POLISHED_BLUEPETRA_STAIRS, FFBlocks.POLISHED_BLUEPETRA, 1);
        offerStonecuttingRecipe(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.POLISHED_BLUEPETRA_SLAB, FFBlocks.POLISHED_BLUEPETRA, 2);

        createFourForFourWendysMealRecipe(FFBlocks.BLUEPETRA_BRICKS,
                Ingredient.ofItems(FFBlocks.POLISHED_BLUEPETRA))
                .criterion(hasItem(FFBlocks.POLISHED_BLUEPETRA), conditionsFromItem(FFBlocks.POLISHED_BLUEPETRA))
                .offerTo(exporter, Identifier.of(getRecipeName(FFBlocks.BLUEPETRA_BRICKS)));

        createStairsRecipe(FFBlocks.BLUEPETRA_BRICK_STAIRS,
                Ingredient.ofItems(FFBlocks.BLUEPETRA_BRICKS))
                .criterion(hasItem(FFBlocks.BLUEPETRA_BRICKS), conditionsFromItem(FFBlocks.BLUEPETRA_BRICKS))
                .offerTo(exporter, Identifier.of(getRecipeName(FFBlocks.BLUEPETRA_BRICK_STAIRS)));

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_BRICK_SLAB,
                Ingredient.ofItems(FFBlocks.BLUEPETRA_BRICKS))
                .criterion(hasItem(FFBlocks.BLUEPETRA_BRICKS), conditionsFromItem(FFBlocks.BLUEPETRA_BRICKS))
                .offerTo(exporter, Identifier.of(getRecipeName(FFBlocks.BLUEPETRA_BRICK_SLAB)));

        getWallRecipe(RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_BRICK_WALL,
                Ingredient.ofItems(FFBlocks.BLUEPETRA_BRICKS))
                .criterion(hasItem(FFBlocks.BLUEPETRA_BRICKS), conditionsFromItem(FFBlocks.BLUEPETRA_BRICKS))
                .offerTo(exporter, Identifier.of(getRecipeName(FFBlocks.BLUEPETRA_BRICK_WALL)));

        offerCrackingRecipe(exporter, FFBlocks.CRACKED_BLUEPETRA_BRICKS, FFBlocks.BLUEPETRA_BRICKS);

        offerStonecuttingRecipe(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_BRICKS, FFBlocks.POLISHED_BLUEPETRA, 1);
        offerStonecuttingRecipe(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_BRICK_STAIRS, FFBlocks.BLUEPETRA_BRICKS, 1);
        offerStonecuttingRecipe(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_BRICK_SLAB, FFBlocks.BLUEPETRA_BRICKS, 2);
        offerStonecuttingRecipe(exporter, RecipeCategory.BUILDING_BLOCKS, FFBlocks.BLUEPETRA_BRICK_WALL, FFBlocks.BLUEPETRA_BRICKS, 1);

        offerJunkSmeltingRecipe(RecipeCategory.MISC, exporter, Items.IRON_INGOT, FFItems.TWISTED_BEAK, "twisted_beak");
        offerJunkSmeltingRecipe(RecipeCategory.MISC, exporter, Items.GOLD_INGOT, FFItems.FORGOTTEN_CROWN, "forgotten_crown");
    }
//yes this only exists so i can name it four for four wendys meal... there is no need for this recipe builder
    public static ShapedRecipeJsonBuilder createFourForFourWendysMealRecipe(ItemConvertible output, Ingredient input) {
        return ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, output, 4)
                .input('#', input)
                .pattern("##")
                .pattern("##");
    }

    public static void offerJunkSmeltingRecipe(RecipeCategory category, RecipeExporter exporter, ItemConvertible output, ItemConvertible input, String string) {
        CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItems(input), category, output, 0.15F, 100).criterion(hasItem(input), conditionsFromItem(input)).offerTo(exporter, output + "_from_" + string);
    }

    public static ShapedRecipeJsonBuilder createTrimDupeRecipe(ItemConvertible output, Ingredient input) {
        return ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, output, 2)
                .input('#', input).input('@', output).input('!', Items.DIAMOND)
                .pattern("!!!")
                .pattern("!@!")
                .pattern("!#!");
    }

    public static ShapedRecipeJsonBuilder createTwoByTwoRecipe(ItemConvertible output, int count, Ingredient input) {
        return ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, output, count)
                .input('#', input)
                .pattern("##")
                .pattern("##");
    }

    public static ShapedRecipeJsonBuilder createONERecipe(RecipeCategory category, ItemConvertible output, int count, Ingredient input) {
        return ShapedRecipeJsonBuilder.create(category, output, count)
                .input('#', input)
                .pattern("#");
    }

    public void offerPearlLanternRecipe(ItemConvertible output, Item input) {
        ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, output, 4)
                .pattern(" P ")
                .pattern("P#P")
                .pattern(" # ")
                .input('P', input)
                .input('#', Items.IRON_INGOT);
    }
}
