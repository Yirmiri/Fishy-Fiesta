package net.yirmiri.fishy_fiesta.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.DyeColor;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

import java.util.concurrent.CompletableFuture;

public class FFLootTableProvider extends FabricBlockLootTableProvider {
    public FFLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        dropSelf(FFBlocks.RIVER_ROCKS.get());
        addDyedRiverRocks();

        dropSelf(FFBlocks.BLUEPETRA.get());
        dropSelf(FFBlocks.BLUEPETRA_STAIRS.get());
        add(FFBlocks.BLUEPETRA_SLAB.get(), createSlabItemTable(FFBlocks.BLUEPETRA_SLAB.get()));
        dropSelf(FFBlocks.BLUEPETRA_WALL.get());

        dropSelf(FFBlocks.POLISHED_BLUEPETRA.get());
        dropSelf(FFBlocks.POLISHED_BLUEPETRA_STAIRS.get());
        add(FFBlocks.POLISHED_BLUEPETRA_SLAB.get(), createSlabItemTable(FFBlocks.POLISHED_BLUEPETRA_SLAB.get()));
        dropSelf(FFBlocks.POLISHED_BLUEPETRA_WALL.get());

        dropSelf(FFBlocks.BLUEPETRA_BRICKS.get());
        dropSelf(FFBlocks.BLUEPETRA_BRICK_STAIRS.get());
        add(FFBlocks.BLUEPETRA_BRICK_SLAB.get(), createSlabItemTable(FFBlocks.BLUEPETRA_BRICK_SLAB.get()));
        dropSelf(FFBlocks.BLUEPETRA_BRICK_WALL.get());

        dropSelf(FFBlocks.CLAM.get());

        dropSelf(FFBlocks.COLD_THERMOSLATE.get());
        dropSelf(FFBlocks.COLD_THERMOSLATE_STAIRS.get());
        add(FFBlocks.COLD_THERMOSLATE_SLAB.get(), createSlabItemTable(FFBlocks.COLD_THERMOSLATE_SLAB.get()));
        dropSelf(FFBlocks.COLD_THERMOSLATE_WALL.get());
        dropSelf(FFBlocks.COLD_THERMOSLATE_VENT.get());

        dropSelf(FFBlocks.WARM_THERMOSLATE.get());
        dropSelf(FFBlocks.WARM_THERMOSLATE_STAIRS.get());
        add(FFBlocks.WARM_THERMOSLATE_SLAB.get(), createSlabItemTable(FFBlocks.WARM_THERMOSLATE_SLAB.get()));
        dropSelf(FFBlocks.WARM_THERMOSLATE_WALL.get());
        dropSelf(FFBlocks.WARM_THERMOSLATE_VENT.get());

        add(FFBlocks.DEAD_SEAGRASS.get(), createGrassDrops(FFBlocks.DEAD_SEAGRASS.get()));
        dropSelf(FFBlocks.DUNE_SAND.get());
        dropSelf(FFBlocks.MOSSY_SANDSTONE.get());
        dropSelf(FFBlocks.MOSSY_CHISELED_SANDSTONE.get());
        dropSelf(FFBlocks.CRACKED_BLUEPETRA_BRICKS.get());

        dropSelf(FFBlocks.COLD_THERMOSLATE_BRICKS.get());
        dropSelf(FFBlocks.COLD_THERMOSLATE_BRICK_STAIRS.get());
        add(FFBlocks.COLD_THERMOSLATE_BRICK_SLAB.get(), createSlabItemTable(FFBlocks.COLD_THERMOSLATE_BRICK_SLAB.get()));
        dropSelf(FFBlocks.COLD_THERMOSLATE_BRICK_WALL.get());

        dropSelf(FFBlocks.WARM_THERMOSLATE_BRICKS.get());
        dropSelf(FFBlocks.WARM_THERMOSLATE_BRICK_STAIRS.get());
        add(FFBlocks.WARM_THERMOSLATE_BRICK_SLAB.get(), createSlabItemTable(FFBlocks.WARM_THERMOSLATE_BRICK_SLAB.get()));
        dropSelf(FFBlocks.WARM_THERMOSLATE_BRICK_WALL.get());

        dropSelf(FFBlocks.SILVER_PEARL_LANTERN.get());
        dropSelf(FFBlocks.MURKY_PEARL_LANTERN.get());
        dropSelf(FFBlocks.ROSE_PEARL_LANTERN.get());
        dropSelf(FFBlocks.SILVER_PEARL_BLOCK.get());
        dropSelf(FFBlocks.MURKY_PEARL_BLOCK.get());
        dropSelf(FFBlocks.ROSE_PEARL_BLOCK.get());

        dropSelf(FFBlocks.BLUEPETRA_STATUE.get());
        dropWhenSilkTouch(FFBlocks.SILVER_ENAMELED_GLASS.get());
        dropWhenSilkTouch(FFBlocks.MURKY_ENAMELED_GLASS.get());
        dropWhenSilkTouch(FFBlocks.ROSE_ENAMELED_GLASS.get());

        add(FFBlocks.RED_SEAGRASS.get(), createGrassDrops(FFBlocks.RED_SEAGRASS.get()));
        add(FFBlocks.TALL_RED_SEAGRASS.get(), createGrassDrops(FFBlocks.RED_SEAGRASS.get())); //todo

        addNetherVinesDropTable(FFBlocks.RED_KELP.get(), FFBlocks.RED_KELP_PLANT.get());

        dropSelf(FFBlocks.RED_MOSS_BLOCK.get());
        dropSelf(FFBlocks.RED_MOSS_CARPET.get());

        dropSelf(FFBlocks.RED_MOSSY_COBBLESTONE.get());
        dropSelf(FFBlocks.RED_MOSSY_COBBLESTONE_STAIRS.get());
        add(FFBlocks.RED_MOSSY_COBBLESTONE_SLAB.get(), createSlabItemTable(FFBlocks.RED_MOSSY_COBBLESTONE_SLAB.get()));
        dropSelf(FFBlocks.RED_MOSSY_COBBLESTONE_WALL.get());

        dropSelf(FFBlocks.RED_MOSSY_STONE_BRICKS.get());
        dropSelf(FFBlocks.RED_MOSSY_STONE_BRICK_STAIRS.get());
        add(FFBlocks.RED_MOSSY_STONE_BRICK_SLAB.get(), createSlabItemTable(FFBlocks.RED_MOSSY_STONE_BRICK_SLAB.get()));
        add(FFBlocks.INFESTED_RED_MOSSY_STONE_BRICKS.get(), noDrop());
    }

    private void addDyedRiverRocks() {
        for (DyeColor colors : DyeColor.values()) {
            dropSelf(FFBlocks.getDyedRiverRocks(colors.getId()).get());
        }
    }
}