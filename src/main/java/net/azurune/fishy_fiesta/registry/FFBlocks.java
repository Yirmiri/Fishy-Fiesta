package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.block.CrateBlock;
import net.azurune.fishy_fiesta.block.OpenableCrateBlock;
import net.azurune.fishy_fiesta.util.FFProperties;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class FFBlocks {
    //CRATES
    //TODO: Improve names, add custom block sounds
//    Mossy Fishing Crate
    public static final Block MOSSY_FISHING_CRATE = register("mossy_fishing_crate", new OpenableCrateBlock(FFLootTables.COMMON_CRATE, FFProperties.BlockP.CRATE), true);
//    Fishing Crate
    public static final Block FISHING_CRATE = register("fishing_crate", new OpenableCrateBlock(FFLootTables.COMMON_CRATE, FFProperties.BlockP.CRATE), true);
//    Chained Fishing Crate
    public static final Block CHAINED_FISHING_CRATE = register("chained_fishing_crate", new OpenableCrateBlock(FFLootTables.COMMON_CRATE, FFProperties.BlockP.CRATE), new Item.Settings().rarity(Rarity.UNCOMMON));
    public static final Block CRATE = register("crate", new CrateBlock(FFProperties.BlockP.CRATE), true);

    private static Block register(String id, Block block, boolean registerItem) {
        if (registerItem) {
            registerItem(id, new BlockItem(block, new Item.Settings()));
        }
        return Registry.register(Registries.BLOCK, Identifier.of(FishyFiesta.MOD_ID, id), block);
    }
    private static Block register(String id, Block block, Item.Settings itemSettings) {
        registerItem(id, new BlockItem(block, itemSettings));
        return Registry.register(Registries.BLOCK, Identifier.of(FishyFiesta.MOD_ID, id), block);
    }

    private static void registerItem(String id, Item item) {
        Registry.register(Registries.ITEM, Identifier.of(FishyFiesta.MOD_ID, id), item);
    }

    public static void loadBlocks() {
    }
}
