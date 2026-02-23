package net.yirmiri.fishy_fiesta.core.init;

import net.azurune.runiclib.RunicLib;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.entity.DecoratedPotPattern;
import net.yirmiri.fishy_fiesta.FishyFiesta;

public class FFDecoratedPotPatterns {
    public static final ResourceKey<DecoratedPotPattern> WAVETIDE = create("wavetide");
    public static final ResourceKey<DecoratedPotPattern> CELESTIAL = create("celestial");

    private static ResourceKey<DecoratedPotPattern> create(String id) {
        return ResourceKey.create(Registries.DECORATED_POT_PATTERN, RunicLib.customid(FishyFiesta.MOD_ID, id));
    }

    public static DecoratedPotPattern register(Registry<DecoratedPotPattern> registry, ResourceKey<DecoratedPotPattern> resourceKey, String id) {
        return Registry.register(registry, resourceKey, new DecoratedPotPattern(RunicLib.customid(FishyFiesta.MOD_ID, id)));
    }
}