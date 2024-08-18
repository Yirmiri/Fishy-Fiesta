package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.block.CrateBlock;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class FFBlocks {
//    TODO: Change crate names
//    TODO: Add custom block sounds for crates
    public static final Block COMMON_CRATE = registerBlock("common_crate", new CrateBlock(AbstractBlock.Settings.copy(Blocks.JUNGLE_PLANKS)));
    public static final Block CRATE = registerBlock("crate", new CrateBlock(AbstractBlock.Settings.copy(Blocks.OAK_PLANKS)));
    public static final Block RARE_CRATE = registerBlock("rare_crate", new CrateBlock(AbstractBlock.Settings.copy(Blocks.SPRUCE_PLANKS)));
    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, new BlockItem(block, new Item.Settings()));
        return Registry.register(Registries.BLOCK, Identifier.of(FishyFiesta.MOD_ID, name), block);
    }
    private static Block registerBlockNoItem(String name, Block block) {
        return Registry.register(Registries.BLOCK, Identifier.of(FishyFiesta.MOD_ID, name), block);
    }

    private static void registerBlockItem(String name, Item item) {
        Registry.register(Registries.ITEM, Identifier.of(FishyFiesta.MOD_ID, name), item);
    }

    public static void loadBlocks() {
    }
}
