package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.block.CrateBlock;
import net.azurune.fishy_fiesta.block.OpenableCrateBlock;
import net.azurune.fishy_fiesta.block.PearlLanternBlock;
import net.azurune.fishy_fiesta.util.FFProperties;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.MapColor;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FFBlocks {
    public static List<String> CRATE_TYPES = new ArrayList<>();
    public static final Map<String, Block> FISHING_CRATES = new HashMap<>();
    public static final Map<String, Block> CRATES = new HashMap<>();
    public static final Map<Block, Block> FISHING_CRATE_TO_CRATE = new HashMap<>();
    //CRATES
    //TODO: Improve names, add custom block sounds
////    Mossy Fishing Crate
//    public static final Block MOSSY_FISHING_CRATE = register("mossy_fishing_crate", new OpenableCrateBlock(FFLootTables.COMMON_CRATE, FFProperties.BlockP.CRATE), true);
////    Fishing Crate
//    public static final Block FISHING_CRATE = register("fishing_crate", new OpenableCrateBlock(FFLootTables.CRATE, FFProperties.BlockP.CRATE), true);
////    Chained Fishing Crate
//    public static final Block CHAINED_FISHING_CRATE = register("chained_fishing_crate", new OpenableCrateBlock(FFLootTables.RARE_CRATE, FFProperties.BlockP.CRATE), new Item.Settings().rarity(Rarity.UNCOMMON));
//    public static final Block CRATE = register("crate", new CrateBlock(FFProperties.BlockP.CRATE), true);

    public static final Block SILVER_PEARL_BLOCK = register("silver_pearl_block", new Block(FFProperties.BlockP.PEARL_BLOCK.mapColor(MapColor.WHITE)), true);
    public static final Block MURKY_PEARL_BLOCK = register("murky_pearl_block", new Block(FFProperties.BlockP.PEARL_BLOCK.mapColor(MapColor.DARK_AQUA)), true);
    public static final Block ROSE_PEARL_BLOCK = register("rose_pearl_block", new Block(FFProperties.BlockP.PEARL_BLOCK.mapColor(MapColor.RAW_IRON_PINK)), true);

    public static final Block SILVER_PEARL_LANTERN = register("silver_pearl_lantern", new PearlLanternBlock(FFProperties.BlockP.PEARL_LANTERN), FFProperties.ItemP.GENERIC_UNCOMMON);
    public static final Block MURKY_PEARL_LANTERN = register("murky_pearl_lantern", new PearlLanternBlock(FFProperties.BlockP.PEARL_LANTERN), FFProperties.ItemP.GENERIC_RARE);
    public static final Block ROSE_PEARL_LANTERN = register("rose_pearl_lantern", new PearlLanternBlock(FFProperties.BlockP.PEARL_LANTERN), FFProperties.ItemP.GENERIC_EPIC);

    public static void registerCrates() {
        CRATE_TYPES.add("oak");
        registerCrateType("oak");
        CRATE_TYPES.add("spruce");
        registerCrateType("spruce");
    }

    public static void registerCrateType(String typeName) {
        CRATES.put(typeName + "_crate", register(typeName + "_crate", new CrateBlock(FFProperties.BlockP.CRATE), true));
        FISHING_CRATES.put("mossy_" + typeName + "_fishing_crate", register("mossy_" + typeName + "_fishing_crate", new OpenableCrateBlock(FFLootTables.COMMON_CRATE, FFProperties.BlockP.CRATE), true));
        FISHING_CRATE_TO_CRATE.put(FISHING_CRATES.get("mossy_" + typeName + "_fishing_crate"), CRATES.get(typeName + "_crate"));
        FISHING_CRATES.put(typeName + "_fishing_crate", register(typeName + "_fishing_crate", new OpenableCrateBlock(FFLootTables.CRATE, FFProperties.BlockP.CRATE), true));
        FISHING_CRATE_TO_CRATE.put(FISHING_CRATES.get(typeName + "_fishing_crate"), CRATES.get(typeName + "_crate"));
        FISHING_CRATES.put("chained_" + typeName + "_fishing_crate", register("chained_" + typeName + "_fishing_crate", new OpenableCrateBlock(FFLootTables.RARE_CRATE, FFProperties.BlockP.CRATE), true));
        FISHING_CRATE_TO_CRATE.put(FISHING_CRATES.get("chained_" + typeName + "_fishing_crate"), CRATES.get(typeName + "_crate"));
    }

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
        registerCrates();
    }
}
