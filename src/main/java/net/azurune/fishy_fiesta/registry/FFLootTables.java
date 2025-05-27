package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.minecraft.loot.LootTable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class FFLootTables {
    //CRATES
    public static final RegistryKey<LootTable> COMMON_CRATE = register("gameplay/crates/common_crate");
    public static final RegistryKey<LootTable> RARE_CRATE = register("gameplay/crates/rare_crate");

    //FISHING
    public static final RegistryKey<LootTable> FISHING_FOREST = register("gameplay/fishing/forest");
    public static final RegistryKey<LootTable> FISHING_FOREST_FISH = register("gameplay/fishing/forest/fish");
    public static final RegistryKey<LootTable> FISHING_FOREST_JUNK = register("gameplay/fishing/forest/junk");
    public static final RegistryKey<LootTable> FISHING_FOREST_TREASURE = register("gameplay/fishing/forest/treasure");

    public static final RegistryKey<LootTable> FISHING_RIVER = register("gameplay/fishing/river");
    public static final RegistryKey<LootTable> FISHING_RIVER_FISH = register("gameplay/fishing/river/fish");
    public static final RegistryKey<LootTable> FISHING_RIVER_JUNK = register("gameplay/fishing/river/junk");
    public static final RegistryKey<LootTable> FISHING_RIVER_TREASURE = register("gameplay/fishing/river/treasure");

    public static final RegistryKey<LootTable> FISHING_SWAMP = register("gameplay/fishing/swamp");
    public static final RegistryKey<LootTable> FISHING_SWAMP_FISH = register("gameplay/fishing/swamp/fish");
    public static final RegistryKey<LootTable> FISHING_SWAMP_JUNK = register("gameplay/fishing/swamp/junk");
    public static final RegistryKey<LootTable> FISHING_SWAMP_TREASURE = register("gameplay/fishing/swamp/treasure");

    public static final RegistryKey<LootTable> FISHING_DESERT = register("gameplay/fishing/desert");
    public static final RegistryKey<LootTable> FISHING_DESERT_FISH = register("gameplay/fishing/desert/fish");
    public static final RegistryKey<LootTable> FISHING_DESERT_JUNK = register("gameplay/fishing/desert/junk");
    public static final RegistryKey<LootTable> FISHING_DESERT_TREASURE = register("gameplay/fishing/desert/treasure");

    public static final RegistryKey<LootTable> FISHING_JUNGLE = register("gameplay/fishing/jungle");
    public static final RegistryKey<LootTable> FISHING_JUNGLE_FISH = register("gameplay/fishing/jungle/fish");
    public static final RegistryKey<LootTable> FISHING_JUNGLE_JUNK = register("gameplay/fishing/jungle/junk");
    public static final RegistryKey<LootTable> FISHING_JUNGLE_TREASURE = register("gameplay/fishing/jungle/treasure");

    public static final RegistryKey<LootTable> FISHING_TUNDRA = register("gameplay/fishing/tundra");
    public static final RegistryKey<LootTable> FISHING_TUNDRA_FISH = register("gameplay/fishing/tundra/fish");
    public static final RegistryKey<LootTable> FISHING_TUNDRA_JUNK = register("gameplay/fishing/tundra/junk");
    public static final RegistryKey<LootTable> FISHING_TUNDRA_TREASURE = register("gameplay/fishing/tundra/treasure");

    public static final RegistryKey<LootTable> FISHING_OCEAN = register("gameplay/fishing/ocean");
    public static final RegistryKey<LootTable> FISHING_OCEAN_FISH = register("gameplay/fishing/ocean/fish");
    public static final RegistryKey<LootTable> FISHING_OCEAN_JUNK = register("gameplay/fishing/ocean/junk");
    public static final RegistryKey<LootTable> FISHING_OCEAN_TREASURE = register("gameplay/fishing/ocean/treasure");

    //CRATES
    public static final RegistryKey<LootTable> FISHING_CRATES_OAK = register("gameplay/fishing/crates/oak");
    public static final RegistryKey<LootTable> FISHING_CRATES_SPRUCE = register("gameplay/fishing/crates/spruce");
    public static final RegistryKey<LootTable> FISHING_CRATES_BIRCH = register("gameplay/fishing/crates/birch");
    public static final RegistryKey<LootTable> FISHING_CRATES_JUNGLE = register("gameplay/fishing/crates/jungle");
    public static final RegistryKey<LootTable> FISHING_CRATES_ACACIA = register("gameplay/fishing/crates/acacia");
    public static final RegistryKey<LootTable> FISHING_CRATES_DARK_OAK = register("gameplay/fishing/crates/dark_oak");
    public static final RegistryKey<LootTable> FISHING_CRATES_MANGROVE = register("gameplay/fishing/crates/mangrove");
    public static final RegistryKey<LootTable> FISHING_CRATES_CHERRY = register("gameplay/fishing/crates/cherry");

    private static RegistryKey<LootTable> register(String path) {
        return RegistryKey.of(RegistryKeys.LOOT_TABLE, Identifier.of(FishyFiesta.MOD_ID, path));
    }
}
