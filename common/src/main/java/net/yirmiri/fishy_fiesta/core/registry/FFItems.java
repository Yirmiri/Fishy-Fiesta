package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.*;
import net.minecraft.world.level.material.Fluids;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.item.CrownItem;
import net.yirmiri.fishy_fiesta.common.item.UseTimeItem;
import net.yirmiri.fishy_fiesta.common.util.FFProperties;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.init.FFTrimPatterns;

import java.util.function.Supplier;

public class FFItems {
    //FISHING HOOKS
    public static final Supplier<Item> IRON_HOOK = register("iron_hook", () -> new Item(FFProperties.ItemP.GENERIC_UNSTACKABLE));
    public static final Supplier<Item> GOLDEN_HOOK = register("golden_hook", () -> new Item(FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //MISC
    public static final Supplier<Item> CROWN = register("crown", () -> new CrownItem(FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //COLLECTABLES
    public static final Supplier<Item> WAVE_ARMOR_TRIM_SMITHING_TEMPLATE = register("wave_armor_trim_smithing_template", () -> SmithingTemplateItem.createArmorTrimTemplate(FFTrimPatterns.WAVE));
    public static final Supplier<Item> MEANDER_BANNER_PATTERN = register("meander_banner_pattern", () -> new BannerPatternItem(FFTags.BannerT.MEANDER, FFProperties.ItemP.UNCOMMON_UNSTACKABLE));

    //PEARL
    public static final Supplier<Item> SILVER_PEARL = register("silver_pearl", () -> new Item(FFProperties.ItemP.UNCOMMON));
//    public static final Supplier<Item> SILVER_PEARL_LANTERN = register("silver_pearl_lantern", () -> new BlockItem(FFBlocks.SILVER_PEARL_LANTERN.get(), FFProperties.ItemP.UNCOMMON));
//    public static final Supplier<Item> SILVER_PEARL_BLOCK = register("silver_pearl_block", () -> new BlockItem(FFBlocks.SILVER_PEARL_BLOCK.get(), FFProperties.ItemP.UNCOMMON));

    public static final Supplier<Item> MURKY_PEARL = register("murky_pearl", () -> new Item(FFProperties.ItemP.RARE));
//    public static final Supplier<Item> MURKY_PEARL_LANTERN = register("murky_pearl_lantern", () -> new BlockItem(FFBlocks.MURKY_PEARL_LANTERN.get(), FFProperties.ItemP.RARE));
//    public static final Supplier<Item> MURKY_PEARL_BLOCK = register("murky_pearl_block", () -> new BlockItem(FFBlocks.MURKY_PEARL_BLOCK.get(), FFProperties.ItemP.RARE));

    public static final Supplier<Item> ROSE_PEARL = register("rose_pearl", () -> new Item(FFProperties.ItemP.EPIC));
//    public static final Supplier<Item> ROSE_PEARL_LANTERN = register("rose_pearl_lantern", () -> new BlockItem(FFBlocks.ROSE_PEARL_LANTERN.get(), FFProperties.ItemP.EPIC));
//    public static final Supplier<Item> ROSE_PEARL_BLOCK = register("rose_pearl_block", () -> new BlockItem(FFBlocks.ROSE_PEARL_BLOCK.get(), FFProperties.ItemP.EPIC));

    //MACKEREL
    public static final Supplier<Item> MACKEREL_SPAWN_EGG = register("mackerel_spawn_egg", () -> new SpawnEggItem(FFEntities.MACKEREL.get(), 0x5ba799, 0x2d7997, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> MACKEREL = register("mackerel", () -> new Item(FFProperties.ItemP.MACKEREL));
    public static final Supplier<Item> COOKED_MACKEREL = register("cooked_mackerel", () -> new Item(FFProperties.ItemP.COOKED_MACKEREL));
    public static final Supplier<Item> MACKEREL_BUCKET = register("mackerel_bucket", () -> new MobBucketItem(FFEntities.MACKEREL.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //SACABAMBASPIS
    public static final Supplier<Item> SACABAMBASPIS_SPAWN_EGG = register("sacabambaspis_spawn_egg", () -> new SpawnEggItem(FFEntities.SACABAMBASPIS.get(), 0x68564b, 0xb9a78b, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> SACABAMBASPIS = register("sacabambaspis", () -> new Item(FFProperties.ItemP.SACABAMBASPIS));
    public static final Supplier<Item> SACABAMBASPIS_BUCKET = register("sacabambaspis_bucket", () -> new MobBucketItem(FFEntities.SACABAMBASPIS.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    //GOLDFISH
    public static final Supplier<Item> GOLDFISH_SPAWN_EGG = register("goldfish_spawn_egg", () -> new SpawnEggItem(FFEntities.GOLDFISH.get(), 0xf6721e, 0xffaa21, FFProperties.ItemP.GENERIC));
    public static final Supplier<Item> GOLDFISH = register("goldfish", () -> new UseTimeItem(48, FFProperties.ItemP.GOLDFISH));
    public static final Supplier<Item> GOLDFISH_BUCKET = register("goldfish_bucket", () -> new MobBucketItem(FFEntities.GOLDFISH.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, FFProperties.ItemP.GENERIC_UNSTACKABLE));

    public static Supplier<Item> register(String id, Supplier<Item> supplier) {
        return RLServices.REGISTRY.registerItem(FishyFiesta.MOD_ID, id, supplier);
    }

    public static void loadItems() {
    }
}
