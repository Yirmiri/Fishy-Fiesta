package net.azurune.fishy_fiesta.util;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.minecraft.block.Block;
import net.minecraft.block.entity.BannerPattern;
import net.minecraft.entity.EntityType;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;

public class FFTags {
    public static class BlockT {
        public static final TagKey<Block> CRATES = TagKey.of(RegistryKeys.BLOCK, Identifier.of(FishyFiesta.MOD_ID, "crates"));
        public static final TagKey<Block> PEARL_BLOCKS = TagKey.of(RegistryKeys.BLOCK, Identifier.of(FishyFiesta.MOD_ID, "pearl_blocks"));
    }

    public static class ItemT {
        public static final TagKey<Item> WEIGHTED_FISH = TagKey.of(RegistryKeys.ITEM, Identifier.of(FishyFiesta.MOD_ID, "weighted_fish"));
        public static final TagKey<Item> PARROTFISH_LARGE_FOODS = TagKey.of(RegistryKeys.ITEM, Identifier.of(FishyFiesta.MOD_ID, "parrotfish_large_foods"));
        public static final TagKey<Item> PARROTFISH_SMALL_FOODS = TagKey.of(RegistryKeys.ITEM, Identifier.of(FishyFiesta.MOD_ID, "parrotfish_small_foods"));
        public static final TagKey<Item> JUNK_ITEMS = TagKey.of(RegistryKeys.ITEM, Identifier.of(FishyFiesta.MOD_ID, "junk_items"));
        public static final TagKey<Item> FISH_ABOVE_100LBS = TagKey.of(RegistryKeys.ITEM, Identifier.of(FishyFiesta.MOD_ID, "fish_above_100lbs"));
    }

    public static class BiomeT {
        //FISHING CLIMATES
        public static final TagKey<Biome> HAS_MODDED_FISHING_TABLES = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "has_modded_fishing_tables"));
        public static final TagKey<Biome> FISHING_IN_FOREST = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "fishing_in_forest"));
        public static final TagKey<Biome> FISHING_IN_RIVER = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "fishing_in_river"));
        public static final TagKey<Biome> FISHING_IN_SWAMP = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "fishing_in_swamp"));
        public static final TagKey<Biome> FISHING_IN_DESERT = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "fishing_in_desert"));

        //FISH SPAWNING
        public static final TagKey<Biome> MACKEREL_SPAWNS_IN = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "mackerel_spawns_in"));
        public static final TagKey<Biome> GOLDFISH_SPAWNS_IN = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "goldfish_spawns_in"));
        public static final TagKey<Biome> JUNE_SUCKER_SPAWNS_IN = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "june_sucker_spawns_in"));
        public static final TagKey<Biome> SHRIMP_SPAWNS_IN = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "shrimp_spawns_in"));
        public static final TagKey<Biome> SACABAMBASPIS_SPAWNS_IN = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "sacabambaspis_spawns_in"));
        public static final TagKey<Biome> RED_SNAPPER_SPAWNS_IN = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "red_snapper_spawns_in"));
        public static final TagKey<Biome> TETRA_SPAWNS_IN = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "tetra_spawns_in"));
        public static final TagKey<Biome> CROWNFISH_SPAWNS_IN = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "crownfish_spawns_in"));
        public static final TagKey<Biome> MOSSFIN_SPAWNS_IN = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "mossfin_spawns_in"));
        public static final TagKey<Biome> RAINBOW_TROUT_SPAWNS_IN = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "rainbow_trout_spawns_in"));
        public static final TagKey<Biome> CARP_SPAWNS_IN = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "carp_spawns_in"));
        public static final TagKey<Biome> PARROTFISH_SPAWNS_IN = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "parrotfish_spawns_in"));
        public static final TagKey<Biome> HECTORFISH_SPAWNS_IN = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "hectorfish_spawns_in"));
        public static final TagKey<Biome> KOI_SPAWNS_IN = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "koi_spawns_in"));
        public static final TagKey<Biome> SILVER_FISH_CAN_SPAWN_IN = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "silver_fish_can_spawn_in"));
        public static final TagKey<Biome> BASS_SPAWNS_IN = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "bass_spawns_in"));
        public static final TagKey<Biome> CORNETFISH_SPAWNS_IN = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "cornetfish_spawns_in"));
        public static final TagKey<Biome> OARFISH_SPAWNS_IN = TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, "oarfish_spawn_in"));
    }

    public static class BannerT {
        public static final TagKey<BannerPattern> MEANDER = TagKey.of(RegistryKeys.BANNER_PATTERN, Identifier.of(FishyFiesta.MOD_ID, "pattern_item/meander"));
    }

    public static class EntityT {
        public static final TagKey<EntityType<?>> MOD_FISH = TagKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(FishyFiesta.MOD_ID, "mod_fish"));
        public static final TagKey<EntityType<?>> SHOCKING_IMMUNE = TagKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(FishyFiesta.MOD_ID, "shocking_immune"));
    }
}
