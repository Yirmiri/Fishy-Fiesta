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

        dropSelf(FFBlocks.COLD_THERMALSLATE.get());
        dropSelf(FFBlocks.COLD_THERMALSLATE_STAIRS.get());
        add(FFBlocks.COLD_THERMALSLATE_SLAB.get(), createSlabItemTable(FFBlocks.COLD_THERMALSLATE_SLAB.get()));
        dropSelf(FFBlocks.COLD_THERMALSLATE_WALL.get());
        dropSelf(FFBlocks.COLD_THERMALSLATE_VENT.get());

        dropSelf(FFBlocks.WARM_THERMALSLATE.get());
        dropSelf(FFBlocks.WARM_THERMALSLATE_STAIRS.get());
        add(FFBlocks.WARM_THERMALSLATE_SLAB.get(), createSlabItemTable(FFBlocks.WARM_THERMALSLATE_SLAB.get()));
        dropSelf(FFBlocks.WARM_THERMALSLATE_WALL.get());
        dropSelf(FFBlocks.WARM_THERMALSLATE_VENT.get());

        add(FFBlocks.DEAD_SEAGRASS.get(), createGrassDrops(FFBlocks.DEAD_SEAGRASS.get()));
    }

    private void addDyedRiverRocks() {
        for (DyeColor colors : DyeColor.values()) {
            dropSelf(FFBlocks.getDyedRiverRocks(colors.getId()).get());
        }
    }
}