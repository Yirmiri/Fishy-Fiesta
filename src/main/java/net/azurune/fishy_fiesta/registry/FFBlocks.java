package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.block.CrateBlock;
import net.azurune.fishy_fiesta.block.OpenableCrateBlock;
import net.azurune.fishy_fiesta.block.PearlLanternBlock;
import net.azurune.fishy_fiesta.block.PufferBlockBlock;
import net.azurune.fishy_fiesta.util.FFProperties;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.VerticallyAttachableBlockItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import net.minecraft.util.math.Direction;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FFBlocks {
    public static List<String> CRATE_TYPES = new ArrayList<>();
    public static final Map<String, Block> FISHING_CRATES = new HashMap<>();
    public static final Map<String, Block> CRATES = new HashMap<>();
    public static final Map<Block, Block> FISHING_CRATE_TO_CRATE = new HashMap<>();

    public static final Map<String, Block> CORALS = new HashMap<>();

//    PUFFER BLOCKS
    public static final Block PUFFER_BLOCK = register("puffer_block", new PufferBlockBlock(AbstractBlock.Settings.create().nonOpaque().mapColor(MapColor.YELLOW).strength(0.25F, 2F).sounds(FFSounds.PUFFER_BLOCK)), new Item.Settings().rarity(Rarity.EPIC));


    //CRATES
    //TODO: Improve names, add custom block sounds
////    Mossy Fishing Crate
//    public static final Block MOSSY_FISHING_CRATE = register("mossy_fishing_crate", new OpenableCrateBlock(FFLootTables.COMMON_CRATE, FFProperties.BlockP.CRATE), true);
////    Fishing Crate
//    public static final Block FISHING_CRATE = register("fishing_crate", new OpenableCrateBlock(FFLootTables.CRATE, FFProperties.BlockP.CRATE), true);
////    Chained Fishing Crate
//    public static final Block CHAINED_FISHING_CRATE = register("chained_fishing_crate", new OpenableCrateBlock(FFLootTables.RARE_CRATE, FFProperties.BlockP.CRATE), new Item.Settings().rarity(Rarity.UNCOMMON));
//    public static final Block CRATE = register("crate", new CrateBlock(FFProperties.BlockP.CRATE), true);

    public static final Block SILVER_PEARL_BLOCK = register("silver_pearl_block", new Block(FFProperties.BlockP.PEARL_BLOCK.mapColor(MapColor.WHITE)), FFProperties.ItemP.GENERIC);
    public static final Block MURKY_PEARL_BLOCK = register("murky_pearl_block", new Block(FFProperties.BlockP.PEARL_BLOCK.mapColor(MapColor.DARK_AQUA)), FFProperties.ItemP.GENERIC_UNCOMMON);
    public static final Block ROSE_PEARL_BLOCK = register("rose_pearl_block", new Block(FFProperties.BlockP.PEARL_BLOCK.mapColor(MapColor.RAW_IRON_PINK)), FFProperties.ItemP.GENERIC_EPIC);

    public static final Block SILVER_PEARL_LANTERN = register("silver_pearl_lantern", new PearlLanternBlock(FFProperties.BlockP.PEARL_LANTERN), FFProperties.ItemP.GENERIC);
    public static final Block MURKY_PEARL_LANTERN = register("murky_pearl_lantern", new PearlLanternBlock(FFProperties.BlockP.PEARL_LANTERN), FFProperties.ItemP.GENERIC_UNCOMMON);
    public static final Block ROSE_PEARL_LANTERN = register("rose_pearl_lantern", new PearlLanternBlock(FFProperties.BlockP.PEARL_LANTERN), FFProperties.ItemP.GENERIC_EPIC);

    public static void registerMiscBlocks() {
        CRATE_TYPES.add("oak");
        registerCrateType("oak");
        CRATE_TYPES.add("spruce");
        registerCrateType("spruce");

        registerCoralType("sun", MapColor.ORANGE);
        registerCoralType("hammer", MapColor.DIAMOND_BLUE);
    }

    public static void registerCoralType(String typeName, MapColor color) {
        CORALS.put("dead_" + typeName + "_coral_block", register("dead_" + typeName + "_coral_block", new Block(AbstractBlock.Settings.copy(Blocks.DEAD_FIRE_CORAL_BLOCK)), true));
        CORALS.put(typeName + "_coral_block", register(typeName + "_coral_block", new CoralBlockBlock(CORALS.get("dead_" + typeName + "_coral_block"), AbstractBlock.Settings.copy(Blocks.FIRE_CORAL_BLOCK).mapColor(color)), true));

        CORALS.put("dead_" + typeName + "_coral", register("dead_" + typeName + "_coral", new DeadCoralBlock(AbstractBlock.Settings.copy(Blocks.DEAD_FIRE_CORAL).mapColor(color)), true));
        CORALS.put(typeName + "_coral", register(typeName + "_coral", new CoralBlock(CORALS.get("dead_" + typeName + "_coral"), AbstractBlock.Settings.copy(Blocks.FIRE_CORAL).mapColor(color)), true));

        CORALS.put("dead_" + typeName + "_coral_fan", register("dead_" + typeName + "_coral_fan", new DeadCoralFanBlock(AbstractBlock.Settings.copy(Blocks.DEAD_FIRE_CORAL_FAN).mapColor(color)), false));
        CORALS.put(typeName + "_coral_fan", register(typeName + "_coral_fan", new CoralFanBlock(CORALS.get("dead_" + typeName + "_coral_fan"), AbstractBlock.Settings.copy(Blocks.FIRE_CORAL_FAN).mapColor(color)), false));

        CORALS.put("dead_" + typeName + "_coral_wall_fan", register("dead_" + typeName + "_coral_wall_fan", new DeadCoralWallFanBlock(AbstractBlock.Settings.copy(Blocks.DEAD_FIRE_CORAL_WALL_FAN).mapColor(color)), false));
        CORALS.put(typeName + "_coral_wall_fan", register(typeName + "_coral_wall_fan", new CoralWallFanBlock(CORALS.get("dead_" + typeName + "_coral_wall_fan"), AbstractBlock.Settings.copy(Blocks.FIRE_CORAL_WALL_FAN).mapColor(color)), false));

        FFItems.CORAL_ITEMS.put("dead_" + typeName + "_coral_fan", FFItems.register("dead_" + typeName + "_coral_wall_fan", new VerticallyAttachableBlockItem(CORALS.get("dead_" + typeName + "_coral_fan"), CORALS.get("dead_" + typeName + "_coral_wall_fan"), new Item.Settings(), Direction.DOWN)));
        FFItems.CORAL_ITEMS.put(typeName + "_coral_fan", FFItems.register(typeName + "_coral_wall_fan", new VerticallyAttachableBlockItem(CORALS.get(typeName + "_coral_fan"), CORALS.get(typeName + "_coral_wall_fan"), new Item.Settings(), Direction.DOWN)));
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
        registerMiscBlocks();
    }
}
