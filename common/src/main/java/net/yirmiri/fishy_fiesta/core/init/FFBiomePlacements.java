package net.yirmiri.fishy_fiesta.core.init;

import com.terraformersmc.biolith.api.biome.BiomePlacement;
import com.terraformersmc.biolith.api.surface.SurfaceGeneration;
import net.azurune.runiclib.RunicLib;
import net.minecraft.world.level.biome.Biomes;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.core.registry.FFBiomes;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

public class FFBiomePlacements {
    public static void loadBiomePlacements() {
        SurfaceGeneration.addOverworldSurfaceRules(RunicLib.customid(FishyFiesta.MOD_ID, "ff_surface_rules"), FFSurfaceRules.loadSurfaceRules());

        BiomePlacement.replaceOverworld(Biomes.DEEP_OCEAN, FFBiomes.DUNES, 0.3);

        //Todo: Switch to multinoise biomes,,, i just seem to be unable to create an ocean biome
//        BiomePlacement.addOverworld(FFBiomes.DUNES, new Climate.ParameterPoint(
//                Climate.Parameter.span(-1F, 0.5F), //temperature (cold/hot)
//                Climate.Parameter.span(0F, 1F), //humidity
//                Climate.Parameter.span(-0.95F, -0.65F), //continental (far-inland)
//                Climate.Parameter.span(-1F, 1F), //erosion (flat/mountainous)
//                Climate.Parameter.span(0.0F, 0.4F), //depth (deep/high)
//                Climate.Parameter.point(0F), //weirdness
//                2L //offset
//        ));
    }
}

