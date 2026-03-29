package net.yirmiri.fishy_fiesta.event;

import net.azurune.runiclib.RunicLib;
import net.minecraft.core.registries.BuiltInRegistries;
import net.yirmiri.fishy_fiesta.FishyFiesta;

public class FFRegistryAliases {
    public static void load() {
        itemAlias("prismatic_pickaxe", "steeltide_pickaxe");
        itemAlias("prismatic_hook", "steeltide_hook");
        itemAlias("amethyst_hook", "copper_hook");
        itemAlias("magmafish", "magmafin");
    }

    private static void blockAlias(String originalId, String newId) {
        BuiltInRegistries.BLOCK.addAlias(RunicLib.customid(FishyFiesta.MOD_ID, originalId), RunicLib.customid(FishyFiesta.MOD_ID, newId));
    }

    private static void itemAlias(String originalId, String newId) {
        BuiltInRegistries.ITEM.addAlias(RunicLib.customid(FishyFiesta.MOD_ID, originalId), RunicLib.customid(FishyFiesta.MOD_ID, newId));
    }
}