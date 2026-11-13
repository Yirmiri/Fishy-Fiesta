package net.yirmiri.fishy_fiesta.core.registry;

import com.terraformersmc.biolith.api.surface.SurfaceGeneration;
import net.azurune.runiclib.RunicLib;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.worldgen.biome.BrinelandsBiome;
import net.yirmiri.fishy_fiesta.common.worldgen.biome.DeepEndBiome;

public class FFBiomes {
    public static final ResourceKey<Biome> BRINELANDS = ResourceKey.create(Registries.BIOME, RunicLib.customid(FishyFiesta.MOD_ID, "brinelands"));
    public static final ResourceKey<Biome> DEEP_END = ResourceKey.create(Registries.BIOME, RunicLib.customid(FishyFiesta.MOD_ID, "deep_end"));

    public static void bootstrap(BootstrapContext<Biome> ctx) {
        ctx.register(BRINELANDS, BrinelandsBiome.create(ctx));
        ctx.register(DEEP_END, DeepEndBiome.create(ctx));
    }

    public static void loadSurfaceRules() {
        SurfaceGeneration.addOverworldSurfaceRules(RunicLib.customid(FishyFiesta.MOD_ID, "ff_surface_rules"), FFSurfaceRules.loadSurfaceRules());
    }
}