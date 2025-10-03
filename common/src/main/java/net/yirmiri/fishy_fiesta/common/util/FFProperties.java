package net.yirmiri.fishy_fiesta.common.util;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.yirmiri.fishy_fiesta.core.registry.FFSoundTypes;

public class FFProperties {
    public static class BlockP {
        //STONES
        public static final BlockBehaviour.Properties RIVER_ROCKS = BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(0.4F).sound(FFSoundTypes.SOFT_ROCK);
        public static final BlockBehaviour.Properties BLUEPETRA = BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).sound(SoundType.DEEPSLATE);
        public static final BlockBehaviour.Properties POLISHED_BLUEPETRA = BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).sound(SoundType.POLISHED_DEEPSLATE);
        public static final BlockBehaviour.Properties BLUEPETRA_BRICKS = BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).sound(SoundType.DEEPSLATE_BRICKS);
    }

    public static class ItemP {
        //MISC
        public static final Item.Properties GENERIC = new Item.Properties();
        public static final Item.Properties GENERIC_UNSTACKABLE = new Item.Properties().stacksTo(1);
    }

    public static class FoodP {

    }
}
