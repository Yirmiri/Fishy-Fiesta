package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.RunicLib;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.worldgen.biome.DunesBiome;
import net.yirmiri.fishy_fiesta.common.worldgen.biome.ScarletShallowsBiome;

public class FFBiomes {
    public static final ResourceKey<Biome> DUNES = ResourceKey.create(Registries.BIOME, RunicLib.customid(FishyFiesta.MOD_ID, "dunes"));
    public static final ResourceKey<Biome> SCARLET_SHALLOWS = ResourceKey.create(Registries.BIOME, RunicLib.customid(FishyFiesta.MOD_ID, "scarlet_shallows"));

    public static void bootstrap(BootstrapContext<Biome> ctx) {
        ctx.register(DUNES, DunesBiome.create(ctx));
        ctx.register(SCARLET_SHALLOWS, ScarletShallowsBiome.create(ctx));
    }
}
