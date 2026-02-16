package net.yirmiri.fishy_fiesta.core.init;

import net.azurune.runiclib.RunicLib;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.level.storage.loot.LootTable;
import net.yirmiri.fishy_fiesta.FishyFiesta;

public class FFLootTables {
    public static ResourceKey<LootTable> MOSSY_CRATE = register("gameplay/crates/mossy_crate");
    public static ResourceKey<LootTable> CHAINED_CRATE = register("gameplay/crates/chained_crate");

    public static ResourceKey<LootTable> MOSSY_METAL_CRATE = register("gameplay/crates/mossy_metal_crate");
    public static ResourceKey<LootTable> CHAINED_METAL_CRATE = register("gameplay/crates/chained_metal_crate");

    public static ResourceKey<LootTable> MOSSY_RUSTY_CRATE = register("gameplay/crates/mossy_rusty_crate");
    public static ResourceKey<LootTable> CHAINED_RUSTY_CRATE = register("gameplay/crates/chained_rusty_crate");

    private static ResourceKey<LootTable> register(String id) {
        return ResourceKey.create(Registries.LOOT_TABLE, RunicLib.customid(FishyFiesta.MOD_ID, id));
    }
}
