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
    public static final Block COMMON_CRATE = register("common_crate", new CrateBlock(AbstractBlock.Settings.copy(Blocks.JUNGLE_PLANKS)), true);
    public static final Block CRATE = register("crate", new CrateBlock(AbstractBlock.Settings.copy(Blocks.OAK_PLANKS)), true);
    public static final Block RARE_CRATE = register("rare_crate", new CrateBlock(AbstractBlock.Settings.copy(Blocks.SPRUCE_PLANKS)), true);

    private static Block register(String id, Block block, boolean registerItem) {
        if (registerItem) {
            registerItem(id, new BlockItem(block, new Item.Settings()));
        }
        return Registry.register(Registries.BLOCK, Identifier.of(FishyFiesta.MOD_ID, id), block);
    }

    private static void registerItem(String id, Item item) {
        Registry.register(Registries.ITEM, Identifier.of(FishyFiesta.MOD_ID, id), item);
    }

    public static void loadBlocks() {
    }
}
