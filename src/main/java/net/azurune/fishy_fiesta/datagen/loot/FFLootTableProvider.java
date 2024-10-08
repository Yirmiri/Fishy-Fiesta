package net.azurune.fishy_fiesta.datagen.loot;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.util.FishyFiestaUtil;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.loot.LootTable;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;

public class FFLootTableProvider extends FabricBlockLootTableProvider {
    public static final ArrayList<Block> usedBlocks = new ArrayList<>();
    public FFLootTableProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> lookup) {
        super(output, lookup);
    }

    @Override
    public void addDrop(Block block, LootTable.Builder lootTable) {
//        TODO: add silk touch for coral blocks
        if (usedBlocks.contains(block)) {
            return;
        }

        super.addDrop(block, lootTable);
        usedBlocks.add(block);
    }

    @Override
    public void generate() {
        for (Identifier id : FishyFiestaUtil.allBlockIdsInNamespace(FishyFiesta.MOD_ID)) {
            Block block = Registries.BLOCK.get(id);
            if (usedBlocks.contains(block)) { continue; }
            this.addDrop(block);
        }
    }
}