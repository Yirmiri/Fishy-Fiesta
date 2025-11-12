package net.yirmiri.fishy_fiesta.common.util;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.yirmiri.fishy_fiesta.common.block.PearlLanternBlock;
import net.yirmiri.fishy_fiesta.core.registry.FFSoundTypes;

public class FFProperties {
    public static class BlockP {
        //MISC
        public static final BlockBehaviour.Properties CLAM = BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(6F, 12F).sound(SoundType.DRIPSTONE_BLOCK);
        public static final BlockBehaviour.Properties PEARL_BLOCK = BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_BLOCK);
        public static final BlockBehaviour.Properties PEARL_LANTERN = BlockBehaviour.Properties.of().mapColor(MapColor.METAL).forceSolidOn().requiresCorrectToolForDrops().strength(3.5F).sound(SoundType.LANTERN).noOcclusion().pushReaction(PushReaction.DESTROY).lightLevel(PearlLanternBlock.STATE_TO_LUMINANCE);
        public static final BlockBehaviour.Properties DEAD_SEAGRASS = BlockBehaviour.Properties.ofFullCopy(Blocks.SEAGRASS).sound(SoundType.GRASS);
        public static final BlockBehaviour.Properties DUNE_SAND = BlockBehaviour.Properties.ofFullCopy(Blocks.SAND);
        public static final BlockBehaviour.Properties DUNE_SAND_LAYER = BlockBehaviour.Properties.ofFullCopy(Blocks.SNOW).mapColor(MapColor.SAND).sound(SoundType.SAND);
        public static final BlockBehaviour.Properties SANDSTONE = BlockBehaviour.Properties.ofFullCopy(Blocks.SANDSTONE);
        public static final BlockBehaviour.Properties ENAMELED_GLASS = BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(0.6F);
        public static final BlockBehaviour.Properties MOSSY_COBBLESTONE = BlockBehaviour.Properties.ofFullCopy(Blocks.MOSSY_COBBLESTONE);
        public static final BlockBehaviour.Properties MOSSY_STONE_BRICKS = BlockBehaviour.Properties.ofFullCopy(Blocks.MOSSY_STONE_BRICKS);
        public static final BlockBehaviour.Properties INFESTED_MOSSY_STONE_BRICKS = BlockBehaviour.Properties.ofFullCopy(Blocks.INFESTED_MOSSY_STONE_BRICKS);

        //NATURAL
        public static final BlockBehaviour.Properties SEAGRASS = BlockBehaviour.Properties.ofFullCopy(Blocks.SEAGRASS);
        public static final BlockBehaviour.Properties TALL_SEAGRASS = BlockBehaviour.Properties.ofFullCopy(Blocks.TALL_SEAGRASS);
        public static final BlockBehaviour.Properties KELP = BlockBehaviour.Properties.ofFullCopy(Blocks.KELP);
        public static final BlockBehaviour.Properties KELP_PLANT = BlockBehaviour.Properties.ofFullCopy(Blocks.KELP_PLANT);
        public static final BlockBehaviour.Properties MOSS_BLOCK = BlockBehaviour.Properties.ofFullCopy(Blocks.MOSS_BLOCK);
        public static final BlockBehaviour.Properties MOSS_CARPET = BlockBehaviour.Properties.ofFullCopy(Blocks.MOSS_CARPET).noOcclusion();

        //STONES
        public static final BlockBehaviour.Properties RIVER_ROCKS = BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(0.4F).sound(FFSoundTypes.SOFT_ROCK);
        public static final BlockBehaviour.Properties THERMOSLATE = BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE);
        public static final BlockBehaviour.Properties THERMOSLATE_BRICKS = BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE);

        public static final BlockBehaviour.Properties BLUEPETRA = BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).sound(SoundType.DEEPSLATE);
        public static final BlockBehaviour.Properties POLISHED_BLUEPETRA = BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).sound(SoundType.POLISHED_DEEPSLATE);
        public static final BlockBehaviour.Properties BLUEPETRA_BRICKS = BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).sound(SoundType.DEEPSLATE_BRICKS);
    }

    public static class ItemP {
        //MISC
        public static final Item.Properties GENERIC = new Item.Properties();
        public static final Item.Properties GENERIC_UNSTACKABLE = new Item.Properties().stacksTo(1);
        public static final Item.Properties UNCOMMON = new Item.Properties().rarity(Rarity.UNCOMMON);
        public static final Item.Properties UNCOMMON_UNSTACKABLE = new Item.Properties().rarity(Rarity.UNCOMMON).stacksTo(1);
        public static final Item.Properties RARE = new Item.Properties().rarity(Rarity.RARE);
        public static final Item.Properties RARE_UNSTACKABLE = new Item.Properties().rarity(Rarity.RARE).stacksTo(1);
        public static final Item.Properties EPIC = new Item.Properties().rarity(Rarity.EPIC);
        public static final Item.Properties EPIC_UNSTACKABLE = new Item.Properties().rarity(Rarity.EPIC).stacksTo(1);

        //FISH
        public static final Item.Properties MACKEREL = new Item.Properties().food(FoodP.MACKEREL);
        public static final Item.Properties COOKED_MACKEREL = new Item.Properties().food(FoodP.COOKED_MACKEREL);
        public static final Item.Properties SACABAMBASPIS = new Item.Properties().food(FoodP.SACABAMBASPIS);
        public static final Item.Properties GOLDFISH = new Item.Properties().food(FoodP.GOLDFISH);
    }

    public static class FoodP {
        //FISH
        public static final FoodProperties MACKEREL = new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).build();
        public static final FoodProperties COOKED_MACKEREL = new FoodProperties.Builder().nutrition(5).saturationModifier(0.6F).build();
        public static final FoodProperties SACABAMBASPIS = new FoodProperties.Builder().nutrition(3).saturationModifier(0.3F).build();
        public static final FoodProperties GOLDFISH = new FoodProperties.Builder().nutrition(5).saturationModifier(0.4F).build();
    }
}
