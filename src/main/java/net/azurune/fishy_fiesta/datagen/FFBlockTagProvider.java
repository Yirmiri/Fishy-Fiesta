package net.azurune.fishy_fiesta.datagen;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.registry.FFBlockTags;
import net.azurune.fishy_fiesta.registry.FFBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

import java.util.concurrent.CompletableFuture;

public class FFBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public FFBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> future) {
        super(output, future);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup arg) {
        getOrCreateTagBuilder(FFBlockTags.CRATES)
                .add(FFBlocks.COMMON_CRATE)
                .add(FFBlocks.CRATE)
                .add(FFBlocks.RARE_CRATE);
        getOrCreateTagBuilder(BlockTags.AXE_MINEABLE)
                .addTag(FFBlockTags.CRATES);
    }

    private static TagKey<Block> create(String id) {
        return TagKey.of(RegistryKeys.BLOCK, Identifier.of(FishyFiesta.MOD_ID, id));
    }
}
