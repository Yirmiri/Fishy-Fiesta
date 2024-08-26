package net.azurune.fishy_fiesta.datagen;

import net.azurune.fishy_fiesta.util.FFTags;
import net.minecraft.data.DataOutput;
import net.minecraft.data.server.tag.TagProvider;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;

import java.util.concurrent.CompletableFuture;

public class FFBiomeTagProvider extends TagProvider<Biome> {
    public FFBiomeTagProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> future) {
        super(output, RegistryKeys.BIOME, future);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {
        appendShrimpSpawnsIn();
        appendGoldfishSpawnsIn();
        appendJuneSuckerSpawnsIn();
        appendSacabambaspisSpawnsIn();
        appendMackerelSpawnsIn();
    }

    public void appendMackerelSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.MACKEREL_SPAWNS_IN)
                .add(BiomeKeys.FOREST)
        ;
    }

    public void appendGoldfishSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.GOLDFISH_SPAWNS_IN)
                .add(BiomeKeys.RIVER)
        ;
    }

    public void appendJuneSuckerSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.JUNE_SUCKER_SPAWNS_IN)
                .add(BiomeKeys.RIVER)
        ;
    }

    public void appendSacabambaspisSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.SACABAMBASPIS_SPAWNS_IN)
        ;
    }

    public void appendShrimpSpawnsIn() {
        getOrCreateTagBuilder(FFTags.BiomeT.SHRIMP_SPAWNS_IN)
                .add(BiomeKeys.OCEAN)
                .add(BiomeKeys.DEEP_OCEAN)
                .add(BiomeKeys.DEEP_LUKEWARM_OCEAN)
                .add(BiomeKeys.FROZEN_OCEAN)
                .add(BiomeKeys.LUKEWARM_OCEAN)
                .add(BiomeKeys.WARM_OCEAN)
                .add(BiomeKeys.COLD_OCEAN)
                .add(BiomeKeys.DEEP_COLD_OCEAN)
                .add(BiomeKeys.DEEP_FROZEN_OCEAN)
        ;
    }
}
