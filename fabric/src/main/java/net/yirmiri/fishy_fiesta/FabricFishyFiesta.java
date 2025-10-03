package net.yirmiri.fishy_fiesta;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.yirmiri.fishy_fiesta.core.init.FFFeatureKeys;

public class FabricFishyFiesta implements ModInitializer {
    
    @Override
    public void onInitialize() {
        FishyFiesta.init();

        //BIOME MODIFICATIONS
        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OCEAN), GenerationStep.Decoration.UNDERGROUND_ORES,
                FFFeatureKeys.PlacedFeatures.BLUEPETRA_BOULDER);

        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_DEEP_OCEAN), GenerationStep.Decoration.UNDERGROUND_ORES,
                FFFeatureKeys.PlacedFeatures.LARGE_BLUEPETRA_BOULDER);
    }
}
