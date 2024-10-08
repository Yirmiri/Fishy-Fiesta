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

    //CRATES
    public static final RegistryKey<LootTable> FISHING_CRATES_OAK = register("gameplay/fishing/crates/oak");

    private static RegistryKey<LootTable> register(String path) {
        return RegistryKey.of(RegistryKeys.LOOT_TABLE, Identifier.of(FishyFiesta.MOD_ID, path));
    }
}
