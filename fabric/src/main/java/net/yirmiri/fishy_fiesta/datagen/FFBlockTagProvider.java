package net.yirmiri.fishy_fiesta.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.DyeColor;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

import java.util.concurrent.CompletableFuture;

public class FFBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public FFBlockTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> future) {
        super(output, future);
    }

    @Override
    protected void addTags(HolderLookup.Provider arg) {
        appendMineableWithPickaxe();
        appendWalls();
        appendReplaceable();
        appendMineableWithShovel();
        appendSand();
        appendMineableWithHoe();
    }

    private void appendMineableWithPickaxe() {
        getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(FFBlocks.BLUEPETRA_STATUE.get())
                .add(FFBlocks.CLAM.get())
                .add(FFBlocks.RIVER_ROCKS.get())

                .add(FFBlocks.SILVER_PEARL_LANTERN.get())
                .add(FFBlocks.MURKY_PEARL_LANTERN.get())
                .add(FFBlocks.ROSE_PEARL_LANTERN.get())
                .add(FFBlocks.SILVER_PEARL_BLOCK.get())
                .add(FFBlocks.MURKY_PEARL_BLOCK.get())
                .add(FFBlocks.ROSE_PEARL_BLOCK.get())

                .add(FFBlocks.COLD_THERMOSLATE_VENT.get())
                .add(FFBlocks.COLD_THERMOSLATE.get())
                .add(FFBlocks.COLD_THERMOSLATE_STAIRS.get())
                .add(FFBlocks.COLD_THERMOSLATE_SLAB.get())
                .add(FFBlocks.COLD_THERMOSLATE_WALL.get())
                
                .add(FFBlocks.COLD_THERMOSLATE_BRICKS.get())
                .add(FFBlocks.COLD_THERMOSLATE_BRICK_STAIRS.get())
                .add(FFBlocks.COLD_THERMOSLATE_BRICK_SLAB.get())
                .add(FFBlocks.COLD_THERMOSLATE_BRICK_WALL.get())

                .add(FFBlocks.WARM_THERMOSLATE_VENT.get())
                .add(FFBlocks.WARM_THERMOSLATE.get())
                .add(FFBlocks.WARM_THERMOSLATE_STAIRS.get())
                .add(FFBlocks.WARM_THERMOSLATE_SLAB.get())
                .add(FFBlocks.WARM_THERMOSLATE_WALL.get())

                .add(FFBlocks.WARM_THERMOSLATE_BRICKS.get())
                .add(FFBlocks.WARM_THERMOSLATE_BRICK_STAIRS.get())
                .add(FFBlocks.WARM_THERMOSLATE_BRICK_SLAB.get())
                .add(FFBlocks.WARM_THERMOSLATE_BRICK_WALL.get())

                .add(FFBlocks.BLUEPETRA.get())
                .add(FFBlocks.BLUEPETRA_STAIRS.get())
                .add(FFBlocks.BLUEPETRA_SLAB.get())
                .add(FFBlocks.BLUEPETRA_WALL.get())

                .add(FFBlocks.POLISHED_BLUEPETRA.get())
                .add(FFBlocks.POLISHED_BLUEPETRA_STAIRS.get())
                .add(FFBlocks.POLISHED_BLUEPETRA_SLAB.get())
                .add(FFBlocks.POLISHED_BLUEPETRA_WALL.get())

                .add(FFBlocks.BLUEPETRA_BRICKS.get())
                .add(FFBlocks.BLUEPETRA_BRICK_STAIRS.get())
                .add(FFBlocks.BLUEPETRA_BRICK_SLAB.get())
                .add(FFBlocks.BLUEPETRA_BRICK_WALL.get())
                .add(FFBlocks.CRACKED_BLUEPETRA_BRICKS.get())

                .add(FFBlocks.MOSSY_SANDSTONE.get())
                .add(FFBlocks.MOSSY_CHISELED_SANDSTONE.get())

                .add(FFBlocks.RED_MOSSY_COBBLESTONE.get())
                .add(FFBlocks.RED_MOSSY_COBBLESTONE_STAIRS.get())
                .add(FFBlocks.RED_MOSSY_COBBLESTONE_SLAB.get())
                .add(FFBlocks.RED_MOSSY_COBBLESTONE_WALL.get())
                .add(FFBlocks.RED_MOSSY_STONE_BRICKS.get())
                .add(FFBlocks.RED_MOSSY_STONE_BRICK_STAIRS.get())
                .add(FFBlocks.RED_MOSSY_STONE_BRICK_SLAB.get())
                .add(FFBlocks.INFESTED_RED_MOSSY_STONE_BRICKS.get())
        ;

        for (DyeColor colors : DyeColor.values()) {
            getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(FFBlocks.getDyedRiverRocks(colors.getId()).get());
        }
    }

    private void appendMineableWithShovel() {
        getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(FFBlocks.DUNE_SAND.get())
                .add(FFBlocks.DUNE_SAND_LAYER.get())
        ;
    }

    private void appendMineableWithHoe() {
        getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_HOE)
                .add(FFBlocks.RED_MOSS_BLOCK.get())
                .add(FFBlocks.RED_MOSS_CARPET.get())
        ;
    }

    private void appendWalls() {
        getOrCreateTagBuilder(BlockTags.WALLS)
                .add(FFBlocks.BLUEPETRA_WALL.get())
                .add(FFBlocks.POLISHED_BLUEPETRA_WALL.get())
                .add(FFBlocks.BLUEPETRA_BRICK_WALL.get())
                .add(FFBlocks.COLD_THERMOSLATE_WALL.get())
                .add(FFBlocks.WARM_THERMOSLATE_WALL.get())
                .add(FFBlocks.COLD_THERMOSLATE_BRICK_WALL.get())
                .add(FFBlocks.WARM_THERMOSLATE_BRICK_WALL.get())
                .add(FFBlocks.RED_MOSSY_COBBLESTONE_WALL.get())
        ;
    }

    private void appendSand() {
        getOrCreateTagBuilder(BlockTags.SAND)
                .add(FFBlocks.DUNE_SAND.get())
        ;
    }

    private void appendReplaceable() {
        getOrCreateTagBuilder(BlockTags.REPLACEABLE)
                .add(FFBlocks.DEAD_SEAGRASS.get())
                .add(FFBlocks.RED_SEAGRASS.get())
                .add(FFBlocks.TALL_RED_SEAGRASS.get())
        ;
    }
}
