package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.RunicLib;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.worldgen.biome.DunesBiome;

public class FFBiomes {
    public static final ResourceKey<Biome> DUNES = ResourceKey.create(Registries.BIOME, RunicLib.customid(FishyFiesta.MOD_ID, "dunes"));

    public static void bootstrap(BootstrapContext<Biome> ctx) {
        ctx.register(DUNES, DunesBiome.create(ctx));
    }
}
