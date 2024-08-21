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
        appendPearlBlocks();
        appendAxeMineable();
        appendPickaxeMineable();
    }

    public void appendAxeMineable() {
        getOrCreateTagBuilder(BlockTags.AXE_MINEABLE)
                .addTag(FFTags.BlockT.CRATES)
        ;
    }

    public void appendPickaxeMineable() {
        getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE)
                .addTag(FFTags.BlockT.PEARL_BLOCKS)
        ;
    }

    public void appendPearlBlocks() {
        getOrCreateTagBuilder(FFTags.BlockT.PEARL_BLOCKS)
                .add(FFBlocks.SILVER_PEARL_BLOCK)
                .add(FFBlocks.MURKY_PEARL_BLOCK)
                .add(FFBlocks.ROSE_PEARL_BLOCK)
        ;
    }

    public void appendCrates() {
        for (String string : FFBlocks.CRATE_TYPES) {
            getOrCreateTagBuilder(FFTags.BlockT.CRATES).add(FFBlocks.FISHING_CRATES.get("mossy_" + string + "_fishing_crate"));
            getOrCreateTagBuilder(FFTags.BlockT.CRATES).add(FFBlocks.FISHING_CRATES.get(string + "_fishing_crate"));
            getOrCreateTagBuilder(FFTags.BlockT.CRATES).add(FFBlocks.FISHING_CRATES.get("chained_" + string + "_fishing_crate"));
            getOrCreateTagBuilder(FFTags.BlockT.CRATES).add(FFBlocks.CRATES.get(string + "_crate"));
        }
    }
}
