package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.block.CrateBlock;
import net.azurune.fishy_fiesta.block.MiscCrateBlock;
import net.azurune.fishy_fiesta.util.FFProperties;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class FFBlocks {
    //CRATES
    //TODO: Improve names, add custom block sounds
    public static final Block COMMON_CRATE = register("common_crate", new MiscCrateBlock(FFProperties.BlockP.CRATE), true);
    public static final Block CRATE = register("crate", new CrateBlock(FFProperties.BlockP.CRATE), true);
    public static final Block RARE_CRATE = register("rare_crate", new MiscCrateBlock(FFProperties.BlockP.CRATE), true);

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
