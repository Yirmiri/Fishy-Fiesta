package net.yirmiri.fishy_fiesta.core.init;

import net.azurune.runiclib.RunicLib;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.yirmiri.fishy_fiesta.FishyFiesta;

public class FFTags {
    public static class BlockT {
        //MISC
        public static final TagKey<Block> ROE = create("roe");
        public static final TagKey<Block> ILMENITE_ORE_REPLACEABLE = create("ilmenite_ore_replaceable");
        public static final TagKey<Block> OCEAN_ORE_REPLACEABLE = create("ocean_ore_replaceable");
        public static final TagKey<Block> MATTOCK_MINEABLE = create("mattock_mineable");
        public static final TagKey<Block> WATER_OVERLAY_BLACKLISTED = create("water_overlay_blacklisted");
        public static final TagKey<Block> UNDERWATER_SOIL = create("underwater_soil");

        private static TagKey<Block> create(String id) {
            return TagKey.create(Registries.BLOCK, RunicLib.customid(FishyFiesta.MOD_ID, id));
        }
    }

    public static class ItemT {
        //MISC
        public static final TagKey<Item> FISHING_HOOKS = create("fishing_hooks");
        public static final TagKey<Item> MOLDING_TEMPLATES = create("molding_templates");
        public static final TagKey<Item> HOOKABLE = create("hookable");
        public static final TagKey<Item> MOLDABLE = create("moldable");
        public static final TagKey<Item> FILLED_ILMENITE_BUCKETS = create("filled_ilmenite_buckets");
        public static final TagKey<Item> WOODEN_CRATE_KEYS = create("wooden_crate_keys");
        public static final TagKey<Item> METAL_CRATE_KEYS = create("metal_crate_keys");
        public static final TagKey<Item> RUSTY_CRATE_KEYS = create("rusty_crate_keys");
        public static final TagKey<Item> APRIL_FOOLS_TOOLTIP_WHITELISTED = create("april_fools_tooltip_whitelisted");
        public static final TagKey<Item> HAS_APRIL_FOOLS_WEIGHT = create("has_april_fools_weight");
        public static final TagKey<Item> PEARLS = create("pearls");

        private static TagKey<Item> create(String id) {
            return TagKey.create(Registries.ITEM, RunicLib.customid(FishyFiesta.MOD_ID, id));
        }
    }

    public static class EntityTypeT {
        //MISC
        public static final TagKey<EntityType<?>> FISHY_FIESTA_FISHES = create("fishy_fiesta_fishes");

        private static TagKey<EntityType<?>> create(String id) {
            return TagKey.create(Registries.ENTITY_TYPE, RunicLib.customid(FishyFiesta.MOD_ID, id));
        }
    }

    public static class BiomeT {
        //MISC
        public static final TagKey<Biome> DISABLES_OCEAN_MONUMENTS = create("disables_ocean_monuments");
        public static final TagKey<Biome> BOTTLED_MESSAGE_COMPATIBLE = create("bottled_message_compatible");

        //BIOME FISHING
        public static final TagKey<Biome> HAS_MODDED_FISHING_TABLES = create("has_modded_fishing_tables");
        public static final TagKey<Biome> HAS_LAVA_FISHING_TABLES = create("has_lava_fishing_tables");
        public static final TagKey<Biome> FISHING_IN_FOREST = create("fishing_in_forest");
        public static final TagKey<Biome> FISHING_IN_SWAMP = create("fishing_in_swamp");
        public static final TagKey<Biome> FISHING_IN_RIVER = create("fishing_in_river");
        public static final TagKey<Biome> FISHING_IN_COLD_RIVER = create("fishing_in_cold_river");
        public static final TagKey<Biome> FISHING_IN_SNOWY_FOREST = create("fishing_in_snowy_forest");
        public static final TagKey<Biome> FISHING_IN_JUNGLE = create("fishing_in_jungle");
        public static final TagKey<Biome> FISHING_IN_DESERT = create("fishing_in_desert");
        public static final TagKey<Biome> FISHING_IN_BEACH = create("fishing_in_beach");
        public static final TagKey<Biome> FISHING_IN_TEMPERATE_OCEAN = create("fishing_in_temperature_ocean");
        public static final TagKey<Biome> FISHING_IN_COLD_OCEAN = create("fishing_in_cold_ocean");
        public static final TagKey<Biome> FISHING_IN_FROZEN_OCEAN = create("fishing_in_frozen_ocean");
        public static final TagKey<Biome> FISHING_IN_WARM_OCEAN = create("fishing_in_warm_ocean");
        public static final TagKey<Biome> FISHING_IN_MUSHROOM_ISLAND = create("fishing_in_mushroom_island");
        public static final TagKey<Biome> FISHING_IN_MOUNTAINS = create("fishing_in_mountain");
        public static final TagKey<Biome> FISHING_IN_LUSH_CAVES = create("fishing_in_lush_caves");

        //FEATURE SPAWNS
        public static final TagKey<Biome> BLUEPETRA_BOULDER_GENERATES_IN = create("bluepetra_boulder_generates_in");
        public static final TagKey<Biome> LARGE_BLUEPETRA_BOULDER_GENERATES_IN = create("large_bluepetra_boulder_generates_in");
        public static final TagKey<Biome> EXTRA_BLUEPETRA_BOULDER_GENERATES_IN = create("extra_bluepetra_boulder_generates_in");
        public static final TagKey<Biome> COLD_THERMAL_VENT_GENERATES_IN = create("cold_thermal_vent_generates_in");
        public static final TagKey<Biome> ALGID_TETRITE_GENERATES_IN = create("algid_tetrite_generates_in");
        public static final TagKey<Biome> TEPID_TETRITE_GENERATES_IN = create("tepid_tetrite_generates_in");
        public static final TagKey<Biome> CLEMENT_TETRITE_GENERATES_IN = create("clement_tetrite_generates_in");
        public static final TagKey<Biome> COPPER_ORE_NODE_GENERATES_IN = create("copper_ore_node_generates_in");
        public static final TagKey<Biome> BROMELIAD_GENERATES_IN = create("bromeliad_generates_in");
        public static final TagKey<Biome> VIOLA_BELLS_GENERATES_IN = create("viola_bells_generates_in");
        public static final TagKey<Biome> SCARLET_ROTALA_GENERATES_IN = create("scarlet_rotala_generates_in");

        //SPAWNS IN
        public static final TagKey<Biome> MACKEREL_SPAWNS_IN = create("mackerel_spawns_in");
        public static final TagKey<Biome> SACABAMBASPIS_SPAWNS_IN = create("sacabambaspis_spawns_in");
        public static final TagKey<Biome> GOLDFISH_SPAWNS_IN = create("goldfish_spawns_in");
        public static final TagKey<Biome> TETRA_SPAWNS_IN = create("tetra_spawns_in");
        public static final TagKey<Biome> BASS_SPAWNS_IN = create("bass_spawns_in");
        public static final TagKey<Biome> RED_SNAPPER_SPAWNS_IN = create("red_snapper_spawns_in");
        public static final TagKey<Biome> CARP_SPAWNS_IN = create("carp_spawns_in");
        public static final TagKey<Biome> SANDFISH_SPAWNS_IN = create("sandfish_spawns_in");
        public static final TagKey<Biome> TILAPIA_SPAWNS_IN = create("tilapia_spawns_in");
        public static final TagKey<Biome> MAGMAFIN_SPAWNS_IN = create("magmafin_spawns_in");
        public static final TagKey<Biome> FUR_BEARING_TROUT_SPAWNS_IN = create("fur_bearing_trout_spawns_in");
        public static final TagKey<Biome> SWORDFISH_SPAWNS_IN = create("swordfish_spawns_in");
        public static final TagKey<Biome> HERRING_SPAWNS_IN = create("herring_spawns_in");
        public static final TagKey<Biome> RAINBOW_TROUT_SPAWNS_IN = create("rainbow_trout_spawns_in");
        public static final TagKey<Biome> PARROTFISH_SPAWNS_IN = create("parrotfish_spawns_in");
        public static final TagKey<Biome> BLUEGILL_SPAWNS_IN = create("bluegill_spawns_in");
        public static final TagKey<Biome> RAZORBACK_SPAWNS_IN = create("razorback_spawns_in");
        public static final TagKey<Biome> OARFISH_SPAWNS_IN = create("oarfish_spawns_in");

        private static TagKey<Biome> create(String id) {
            return TagKey.create(Registries.BIOME, RunicLib.customid(FishyFiesta.MOD_ID, id));
        }
    }

    public static class BannerT {
        //WHY ARE THESE TAGS
        public static final TagKey<BannerPattern> MEANDER = create("pattern_item/meander");
        public static final TagKey<BannerPattern> LUNARY = create("pattern_item/lunary");
        public static final TagKey<BannerPattern> UNIVERSE = create("pattern_item/universe");

        private static TagKey<BannerPattern> create(String id) {
            return TagKey.create(Registries.BANNER_PATTERN, RunicLib.customid(FishyFiesta.MOD_ID, id));
        }
    }
}
