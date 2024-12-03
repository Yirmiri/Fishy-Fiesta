package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.item.*;
import net.azurune.fishy_fiesta.util.FFFoods;
import net.azurune.fishy_fiesta.util.FFProperties;
import net.azurune.fishy_fiesta.util.FFTags;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

import java.util.HashMap;
import java.util.Map;

public class FFItems {

    public static final Map<String, Item> CORAL_ITEMS = new HashMap<>();

    //FISH
    public static final Item MACKEREL_SPAWN_EGG = register("mackerel_spawn_egg", new SpawnEggItem(FFEntities.MACKEREL, 0x5ba799, 0x2d7997, new Item.Settings()));
    public static final Item MACKEREL = register("mackerel", new Item(FFProperties.ItemP.MACKEREL));
    public static final Item COOKED_MACKEREL = register("cooked_mackerel", new Item(FFProperties.ItemP.COOKED_MACKEREL));
    public static final Item MACKEREL_BUCKET = register("mackerel_bucket", new EntityBucketItem(FFEntities.MACKEREL, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, (FFProperties.ItemP.UNSTACKABLE)));

    public static final Item GOLDFISH_SPAWN_EGG = register("goldfish_spawn_egg", new SpawnEggItem(FFEntities.GOLDFISH, 0xff8900, 0xff6600, new Item.Settings()));
    public static final Item GOLDFISH = register("goldfish", new Item(FFProperties.ItemP.GOLDFISH));
    public static final Item GOLDFISH_BUCKET = register("goldfish_bucket", new EntityBucketItem(FFEntities.GOLDFISH, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, (FFProperties.ItemP.UNSTACKABLE)));

    public static final Item JUNE_SUCKER_SPAWN_EGG = register("june_sucker_spawn_egg", new SpawnEggItem(FFEntities.JUNE_SUCKER, 0xa6cdb4, 0x979486, new Item.Settings()));
    public static final Item JUNE_SUCKER = register("june_sucker", new Item(FFProperties.ItemP.JUNE_SUCKER));
    public static final Item COOKED_JUNE_SUCKER = register("cooked_june_sucker", new Item(FFProperties.ItemP.COOKED_JUNE_SUCKER));
    public static final Item JUNE_SUCKER_BUCKET = register("june_sucker_bucket", new EntityBucketItem(FFEntities.JUNE_SUCKER, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, (FFProperties.ItemP.UNSTACKABLE)));

    public static final Item SHRIMP_SPAWN_EGG = register("shrimp_spawn_egg", new SpawnEggItem(FFEntities.SHRIMP, 0xa78070, 0xdd5143, new Item.Settings()));
    public static final Item SHRIMP = register("shrimp", new Item(FFProperties.ItemP.SHRIMP));
    public static final Item FRIED_SHRIMP = register("fried_shrimp", new Item(FFProperties.ItemP.FRIED_SHRIMP));
    public static final Item SHRIMP_BUCKET = register("shrimp_bucket", new EntityBucketItem(FFEntities.SHRIMP, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, (FFProperties.ItemP.UNSTACKABLE)));

    public static final Item SACABAMBASPIS_SPAWN_EGG = register("sacabambaspis_spawn_egg", new SpawnEggItem(FFEntities.SACABAMBASPIS, 0x888072, 0x888072, new Item.Settings()));
    public static final Item SACABAMBASPIS = register("sacabambaspis", new Item(FFProperties.ItemP.SACABAMBASPIS));
    public static final Item SACABAMBASPIS_BUCKET = register("sacabambaspis_bucket", new EntityBucketItem(FFEntities.SACABAMBASPIS, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, (FFProperties.ItemP.UNSTACKABLE)));

    public static final Item TETRA_SPAWN_EGG = register("tetra_spawn_egg", new SpawnEggItem(FFEntities.TETRA, 0x0d91c9, 0xb54459, new Item.Settings()));
    public static final Item TETRA = register("tetra", new Item(FFProperties.ItemP.TETRA));
    public static final Item TETRA_BUCKET = register("tetra_bucket", new EntityBucketItem(FFEntities.TETRA, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, (FFProperties.ItemP.UNSTACKABLE)));

    public static final Item RED_SNAPPER_SPAWN_EGG = register("red_snapper_spawn_egg", new SpawnEggItem(FFEntities.RED_SNAPPER, 0xc34a4a, 0xfd948e, new Item.Settings()));
    public static final Item RED_SNAPPER = register("red_snapper", new Item(FFProperties.ItemP.RED_SNAPPER));
    public static final Item COOKED_RED_SNAPPER = register("cooked_red_snapper", new Item(FFProperties.ItemP.COOKED_RED_SNAPPER));
    public static final Item RED_SNAPPER_BUCKET = register("red_snapper_bucket", new EntityBucketItem(FFEntities.RED_SNAPPER, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, (FFProperties.ItemP.UNSTACKABLE)));

    public static final Item CROWNFISH_SPAWN_EGG = register("crownfish_spawn_egg", new SpawnEggItem(FFEntities.CROWNFISH, 0xc32d4a, 0x711f56, new Item.Settings()));
    public static final Item CROWNFISH = register("crownfish", new Item(FFProperties.ItemP.CROWNFISH));
    public static final Item CROWNFISH_BUCKET = register("crownfish_bucket", new EntityBucketItem(FFEntities.CROWNFISH, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, (FFProperties.ItemP.UNSTACKABLE_UNCOMMON)));

    public static final Item MOSSFIN_SPAWN_EGG = register("mossfin_spawn_egg", new SpawnEggItem(FFEntities.MOSSFIN, 0x6a8230, 0xf19645, new Item.Settings()));
    public static final Item MOSSFIN = register("mossfin", new Item(FFProperties.ItemP.MOSSFIN));
    public static final Item MOSSFIN_BUCKET = register("mossfin_bucket", new EntityBucketItem(FFEntities.MOSSFIN, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, (FFProperties.ItemP.UNSTACKABLE)));

    public static final Item RAINBOW_TROUT_SPAWN_EGG = register("rainbow_trout_spawn_egg", new SpawnEggItem(FFEntities.RAINBOW_TROUT, 0xdb4a7a, 0x52632c, new Item.Settings()));
    public static final Item RAINBOW_TROUT = register("rainbow_trout", new Item(FFProperties.ItemP.RAINBOW_TROUT));
    public static final Item COOKED_RAINBOW_TROUT = register("cooked_rainbow_trout", new Item(FFProperties.ItemP.COOKED_RAINBOW_TROUT));
    public static final Item RAINBOW_TROUT_BUCKET = register("rainbow_trout_bucket", new EntityBucketItem(FFEntities.RAINBOW_TROUT, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, (FFProperties.ItemP.UNSTACKABLE)));

    public static final Item CARP_SPAWN_EGG = register("carp_spawn_egg", new SpawnEggItem(FFEntities.CARP, 0x6a7350, 0x9e945f, new Item.Settings()));
    public static final Item CARP = register("carp", new Item(FFProperties.ItemP.CARP));
    public static final Item COOKED_CARP = register("cooked_carp", new Item(FFProperties.ItemP.COOKED_CARP));
    public static final Item CARP_BUCKET = register("carp_bucket", new EntityBucketItem(FFEntities.CARP, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, (FFProperties.ItemP.UNSTACKABLE)));

    public static final Item PARROTFISH_SPAWN_EGG = register("parrotfish_spawn_egg", new SpawnEggItem(FFEntities.PARROTFISH, 0x0058d9, 0x20cbde, new Item.Settings()));
    public static final Item PARROTFISH = register("parrotfish", new Item(FFProperties.ItemP.PARROTFISH));
    public static final Item PARROTFISH_BUCKET = register("parrotfish_bucket", new EntityBucketItem(FFEntities.PARROTFISH, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, (FFProperties.ItemP.UNSTACKABLE)));

    public static final Item SILVER_FISH_SPAWN_EGG = register("silver_fish_spawn_egg", new SpawnEggItem(FFEntities.SILVER_FISH, 0x91938d, 0xd4d5d4, new Item.Settings()));
    public static final Item SILVER_FISH = register("silver_fish", new Item(FFProperties.ItemP.SILVER_FISH));
    public static final Item SILVER_FISH_BUCKET = register("silver_fish_bucket", new EntityBucketItem(FFEntities.SILVER_FISH, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, (FFProperties.ItemP.UNSTACKABLE)));

    public static final Item KOI_SPAWN_EGG = register("koi_spawn_egg", new SpawnEggItem(FFEntities.KOI, 0xfbfffe, 0xf68450, new Item.Settings()));
    public static final Item KOI = register("koi", new Item(FFProperties.ItemP.KOI));
    public static final Item KOI_BUCKET = register("koi_bucket", new EntityBucketItem(FFEntities.KOI, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, (FFProperties.ItemP.UNSTACKABLE)));

    public static final Item BASS_SPAWN_EGG = register("bass_spawn_egg", new SpawnEggItem(FFEntities.BASS, 0x737238, 0xbaab81, new Item.Settings()));
    public static final Item BASS = register("bass", new Item(FFProperties.ItemP.BASS));
    public static final Item COOKED_BASS = register("cooked_bass", new Item(FFProperties.ItemP.COOKED_BASS));
    public static final Item BASS_BUCKET = register("bass_bucket", new EntityBucketItem(FFEntities.BASS, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, (FFProperties.ItemP.UNSTACKABLE)));

    public static final Item NOVAJELLY_SPAWN_EGG = register("novajelly_spawn_egg", new SpawnEggItem(FFEntities.NOVAJELLY, 0x2b2d43, 0x88ff88, new Item.Settings()));
    public static final Item NOVAJELLY_BUCKET = register("novajelly_bucket", new EntityBucketItem(FFEntities.NOVAJELLY, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, (FFProperties.ItemP.UNSTACKABLE)));

    public static final Item HECTORFISH_SPAWN_EGG = register("hectorfish_spawn_egg", new SpawnEggItem(FFEntities.HECTORFISH, 0x534191, 0xdfd9f3, new Item.Settings()));
    public static final Item HECTORFISH = register("hectorfish", new Item(FFProperties.ItemP.HECTORFISH));
    public static final Item HECTORFISH_BUCKET = register("hectorfish_bucket", new EntityBucketItem(FFEntities.HECTORFISH, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, (FFProperties.ItemP.UNSTACKABLE)));

    public static final Item CORNETFISH_SPAWN_EGG = register("cornetfish_spawn_egg", new SpawnEggItem(FFEntities.CORNETFISH, 0x6b828c, 0x5cb974, new Item.Settings()));
    public static final Item CORNETFISH = register("cornetfish", new Item(FFProperties.ItemP.CORNETFISH));
    public static final Item CORNETFISH_BUCKET = register("cornetfish_bucket", new EntityBucketItem(FFEntities.CORNETFISH, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, (FFProperties.ItemP.UNSTACKABLE)));

    public static final Item OARFISH_SPAWN_EGG = register("oarfish_spawn_egg", new SpawnEggItem(FFEntities.OARFISH, 0x959592, 0xc76254, new Item.Settings()));
    public static final Item OARFISH = register("oarfish", new Item(FFProperties.ItemP.OARFISH));
    public static final Item OARFISH_BUCKET = register("oarfish_bucket", new EntityBucketItem(FFEntities.OARFISH, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, (FFProperties.ItemP.UNSTACKABLE)));

    public static final Item RAZORBACK_SPAWN_EGG = register("razorback_spawn_egg", new SpawnEggItem(FFEntities.RAZORBACK, 0x3b4e30, 0xc5aa3d, new Item.Settings()));
    public static final Item RAZORBACK = register("razorback", new Item(FFProperties.ItemP.BASS));
    public static final Item COOKED_RAZORBACK = register("cooked_razorback", new Item(FFProperties.ItemP.COOKED_RAZORBACK));
    public static final Item RAZORBACK_BUCKET = register("razorback_bucket", new EntityBucketItem(FFEntities.RAZORBACK, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, (FFProperties.ItemP.UNSTACKABLE)));

    //INGREDIENTS
    public static final Item NOVAJELLY = register("novajelly", new Item(FFProperties.ItemP.GENERIC));
    public static final Item SILVER_PEARL = register("silver_pearl", new Item(FFProperties.ItemP.GENERIC));
    public static final Item MURKY_PEARL = register("murky_pearl", new Item(FFProperties.ItemP.GENERIC_UNCOMMON));
    public static final Item ROSE_PEARL = register("rose_pearl", new Item(FFProperties.ItemP.GENERIC_EPIC));

    //MISC
    public static final Item JELLYPUNCH_JUICE = register("jellypunch_juice", new JellypunchJuiceItem(FFProperties.ItemP.JELLYPUNCH, 32, FFFoods.JELLYPUNCH_DURATION, FFFoods.JELLYPUNCH_AMPLIFIER));
    public static final Item MESSAGE_IN_A_BOTTLE = register("message_in_a_bottle", new MessageInABottleItem(FFProperties.ItemP.MESSAGE_IN_A_BOTTLE));
    public static final Item WAVE_ARMOR_TRIM_SMITHING_TEMPLATE = register("wave_armor_trim_smithing_template", SmithingTemplateItem.of(FFArmorTrimPatterns.WAVE));
    public static final Item WAVETIDE_POTTERY_SHERD = register("wavetide_pottery_sherd", new Item(FFProperties.ItemP.GENERIC));
    public static final Item MEANDER_BANNER_PATTERN = register("meander_banner_pattern", new BannerPatternItem(FFTags.BannerT.MEANDER, FFProperties.ItemP.UNSTACKABLE_UNCOMMON));
    public static final Item RED_FISH = register("red_fish", new Item(FFProperties.ItemP.RED_FISH));
    public static final Item CROWN = register("crown", new HatItem(FFProperties.ItemP.UNSTACKABLE));

    //JUNK
    public static final Item CLUMP_OF_MOSS = register("clump_of_moss", new Item(FFProperties.ItemP.GENERIC));
    public static final Item BRITTLE_BOTTLE = register("brittle_bottle", new BrittleBottleItem(FFProperties.ItemP.GENERIC));
    public static final Item ANCIENT_GADGET = register("ancient_gadget", new Item(FFProperties.ItemP.GENERIC));
    public static final Item ANOMALOUS_DEVICE = register("anomalous_device", new Item(FFProperties.ItemP.GENERIC));
    public static final Item FRAGMENTED_UTENSIL = register("fragmented_utensil", new Item(FFProperties.ItemP.GENERIC));
    public static final Item STAINED_LENS = register("stained_lens", new Item(FFProperties.ItemP.GENERIC));
    public static final Item IRON_CAN = register("iron_can", new Item(FFProperties.ItemP.GENERIC));
    public static final Item COPPER_CAN = register("copper_can", new Item(FFProperties.ItemP.GENERIC));
    public static final Item CERAMIC_SHARDS = register("ceramic_shards", new Item(FFProperties.ItemP.GENERIC));
    public static final Item EMERALD_AMULET = register("emerald_amulet", new Item(FFProperties.ItemP.GENERIC));
    public static final Item SHATTERED_PIKE = register("shattered_pike", new Item(FFProperties.ItemP.GENERIC));
    public static final Item FRACTURED_BLADE = register("fractured_blade", new Item(FFProperties.ItemP.GENERIC));
    public static final Item FRAGMENTED_STAFF = register("fragmented_staff", new Item(FFProperties.ItemP.GENERIC));
    public static final Item BIZARRE_CD = register("bizarre_cd", new BizarreCDItem(FFProperties.ItemP.GENERIC));
    public static final Item TWISTED_BEAK = register("twisted_beak", new Item(FFProperties.ItemP.GENERIC));
    public static final Item FORGOTTEN_CROWN = register("forgotten_crown", new ForgottenCrownItem(FFProperties.ItemP.UNSTACKABLE));

    public static Item register(String id, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(FishyFiesta.MOD_ID, id), item);
    }

    public static void loadItems() {
    }
}
