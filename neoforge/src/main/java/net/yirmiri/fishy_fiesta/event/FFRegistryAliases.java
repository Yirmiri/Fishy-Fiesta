package net.yirmiri.fishy_fiesta.event;

import net.azurune.runiclib.RunicLib;
import net.minecraft.core.registries.BuiltInRegistries;
import net.yirmiri.fishy_fiesta.FishyFiesta;

public class FFRegistryAliases {
    public static void load() {
        itemAlias(FishyFiesta.MOD_ID, "prismatic_pickaxe", FishyFiesta.MOD_ID, "steeltide_mattock");
        itemAlias(FishyFiesta.MOD_ID, "prismatic_hook", FishyFiesta.MOD_ID, "steeltide_hook");
        itemAlias(FishyFiesta.MOD_ID, "amethyst_hook", FishyFiesta.MOD_ID, "copper_hook");
        itemAlias(FishyFiesta.MOD_ID, "steeltide_pickaxe", FishyFiesta.MOD_ID, "steeltide_mattock");
    }

    private static void blockAlias(String originalModId, String originalId, String newModId, String newId) {
        BuiltInRegistries.BLOCK.addAlias(RunicLib.customid(originalModId, originalId), RunicLib.customid(newModId, newId));
    }

    private static void itemAlias(String originalModId, String originalId, String newModId, String newId) {
        BuiltInRegistries.ITEM.addAlias(RunicLib.customid(originalModId, originalId), RunicLib.customid(newModId, newId));
    }
}