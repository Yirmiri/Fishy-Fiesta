package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluids;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.item.*;
import net.yirmiri.fishy_fiesta.common.util.FFProperties;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.init.FFTiers;
import net.yirmiri.fishy_fiesta.core.init.FFTrimPatterns;

import java.util.List;
import java.util.function.Supplier;

public class FFItems {
    //BLOCKS
    public static final Supplier<Item> CLOUD_BLOCK = register("cloud_block", () -> new AirPlaceBlockItem(FFBlocks.CLOUD_BLOCK.get(), FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> RAINY_CLOUD_BLOCK = register("rainy_cloud_block", () -> new AirPlaceBlockItem(FFBlocks.RAINY_CLOUD_BLOCK.get(), FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> STORMY_CLOUD_BLOCK = register("stormy_cloud_block", () -> new AirPlaceBlockItem(FFBlocks.STORMY_CLOUD_BLOCK.get(), FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> NOVAJELLY_TORCH = register("novajelly_torch", () -> new StandingAndWallBlockItem(FFBlocks.NOVAJELLY_TORCH.get(), FFBlocks.WALL_NOVAJELLY_TORCH.get(), FFProperties.ItemP.GENERIC, Direction.DOWN));
    public static final Supplier<Item> ILMENITE_SCAFFOLDING = register("ilmenite_scaffolding", () -> new IlmeniteScaffoldingBlockItem(FFBlocks.BOLSTERED_SCAFFOLDING.get(), FFProperties.ItemP.GENERIC));

    //MISC
    public static final Supplier<Item> ICON_ITEM = register("icon_item", () -> new Item(FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> CROWN = register("crown", () -> new CrownItem(FFProperties.ItemP.GENERIC_UNSTACKABLE));
    public static final Supplier<Item> SILVER_KEY = register("silver_key", () -> new Item(FFProperties.ItemP.UNCOMMON));
    public static final Supplier<Item> MURKY_KEY = register("murky_key", () -> new Item(FFProperties.ItemP.RARE));
    public static final Supplier<Item> ROSE_KEY = register("rose_key", () -> new Item(FFProperties.ItemP.EPIC));
    public static final Supplier<Item> GET_BAITED = register("bait", () -> new AprilFoolsItem(FFProperties.ItemP.GENERIC)); //joke item
    public static final Supplier<Item> SOLESTITE_SHARD = register("solestite_shard", () -> new Item(FFProperties.ItemP.GENERIC));

    //DISCS
    public static final Supplier<Item> MUSIC_DISC_CHA = register("music_disc_cha", () -> new Item(FFProperties.ItemP.CHA_MUSIC_DISC));
    //public static final Supplier<Item> MUSIC_DISC_PROPEL = register("music_disc_propel", () -> new Item(FFProperties.ItemP.PROPEL_MUSIC_DISC));
    public static final Supplier<Item> MUSIC_DISC_PUFFER = register("music_disc_puffer", () -> new Item(FFProperties.ItemP.PUFFER_MUSIC_DISC));

    public static final Supplier<Item> AMBIENCE_DISC_SIREN = register("ambience_disc_siren", () -> new Item(FFProperties.ItemP.SIREN_AMBIENCE_DISC));
    public static final Supplier<Item> AMBIENCE_DISC_ARRHYTHMIA = register("ambience_disc_arrhythmia", () -> new Item(FFProperties.ItemP.ARRHYTHMIA_AMBIENCE_DISC));

    //ILMENITE
    public static final Supplier<Item> ILMENITE_BUCKET = register("ilmenite_bucket", () -> new IlmeniteBucketItem(0xffffff, Fluids.EMPTY, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> ILMENITE_WATER_BUCKET = register("ilmenite_water_bucket", () -> new IlmeniteBucketItem(0x345fda, Fluids.WATER, FFProperties.ItemP.GENERIC_UNSTACKABLE));
    public static final Supplier<Item> ILMENITE_LAVA_BUCKET = register("ilmenite_lava_bucket", () -> new IlmeniteBucketItem(0xf0903c, Fluids.LAVA, FFProperties.ItemP.GENERIC_UNSTACKABLE));
    public static final Supplier<Item> ILMENITE_MILK_BUCKET = register("ilmenite_milk_bucket", () -> new IlmeniteMilkBucketItem(0xffffff, FFProperties.ItemP.GENERIC_UNSTACKABLE));
    public static final Supplier<Item> ILMENITE_POWDER_SNOW_BUCKET = register("ilmenite_powder_snow_bucket", () -> new IlmeniteSolidBlockBucketItem(0x8feeff, Blocks.POWDER_SNOW, SoundEvents.BUCKET_EMPTY_POWDER_SNOW, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //ARMORS
    public static final Supplier<Item> ILMENITE_BOOTS = register("ilmenite_boots", () -> new ArmorItem(FFArmorMaterials.ILMENITE, ArmorItem.Type.BOOTS, FFProperties.ItemP.ILMENITE_BOOTS));

    //TOOLS
    public static final Supplier<Item> ILMENITE_SWORD = register("ilmenite_sword", () -> new SwordItem(FFTiers.ILMENITE, FFProperties.ItemP.ILMENITE_SWORD));
    public static final Supplier<Item> ILMENITE_PICKAXE = register("ilmenite_pickaxe", () -> new PickaxeItem(FFTiers.ILMENITE, FFProperties.ItemP.ILMENITE_PICKAXE));
    public static final Supplier<Item> ILMENITE_AXE = register("ilmenite_axe", () -> new AxeItem(FFTiers.ILMENITE, FFProperties.ItemP.ILMENITE_AXE));
    public static final Supplier<Item> ILMENITE_SHOVEL = register("ilmenite_shovel", () -> new ShovelItem(FFTiers.ILMENITE, FFProperties.ItemP.ILMENITE_SHOVEL));
    public static final Supplier<Item> ILMENITE_HOE = register("ilmenite_hoe", () -> new HoeItem(FFTiers.ILMENITE, FFProperties.ItemP.ILMENITE_HOE));

    public static final Supplier<Item> MOON_DIAL = register("moon_dial", () -> new Item(FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> ILMENITE_ARROW = register("ilmenite_arrow", () -> new IlmeniteArrowItem(FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> NOVAJELLY_ARROW = register("novajelly_arrow", () -> new NovajellyArrowItem(FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> STEELTIDE_MATTOCK = register("steeltide_mattock", () -> new SteeltideMattockItem(FFTiers.STEELTIDE, FFProperties.ItemP.STEELTIDE_PICKAXE));

    public static final Supplier<Item> MESSAGE_IN_A_BOTTLE = register("message_in_a_bottle", () -> new BottleMessageItem(FFProperties.ItemP.GENERIC_UNSTACKABLE));
    public static final Supplier<Item> BOTTLED_MESSAGE = register("bottled_message", () -> new BottleMessageItem(FFProperties.ItemP.BOTTLED_MESSAGE));

    //HOOKS
    public static final Supplier<Item> DEBUG_HOOK = register("debug_hook", () -> new HookItem(FFProperties.ItemP.DEBUG_HOOK));
    public static final Supplier<Item> IRON_HOOK = register("iron_hook", () -> new HookItem(FFProperties.ItemP.IRON_HOOK));
    public static final Supplier<Item> GOLDEN_HOOK = register("golden_hook", () -> new HookItem(FFProperties.ItemP.GOLDEN_HOOK));
    public static final Supplier<Item> COPPER_HOOK = register("copper_hook", () -> new HookItem(FFProperties.ItemP.COPPER_HOOK));
    public static final Supplier<Item> ILMENITE_HOOK = register("ilmenite_hook", () -> new HookItem(FFProperties.ItemP.ILMENITE_HOOK));
    public static final Supplier<Item> OBSIDIAN_HOOK = register("obsidian_hook", () -> new HookItem(FFProperties.ItemP.OBSIDIAN_HOOK));
    public static final Supplier<Item> ANTIQUE_HOOK = register("antique_hook", () -> new HookItem(FFProperties.ItemP.ANTIQUE_HOOK));
    public static final Supplier<Item> STEELTIDE_HOOK = register("steeltide_hook", () -> new HookItem(FFProperties.ItemP.STEELTIDE_HOOK));
    public static final Supplier<Item> PEARL_HOOK = register("pearl_hook", () -> new HookItem(FFProperties.ItemP.PEARL_HOOK));
    public static final Supplier<Item> EMERALD_HOOK = register("emerald_hook", () -> new HookItem(FFProperties.ItemP.EMERALD_HOOK));

    //MOLDS
    public static final Supplier<Item> SHARP_MOLDING_TEMPLATE = register("sharp_molding_template", () -> new MoldingTemplateItem(FFProperties.ItemP.SHARP_MOLD));
    public static final Supplier<Item> CLOCKWORK_MOLDING_TEMPLATE = register("clockwork_molding_template", () -> new MoldingTemplateItem(FFProperties.ItemP.CLOCKWORK_MOLD));
    public static final Supplier<Item> RADIANT_MOLDING_TEMPLATE = register("radiant_molding_template", () -> new MoldingTemplateItem(FFProperties.ItemP.RADIANT_MOLD));
    public static final Supplier<Item> ANCHOR_MOLDING_TEMPLATE = register("anchor_molding_template", () -> new MoldingTemplateItem(FFProperties.ItemP.ANCHOR_MOLD));
    public static final Supplier<Item> VENTO_MOLDING_TEMPLATE = register("vento_molding_template", () -> new MoldingTemplateItem(FFProperties.ItemP.VENTO_MOLD));

    //INGREDIENTS
    public static final Supplier<Item> SILVER_PEARL = register("silver_pearl", () -> new Item(FFProperties.ItemP.UNCOMMON));
    public static final Supplier<Item> MURKY_PEARL = register("murky_pearl", () -> new Item(FFProperties.ItemP.RARE));
    public static final Supplier<Item> ROSE_PEARL = register("rose_pearl", () -> new Item(FFProperties.ItemP.EPIC));
    public static final Supplier<Item> RAW_ILMENITE = register("raw_ilmenite", () -> new Item(FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> ILMENITE_INGOT = register("ilmenite_ingot", () -> new Item(FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> ILMENITE_NUGGET = register("ilmenite_nugget", () -> new Item(FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> NOVAJELLY = register("novajelly", () -> new Item(FFProperties.ItemP.GENERIC));

    //COLLECTABLES
    public static final Supplier<Item> WAVE_ARMOR_TRIM_SMITHING_TEMPLATE = register("wave_armor_trim_smithing_template", () -> SmithingTemplateItem.createArmorTrimTemplate(FFTrimPatterns.WAVE));
    public static final Supplier<Item> REEF_ARMOR_TRIM_SMITHING_TEMPLATE = register("reef_armor_trim_smithing_template", () -> SmithingTemplateItem.createArmorTrimTemplate(FFTrimPatterns.REEF));
    public static final Supplier<Item> SELENE_ARMOR_TRIM_SMITHING_TEMPLATE = register("selene_armor_trim_smithing_template", () -> SmithingTemplateItem.createArmorTrimTemplate(FFTrimPatterns.SELENE));

    public static final Supplier<Item> MEANDER_BANNER_PATTERN = register("meander_banner_pattern", () -> new BannerPatternItem(FFTags.BannerT.MEANDER, FFProperties.ItemP.UNCOMMON_UNSTACKABLE));
    public static final Supplier<Item> UNIVERSE_BANNER_PATTERN = register("universe_banner_pattern", () -> new BannerPatternItem(FFTags.BannerT.UNIVERSE, FFProperties.ItemP.UNCOMMON_UNSTACKABLE));
    public static final Supplier<Item> LUNARY_BANNER_PATTERN = register("lunary_banner_pattern", () -> new BannerPatternItem(FFTags.BannerT.LUNARY, FFProperties.ItemP.RARE_UNSTACKABLE));

    public static final Supplier<Item> WAVETIDE_POTTERY_SHERD = register("wavetide_pottery_sherd", () -> new Item(FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> CELESTIAL_POTTERY_SHERD = register("celestial_pottery_sherd", () -> new Item(FFProperties.ItemP.GENERIC));

    //FOODS
    public static final Supplier<Item> COOKED_ROE = register("cooked_roe", () -> new Item(FFProperties.ItemP.COOKED_ROE));
    public static final Supplier<Item> PINEAPPLE_SLICE = register("pineapple_slice", () -> new EffectItem(List.of(new MobEffectInstance(FFEffects.IRON_LUNG, FFProperties.FoodP.SHORT_DUR, FFProperties.FoodP.NO_AMP)), FFProperties.ItemP.PINEAPPLE_SLICE));

    //CORAL
    public static final Supplier<Item> SUN_CORAL_FAN = register("sun_coral_fan", () -> new StandingAndWallBlockItem(FFBlocks.SUN_CORAL_FAN.get(), FFBlocks.SUN_CORAL_WALL_FAN.get(), FFProperties.ItemP.GENERIC, Direction.DOWN));
    public static final Supplier<Item> PILLAR_CORAL_FAN = register("pillar_coral_fan", () -> new StandingAndWallBlockItem(FFBlocks.PILLAR_CORAL_FAN.get(), FFBlocks.PILLAR_CORAL_WALL_FAN.get(), FFProperties.ItemP.GENERIC, Direction.DOWN));
    public static final Supplier<Item> LEAF_CORAL_FAN = register("leaf_coral_fan", () -> new StandingAndWallBlockItem(FFBlocks.LEAF_CORAL_FAN.get(), FFBlocks.LEAF_CORAL_WALL_FAN.get(), FFProperties.ItemP.GENERIC, Direction.DOWN));
    public static final Supplier<Item> FLOWER_CORAL_FAN = register("flower_coral_fan", () -> new StandingAndWallBlockItem(FFBlocks.FLOWER_CORAL_FAN.get(), FFBlocks.FLOWER_CORAL_WALL_FAN.get(), FFProperties.ItemP.GENERIC, Direction.DOWN));
    public static final Supplier<Item> HAMMER_CORAL_FAN = register("hammer_coral_fan", () -> new StandingAndWallBlockItem(FFBlocks.HAMMER_CORAL_FAN.get(), FFBlocks.HAMMER_CORAL_WALL_FAN.get(), FFProperties.ItemP.GENERIC, Direction.DOWN));
    public static final Supplier<Item> DEAD_SUN_CORAL_FAN = register("dead_sun_coral_fan", () -> new StandingAndWallBlockItem(FFBlocks.DEAD_SUN_CORAL_FAN.get(), FFBlocks.DEAD_SUN_CORAL_WALL_FAN.get(), FFProperties.ItemP.GENERIC, Direction.DOWN));
    public static final Supplier<Item> DEAD_PILLAR_CORAL_FAN = register("dead_pillar_coral_fan", () -> new StandingAndWallBlockItem(FFBlocks.DEAD_PILLAR_CORAL_FAN.get(), FFBlocks.DEAD_PILLAR_CORAL_WALL_FAN.get(), FFProperties.ItemP.GENERIC, Direction.DOWN));
    public static final Supplier<Item> DEAD_LEAF_CORAL_FAN = register("dead_leaf_coral_fan", () -> new StandingAndWallBlockItem(FFBlocks.DEAD_LEAF_CORAL_FAN.get(), FFBlocks.DEAD_LEAF_CORAL_WALL_FAN.get(), FFProperties.ItemP.GENERIC, Direction.DOWN));
    public static final Supplier<Item> DEAD_FLOWER_CORAL_FAN = register("dead_flower_coral_fan", () -> new StandingAndWallBlockItem(FFBlocks.DEAD_FLOWER_CORAL_FAN.get(), FFBlocks.DEAD_FLOWER_CORAL_WALL_FAN.get(), FFProperties.ItemP.GENERIC, Direction.DOWN));
    public static final Supplier<Item> DEAD_HAMMER_CORAL_FAN = register("dead_hammer_coral_fan", () -> new StandingAndWallBlockItem(FFBlocks.DEAD_HAMMER_CORAL_FAN.get(), FFBlocks.DEAD_HAMMER_CORAL_WALL_FAN.get(), FFProperties.ItemP.GENERIC, Direction.DOWN));

    //NOVAJELLY
    public static final Supplier<Item> NOVAJELLY_SPAWN_EGG = register("novajelly_spawn_egg", () -> new SpawnEggItem(FFEntities.NOVAJELLY.get(), 0x1c6165, 0x71d683, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> NOVAJELLY_BUCKET = register("novajelly_bucket", () -> new MobBucketItem(FFEntities.NOVAJELLY.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //MISC ENTITIES
    public static final Supplier<Item> SEA_OTTER_SPAWN_EGG = register("sea_otter_spawn_egg", () -> new SpawnEggItem(FFEntities.SEA_OTTER.get(), 0x5c463a, 0xb19a7d, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> SEA_URCHIN_SPAWN_EGG = register("sea_urchin_spawn_egg", () -> new SpawnEggItem(FFEntities.SEA_URCHIN.get(), 0x302231, 0x5f4c5d, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> SEA_URCHIN_BUCKET = register("sea_urchin_bucket", () -> new MobBucketItem(FFEntities.SEA_URCHIN.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //NO ENTITY FISH
    public static final Supplier<Item> KINDLEFIN = register("kindlefin", () -> new FireFoodItem(FFProperties.ItemP.KINDLEFIN));
    public static final Supplier<Item> ANIMA_SOLA = register("anima_sola", () -> new Item(FFProperties.ItemP.ANIMA_SOLA));
    public static final Supplier<Item> QUARTZFIN = register("quartzfin", () -> new Item(FFProperties.ItemP.QUARTZFIN));

    //MAGMAFIN
    public static final Supplier<Item> MAGMAFIN_SPAWN_EGG = register("magmafin_spawn_egg", () -> new SpawnEggItem(FFEntities.MAGMAFIN.get(), 0x442727, 0x713413, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> MAGMAFIN = register("magmafin", () -> new Item(FFProperties.ItemP.MAGMAFIN));
    public static final Supplier<Item> MAGMAFIN_BUCKET = register("magmafin_bucket", () -> new MobBucketItem(FFEntities.MAGMAFIN.get(), Fluids.LAVA, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //BONE FISH
    public static final Supplier<Item> BONE_FISH = register("bone_fish", () -> new Item(FFProperties.ItemP.BONE_FISH));

    //MACKEREL
    public static final Supplier<Item> MACKEREL_SPAWN_EGG = register("mackerel_spawn_egg", () -> new SpawnEggItem(FFEntities.MACKEREL.get(), 0x5ba799, 0x2d7997, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> MACKEREL = register("mackerel", () -> new Item(FFProperties.ItemP.MACKEREL));
    public static final Supplier<Item> COOKED_MACKEREL = register("cooked_mackerel", () -> new Item(FFProperties.ItemP.COOKED_MACKEREL));
    public static final Supplier<Item> MACKEREL_BUCKET = register("mackerel_bucket", () -> new MobBucketItem(FFEntities.MACKEREL.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //SACABAMBASPIS
    public static final Supplier<Item> SACABAMBASPIS_SPAWN_EGG = register("sacabambaspis_spawn_egg", () -> new SpawnEggItem(FFEntities.SACABAMBASPIS.get(), 0x68564b, 0xb9a78b, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> SACABAMBASPIS = register("sacabambaspis", () -> new Item(FFProperties.ItemP.SACABAMBASPIS));
    public static final Supplier<Item> COOKED_SACABAMBASPIS = register("cooked_sacabambaspis", () -> new Item(FFProperties.ItemP.COOKED_SACABAMBASPIS));
    public static final Supplier<Item> SACABAMBASPIS_BUCKET = register("sacabambaspis_bucket", () -> new MobBucketItem(FFEntities.SACABAMBASPIS.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //GOLDFISH
    public static final Supplier<Item> GOLDFISH_SPAWN_EGG = register("goldfish_spawn_egg", () -> new SpawnEggItem(FFEntities.GOLDFISH.get(), 0xf6721e, 0xffaa21, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> GOLDFISH = register("goldfish", () -> new UseTimeItem(48, FFProperties.ItemP.GOLDFISH));
    public static final Supplier<Item> COOKED_GOLDFISH = register("cooked_goldfish", () -> new UseTimeItem(16, FFProperties.ItemP.COOKED_GOLDFISH));
    public static final Supplier<Item> GOLDFISH_BUCKET = register("goldfish_bucket", () -> new MobBucketItem(FFEntities.GOLDFISH.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //TETRA
    public static final Supplier<Item> TETRA_SPAWN_EGG = register("tetra_spawn_egg", () -> new SpawnEggItem(FFEntities.TETRA.get(), 0x7a1e30, 0x21c2eb, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> TETRA = register("tetra", () -> new Item(FFProperties.ItemP.TETRA));
    public static final Supplier<Item> COOKED_TETRA = register("cooked_tetra", () -> new Item(FFProperties.ItemP.COOKED_TETRA));
    public static final Supplier<Item> TETRA_BUCKET = register("tetra_bucket", () -> new MobBucketItem(FFEntities.TETRA.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //BASS
    public static final Supplier<Item> BASS_SPAWN_EGG = register("bass_spawn_egg", () -> new SpawnEggItem(FFEntities.BASS.get(), 0xaaac41, 0xaa9c7b, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> BASS = register("bass", () -> new Item(FFProperties.ItemP.BASS));
    public static final Supplier<Item> COOKED_BASS = register("cooked_bass", () -> new Item(FFProperties.ItemP.COOKED_BASS));
    public static final Supplier<Item> BASS_BUCKET = register("bass_bucket", () -> new MobBucketItem(FFEntities.BASS.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //RED SNAPPER
    public static final Supplier<Item> RED_SNAPPER_SPAWN_EGG = register("red_snapper_spawn_egg", () -> new SpawnEggItem(FFEntities.RED_SNAPPER.get(), 0xc34a4a, 0xeaa099, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> RED_SNAPPER = register("red_snapper", () -> new Item(FFProperties.ItemP.RED_SNAPPER));
    public static final Supplier<Item> COOKED_RED_SNAPPER = register("cooked_red_snapper", () -> new Item(FFProperties.ItemP.COOKED_RED_SNAPPER));
    public static final Supplier<Item> RED_SNAPPER_BUCKET = register("red_snapper_bucket", () -> new MobBucketItem(FFEntities.RED_SNAPPER.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //SILVER FISH
    public static final Supplier<Item> SILVER_FISH_SPAWN_EGG = register("silver_fish_spawn_egg", () -> new SpawnEggItem(FFEntities.SILVER_FISH.get(), 0xafb0a6, 0xdce1dc, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> SILVER_FISH = register("silver_fish", () -> new Item(FFProperties.ItemP.SILVER_FISH));
    public static final Supplier<Item> COOKED_SILVER_FISH = register("cooked_silver_fish", () -> new Item(FFProperties.ItemP.COOKED_SILVER_FISH));
    public static final Supplier<Item> SILVER_FISH_BUCKET = register("silver_fish_bucket", () -> new MobBucketItem(FFEntities.SILVER_FISH.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //CARBONFIN
    public static final Supplier<Item> CARBONFIN_SPAWN_EGG = register("carbonfin_spawn_egg", () -> new SpawnEggItem(FFEntities.CARBONFIN.get(), 0x2b232d, 0x393e46, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> CARBONFIN = register("carbonfin", () -> new Item(FFProperties.ItemP.CARBONFIN));
    public static final Supplier<Item> CARBONFIN_BUCKET = register("carbonfin_bucket", () -> new MobBucketItem(FFEntities.CARBONFIN.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //AMEFISH
    public static final Supplier<Item> AMEFISH_SPAWN_EGG = register("amefish_spawn_egg", () -> new SpawnEggItem(FFEntities.AMEFISH.get(), 0x8d6acc, 0xe3b2ee, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> AMEFISH = register("amefish", () -> new Item(FFProperties.ItemP.AMEFISH));
    public static final Supplier<Item> AMEFISH_BUCKET = register("amefish_bucket", () -> new MobBucketItem(FFEntities.AMEFISH.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //CARP
    public static final Supplier<Item> CARP_SPAWN_EGG = register("carp_spawn_egg", () -> new SpawnEggItem(FFEntities.CARP.get(), 0x979b68, 0xd0cb9f, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> CARP = register("carp", () -> new Item(FFProperties.ItemP.CARP));
    public static final Supplier<Item> COOKED_CARP = register("cooked_carp", () -> new Item(FFProperties.ItemP.COOKED_CARP));
    public static final Supplier<Item> CARP_BUCKET = register("carp_bucket", () -> new MobBucketItem(FFEntities.CARP.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //SANDFISH
    public static final Supplier<Item> SANDFISH_SPAWN_EGG = register("sandfish_spawn_egg", () -> new SpawnEggItem(FFEntities.SANDFISH.get(), 0xc09c73, 0xe7e4bb, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> SANDFISH = register("sandfish", () -> new Item(FFProperties.ItemP.SANDFISH));
    public static final Supplier<Item> COOKED_SANDFISH = register("cooked_sandfish", () -> new Item(FFProperties.ItemP.COOKED_SANDFISH));
    public static final Supplier<Item> SANDFISH_BUCKET = register("sandfish_bucket", () -> new MobBucketItem(FFEntities.SANDFISH.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //TILAPIA
    public static final Supplier<Item> TILAPIA_SPAWN_EGG = register("tilapia_spawn_egg", () -> new SpawnEggItem(FFEntities.TILAPIA.get(), 0x869a8c, 0xcfd2bc, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> TILAPIA = register("tilapia", () -> new Item(FFProperties.ItemP.TILAPIA));
    public static final Supplier<Item> COOKED_TILAPIA = register("cooked_tilapia", () -> new Item(FFProperties.ItemP.COOKED_TILAPIA));
    public static final Supplier<Item> TILAPIA_BUCKET = register("tilapia_bucket", () -> new MobBucketItem(FFEntities.TILAPIA.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //RAINBOW TROUT
    public static final Supplier<Item> RAINBOW_TROUT_SPAWN_EGG = register("rainbow_trout_spawn_egg", () -> new SpawnEggItem(FFEntities.RAINBOW_TROUT.get(), 0xc6335d, 0x627c2b, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> RAINBOW_TROUT = register("rainbow_trout", () -> new Item(FFProperties.ItemP.RAINBOW_TROUT));
    public static final Supplier<Item> RAINBOW_TROUT_BUCKET = register("rainbow_trout_bucket", () -> new MobBucketItem(FFEntities.RAINBOW_TROUT.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //PARROTFISH
    public static final Supplier<Item> PARROTFISH_SPAWN_EGG = register("parrotfish_spawn_egg", () -> new SpawnEggItem(FFEntities.PARROTFISH.get(), 0x4c45a2, 0x25bbe4, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> PARROTFISH = register("parrotfish", () -> new Item(FFProperties.ItemP.PARROTFISH));
    public static final Supplier<Item> PARROTFISH_BUCKET = register("parrotfish_bucket", () -> new MobBucketItem(FFEntities.PARROTFISH.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //BLUEGILL
    public static final Supplier<Item> BLUEGILL_SPAWN_EGG = register("bluegill_spawn_egg", () -> new SpawnEggItem(FFEntities.BLUEGILL.get(), 0x6c96af, 0xbb8062, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> BLUEGILL = register("bluegill", () -> new Item(FFProperties.ItemP.BLUEGILL));
    public static final Supplier<Item> COOKED_BLUEGILL = register("cooked_bluegill", () -> new Item(FFProperties.ItemP.COOKED_BLUEGILL));
    public static final Supplier<Item> BLUEGILL_BUCKET = register("bluegill_bucket", () -> new MobBucketItem(FFEntities.BLUEGILL.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //CROWNFISH
    public static final Supplier<Item> CROWNFISH_SPAWN_EGG = register("crownfish_spawn_egg", () -> new SpawnEggItem(FFEntities.CROWNFISH.get(), 0xc32d4a, 0xfbcb2b, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> CROWNFISH = register("crownfish", () -> new Item(FFProperties.ItemP.CROWNFISH));
    public static final Supplier<Item> CROWNFISH_BUCKET = register("crownfish_bucket", () -> new MobBucketItem(FFEntities.CROWNFISH.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //RAZORBACK
    public static final Supplier<Item> RAZORBACK_SPAWN_EGG = register("razorback_spawn_egg", () -> new SpawnEggItem(FFEntities.RAZORBACK.get(), 0x5c7f48, 0xe1bc26, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> RAZORBACK = register("razorback", () -> new Item(FFProperties.ItemP.RAZORBACK));
    public static final Supplier<Item> COOKED_RAZORBACK = register("cooked_razorback", () -> new Item(FFProperties.ItemP.COOKED_RAZORBACK));
    public static final Supplier<Item> RAZORBACK_BUCKET = register("razorback_bucket", () -> new MobBucketItem(FFEntities.RAZORBACK.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //OARFISH
    public static final Supplier<Item> OARFISH_SPAWN_EGG = register("oarfish_spawn_egg", () -> new SpawnEggItem(FFEntities.OARFISH.get(), 0xa4a39e, 0xb05a4e, FFProperties.ItemP.GENERIC));

    //FUR BEARING TROUT
    public static final Supplier<Item> FUR_BEARING_TROUT_SPAWN_EGG = register("fur_bearing_trout_spawn_egg", () -> new SpawnEggItem(FFEntities.FUR_BEARING_TROUT.get(), 0xe3e0cc, 0x738944, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> FUR_BEARING_TROUT = register("fur_bearing_trout", () -> new Item(FFProperties.ItemP.FUR_BEARING_TROUT));
    public static final Supplier<Item> COOKED_FUR_BEARING_TROUT = register("cooked_fur_bearing_trout", () -> new Item(FFProperties.ItemP.COOKED_FUR_BEARING_TROUT));
    public static final Supplier<Item> FUR_BEARING_TROUT_BUCKET = register("fur_bearing_trout_bucket", () -> new MobBucketItem(FFEntities.FUR_BEARING_TROUT.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //HERRING
    public static final Supplier<Item> HERRING_SPAWN_EGG = register("herring_spawn_egg", () -> new SpawnEggItem(FFEntities.HERRING.get(), 0x787d6c, 0xd8e5e0, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> HERRING = register("herring", () -> new Item(FFProperties.ItemP.HERRING));
    public static final Supplier<Item> COOKED_HERRING = register("cooked_herring", () -> new Item(FFProperties.ItemP.COOKED_HERRING));
    public static final Supplier<Item> HERRING_BUCKET = register("herring_bucket", () -> new MobBucketItem(FFEntities.HERRING.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //RED HERRING
    public static final Supplier<Item> RED_HERRING_SPAWN_EGG = register("red_herring_spawn_egg", () -> new SpawnEggItem(FFEntities.RED_HERRING.get(), 0xb12138, 0xfdceb2, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> RED_HERRING = register("red_herring", () -> new Item(FFProperties.ItemP.HERRING));
    public static final Supplier<Item> RED_HERRING_BUCKET = register("red_herring_bucket", () -> new MobBucketItem(FFEntities.RED_HERRING.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //SLIMEFISH
    public static final Supplier<Item> SLIMEFISH_SPAWN_EGG = register("slimefish_spawn_egg", () -> new SpawnEggItem(FFEntities.SLIMEFISH.get(), 0x44733f, 0x8cd782, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> SLIMEFISH = register("slimefish", () -> new Item(FFProperties.ItemP.SLIMEFISH));
    public static final Supplier<Item> SLIMEFISH_BUCKET = register("slimefish_bucket", () -> new MobBucketItem(FFEntities.SLIMEFISH.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //CUMULONIMBASS
    public static final Supplier<Item> CUMULONIMBASS_SPAWN_EGG = register("cumulonimbass_spawn_egg", () -> new SpawnEggItem(FFEntities.CUMULONIMBASS.get(), 0x929896, 0x4f666b, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> CUMULONIMBASS = register("cumulonimbass", () -> new Item(FFProperties.ItemP.CUMULONIMBASS));
    public static final Supplier<Item> CUMULONIMBASS_BUCKET = register("cumulonimbass_bucket", () -> new MobBucketItem(FFEntities.CUMULONIMBASS.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //STRATUSPAWN
    public static final Supplier<Item> STRATUSPAWN_SPAWN_EGG = register("stratuspawn_spawn_egg", () -> new SpawnEggItem(FFEntities.STRATUSPAWN.get(), 0xebefed, 0xacbfcf, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> STRATUSPAWN = register("stratuspawn", () -> new Item(FFProperties.ItemP.STRATUSPAWN));
    public static final Supplier<Item> STRATUSPAWN_BUCKET = register("stratuspawn_bucket", () -> new MobBucketItem(FFEntities.STRATUSPAWN.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //DR. ZEUS
    //public static final Supplier<Item> DRZEUS_SPAWN_EGG = register("drzeus_spawn_egg", () -> new SpawnEggItem(FFEntities.DRZEUS.get(), 0xa96580, 0xd7b667, FFProperties.ItemP.GENERIC));
    //public static final Supplier<Item> DRZEUS = register("drzeus", () -> new DrZeusItem(FFProperties.ItemP.EPIC_UNSTACKABLE.component(DataComponents.CUSTOM_DATA, CustomData.EMPTY)));
    //public static final Supplier<Item> DRZEUS_BUCKET = register("drzeus_bucket", () -> new MobBucketItem(FFEntities.DRZEUS.get(), Fluids.WATER, SoundEvents.LIGHTNING_BOLT_THUNDER, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    public static Supplier<Item> register(String id, Supplier<Item> supplier) {
        return RLServices.REGISTRY.registerItem(FishyFiesta.MOD_ID, id, supplier);
    }

    public static void load() {
    }
}
