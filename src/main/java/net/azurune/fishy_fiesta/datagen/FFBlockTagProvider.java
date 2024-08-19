package net.azurune.fishy_fiesta.datagen;

import net.azurune.fishy_fiesta.util.FFTags;
import net.azurune.fishy_fiesta.registry.FFBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;

import java.util.concurrent.CompletableFuture;

public class FFBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public FFBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> future) {
        super(output, future);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup arg) {
        appendCrates();
        appendAxeMineable();
    }

    public void appendAxeMineable() {
        getOrCreateTagBuilder(BlockTags.AXE_MINEABLE)
                .addTag(FFTags.BlockT.CRATES)
        ;
    }

    public void appendCrates() {
        getOrCreateTagBuilder(FFTags.BlockT.CRATES)
                .add(FFBlocks.MOSSY_FISHING_CRATE)
                .add(FFBlocks.FISHING_CRATE)
                .add(FFBlocks.CHAINED_FISHING_CRATE)
        ;
    }
}
