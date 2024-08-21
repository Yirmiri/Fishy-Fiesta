package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.minecraft.loot.LootTable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class FFLootTables {
    public static final RegistryKey<LootTable> COMMON_CRATE = register("gameplay/common_crate");
    public static final RegistryKey<LootTable> CRATE = register("gameplay/crate");
    public static final RegistryKey<LootTable> RARE_CRATE = register("gameplay/rare_crate");

    private static RegistryKey<LootTable> register(String path) {
        return RegistryKey.of(RegistryKeys.LOOT_TABLE, Identifier.of(FishyFiesta.MOD_ID, path));
    }
}
