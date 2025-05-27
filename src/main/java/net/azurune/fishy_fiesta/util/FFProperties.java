package net.azurune.fishy_fiesta.util;

import net.azurune.fishy_fiesta.FFConfig;
import net.azurune.fishy_fiesta.block.PearlLanternBlock;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.MapColor;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.Item;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.util.Rarity;

public class FFProperties {
    public static class BlockP {
        //STATES
        public static final BooleanProperty LAVALOGGED = BooleanProperty.of("lavalogged");

        //MISC
        public static final AbstractBlock.Settings CRATE = AbstractBlock.Settings.copy(Blocks.OAK_PLANKS).sounds(BlockSoundGroup.WOOD);
        public static final AbstractBlock.Settings NOVAJELLY_BLOCK = AbstractBlock.Settings.copy(Blocks.SLIME_BLOCK).mapColor(MapColor.BLACK).emissiveLighting((state, world, pos) -> true).luminance(s -> 10).nonOpaque().blockVision(Blocks::never);

        public static final AbstractBlock.Settings PEARL_BLOCK = AbstractBlock.Settings.copy(Blocks.DIAMOND_BLOCK);
        public static final AbstractBlock.Settings PEARL_LANTERN = AbstractBlock.Settings.create().mapColor(MapColor.IRON_GRAY).solid().requiresTool().strength(3.5F).sounds(BlockSoundGroup.LANTERN).nonOpaque().pistonBehavior(PistonBehavior.DESTROY).luminance(PearlLanternBlock.STATE_TO_LUMINANCE);

        //BLUEPETRA
        public static final AbstractBlock.Settings BLUEPETRA = AbstractBlock.Settings.copy(Blocks.COBBLESTONE).mapColor(MapColor.DEEPSLATE_GRAY).sounds(BlockSoundGroup.DEEPSLATE);
        public static final AbstractBlock.Settings BLUEPETRA_BRICKS = AbstractBlock.Settings.copy(Blocks.COBBLESTONE).mapColor(MapColor.DEEPSLATE_GRAY).sounds(BlockSoundGroup.DEEPSLATE_BRICKS);
        public static final AbstractBlock.Settings POLISHED_BLUEPETRA = AbstractBlock.Settings.copy(Blocks.COBBLESTONE).mapColor(MapColor.DEEPSLATE_GRAY).sounds(BlockSoundGroup.POLISHED_DEEPSLATE);

        //TETRITE
        public static final AbstractBlock.Settings TETRITE = AbstractBlock.Settings.copy(Blocks.COBBLED_DEEPSLATE);
    }

    public static class ItemP {
        public static int SHRIMP_SIZE = FFConfig.HIGH_SHRIMP_STACKS.get() ? 96 : 64;

        //GENERIC
        public static final Item.Settings GENERIC = new Item.Settings();
        public static final Item.Settings GENERIC_UNCOMMON = new Item.Settings().rarity(Rarity.UNCOMMON);
        public static final Item.Settings GENERIC_RARE = new Item.Settings().rarity(Rarity.RARE);
        public static final Item.Settings GENERIC_EPIC = new Item.Settings().rarity(Rarity.EPIC);
        public static final Item.Settings NETHERITE_FISHING_ROD = new Item.Settings().maxCount(1).fireproof().maxDamage(128);
        public static final Item.Settings UNSTACKABLE = new Item.Settings().maxCount(1);
        public static final Item.Settings UNSTACKABLE_UNCOMMON = new Item.Settings().maxCount(1).rarity(Rarity.UNCOMMON);
        public static final Item.Settings QUARTER_COUNT = new Item.Settings().maxCount(16);

        //MISC
        public static final Item.Settings JELLYPUNCH = new Item.Settings().maxCount(4).food(FFFoods.JELLYPUNCH);
        public static final Item.Settings MESSAGE_IN_A_BOTTLE = new Item.Settings().rarity(Rarity.UNCOMMON).food(FFFoods.NOTHING);

        //FISH
        public static final Item.Settings MACKEREL = new Item.Settings().food(FFFoods.MACKEREL);
        public static final Item.Settings COOKED_MACKEREL = new Item.Settings().food(FFFoods.COOKED_MACKEREL);

        public static final Item.Settings JUNE_SUCKER = new Item.Settings().food(FFFoods.JUNE_SUCKER);
        public static final Item.Settings COOKED_JUNE_SUCKER = new Item.Settings().food(FFFoods.COOKED_JUNE_SUCKER);

        public static final Item.Settings SHRIMP = new Item.Settings().food(FFFoods.SHRIMP).maxCount(SHRIMP_SIZE);
        public static final Item.Settings FRIED_SHRIMP = new Item.Settings().food(FFFoods.FRIED_SHRIMP).maxCount(SHRIMP_SIZE);

        public static final Item.Settings SACABAMBASPIS = new Item.Settings().food(FFFoods.SACABAMBASPIS);

        public static final Item.Settings RED_SNAPPER = new Item.Settings().food(FFFoods.RED_SNAPPER);
        public static final Item.Settings COOKED_RED_SNAPPER = new Item.Settings().food(FFFoods.COOKED_RED_SNAPPER);

        public static final Item.Settings RAINBOW_TROUT = new Item.Settings().food(FFFoods.RAINBOW_TROUT);
        public static final Item.Settings COOKED_RAINBOW_TROUT = new Item.Settings().food(FFFoods.COOKED_RAINBOW_TROUT);

        //UNCOOKABLE FISH
        public static final Item.Settings GOLDFISH = new Item.Settings().food(FFFoods.GOLDFISH);
        public static final Item.Settings CROWNFISH = new Item.Settings().food(FFFoods.CROWNFISH).rarity(Rarity.UNCOMMON);
        public static final Item.Settings TETRA = new Item.Settings().food(FFFoods.TETRA).maxCount(64);
        public static final Item.Settings MOSSFIN = new Item.Settings().food(FFFoods.MOSSFIN);
        public static final Item.Settings CARP = new Item.Settings().food(FFFoods.CARP);
        public static final Item.Settings KOI = new Item.Settings().food(FFFoods.KOI);
        public static final Item.Settings COOKED_CARP = new Item.Settings().food(FFFoods.COOKED_CARP);
        public static final Item.Settings PARROTFISH = new Item.Settings().food(FFFoods.PARROTFISH);
        public static final Item.Settings SILVER_FISH = new Item.Settings().food(FFFoods.SILVER_FISH);
        public static final Item.Settings HECTORFISH = new Item.Settings().food(FFFoods.HECTORFISH);
        public static final Item.Settings BASS = new Item.Settings().food(FFFoods.BASS);
        public static final Item.Settings COOKED_BASS = new Item.Settings().food(FFFoods.COOKED_BASS);
        public static final Item.Settings RAZORBACK = new Item.Settings().food(FFFoods.RAZORBACK);
        public static final Item.Settings COOKED_RAZORBACK = new Item.Settings().food(FFFoods.COOKED_RAZORBACK);
        //public static final Item.Settings RED_FISH = new Item.Settings().food(FFFoods.RED_FISH);

        public static final Item.Settings CORNETFISH = new Item.Settings().food(FFFoods.CORNETFISH);
        public static final Item.Settings OARFISH = new Item.Settings();
    }
}
