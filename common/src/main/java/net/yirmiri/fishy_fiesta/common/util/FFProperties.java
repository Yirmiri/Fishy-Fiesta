package net.yirmiri.fishy_fiesta.common.util;

import net.azurune.runiclib.RunicLib;
import net.azurune.runiclib.core.register.RLAttributes;
import net.azurune.runiclib.core.register.RLEffects;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.block.PearlLanternBlock;
import net.yirmiri.fishy_fiesta.common.component.BottleContentComponent;
import net.yirmiri.fishy_fiesta.common.component.HookTypeComponent;
import net.yirmiri.fishy_fiesta.common.component.MoldTypeComponent;
import net.yirmiri.fishy_fiesta.common.item.SteeltideMattockItem;
import net.yirmiri.fishy_fiesta.core.init.FFTiers;
import net.yirmiri.fishy_fiesta.core.registry.*;

public class FFProperties {
    public static final BooleanProperty LAVALOGGED = BooleanProperty.create("lavalogged");

    public static class BlockP {
        //MISC
        public static final BlockBehaviour.Properties CLAM = BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(6F, 12F).sound(SoundType.DRIPSTONE_BLOCK);
        public static final BlockBehaviour.Properties PEARL_BLOCK = BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_BLOCK);
        public static final BlockBehaviour.Properties PEARL_LANTERN = BlockBehaviour.Properties.of().mapColor(MapColor.METAL).forceSolidOn().requiresCorrectToolForDrops().strength(3.5F).sound(SoundType.LANTERN).noOcclusion().pushReaction(PushReaction.DESTROY).lightLevel(PearlLanternBlock.STATE_TO_LUMINANCE);
        public static final BlockBehaviour.Properties DUNE_SAND = BlockBehaviour.Properties.ofFullCopy(Blocks.SAND);
        public static final BlockBehaviour.Properties DUNE_SAND_LAYER = BlockBehaviour.Properties.ofFullCopy(Blocks.SNOW).mapColor(MapColor.SAND).sound(SoundType.SAND);
        public static final BlockBehaviour.Properties SANDSTONE = BlockBehaviour.Properties.ofFullCopy(Blocks.SANDSTONE);
        public static final BlockBehaviour.Properties PUFFER = BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).sound(FFSoundTypes.PUFFER_BLOCK).noOcclusion().strength(0.25F, 1.0F);
        public static final BlockBehaviour.Properties ROE = BlockBehaviour.Properties.ofFullCopy(Blocks.FROGSPAWN);
        public static final BlockBehaviour.Properties HARD_ROE = BlockBehaviour.Properties.ofFullCopy(Blocks.FROGSPAWN).sound(FFSoundTypes.PEBBLES);
        public static final BlockBehaviour.Properties CRYSTAL_ROE = BlockBehaviour.Properties.ofFullCopy(Blocks.FROGSPAWN).sound(SoundType.AMETHYST);
        public static final BlockBehaviour.Properties CORAL_BLOCK = BlockBehaviour.Properties.ofFullCopy(Blocks.BRAIN_CORAL_BLOCK);
        public static final BlockBehaviour.Properties DEAD_CORAL_BLOCK = BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_BRAIN_CORAL_BLOCK);
        public static final BlockBehaviour.Properties CORAL = BlockBehaviour.Properties.ofFullCopy(Blocks.BRAIN_CORAL);
        public static final BlockBehaviour.Properties DEAD_CORAL = BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_BRAIN_CORAL);
        public static final BlockBehaviour.Properties CORAL_FAN = BlockBehaviour.Properties.ofFullCopy(Blocks.BRAIN_CORAL_FAN);
        public static final BlockBehaviour.Properties DEAD_CORAL_FAN = BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_BRAIN_CORAL_FAN);
        public static final BlockBehaviour.Properties CORAL_WALL_FAN = BlockBehaviour.Properties.ofFullCopy(Blocks.BRAIN_CORAL_WALL_FAN);
        public static final BlockBehaviour.Properties DEAD_CORAL_WALL_FAN = BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_BRAIN_CORAL_WALL_FAN);
        public static final BlockBehaviour.Properties CRATE = BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS);
        public static final BlockBehaviour.Properties METAL_CRATE = BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).sound(FFSoundTypes.ILMENITE);
        public static final BlockBehaviour.Properties RUSTY_CRATE = BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).strength(6.0F, 6.0F).sound(SoundType.NETHERITE_BLOCK);
        public static final BlockBehaviour.Properties BARNACLES = BlockBehaviour.Properties.of().mapColor(MapColor.GLOW_LICHEN).replaceable().noCollission().strength(0.5F).sound(SoundType.TUFF).pushReaction(PushReaction.DESTROY);
        public static final BlockBehaviour.Properties CLOUD = BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).sound(FFSoundTypes.CLOUD).strength(0.5F).noOcclusion().isViewBlocking((s, l, p) -> false).isSuffocating((s, l, p) -> false);
        public static final BlockBehaviour.Properties RAIN_CLOUD = BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).sound(FFSoundTypes.CLOUD).strength(0.5F).noOcclusion().isViewBlocking((s, l, p) -> false).isSuffocating((s, l, p) -> false).randomTicks();
        public static final BlockBehaviour.Properties SEA_GLASS = BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(1.0F);
        public static final BlockBehaviour.Properties PINEAPPLE = BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS);
        public static final BlockBehaviour.Properties SHORT_GRASS = BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS).offsetType(BlockBehaviour.OffsetType.NONE);
        public static final BlockBehaviour.Properties TABLE = BlockBehaviour.Properties.ofFullCopy(Blocks.SMITHING_TABLE);
        public static final BlockBehaviour.Properties ENAMELED_GLASS = BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(2.0F, 50.0F);
        public static final BlockBehaviour.Properties PLAQUE = BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(0.5F, 0.5F);
        public static final BlockBehaviour.Properties RAIL = BlockBehaviour.Properties.ofFullCopy(Blocks.RAIL);
        public static final BlockBehaviour.Properties SHORT_GRASS_OF = BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS);

        //ILMENITE
        public static final BlockBehaviour.Properties ILMENITE = BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).sound(FFSoundTypes.ILMENITE).instrument(FFRegistries.NoteBlockInst.FF_GUITAR);
        public static final BlockBehaviour.Properties RAW_ILMENITE = BlockBehaviour.Properties.ofFullCopy(Blocks.RAW_IRON_BLOCK).sound(SoundType.DRIPSTONE_BLOCK);
        public static final BlockBehaviour.Properties ILMENITE_ORE = BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE).sound(SoundType.SUSPICIOUS_SAND).requiresCorrectToolForDrops();
        public static final BlockBehaviour.Properties VALVE = BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).strength(1.5F, 3.0F).sound(FFSoundTypes.ILMENITE).instrument(FFRegistries.NoteBlockInst.FF_GUITAR);
        public static final BlockBehaviour.Properties ILMENITE_GRATE = BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_GRATE).instrument(FFRegistries.NoteBlockInst.FF_GUITAR);
        public static final BlockBehaviour.Properties ILMENITE_BARS = BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BARS).sound(FFSoundTypes.ILMENITE).instrument(FFRegistries.NoteBlockInst.FF_GUITAR);
        public static final BlockBehaviour.Properties ILMENITE_CHAIN = BlockBehaviour.Properties.ofFullCopy(Blocks.CHAIN).sound(FFSoundTypes.ILMENITE_CHAIN).instrument(FFRegistries.NoteBlockInst.FF_GUITAR);
        public static final BlockBehaviour.Properties ILMENITE_PLATE = BlockBehaviour.Properties.ofFullCopy(Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE).sound(FFSoundTypes.ILMENITE).instrument(FFRegistries.NoteBlockInst.FF_GUITAR);
        public static final BlockBehaviour.Properties ILMENITE_DOOR = BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_DOOR).sound(FFSoundTypes.ILMENITE).instrument(FFRegistries.NoteBlockInst.FF_GUITAR);
        public static final BlockBehaviour.Properties ILMENITE_TRAPDOOR = BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_TRAPDOOR).sound(FFSoundTypes.ILMENITE).instrument(FFRegistries.NoteBlockInst.FF_GUITAR);
        public static final BlockBehaviour.Properties ILMENITE_LAMP = BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).lightLevel(s -> 15).sound(FFSoundTypes.ILMENITE).instrument(FFRegistries.NoteBlockInst.FF_GUITAR);
        public static final BlockBehaviour.Properties ILMENITE_LADDER = BlockBehaviour.Properties.ofFullCopy(Blocks.LADDER).requiresCorrectToolForDrops().sound(FFSoundTypes.ILMENITE).instrument(FFRegistries.NoteBlockInst.FF_GUITAR);
        public static final BlockBehaviour.Properties BOLSTERED_SCAFFOLDING = BlockBehaviour.Properties.ofFullCopy(Blocks.SCAFFOLDING).strength(0, 6).sound(FFSoundTypes.ILMENITE).mapColor(MapColor.METAL).instrument(FFRegistries.NoteBlockInst.FF_GUITAR);

        //NOVAJELLY
        public static final BlockBehaviour.Properties NOVAJELLY_TORCH = BlockBehaviour.Properties.ofFullCopy(Blocks.TORCH).lightLevel(s -> 13);
        public static final BlockBehaviour.Properties NOVAJELLY_CANDLE = BlockBehaviour.Properties.ofFullCopy(Blocks.CANDLE).sound(SoundType.LANTERN).lightLevel(s -> s.getValue(BlockStateProperties.LIT) ? 13 : 0);
        public static final BlockBehaviour.Properties SHOCKER = BlockBehaviour.Properties.ofFullCopy(Blocks.DISPENSER).sound(FFSoundTypes.ILMENITE);

        //STONES
        public static final BlockBehaviour.Properties RIVER_ROCKS = BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(0.4F).sound(FFSoundTypes.PEBBLES);
        public static final BlockBehaviour.Properties THERMOSLATE = BlockBehaviour.Properties.ofFullCopy(Blocks.STONE);
        public static final BlockBehaviour.Properties THERMOSLATE_BRICKS = BlockBehaviour.Properties.ofFullCopy(Blocks.STONE);
        public static final BlockBehaviour.Properties TETRITE = BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE);
        public static final BlockBehaviour.Properties BLUEPETRA = BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).sound(SoundType.DEEPSLATE);
        public static final BlockBehaviour.Properties POLISHED_BLUEPETRA = BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).sound(SoundType.POLISHED_DEEPSLATE);
        public static final BlockBehaviour.Properties BLUEPETRA_BRICKS = BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).sound(SoundType.DEEPSLATE_BRICKS);
        public static final BlockBehaviour.Properties PRISMARINE = BlockBehaviour.Properties.ofFullCopy(Blocks.PRISMARINE);
        public static final BlockBehaviour.Properties GHOSTWEAVE = BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE);
        public static final BlockBehaviour.Properties SOLESTITE = BlockBehaviour.Properties.ofFullCopy(Blocks.PRISMARINE).mapColor(MapColor.COLOR_ORANGE);
        public static final BlockBehaviour.Properties LANTERN = BlockBehaviour.Properties.ofFullCopy(Blocks.SEA_LANTERN);
        public static final BlockBehaviour.Properties MUCKTUFF = BlockBehaviour.Properties.ofFullCopy(Blocks.TUFF).sound(FFSoundTypes.SOFT_ROCK);
        public static final BlockBehaviour.Properties PITCH = BlockBehaviour.Properties.ofFullCopy(Blocks.SANDSTONE).sound(SoundType.CORAL_BLOCK);

        //PLANTS
        public static final BlockBehaviour.Properties UNDERWATER_FLOWER = BlockBehaviour.Properties.ofFullCopy(Blocks.POPPY).offsetType(BlockBehaviour.OffsetType.XZ);
        public static final BlockBehaviour.Properties UNDERWATER_FLOWER_ROOT = BlockBehaviour.Properties.ofFullCopy(Blocks.POPPY).sound(SoundType.ROOTS).offsetType(BlockBehaviour.OffsetType.XZ);
        public static final BlockBehaviour.Properties GHOSTWEEDS = BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS).sound(SoundType.ROOTS);
        public static final BlockBehaviour.Properties SEAGRASS = BlockBehaviour.Properties.ofFullCopy(Blocks.SEAGRASS);
        public static final BlockBehaviour.Properties TALL_SEAGRASS = BlockBehaviour.Properties.ofFullCopy(Blocks.TALL_SEAGRASS);
        public static final BlockBehaviour.Properties MOSS = BlockBehaviour.Properties.ofFullCopy(Blocks.MOSS_BLOCK);
        public static final BlockBehaviour.Properties MOSS_CARPET = BlockBehaviour.Properties.ofFullCopy(Blocks.MOSS_CARPET);
        public static final BlockBehaviour.Properties KELP = BlockBehaviour.Properties.ofFullCopy(Blocks.KELP);
        public static final BlockBehaviour.Properties KELP_PLANT = BlockBehaviour.Properties.ofFullCopy(Blocks.KELP_PLANT);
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
        public static final Item.Properties FIRE_RESISTANT = new Item.Properties().fireResistant();

        //DISCS
        public static final Item.Properties CHA_MUSIC_DISC = new Item.Properties().jukeboxPlayable(FFSounds.CHA_KEY).rarity(Rarity.RARE).stacksTo(1);
        public static final Item.Properties PROPEL_MUSIC_DISC = new Item.Properties().jukeboxPlayable(FFSounds.PROPEL_KEY).rarity(Rarity.RARE).stacksTo(1);
        public static final Item.Properties PUFFER_MUSIC_DISC = new Item.Properties().jukeboxPlayable(FFSounds.PUFFER_KEY).rarity(Rarity.RARE).stacksTo(1);
        public static final Item.Properties SIREN_AMBIENCE_DISC = new Item.Properties().jukeboxPlayable(FFSounds.AMBIENCE_SIREN_KEY).rarity(Rarity.EPIC).stacksTo(1);
        public static final Item.Properties ARRHYTHMIA_AMBIENCE_DISC = new Item.Properties().jukeboxPlayable(FFSounds.AMBIENCE_ARRHYTHMIA_KEY).rarity(Rarity.EPIC).stacksTo(1);

        //TOOLS
        public static final Item.Properties STEELTIDE_PICKAXE = new Item.Properties().rarity(Rarity.RARE)
                .attributes(SteeltideMattockItem.createAttributes(FFTiers.STEELTIDE, 1.0F, -2.8F));

        //ilmenite has +0.6 atk speed
        public static final Item.Properties ILMENITE_SWORD = new Item.Properties()
                .attributes(createIlmeniteSwordAttributes(FFTiers.ILMENITE, 2.5F, -1.8F));

        public static final Item.Properties ILMENITE_SHOVEL = new Item.Properties()
                .attributes(createIlmeniteAttributes(FFTiers.ILMENITE, 1.0F, -2.4F));

        public static final Item.Properties ILMENITE_PICKAXE = new Item.Properties()
                .attributes(createIlmeniteAttributes(FFTiers.ILMENITE, 0.5F, -2.2F));

        public static final Item.Properties ILMENITE_AXE = new Item.Properties()
                .attributes(createIlmeniteAttributes(FFTiers.ILMENITE, 4.0F, -2.5F)); //-1.5 damage

        public static final Item.Properties ILMENITE_HOE = new Item.Properties()
                .attributes(createIlmeniteAttributes(FFTiers.ILMENITE, -1.0F, -0.5F));

        //ARMOR
        public static final Item.Properties ILMENITE_HELMET = new Item.Properties().stacksTo(1).attributes(
                ItemAttributeModifiers.builder()
                        .add(Attributes.ARMOR, new AttributeModifier(RunicLib.customid(FishyFiesta.MOD_ID, "ilmenite_head_armor"), 1F,
                                AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.HEAD)
                        .add(Attributes.ARMOR_TOUGHNESS, new AttributeModifier(RunicLib.customid(FishyFiesta.MOD_ID, "ilmenite_head_armor_toughness"), 1.0F,
                                AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.HEAD)
                        .build());

        public static final Item.Properties ILMENITE_CHESTPLATE = new Item.Properties().stacksTo(1).attributes(
                ItemAttributeModifiers.builder()
                        .add(Attributes.ARMOR, new AttributeModifier(RunicLib.customid(FishyFiesta.MOD_ID, "ilmenite_chest_armor"), 5F,
                                AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.CHEST)
                        .add(Attributes.ARMOR_TOUGHNESS, new AttributeModifier(RunicLib.customid(FishyFiesta.MOD_ID, "ilmenite_chest_armor_toughness"), 1.0F,
                                AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.CHEST)
                        .build());

        public static final Item.Properties ILMENITE_LEGGINGS = new Item.Properties().stacksTo(1).attributes(
                ItemAttributeModifiers.builder()
                        .add(Attributes.ARMOR, new AttributeModifier(RunicLib.customid(FishyFiesta.MOD_ID, "ilmenite_leg_armor"), 4F,
                                AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.LEGS)
                        .add(Attributes.ARMOR_TOUGHNESS, new AttributeModifier(RunicLib.customid(FishyFiesta.MOD_ID, "ilmenite_leg_armor_toughness"), 1.0F,
                                AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.LEGS)
                        .build());

        public static final Item.Properties ILMENITE_BOOTS = new Item.Properties().stacksTo(1).attributes(
                ItemAttributeModifiers.builder()
                        .add(Attributes.ARMOR, new AttributeModifier(RunicLib.customid(FishyFiesta.MOD_ID, "ilmenite_feet_armor"), 1F,
                                AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.FEET)
                        .add(Attributes.ARMOR_TOUGHNESS, new AttributeModifier(RunicLib.customid(FishyFiesta.MOD_ID, "ilmenite_feet_armor_toughness"), 1.0F,
                                AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.FEET)
                        .add(Attributes.MOVEMENT_SPEED, new AttributeModifier(RunicLib.customid(FishyFiesta.MOD_ID, "ilmenite_feet_speed"), 0.006F,
                                AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.FEET)
                        .add(RLAttributes.SWIMMING_SPEED, new AttributeModifier(RunicLib.customid(FishyFiesta.MOD_ID, "ilmenite_feet_swimming_speed"), 0.8F,
                                AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.FEET)
                        .build());

        public static final Item.Properties BOTTLED_MESSAGE = new Item.Properties()
                .stacksTo(1)
                .component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)
                .component(FFComponents.BOTTLE_CONTENT.get(), BottleContentComponent.DEFAULT);

        //MISC FOOD
        public static final Item.Properties COOKED_ROE = new Item.Properties().food(FoodP.COOKED_ROE);
        public static final Item.Properties PINEAPPLE_SLICE = new Item.Properties().food(FoodP.PINEAPPLE_SLICE);

        //FISH
        public static final Item.Properties MACKEREL = new Item.Properties().food(FoodP.MACKEREL);
        public static final Item.Properties COOKED_MACKEREL = new Item.Properties().food(FoodP.COOKED_MACKEREL);
        public static final Item.Properties SACABAMBASPIS = new Item.Properties().food(FoodP.SACABAMBASPIS);
        public static final Item.Properties COOKED_SACABAMBASPIS = new Item.Properties().food(FoodP.COOKED_SACABAMBASPIS);
        public static final Item.Properties GOLDFISH = new Item.Properties().food(FoodP.GOLDFISH);
        public static final Item.Properties COOKED_GOLDFISH = new Item.Properties().food(FoodP.COOKED_GOLDFISH);
        public static final Item.Properties TETRA = new Item.Properties().food(FoodP.TETRA).stacksTo(99);
        public static final Item.Properties COOKED_TETRA = new Item.Properties().food(FoodP.COOKED_TETRA).stacksTo(99);
        public static final Item.Properties BASS = new Item.Properties().food(FoodP.BASS);
        public static final Item.Properties COOKED_BASS = new Item.Properties().food(FoodP.COOKED_BASS);
        public static final Item.Properties RED_SNAPPER = new Item.Properties().food(FoodP.RED_SNAPPER);
        public static final Item.Properties COOKED_RED_SNAPPER = new Item.Properties().food(FoodP.COOKED_RED_SNAPPER);
        public static final Item.Properties CARBONFIN = new Item.Properties().food(FoodP.CARBONFIN);
        public static final Item.Properties AMEFISH = new Item.Properties().food(FoodP.AMEFISH);
        public static final Item.Properties CARP = new Item.Properties().food(FoodP.CARP);
        public static final Item.Properties COOKED_CARP = new Item.Properties().food(FoodP.COOKED_CARP);
        public static final Item.Properties SANDFISH = new Item.Properties().food(FoodP.SANDFISH);
        public static final Item.Properties COOKED_SANDFISH = new Item.Properties().food(FoodP.COOKED_SANDFISH);
        public static final Item.Properties KINDLEFIN = new Item.Properties().food(FoodP.KINDLEFIN).fireResistant();
        public static final Item.Properties ANIMA_SOLA = new Item.Properties().food(FoodP.ANIMA_SOLA).fireResistant();
        public static final Item.Properties QUARTZFIN = new Item.Properties().food(FoodP.QUARTZFIN).fireResistant();
        public static final Item.Properties MAGMAFIN = new Item.Properties().food(FoodP.MAGMAFIN).fireResistant();
        public static final Item.Properties BONE_FISH = new Item.Properties().food(FoodP.BONE_FISH).fireResistant();
        public static final Item.Properties SILVER_FISH = new Item.Properties().food(FoodP.SILVER_FISH);
        public static final Item.Properties COOKED_SILVER_FISH = new Item.Properties().food(FoodP.COOKED_SILVER_FISH);
        public static final Item.Properties TILAPIA = new Item.Properties().food(FoodP.TILAPIA);
        public static final Item.Properties COOKED_TILAPIA = new Item.Properties().food(FoodP.COOKED_TILAPIA);
        public static final Item.Properties SLIMEFISH = new Item.Properties().food(FoodP.SLIMEFISH);
        public static final Item.Properties CUMULONIMBASS = new Item.Properties().food(FoodP.CUMULONIMBASS);
        public static final Item.Properties STRATUSPAWN = new Item.Properties().food(FoodP.STRATUSPAWN);
        public static final Item.Properties FUR_BEARING_TROUT = new Item.Properties().food(FoodP.FUR_BEARING_TROUT);
        public static final Item.Properties COOKED_FUR_BEARING_TROUT = new Item.Properties().food(FoodP.COOKED_FUR_BEARING_TROUT);
        public static final Item.Properties HERRING = new Item.Properties().food(FoodP.HERRING);
        public static final Item.Properties COOKED_HERRING = new Item.Properties().food(FoodP.COOKED_HERRING);
        public static final Item.Properties RAINBOW_TROUT = new Item.Properties().food(FoodP.RAINBOW_TROUT);
        public static final Item.Properties PARROTFISH = new Item.Properties().food(FoodP.PARROTFISH);
        public static final Item.Properties BLUEGILL = new Item.Properties().food(FoodP.BLUEGILL);
        public static final Item.Properties COOKED_BLUEGILL = new Item.Properties().food(FoodP.COOKED_BLUEGILL);
        public static final Item.Properties CROWNFISH = new Item.Properties().food(FoodP.CROWNFISH).rarity(Rarity.UNCOMMON);
        public static final Item.Properties RAZORBACK = new Item.Properties().food(FoodP.RAZORBACK);
        public static final Item.Properties COOKED_RAZORBACK = new Item.Properties().food(FoodP.COOKED_RAZORBACK);

        //MOLDS
        public static final Item.Properties SHARP_MOLD = new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)
                .component(FFComponents.MOLD_TYPE.get(), new MoldTypeComponent(MoldTypeComponent.MoldMaterial.SHARP));

        public static final Item.Properties CLOCKWORK_MOLD = new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)
                .component(FFComponents.MOLD_TYPE.get(), new MoldTypeComponent(MoldTypeComponent.MoldMaterial.CLOCKWORK));

        public static final Item.Properties RADIANT_MOLD = new Item.Properties().rarity(Rarity.RARE)
                .component(FFComponents.MOLD_TYPE.get(), new MoldTypeComponent(MoldTypeComponent.MoldMaterial.RADIANT));

        public static final Item.Properties ANCHOR_MOLD = new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)
                .component(FFComponents.MOLD_TYPE.get(), new MoldTypeComponent(MoldTypeComponent.MoldMaterial.ANCHOR));

        public static final Item.Properties VENTO_MOLD = new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)
                .component(FFComponents.MOLD_TYPE.get(), new MoldTypeComponent(MoldTypeComponent.MoldMaterial.VENTO));

        //HOOKS
        public static final Item.Properties DEBUG_HOOK = new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)
                .component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)
                .component(FFComponents.HOOK_TYPE.get(), new HookTypeComponent(HookTypeComponent.HookMaterial.DEBUG));

        public static final Item.Properties IRON_HOOK = new Item.Properties().stacksTo(1)
                .component(FFComponents.HOOK_TYPE.get(), new HookTypeComponent(HookTypeComponent.HookMaterial.IRON));

        public static final Item.Properties GOLDEN_HOOK = new Item.Properties().stacksTo(1)
                .component(FFComponents.HOOK_TYPE.get(), new HookTypeComponent(HookTypeComponent.HookMaterial.GOLDEN));

        public static final Item.Properties COPPER_HOOK = new Item.Properties().stacksTo(1)
                .component(FFComponents.HOOK_TYPE.get(), new HookTypeComponent(HookTypeComponent.HookMaterial.COPPER));

        public static final Item.Properties ILMENITE_HOOK = new Item.Properties().stacksTo(1)
                .component(FFComponents.HOOK_TYPE.get(), new HookTypeComponent(HookTypeComponent.HookMaterial.ILMENITE));

        public static final Item.Properties ANTIQUE_HOOK = new Item.Properties().stacksTo(1)
                .component(FFComponents.HOOK_TYPE.get(), new HookTypeComponent(HookTypeComponent.HookMaterial.ANTIQUE));

        public static final Item.Properties STEELTIDE_HOOK = new Item.Properties().stacksTo(1).rarity(Rarity.RARE)
                .component(FFComponents.HOOK_TYPE.get(), new HookTypeComponent(HookTypeComponent.HookMaterial.STEELTIDE));

        public static final Item.Properties OBSIDIAN_HOOK = new Item.Properties().stacksTo(1).fireResistant()
                .component(FFComponents.HOOK_TYPE.get(), new HookTypeComponent(HookTypeComponent.HookMaterial.OBSIDIAN));

        public static final Item.Properties PEARL_HOOK = new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)
                .component(FFComponents.HOOK_TYPE.get(), new HookTypeComponent(HookTypeComponent.HookMaterial.PEARL));

        public static final Item.Properties EMERALD_HOOK = new Item.Properties().stacksTo(1)
                .component(FFComponents.HOOK_TYPE.get(), new HookTypeComponent(HookTypeComponent.HookMaterial.EMERALD));
    }

    public static class FoodP {
        public static int TINY_DUR = 200;
        public static int SHORT_DUR = 1800;

        public static int NO_AMP = 0;

        //MISC
        public static final FoodProperties COOKED_ROE = new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).fast().build();

        //SPECIAL
        public static final FoodProperties PINEAPPLE_SLICE = new FoodProperties.Builder().nutrition(4).saturationModifier(0.5F).alwaysEdible()
                .effect(new MobEffectInstance(FFEffects.IRON_LUNG, SHORT_DUR, NO_AMP), 1.0F)
                .build();

        //FISH
        public static final FoodProperties MACKEREL = new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).build();
        public static final FoodProperties COOKED_MACKEREL = new FoodProperties.Builder().nutrition(5).saturationModifier(0.6F).build();
        public static final FoodProperties SACABAMBASPIS = new FoodProperties.Builder().nutrition(3).saturationModifier(0.3F).build();
        public static final FoodProperties COOKED_SACABAMBASPIS = new FoodProperties.Builder().nutrition(6).saturationModifier(0.7F).build();
        public static final FoodProperties GOLDFISH = new FoodProperties.Builder().nutrition(5).saturationModifier(0.4F).build();
        public static final FoodProperties COOKED_GOLDFISH = new FoodProperties.Builder().nutrition(1).saturationModifier(0.1F).build();
        public static final FoodProperties TETRA = new FoodProperties.Builder().nutrition(1).saturationModifier(0.1F).fast().build();
        public static final FoodProperties COOKED_TETRA = new FoodProperties.Builder().nutrition(3).saturationModifier(0.3F).fast().build();
        public static final FoodProperties BASS = new FoodProperties.Builder().nutrition(4).saturationModifier(0.3F).build();
        public static final FoodProperties COOKED_BASS = new FoodProperties.Builder().nutrition(7).saturationModifier(0.8F).build();
        public static final FoodProperties RED_SNAPPER = new FoodProperties.Builder().nutrition(3).saturationModifier(0.2F).build();
        public static final FoodProperties COOKED_RED_SNAPPER = new FoodProperties.Builder().nutrition(6).saturationModifier(0.7F).build();
        public static final FoodProperties CARBONFIN = new FoodProperties.Builder().nutrition(4).saturationModifier(0.2F).build();
        public static final FoodProperties AMEFISH = new FoodProperties.Builder().nutrition(4).saturationModifier(0.5F).build();
        public static final FoodProperties CARP = new FoodProperties.Builder().nutrition(4).saturationModifier(0.2F).build();
        public static final FoodProperties COOKED_CARP = new FoodProperties.Builder().nutrition(7).saturationModifier(0.7F).build();
        public static final FoodProperties SANDFISH = new FoodProperties.Builder().nutrition(2).saturationModifier(0.2F).build();
        public static final FoodProperties COOKED_SANDFISH = new FoodProperties.Builder().nutrition(5).saturationModifier(0.6F).build();
        public static final FoodProperties KINDLEFIN = new FoodProperties.Builder().nutrition(6).saturationModifier(0.4F).build();
        public static final FoodProperties QUARTZFIN = new FoodProperties.Builder().nutrition(6).saturationModifier(0.7F).build();
        public static final FoodProperties BONE_FISH = new FoodProperties.Builder().nutrition(0).saturationModifier(0.2F).build();
        public static final FoodProperties SILVER_FISH = new FoodProperties.Builder().nutrition(1).saturationModifier(0.2F).build();
        public static final FoodProperties COOKED_SILVER_FISH = new FoodProperties.Builder().nutrition(0).saturationModifier(-0.2F).alwaysEdible().build();
        public static final FoodProperties COOKED_TILAPIA = new FoodProperties.Builder().nutrition(7).saturationModifier(0.8F).build();
        public static final FoodProperties TILAPIA = new FoodProperties.Builder().nutrition(3).saturationModifier(0.2F).build();
        public static final FoodProperties SLIMEFISH = new FoodProperties.Builder().nutrition(5).saturationModifier(0.5F).build();
        public static final FoodProperties FUR_BEARING_TROUT = new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).build();
        public static final FoodProperties COOKED_FUR_BEARING_TROUT = new FoodProperties.Builder().nutrition(5).saturationModifier(0.6F).build();
        public static final FoodProperties HERRING = new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).build();
        public static final FoodProperties COOKED_HERRING = new FoodProperties.Builder().nutrition(5).saturationModifier(0.6F).build();
        public static final FoodProperties RAINBOW_TROUT = new FoodProperties.Builder().nutrition(3).saturationModifier(0.2F).build();
        public static final FoodProperties PARROTFISH = new FoodProperties.Builder().nutrition(4).saturationModifier(0.2F).build();
        public static final FoodProperties BLUEGILL = new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).build();
        public static final FoodProperties COOKED_BLUEGILL = new FoodProperties.Builder().nutrition(4).saturationModifier(0.6F).build();
        public static final FoodProperties CROWNFISH = new FoodProperties.Builder().nutrition(4).saturationModifier(0.5F).build();
        public static final FoodProperties RAZORBACK = new FoodProperties.Builder().nutrition(2).saturationModifier(0.2F).build();
        public static final FoodProperties COOKED_RAZORBACK = new FoodProperties.Builder().nutrition(5).saturationModifier(0.7F).build();

        //SPECIAL FISH
        public static final FoodProperties CUMULONIMBASS = new FoodProperties.Builder().nutrition(3).saturationModifier(0.2F).alwaysEdible()
                .effect(new MobEffectInstance(MobEffects.SLOW_FALLING, TINY_DUR, NO_AMP), 1.0F)
                .build();

        public static final FoodProperties STRATUSPAWN = new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).fast().alwaysEdible()
                .effect(new MobEffectInstance(MobEffects.SLOW_FALLING, TINY_DUR, NO_AMP), 1.0F)
                .build();

        public static final FoodProperties MAGMAFIN = new FoodProperties.Builder().nutrition(5).saturationModifier(0.5F).alwaysEdible()
                .effect(new MobEffectInstance(RLEffects.BRIMSTONE_VISION, TINY_DUR, NO_AMP), 1.0F)
                .build();

        public static final FoodProperties ANIMA_SOLA = new FoodProperties.Builder().nutrition(7).saturationModifier(0.6F).alwaysEdible()
                .effect(new MobEffectInstance(FFEffects.WARDING, TINY_DUR, NO_AMP), 1.0F)
                .effect(new MobEffectInstance(RLEffects.CONFUSION, TINY_DUR, NO_AMP), 1.0F)
                .build();
    }

    public static ItemAttributeModifiers createIlmeniteSwordAttributes(Tier tier, float attackDamage, float attackSpeed) {
        return ItemAttributeModifiers.builder()
                .add(Attributes.SUBMERGED_MINING_SPEED, new AttributeModifier(ResourceLocation.withDefaultNamespace("submerged_mining_speed"), 5.0F, AttributeModifier.Operation.ADD_MULTIPLIED_BASE), EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(ResourceLocation.withDefaultNamespace("base_attack_damage"), attackDamage + tier.getAttackDamageBonus(), AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED, new AttributeModifier(ResourceLocation.withDefaultNamespace("base_attack_speed"), attackSpeed, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .add(RLAttributes.INVULNERABILITY_REDUCTION, new AttributeModifier(ResourceLocation.withDefaultNamespace("invulnerability_reduction"), 0.5F, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .build();
    }

    public static ItemAttributeModifiers createIlmeniteAttributes(Tier tier, float attackDamage, float attackSpeed) {
        return ItemAttributeModifiers.builder()
                .add(Attributes.SUBMERGED_MINING_SPEED, new AttributeModifier(ResourceLocation.withDefaultNamespace("submerged_mining_speed"), 5.0F, AttributeModifier.Operation.ADD_MULTIPLIED_BASE), EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(ResourceLocation.withDefaultNamespace("base_attack_damage"), attackDamage + tier.getAttackDamageBonus(), AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED, new AttributeModifier(ResourceLocation.withDefaultNamespace("base_attack_speed"), attackSpeed, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .build();
    }
}
