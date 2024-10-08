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
    public static final RegistryKey<LootTable> FISHING_FOREST_CRATE = register("gameplay/fishing/forest/crate");

    private static RegistryKey<LootTable> register(String path) {
        return RegistryKey.of(RegistryKeys.LOOT_TABLE, Identifier.of(FishyFiesta.MOD_ID, path));
    }
}
