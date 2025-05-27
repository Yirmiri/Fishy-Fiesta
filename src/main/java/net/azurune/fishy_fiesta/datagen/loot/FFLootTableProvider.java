package net.azurune.fishy_fiesta.datagen.loot;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.registry.FFBlocks;
import net.azurune.fishy_fiesta.util.FishyFiestaUtil;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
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

        this.addDrop(FFBlocks.CORALS.get("sun_coral"), block2 -> this.drops(block2, FFBlocks.CORALS.get("dead_sun_coral")));
        this.addDrop(FFBlocks.CORALS.get("hammer_coral"), block2 -> this.drops(block2, FFBlocks.CORALS.get("dead_hammer_coral")));
        this.addDrop(FFBlocks.CORALS.get("leaf_coral"), block2 -> this.drops(block2, FFBlocks.CORALS.get("dead_leaf_coral")));
        this.addDrop(FFBlocks.CORALS.get("flower_coral"), block2 -> this.drops(block2, FFBlocks.CORALS.get("dead_flower_coral")));

        this.addDropWithSilkTouch(FFBlocks.CORALS.get("sun_coral_fan"));
        this.addDropWithSilkTouch(FFBlocks.CORALS.get("hammer_coral_fan"));
        this.addDropWithSilkTouch(FFBlocks.CORALS.get("leaf_coral_fan"));
        this.addDropWithSilkTouch(FFBlocks.CORALS.get("flower_coral_fan"));

        this.addDropWithSilkTouch(FFBlocks.CORALS.get("sun_coral_wall_fan"));
        this.addDropWithSilkTouch(FFBlocks.CORALS.get("hammer_coral_wall_fan"));
        this.addDropWithSilkTouch(FFBlocks.CORALS.get("leaf_coral_wall_fan"));
        this.addDropWithSilkTouch(FFBlocks.CORALS.get("flower_coral_wall_fan"));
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