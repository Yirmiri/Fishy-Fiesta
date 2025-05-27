package net.azurune.fishy_fiesta.datagen;

import net.azurune.fishy_fiesta.util.FFTags;
import net.azurune.fishy_fiesta.registry.FFBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;

import java.util.concurrent.CompletableFuture;

public class FFBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public FFBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> future) {
        super(output, future);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {
        appendCrates();
        appendPearlBlocks();
        appendAxeMineable();
        appendPickaxeMineable();
        appendCoralBlocks();
        appendCorals();
        appendCoralPlants();
        appendWallCorals();
        appendBeaconBaseBlocks();
        appendWalls();
    }

    public void appendAxeMineable() {
        getOrCreateTagBuilder(BlockTags.AXE_MINEABLE)
                .addTag(FFTags.BlockT.CRATES)
        ;
    }

    public void appendPickaxeMineable() {
        getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE)
                .addTag(FFTags.BlockT.PEARL_BLOCKS)
                .addTag(BlockTags.CORAL_BLOCKS)
                .add(FFBlocks.BLUEPETRA)
                .add(FFBlocks.BLUEPETRA_STAIRS)
                .add(FFBlocks.BLUEPETRA_SLAB)
                .add(FFBlocks.BLUEPETRA_WALL)
                .add(FFBlocks.POLISHED_BLUEPETRA)
                .add(FFBlocks.POLISHED_BLUEPETRA_STAIRS)
                .add(FFBlocks.POLISHED_BLUEPETRA_SLAB)
                .add(FFBlocks.BLUEPETRA_BRICKS)
                .add(FFBlocks.BLUEPETRA_BRICK_STAIRS)
                .add(FFBlocks.BLUEPETRA_BRICK_SLAB)
                .add(FFBlocks.BLUEPETRA_BRICK_WALL)
                .add(FFBlocks.CRACKED_BLUEPETRA_BRICKS)
                .add(FFBlocks.TEPID_TETRITE)
                .add(FFBlocks.TEPID_TETRITE_STAIRS)
                .add(FFBlocks.TEPID_TETRITE_SLAB)
                .add(FFBlocks.TEPID_TETRITE_WALL)
                .add(FFBlocks.SMOOTH_TEPID_TETRITE)
                .add(FFBlocks.SMOOTH_TEPID_TETRITE_STAIRS)
                .add(FFBlocks.SMOOTH_TEPID_TETRITE_SLAB)
                .add(FFBlocks.CLEMENT_TETRITE)
                .add(FFBlocks.CLEMENT_TETRITE_STAIRS)
                .add(FFBlocks.CLEMENT_TETRITE_SLAB)
                .add(FFBlocks.CLEMENT_TETRITE_WALL)
                .add(FFBlocks.SMOOTH_CLEMENT_TETRITE)
                .add(FFBlocks.SMOOTH_CLEMENT_TETRITE_STAIRS)
                .add(FFBlocks.SMOOTH_CLEMENT_TETRITE_SLAB)
                .add(FFBlocks.ALGID_TETRITE)
                .add(FFBlocks.ALGID_TETRITE_STAIRS)
                .add(FFBlocks.ALGID_TETRITE_SLAB)
                .add(FFBlocks.ALGID_TETRITE_WALL)
                .add(FFBlocks.SMOOTH_ALGID_TETRITE)
                .add(FFBlocks.SMOOTH_ALGID_TETRITE_STAIRS)
                .add(FFBlocks.SMOOTH_ALGID_TETRITE_SLAB)
                .add(FFBlocks.MURKY_TETRITE)
                .add(FFBlocks.MURKY_TETRITE_STAIRS)
                .add(FFBlocks.MURKY_TETRITE_SLAB)
                .add(FFBlocks.MURKY_TETRITE_WALL)
                .add(FFBlocks.SMOOTH_MURKY_TETRITE)
                .add(FFBlocks.SMOOTH_MURKY_TETRITE_STAIRS)
                .add(FFBlocks.SMOOTH_MURKY_TETRITE_SLAB)
        ;
    }

    public void appendWalls() {
        getOrCreateTagBuilder(BlockTags.WALLS)
                .add(FFBlocks.BLUEPETRA_WALL)
                .add(FFBlocks.BLUEPETRA_BRICK_WALL)
                .add(FFBlocks.TEPID_TETRITE_WALL)
                .add(FFBlocks.ALGID_TETRITE_WALL)
                .add(FFBlocks.CLEMENT_TETRITE_WALL)
                .add(FFBlocks.MURKY_TETRITE_WALL)
        ;
    }

    public void appendBeaconBaseBlocks() {
        getOrCreateTagBuilder(BlockTags.BEACON_BASE_BLOCKS)
                .addTag(FFTags.BlockT.PEARL_BLOCKS);
    }

    public void appendPearlBlocks() {
        getOrCreateTagBuilder(FFTags.BlockT.PEARL_BLOCKS)
                .add(FFBlocks.SILVER_PEARL_BLOCK)
                .add(FFBlocks.MURKY_PEARL_BLOCK)
                .add(FFBlocks.ROSE_PEARL_BLOCK)
        ;
    }

    public void appendCoralBlocks() {
        getOrCreateTagBuilder(BlockTags.CORAL_BLOCKS)
                .add(FFBlocks.CORALS.get("sun_coral_block"))
                .add(FFBlocks.CORALS.get("hammer_coral_block"))
                .add(FFBlocks.CORALS.get("leaf_coral_block"))
                .add(FFBlocks.CORALS.get("flower_coral_block"))
                .add(FFBlocks.CORALS.get("pillar_coral_block"));
    }

    public void appendCoralPlants() {
        getOrCreateTagBuilder(BlockTags.CORAL_PLANTS)
                .add(FFBlocks.CORALS.get("sun_coral"))
                .add(FFBlocks.CORALS.get("hammer_coral"))
                .add(FFBlocks.CORALS.get("leaf_coral"))
                .add(FFBlocks.CORALS.get("flower_coral"))
                .add(FFBlocks.CORALS.get("pillar_coral"));
    }

    public void appendCorals() {
        getOrCreateTagBuilder(BlockTags.CORALS)
                .add(FFBlocks.CORALS.get("sun_coral_fan"))
                .add(FFBlocks.CORALS.get("hammer_coral_fan"))
                .add(FFBlocks.CORALS.get("leaf_coral_fan"))
                .add(FFBlocks.CORALS.get("flower_coral_fan"))
                .add(FFBlocks.CORALS.get("pillar_coral_fan"));
    }

    public void appendWallCorals() {
        getOrCreateTagBuilder(BlockTags.WALL_CORALS)
                .add(FFBlocks.CORALS.get("sun_coral_wall_fan"))
                .add(FFBlocks.CORALS.get("hammer_coral_wall_fan"))
                .add(FFBlocks.CORALS.get("leaf_coral_wall_fan"))
                .add(FFBlocks.CORALS.get("flower_coral_wall_fan"))
                .add(FFBlocks.CORALS.get("pillar_coral_wall_fan"));
    }

    public void appendCrates() {
        for (String string : FFBlocks.CRATE_TYPES) {
            getOrCreateTagBuilder(FFTags.BlockT.CRATES).add(FFBlocks.FISHING_CRATES.get("mossy_" + string + "_crate"));
            getOrCreateTagBuilder(FFTags.BlockT.CRATES).add(FFBlocks.FISHING_CRATES.get("chained_" + string + "_crate"));
            getOrCreateTagBuilder(FFTags.BlockT.CRATES).add(FFBlocks.CRATES.get(string + "_crate"));
        }
    }
}
