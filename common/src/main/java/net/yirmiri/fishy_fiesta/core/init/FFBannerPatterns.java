package net.yirmiri.fishy_fiesta.core.init;

import net.azurune.runiclib.RunicLib;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.yirmiri.fishy_fiesta.FishyFiesta;

public class FFBannerPatterns {
    public static final ResourceKey<BannerPattern> MEANDER = of("meander");

    private static ResourceKey<BannerPattern> of(String id) {
        return ResourceKey.create(Registries.BANNER_PATTERN, RunicLib.customid(FishyFiesta.MOD_ID, id));
    }
}
