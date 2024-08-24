package net.azurune.fishy_fiesta;

import net.azurune.fishy_fiesta.block.CrateBlock;
import net.azurune.fishy_fiesta.block.OpenableCrateBlock;
import net.azurune.fishy_fiesta.registry.FFBlocks;
import net.azurune.fishy_fiesta.registry.FFLootTables;
import net.azurune.fishy_fiesta.util.FFProperties;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.block.Block;
import net.minecraft.client.render.RenderLayer;

public class FishyFiestaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        for (String string : FFBlocks.CRATE_TYPES) {
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.PUFFER_BLOCK, RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.FISHING_CRATES.get("mossy_" + string + "_fishing_crate"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.FISHING_CRATES.get(string + "_fishing_crate"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.FISHING_CRATES.get("chained_" + string + "_fishing_crate"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CRATES.get(string + "_crate"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.SILVER_PEARL_LANTERN, RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.MURKY_PEARL_LANTERN, RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.ROSE_PEARL_LANTERN, RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("sun_coral"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("dead_sun_coral"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("sun_coral_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("dead_sun_coral_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("sun_coral_wall_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("dead_sun_coral_wall_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("hammer_coral"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("dead_hammer_coral"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("hammer_coral_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("dead_hammer_coral_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("hammer_coral_wall_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("dead_hammer_coral_wall_fan"), RenderLayer.getCutout());
        }
    }
}
