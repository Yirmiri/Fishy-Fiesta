package net.yirmiri.fishy_fiesta.core.registry;

import com.terraformersmc.biolith.api.biome.BiomePlacement;
import com.terraformersmc.biolith.api.surface.SurfaceGeneration;
import net.azurune.runiclib.RunicLib;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.worldgen.biome.BrinelandsBiome;

public class FFBiomes {
    public static final ResourceKey<Biome> BRINELANDS = ResourceKey.create(Registries.BIOME, RunicLib.customid(FishyFiesta.MOD_ID, "brinelands"));

    public static void bootstrap(BootstrapContext<Biome> ctx) {
        ctx.register(BRINELANDS, BrinelandsBiome.create(ctx));
    }

    public static void loadBiomePlacements() {
        BiomePlacement.replaceOverworld(Biomes.DEEP_COLD_OCEAN, BRINELANDS, 0.3);
    }

    public static void loadSurfaceRules() {
        SurfaceGeneration.addOverworldSurfaceRules(RunicLib.customid(FishyFiesta.MOD_ID, "ff_surface_rules"), FFSurfaceRules.loadSurfaceRules());
    }
}