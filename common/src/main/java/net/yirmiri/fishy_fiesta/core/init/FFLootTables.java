package net.yirmiri.fishy_fiesta.core.init;

import net.azurune.runiclib.RunicLib;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;
import net.yirmiri.fishy_fiesta.FishyFiesta;

public class FFLootTables {
    //CRATES
    public static ResourceKey<LootTable> MOSSY_CRATE = register("gameplay/crates/mossy_crate");
    public static ResourceKey<LootTable> CHAINED_CRATE = register("gameplay/crates/chained_crate");

    public static ResourceKey<LootTable> MOSSY_METAL_CRATE = register("gameplay/crates/mossy_metal_crate");
    public static ResourceKey<LootTable> CHAINED_METAL_CRATE = register("gameplay/crates/chained_metal_crate");

    public static ResourceKey<LootTable> MOSSY_RUSTY_CRATE = register("gameplay/crates/mossy_rusty_crate");
    public static ResourceKey<LootTable> CHAINED_RUSTY_CRATE = register("gameplay/crates/chained_rusty_crate");

    //CRATE TYPES
    public static ResourceKey<LootTable> OVERWORLD_CRATES = register("gameplay/fishing/overworld_crates");
    public static ResourceKey<LootTable> UNDERGROUND_CRATES = register("gameplay/fishing/underground_crates");
    public static ResourceKey<LootTable> SKY_CRATES = register("gameplay/fishing/sky_crates");
    public static ResourceKey<LootTable> NETHER_CRATES = register("gameplay/fishing/nether_crates");

    //GENERIC
    public static ResourceKey<LootTable> GENERIC_JUNK = register("gameplay/fishing/generic_junk");
    public static ResourceKey<LootTable> GENERIC_TREASURE = register("gameplay/fishing/generic_treasure");

    //BIOMES
    public static ResourceKey<LootTable> FISHING_FOREST = register("gameplay/fishing/biome/forest");
    public static ResourceKey<LootTable> FOREST_FISH = register("gameplay/fishing/biome/forest_fish");

    private static ResourceKey<LootTable> register(String id) {
        return ResourceKey.create(Registries.LOOT_TABLE, RunicLib.customid(FishyFiesta.MOD_ID, id));
    }
}
