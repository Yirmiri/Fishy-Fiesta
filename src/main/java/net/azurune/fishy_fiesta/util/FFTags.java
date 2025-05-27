package net.azurune.fishy_fiesta.util;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.minecraft.block.Block;
import net.minecraft.block.entity.BannerPattern;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;

public class FFTags {
    public static class BlockT {
        public static final TagKey<Block> CRATES = of("crates"); //used for an advancement and categorization
        public static final TagKey<Block> PEARL_BLOCKS = of("pearl_blocks"); //used for categorization

        private static TagKey<Block> of(String id) {
            return TagKey.of(RegistryKeys.BLOCK, Identifier.of(FishyFiesta.MOD_ID, id));
        }
    }

    public static class ItemT {
        public static final TagKey<Item> WEIGHTED_FISH = of("weighted_fish"); //used for weight tooltips
        public static final TagKey<Item> PARROTFISH_LARGE_FOODS = of("parrotfish_large_foods"); //100% chance to get sand from parrotfish
        public static final TagKey<Item> PARROTFISH_SMALL_FOODS = of("parrotfish_small_foods"); //50% chance to get sand from parrotfish
        public static final TagKey<Item> JUNK_ITEMS = of("junk_items"); //used for advancement and categorization
        public static final TagKey<Item> FISH_ABOVE_100LBS = of("fish_above_100lbs"); //used for advancement
        public static final TagKey<Item> CROWNS = of("crowns"); //changes yirmiri's skin

        private static TagKey<Item> of(String id) {
            return TagKey.of(RegistryKeys.ITEM, Identifier.of(FishyFiesta.MOD_ID, id));
        }
    }

    public static class BiomeT {
        //FISHING CLIMATES
        public static final TagKey<Biome> HAS_MODDED_FISHING_TABLES = of("has_modded_fishing_tables"); //gets biomes for modded fishing loot
        public static final TagKey<Biome> FISHING_IN_FOREST = of("fishing_in_forest"); //has oak forest fishing loot
        public static final TagKey<Biome> FISHING_IN_RIVER = of("fishing_in_river"); //has river/plains fishing loot
        public static final TagKey<Biome> FISHING_IN_SWAMP = of("fishing_in_swamp"); //has normal swamp fishing loot
        public static final TagKey<Biome> FISHING_IN_DESERT = of("fishing_in_desert"); //has desert fishing loot
        public static final TagKey<Biome> FISHING_IN_JUNGLE = of("fishing_in_jungle"); //has jungle fishing loot
        //post fishy fiesta depression arc tags (so i can keep track of stuff)
        public static final TagKey<Biome> FISHING_IN_OCEAN = of("fishing_in_ocean");
        public static final TagKey<Biome> FISHING_IN_TUNDRA = of("fishing_in_tundra");

        //FEATURES
        public static final TagKey<Biome> BLUEPETRA_BOULDER_GENERATES_IN = of("bluepetra_boulder_generates_in"); //biomes bluepetra boulders generate
        public static final TagKey<Biome> TEPID_TETRITE_GENERATES_IN = of("tepid_tetrite_generates_in"); //biomes tepid (warm) tetrite generate
        public static final TagKey<Biome> CLEMENT_TETRITE_GENERATES_IN = of("clement_tetrite_generates_in"); //biomes clement (hot) tetrite generate
        public static final TagKey<Biome> ALGID_TETRITE_GENERATES_IN = of("algid_tetrite_generates_in"); //biomes algid (cold) tetrite generate

        //FISH SPAWNING
        public static final TagKey<Biome> MACKEREL_SPAWNS_IN = of("mackerel_spawns_in");
        public static final TagKey<Biome> GOLDFISH_SPAWNS_IN = of("goldfish_spawns_in");
        public static final TagKey<Biome> JUNE_SUCKER_SPAWNS_IN = of("june_sucker_spawns_in");
        public static final TagKey<Biome> SHRIMP_SPAWNS_IN = of("shrimp_spawns_in");
        public static final TagKey<Biome> SACABAMBASPIS_SPAWNS_IN = of("sacabambaspis_spawns_in");
        public static final TagKey<Biome> RED_SNAPPER_SPAWNS_IN = of("red_snapper_spawns_in");
        public static final TagKey<Biome> TETRA_SPAWNS_IN = of("tetra_spawns_in");
        public static final TagKey<Biome> CROWNFISH_SPAWNS_IN = of("crownfish_spawns_in"); //todo: remove if never used before release
        public static final TagKey<Biome> MOSSFIN_SPAWNS_IN = of("mossfin_spawns_in");
        public static final TagKey<Biome> RAINBOW_TROUT_SPAWNS_IN = of("rainbow_trout_spawns_in");
        public static final TagKey<Biome> CARP_SPAWNS_IN = of("carp_spawns_in");
        public static final TagKey<Biome> PARROTFISH_SPAWNS_IN = of("parrotfish_spawns_in");
        public static final TagKey<Biome> HECTORFISH_SPAWNS_IN = of("hectorfish_spawns_in");
        public static final TagKey<Biome> KOI_SPAWNS_IN = of("koi_spawns_in");
        public static final TagKey<Biome> SILVER_FISH_CAN_SPAWN_IN = of("silver_fish_can_spawn_in");
        public static final TagKey<Biome> BASS_SPAWNS_IN = of("bass_spawns_in");
        public static final TagKey<Biome> CORNETFISH_SPAWNS_IN = of("cornetfish_spawns_in");
        public static final TagKey<Biome> OARFISH_SPAWNS_IN = of("oarfish_spawn_in");
        public static final TagKey<Biome> RAZORBACK_SPAWNS_IN = of("razorback_spawns_in");

        private static TagKey<Biome> of(String id) {
            return TagKey.of(RegistryKeys.BIOME, Identifier.of(FishyFiesta.MOD_ID, id));
        }
    }

    public static class BannerT {
        public static final TagKey<BannerPattern> MEANDER = of("pattern_item/meander");

        private static TagKey<BannerPattern> of(String id) {
            return TagKey.of(RegistryKeys.BANNER_PATTERN, Identifier.of(FishyFiesta.MOD_ID, id));
        }
    }

    public static class EntityT {
        public static final TagKey<EntityType<?>> MOD_FISH = of("mod_fish"); //used for categorization
        public static final TagKey<EntityType<?>> SHOCKING_IMMUNE = of("shocking_immune"); //mobs in this tag cannot be damaged by the shock damage type

        private static TagKey<EntityType<?>> of(String id) {
            return TagKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(FishyFiesta.MOD_ID, id));
        }
    }

    public static class EffectT {
        public static final TagKey<StatusEffect> IMMUNITY_REMOVES = of("immunity_removes"); //effects that are removed by immunity

        private static TagKey<StatusEffect> of(String id) {
            return TagKey.of(RegistryKeys.STATUS_EFFECT, Identifier.of(FishyFiesta.MOD_ID, id));
        }
    }
}
