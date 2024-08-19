package net.azurune.fishy_fiesta;

import net.azurune.fishy_fiesta.registry.FFBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.render.RenderLayer;

public class FishyFiestaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CRATE, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.FISHING_CRATE, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.MOSSY_FISHING_CRATE, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CHAINED_FISHING_CRATE, RenderLayer.getCutout());
    }
}
