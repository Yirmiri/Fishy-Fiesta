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

    public static ResourceKey<LootTable> FOREST_FISHING = register("gameplay/fishing/biome/forest");
    public static ResourceKey<LootTable> FOREST_FISH = register("gameplay/fishing/biome/forest_fish");

    public static ResourceKey<LootTable> RIVER_FISHING = register("gameplay/fishing/biome/river");
    public static ResourceKey<LootTable> RIVER_FISH = register("gameplay/fishing/biome/river_fish");

    public static ResourceKey<LootTable> SWAMP_FISHING = register("gameplay/fishing/biome/swamp");
    public static ResourceKey<LootTable> SWAMP_FISH = register("gameplay/fishing/biome/swamp_fish");
    public static ResourceKey<LootTable> SWAMP_JUNK = register("gameplay/fishing/biome/swamp_junk");

    private static ResourceKey<LootTable> register(String id) {
        return ResourceKey.create(Registries.LOOT_TABLE, RunicLib.customid(FishyFiesta.MOD_ID, id));
    }
}
