package net.yirmiri.fishy_fiesta.core.init;

import net.azurune.runiclib.RunicLib;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;
import net.yirmiri.fishy_fiesta.FishyFiesta;

public class FFLootTables {
    public static ResourceKey<LootTable> COMMON_CRATE = ResourceKey.create(Registries.LOOT_TABLE,
            RunicLib.customid(FishyFiesta.MOD_ID, "gameplay/crate/common_crate"));

    public static ResourceKey<LootTable> RARE_CRATE = ResourceKey.create(Registries.LOOT_TABLE,
            RunicLib.customid(FishyFiesta.MOD_ID, "gameplay/crate/rare_crate"));
}
