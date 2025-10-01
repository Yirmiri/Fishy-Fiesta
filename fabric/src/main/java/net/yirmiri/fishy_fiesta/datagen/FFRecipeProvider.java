package net.yirmiri.fishy_fiesta.datagen;

import net.azurune.runiclib.RunicLib;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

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
                .save(exporter, ResourceLocation.tryBuild(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.RIVER_ROCKS.get())));

        for (DyeColor colors : DyeColor.values()) {
            createEightDyeRecipe(FFBlocks.getDyedRiverRocks(colors.getId()).get(), FFBlocks.RIVER_ROCKS.get(), DyeItem.byColor(colors).getDyeColor())
                    .unlockedBy(getHasName(FFBlocks.RIVER_ROCKS.get()), has(FFBlocks.RIVER_ROCKS.get()))
                    .save(exporter, ResourceLocation.tryBuild(FishyFiesta.MOD_ID, getSimpleRecipeName(FFBlocks.getDyedRiverRocks(colors.getId()).get()) + "_from_dye"));
        }
    }

    public static ShapedRecipeBuilder createEightDyeRecipe(ItemLike output, ItemLike ingredient, DyeColor color) {
        return ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, output, 8)
                .define('#', ingredient).define('@', DyeItem.byColor(color))
                .pattern("###")
                .pattern("#@#")
                .pattern("###");
    }
}