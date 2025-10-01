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
    }

    private void addDyedRiverRocks() {
        for (DyeColor colors : DyeColor.values()) {
            dropSelf(FFBlocks.getDyedRiverRocks(colors.getId()).get());
        }
    }
}