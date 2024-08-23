package net.azurune.fishy_fiesta.util;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.Item;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Rarity;

public class FFProperties {
    public static class BlockP {
        //MISC
        public static final Block.Settings CRATE = AbstractBlock.Settings.copy(Blocks.OAK_PLANKS).sounds(BlockSoundGroup.WOOD);

        public static final AbstractBlock.Settings PEARL_BLOCK = AbstractBlock.Settings.copy(Blocks.DIAMOND_BLOCK);
        public static final AbstractBlock.Settings PEARL_LANTERN = AbstractBlock.Settings.copy(Blocks.LANTERN);
    }

    public static class ItemP {
        //GENERIC
        public static final Item.Settings GENERIC = new Item.Settings();
        public static final Item.Settings GENERIC_UNCOMMON = new Item.Settings().rarity(Rarity.UNCOMMON);
        public static final Item.Settings GENERIC_RARE = new Item.Settings().rarity(Rarity.RARE);
        public static final Item.Settings GENERIC_EPIC = new Item.Settings().rarity(Rarity.EPIC);

        //FISH
        public static final Item.Settings MACKEREL = new Item.Settings().food(FFFoods.MACKEREL);
        public static final Item.Settings COOKED_MACKEREL = new Item.Settings().food(FFFoods.COOKED_MACKEREL);

    }
}
