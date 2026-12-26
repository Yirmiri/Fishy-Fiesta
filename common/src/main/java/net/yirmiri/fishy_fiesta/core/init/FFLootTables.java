package net.yirmiri.fishy_fiesta.core.init;

import net.azurune.runiclib.RunicLib;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;
import net.yirmiri.fishy_fiesta.FishyFiesta;

public class FFLootTables {
    //CRATE LOOT
    public static ResourceKey<LootTable> MOSSY_CRATE = register("gameplay/crates/mossy_crate");
    public static ResourceKey<LootTable> CHAINED_CRATE = register("gameplay/crates/chained_crate");

    public static ResourceKey<LootTable> MOSSY_METAL_CRATE = register("gameplay/crates/mossy_metal_crate");
    public static ResourceKey<LootTable> CHAINED_METAL_CRATE = register("gameplay/crates/chained_metal_crate");

    public static ResourceKey<LootTable> MOSSY_RUSTY_CRATE = register("gameplay/crates/mossy_rusty_crate");
    public static ResourceKey<LootTable> CHAINED_RUSTY_CRATE = register("gameplay/crates/chained_rusty_crate");

    //=====================FISHING=====================

    //CRATE TYPES
    public static ResourceKey<LootTable> OVERWORLD_CRATES = register("gameplay/fishing/overworld_crates");
    public static ResourceKey<LootTable> UNDERGROUND_CRATES = register("gameplay/fishing/underground_crates");
    public static ResourceKey<LootTable> SKY_CRATES = register("gameplay/fishing/sky_crates");
    public static ResourceKey<LootTable> NETHER_CRATES = register("gameplay/fishing/nether_crates");

    //GENERIC
    public static ResourceKey<LootTable> GENERIC_JUNK = register("gameplay/fishing/generic_junk");
    public static ResourceKey<LootTable> GENERIC_TREASURE = register("gameplay/fishing/generic_treasure");

    public static ResourceKey<LootTable> GENERIC_LAVA_FISHING = register("gameplay/fishing/biome/generic_lava");
    public static ResourceKey<LootTable> GENERIC_LAVA_FISH = register("gameplay/fishing/biome/generic_lava_fish");
    public static ResourceKey<LootTable> GENERIC_LAVA_JUNK = register("gameplay/fishing/biome/generic_lava_junk");
    public static ResourceKey<LootTable> GENERIC_LAVA_TREASURE = register("gameplay/fishing/biome/generic_lava_treasure");

    public static ResourceKey<LootTable> GENERIC_NETHER_FISHING = register("gameplay/fishing/biome/generic_nether");
    public static ResourceKey<LootTable> GENERIC_NETHER_FISH = register("gameplay/fishing/biome/generic_nether_fish");

    //BIOMES
    public static ResourceKey<LootTable> SKY_FISHING = register("gameplay/fishing/biome/sky");
    public static ResourceKey<LootTable> SKY_FISH = register("gameplay/fishing/biome/sky_fish");
    public static ResourceKey<LootTable> SKY_TREASURE = register("gameplay/fishing/biome/sky_treasure");

    public static ResourceKey<LootTable> CAVERN_FISHING = register("gameplay/fishing/biome/cavern");
    public static ResourceKey<LootTable> CAVERN_FISH = register("gameplay/fishing/biome/cavern_fish");
    public static ResourceKey<LootTable> CAVERN_JUNK = register("gameplay/fishing/biome/cavern_junk");
    public static ResourceKey<LootTable> CAVERN_TREASURE = register("gameplay/fishing/biome/cavern_treasure");

    public static ResourceKey<LootTable> DEEPSLATE_FISHING = register("gameplay/fishing/biome/deepslate");
    public static ResourceKey<LootTable> DEEPSLATE_FISH = register("gameplay/fishing/biome/deepslate_fish");

    public static ResourceKey<LootTable> LUSH_CAVES_FISHING = register("gameplay/fishing/biome/lush_caves");
    public static ResourceKey<LootTable> LUSH_CAVES_FISH = register("gameplay/fishing/biome/lush_caves_fish");

    public static ResourceKey<LootTable> FOREST_FISHING = register("gameplay/fishing/biome/forest");
    public static ResourceKey<LootTable> FOREST_FISH = register("gameplay/fishing/biome/forest_fish");

    public static ResourceKey<LootTable> RIVER_FISHING = register("gameplay/fishing/biome/river");
    public static ResourceKey<LootTable> RIVER_FISH = register("gameplay/fishing/biome/river_fish");

    public static ResourceKey<LootTable> SWAMP_FISHING = register("gameplay/fishing/biome/swamp");
    public static ResourceKey<LootTable> SWAMP_FISH = register("gameplay/fishing/biome/swamp_fish");
    public static ResourceKey<LootTable> SWAMP_JUNK = register("gameplay/fishing/biome/swamp_junk");

    public static ResourceKey<LootTable> COLD_RIVER_FISHING = register("gameplay/fishing/biome/cold_river");
    public static ResourceKey<LootTable> COLD_RIVER_FISH = register("gameplay/fishing/biome/cold_river_fish");

    public static ResourceKey<LootTable> SNOWY_FOREST_FISHING = register("gameplay/fishing/biome/snowy_forest");
    public static ResourceKey<LootTable> SNOWY_FOREST_FISH = register("gameplay/fishing/biome/snowy_forest_fish");

    public static ResourceKey<LootTable> JUNGLE_FISHING = register("gameplay/fishing/biome/jungle");
    public static ResourceKey<LootTable> JUNGLE_FISH = register("gameplay/fishing/biome/jungle_fish");
    public static ResourceKey<LootTable> JUNGLE_JUNK = register("gameplay/fishing/biome/jungle_junk");

    public static ResourceKey<LootTable> DESERT_FISHING = register("gameplay/fishing/biome/desert");
    public static ResourceKey<LootTable> DESERT_FISH = register("gameplay/fishing/biome/desert_fish");

    public static ResourceKey<LootTable> BEACH_FISHING = register("gameplay/fishing/biome/beach");
    public static ResourceKey<LootTable> BEACH_FISH = register("gameplay/fishing/biome/beach_fish");

    public static ResourceKey<LootTable> OCEAN_JUNK = register("gameplay/fishing/biome/ocean_junk");

    public static ResourceKey<LootTable> TEMPERATE_OCEAN_FISHING = register("gameplay/fishing/biome/temperate_ocean");
    public static ResourceKey<LootTable> TEMPERATE_OCEAN_FISH = register("gameplay/fishing/biome/temperate_ocean_fish");

    public static ResourceKey<LootTable> COLD_OCEAN_FISHING = register("gameplay/fishing/biome/cold_ocean");
    public static ResourceKey<LootTable> COLD_OCEAN_FISH = register("gameplay/fishing/biome/cold_ocean_fish");

    public static ResourceKey<LootTable> FROZEN_OCEAN_FISHING = register("gameplay/fishing/biome/frozen_ocean");
    public static ResourceKey<LootTable> FROZEN_OCEAN_FISH = register("gameplay/fishing/biome/frozen_ocean_fish");

    public static ResourceKey<LootTable> WARM_OCEAN_FISHING = register("gameplay/fishing/biome/warm_ocean");
    public static ResourceKey<LootTable> WARM_OCEAN_FISH = register("gameplay/fishing/biome/warm_ocean_fish");

    public static ResourceKey<LootTable> MUSROOM_ISLAND_FISHING = register("gameplay/fishing/biome/mushroom_island");
    public static ResourceKey<LootTable> MUSROOM_ISLAND_FISH = register("gameplay/fishing/biome/mushroom_island_fish");

    public static ResourceKey<LootTable> MOUNTAIN_FISHING = register("gameplay/fishing/biome/mountain");
    public static ResourceKey<LootTable> MOUNTAIN_FISH = register("gameplay/fishing/biome/mountain_fish");

    private static ResourceKey<LootTable> register(String id) {
        return ResourceKey.create(Registries.LOOT_TABLE, RunicLib.customid(FishyFiesta.MOD_ID, id));
    }
}
