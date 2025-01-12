package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.block.*;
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

    //MISC
    public static final Block PUFFER_BLOCK = register("puffer_block", new PufferBlockBlock(AbstractBlock.Settings.create().nonOpaque().mapColor(MapColor.YELLOW).strength(0.25F, 2F).sounds(FFSounds.PUFFER_BLOCK)), new Item.Settings().rarity(Rarity.EPIC));
    public static final Block NOVAJELLY_BLOCK = register("novajelly_block", new NovajellyBlock(FFProperties.BlockP.NOVAJELLY_BLOCK), true);

    //PEARL
    public static final Block SILVER_PEARL_BLOCK = register("silver_pearl_block", new Block(FFProperties.BlockP.PEARL_BLOCK.mapColor(MapColor.WHITE)), FFProperties.ItemP.GENERIC);
    public static final Block MURKY_PEARL_BLOCK = register("murky_pearl_block", new Block(FFProperties.BlockP.PEARL_BLOCK.mapColor(MapColor.DARK_AQUA)), FFProperties.ItemP.GENERIC_UNCOMMON);
    public static final Block ROSE_PEARL_BLOCK = register("rose_pearl_block", new Block(FFProperties.BlockP.PEARL_BLOCK.mapColor(MapColor.RAW_IRON_PINK)), FFProperties.ItemP.GENERIC_EPIC);

    public static final Block SILVER_PEARL_LANTERN = register("silver_pearl_lantern", new PearlLanternBlock(FFProperties.BlockP.PEARL_LANTERN), FFProperties.ItemP.GENERIC);
    public static final Block MURKY_PEARL_LANTERN = register("murky_pearl_lantern", new PearlLanternBlock(FFProperties.BlockP.PEARL_LANTERN), FFProperties.ItemP.GENERIC_UNCOMMON);
    public static final Block ROSE_PEARL_LANTERN = register("rose_pearl_lantern", new PearlLanternBlock(FFProperties.BlockP.PEARL_LANTERN), FFProperties.ItemP.GENERIC_EPIC);

    //BLUEPETRA
    public static final Block BLUEPETRA = register("bluepetra", new PillarBlock(FFProperties.BlockP.BLUEPETRA), true);
    public static final Block BLUEPETRA_STAIRS = register("bluepetra_stairs", new StairsBlock(BLUEPETRA.getDefaultState(), FFProperties.BlockP.BLUEPETRA), true);
    public static final Block BLUEPETRA_SLAB = register("bluepetra_slab", new SlabBlock(FFProperties.BlockP.BLUEPETRA), true);
    public static final Block BLUEPETRA_WALL = register("bluepetra_wall", new WallBlock(FFProperties.BlockP.BLUEPETRA), true);

    public static final Block POLISHED_BLUEPETRA = register("polished_bluepetra", new Block(FFProperties.BlockP.POLISHED_BLUEPETRA), true);
    public static final Block POLISHED_BLUEPETRA_STAIRS = register("polished_bluepetra_stairs", new StairsBlock(POLISHED_BLUEPETRA.getDefaultState(), FFProperties.BlockP.POLISHED_BLUEPETRA), true);
    public static final Block POLISHED_BLUEPETRA_SLAB = register("polished_bluepetra_slab", new SlabBlock(FFProperties.BlockP.POLISHED_BLUEPETRA), true);

    public static final Block BLUEPETRA_BRICKS = register("bluepetra_bricks", new Block(FFProperties.BlockP.BLUEPETRA_BRICKS), true);
    public static final Block BLUEPETRA_BRICK_STAIRS = register("bluepetra_brick_stairs", new StairsBlock(BLUEPETRA_BRICKS.getDefaultState(), FFProperties.BlockP.BLUEPETRA_BRICKS), true);
    public static final Block BLUEPETRA_BRICK_SLAB = register("bluepetra_brick_slab", new SlabBlock(FFProperties.BlockP.BLUEPETRA_BRICKS), true);
    public static final Block BLUEPETRA_BRICK_WALL = register("bluepetra_brick_wall", new WallBlock(FFProperties.BlockP.BLUEPETRA_BRICKS), true);
    public static final Block CRACKED_BLUEPETRA_BRICKS = register("cracked_bluepetra_bricks", new Block(FFProperties.BlockP.BLUEPETRA_BRICKS), true);

    //TEPID TETRITE
    public static final Block TEPID_TETRITE = register("tepid_tetrite", new PillarBlock(FFProperties.BlockP.TETRITE), true);
    public static final Block TEPID_TETRITE_STAIRS = register("tepid_tetrite_stairs", new StairsBlock(TEPID_TETRITE.getDefaultState(), FFProperties.BlockP.TETRITE), true);
    public static final Block TEPID_TETRITE_SLAB = register("tepid_tetrite_slab", new SlabBlock(FFProperties.BlockP.TETRITE), true);
    public static final Block TEPID_TETRITE_WALL = register("tepid_tetrite_wall", new WallBlock(FFProperties.BlockP.TETRITE), true);

    public static final Block SMOOTH_TEPID_TETRITE = register("smooth_tepid_tetrite", new Block(FFProperties.BlockP.TETRITE), true);
    public static final Block SMOOTH_TEPID_TETRITE_STAIRS = register("smooth_tepid_tetrite_stairs", new StairsBlock(SMOOTH_TEPID_TETRITE.getDefaultState(), FFProperties.BlockP.BLUEPETRA), true);
    public static final Block SMOOTH_TEPID_TETRITE_SLAB = register("smooth_tepid_tetrite_slab", new SlabBlock(FFProperties.BlockP.TETRITE), true);

    //CLEMENT TETRITE
    public static final Block CLEMENT_TETRITE = register("clement_tetrite", new PillarBlock(FFProperties.BlockP.TETRITE), true);
    public static final Block CLEMENT_TETRITE_STAIRS = register("clement_tetrite_stairs", new StairsBlock(CLEMENT_TETRITE.getDefaultState(), FFProperties.BlockP.TETRITE), true);
    public static final Block CLEMENT_TETRITE_SLAB = register("clement_tetrite_slab", new SlabBlock(FFProperties.BlockP.TETRITE), true);
    public static final Block CLEMENT_TETRITE_WALL = register("clement_tetrite_wall", new WallBlock(FFProperties.BlockP.TETRITE), true);

    public static final Block SMOOTH_CLEMENT_TETRITE = register("smooth_clement_tetrite", new Block(FFProperties.BlockP.TETRITE), true);
    public static final Block SMOOTH_CLEMENT_TETRITE_STAIRS = register("smooth_clement_tetrite_stairs", new StairsBlock(SMOOTH_CLEMENT_TETRITE.getDefaultState(), FFProperties.BlockP.BLUEPETRA), true);
    public static final Block SMOOTH_CLEMENT_TETRITE_SLAB = register("smooth_clement_tetrite_slab", new SlabBlock(FFProperties.BlockP.TETRITE), true);

    //ALGID TETRITE
    public static final Block ALGID_TETRITE = register("algid_tetrite", new PillarBlock(FFProperties.BlockP.TETRITE), true);
    public static final Block ALGID_TETRITE_STAIRS = register("algid_tetrite_stairs", new StairsBlock(ALGID_TETRITE.getDefaultState(), FFProperties.BlockP.TETRITE), true);
    public static final Block ALGID_TETRITE_SLAB = register("algid_tetrite_slab", new SlabBlock(FFProperties.BlockP.TETRITE), true);
    public static final Block ALGID_TETRITE_WALL = register("algid_tetrite_wall", new WallBlock(FFProperties.BlockP.TETRITE), true);

    public static final Block SMOOTH_ALGID_TETRITE = register("smooth_algid_tetrite", new Block(FFProperties.BlockP.TETRITE), true);
    public static final Block SMOOTH_ALGID_TETRITE_STAIRS = register("smooth_algid_tetrite_stairs", new StairsBlock(SMOOTH_ALGID_TETRITE.getDefaultState(), FFProperties.BlockP.BLUEPETRA), true);
    public static final Block SMOOTH_ALGID_TETRITE_SLAB = register("smooth_algid_tetrite_slab", new SlabBlock(FFProperties.BlockP.TETRITE), true);

    //MURKY TETRITE
    public static final Block MURKY_TETRITE = register("murky_tetrite", new PillarBlock(FFProperties.BlockP.TETRITE), true);
    public static final Block MURKY_TETRITE_STAIRS = register("murky_tetrite_stairs", new StairsBlock(MURKY_TETRITE.getDefaultState(), FFProperties.BlockP.TETRITE), true);
    public static final Block MURKY_TETRITE_SLAB = register("murky_tetrite_slab", new SlabBlock(FFProperties.BlockP.TETRITE), true);
    public static final Block MURKY_TETRITE_WALL = register("murky_tetrite_wall", new WallBlock(FFProperties.BlockP.TETRITE), true);

    public static final Block SMOOTH_MURKY_TETRITE = register("smooth_murky_tetrite", new Block(FFProperties.BlockP.TETRITE), true);
    public static final Block SMOOTH_MURKY_TETRITE_STAIRS = register("smooth_murky_tetrite_stairs", new StairsBlock(SMOOTH_MURKY_TETRITE.getDefaultState(), FFProperties.BlockP.BLUEPETRA), true);
    public static final Block SMOOTH_MURKY_TETRITE_SLAB = register("smooth_murky_tetrite_slab", new SlabBlock(FFProperties.BlockP.TETRITE), true);

    public static void registerMiscBlocks() {
        CRATE_TYPES.add("oak");
        registerCrateType("oak");
        CRATE_TYPES.add("spruce");
        registerCrateType("spruce");
        CRATE_TYPES.add("birch");
        registerCrateType("birch");
        CRATE_TYPES.add("jungle");
        registerCrateType("jungle");
        CRATE_TYPES.add("acacia");
        registerCrateType("acacia");
        CRATE_TYPES.add("dark_oak");
        registerCrateType("dark_oak");
        CRATE_TYPES.add("mangrove");
        registerCrateType("mangrove");
        CRATE_TYPES.add("cherry");
        registerCrateType("cherry");

        registerCoralType("sun", MapColor.ORANGE);
        registerCoralType("hammer", MapColor.DIAMOND_BLUE);
        registerCoralType("leaf", MapColor.LIME);
        registerCoralType("flower", MapColor.DULL_RED);
        registerCoralType("pillar", MapColor.PURPLE);
    }

    public static void registerCoralType(String typeId, MapColor color) {
        CORALS.put("dead_" + typeId + "_coral_block", register("dead_" + typeId + "_coral_block", new Block(AbstractBlock.Settings.copy(Blocks.DEAD_FIRE_CORAL_BLOCK)), true));
        CORALS.put(typeId + "_coral_block", register(typeId + "_coral_block", new CoralBlockBlock(CORALS.get("dead_" + typeId + "_coral_block"), AbstractBlock.Settings.copy(Blocks.FIRE_CORAL_BLOCK).mapColor(color)), true));

        CORALS.put("dead_" + typeId + "_coral", register("dead_" + typeId + "_coral", new DeadCoralBlock(AbstractBlock.Settings.copy(Blocks.DEAD_FIRE_CORAL).mapColor(color)), true));
        CORALS.put(typeId + "_coral", register(typeId + "_coral", new CoralBlock(CORALS.get("dead_" + typeId + "_coral"), AbstractBlock.Settings.copy(Blocks.FIRE_CORAL).mapColor(color)), true));

        CORALS.put("dead_" + typeId + "_coral_fan", register("dead_" + typeId + "_coral_fan", new DeadCoralFanBlock(AbstractBlock.Settings.copy(Blocks.DEAD_FIRE_CORAL_FAN).mapColor(color)), false));
        CORALS.put(typeId + "_coral_fan", register(typeId + "_coral_fan", new CoralFanBlock(CORALS.get("dead_" + typeId + "_coral_fan"), AbstractBlock.Settings.copy(Blocks.FIRE_CORAL_FAN).mapColor(color)), false));

        CORALS.put("dead_" + typeId + "_coral_wall_fan", register("dead_" + typeId + "_coral_wall_fan", new DeadCoralWallFanBlock(AbstractBlock.Settings.copy(Blocks.DEAD_FIRE_CORAL_WALL_FAN).mapColor(color)), false));
        CORALS.put(typeId + "_coral_wall_fan", register(typeId + "_coral_wall_fan", new CoralWallFanBlock(CORALS.get("dead_" + typeId + "_coral_wall_fan"), AbstractBlock.Settings.copy(Blocks.FIRE_CORAL_WALL_FAN).mapColor(color)), false));

        FFItems.CORAL_ITEMS.put("dead_" + typeId + "_coral_fan", FFItems.register("dead_" + typeId + "_coral_wall_fan", new VerticallyAttachableBlockItem(CORALS.get("dead_" + typeId + "_coral_fan"), CORALS.get("dead_" + typeId + "_coral_wall_fan"), new Item.Settings(), Direction.DOWN)));
        FFItems.CORAL_ITEMS.put(typeId + "_coral_fan", FFItems.register(typeId + "_coral_wall_fan", new VerticallyAttachableBlockItem(CORALS.get(typeId + "_coral_fan"), CORALS.get(typeId + "_coral_wall_fan"), new Item.Settings(), Direction.DOWN)));
    }

    public static void registerCrateType(String typeId) { //TODO: Add custom block sounds
        CRATES.put(typeId + "_crate", register(typeId + "_crate", new CrateBlock(FFProperties.BlockP.CRATE), true));
        FISHING_CRATES.put("mossy_" + typeId + "_crate", register("mossy_" + typeId + "_crate", new OpenableCrateBlock(FFLootTables.COMMON_CRATE, FFProperties.BlockP.CRATE), true));
        FISHING_CRATE_TO_CRATE.put(FISHING_CRATES.get("mossy_" + typeId + "_crate"), CRATES.get(typeId + "_crate"));
        FISHING_CRATES.put("chained_" + typeId + "_crate", register("chained_" + typeId + "_crate", new OpenableCrateBlock(FFLootTables.RARE_CRATE, FFProperties.BlockP.CRATE), true));
        FISHING_CRATE_TO_CRATE.put(FISHING_CRATES.get("chained_" + typeId + "_crate"), CRATES.get(typeId + "_crate"));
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
