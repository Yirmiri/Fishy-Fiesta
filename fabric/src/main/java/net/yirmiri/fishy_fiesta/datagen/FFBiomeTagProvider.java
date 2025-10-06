package net.yirmiri.fishy_fiesta.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagEntry;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.yirmiri.fishy_fiesta.core.init.FFTags;

import java.util.concurrent.CompletableFuture;

public class FFBiomeTagProvider extends TagsProvider<Biome> {
    public FFBiomeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, Registries.BIOME, lookupProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        appendMackerelSpawnsIn();
    }

    private void appendMackerelSpawnsIn() {
        getOrCreateRawBuilder(FFTags.BiomeT.MACKEREL_SPAWNS_IN)
                .add(TagEntry.element(Biomes.FOREST.location()))
        ;
    }
}
