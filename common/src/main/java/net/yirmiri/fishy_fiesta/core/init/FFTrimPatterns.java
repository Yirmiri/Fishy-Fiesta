package net.yirmiri.fishy_fiesta.core.init;

import net.azurune.runiclib.RunicLib;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.armortrim.TrimPattern;
import net.yirmiri.fishy_fiesta.FishyFiesta;

public class FFTrimPatterns {
    public static final ResourceKey<TrimPattern> WAVE = of("wave");
    public static final ResourceKey<TrimPattern> REEF = of("reef");
    public static final ResourceKey<TrimPattern> SELENE = of("selene");

    private static ResourceKey<TrimPattern> of(String id) {
        return ResourceKey.create(Registries.TRIM_PATTERN, RunicLib.customid(FishyFiesta.MOD_ID, id));
    }
}
