package net.azurune.fishy_fiesta;

import net.azurune.fishy_fiesta.entities.goldfish.GoldfishEntityModel;
import net.azurune.fishy_fiesta.entities.june_sucker.JuneSuckerEntityModel;
import net.azurune.fishy_fiesta.entities.june_sucker.JuneSuckerEntityRenderer;
import net.azurune.fishy_fiesta.entities.mackerel.MackerelEntityModel;
import net.azurune.fishy_fiesta.entities.goldfish.GoldfishEntityRenderer;
import net.azurune.fishy_fiesta.entities.mackerel.MackerelEntityRenderer;
import net.azurune.fishy_fiesta.entities.red_snapper.RedSnapperEntity;
import net.azurune.fishy_fiesta.entities.red_snapper.RedSnapperEntityModel;
import net.azurune.fishy_fiesta.entities.red_snapper.RedSnapperEntityRenderer;
import net.azurune.fishy_fiesta.entities.sacabambaspis.EvilSacabambaspisEntityRenderer;
import net.azurune.fishy_fiesta.entities.sacabambaspis.SacabambaspisEntityModel;
import net.azurune.fishy_fiesta.entities.sacabambaspis.SacabambaspisEntityRenderer;
import net.azurune.fishy_fiesta.entities.shrimp.ShrimpEntityModel;
import net.azurune.fishy_fiesta.entities.shrimp.ShrimpEntityRenderer;
import net.azurune.fishy_fiesta.entities.tetra.TetraEntityModel;
import net.azurune.fishy_fiesta.entities.tetra.TetraEntityRenderer;
import net.azurune.fishy_fiesta.registry.FFBlocks;
import net.azurune.fishy_fiesta.registry.FFEntities;
import net.azurune.fishy_fiesta.registry.FFModelLayers;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.FishingBobberEntityRenderer;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;
import net.minecraft.util.math.random.Random;

import java.util.Calendar;

@Environment(EnvType.CLIENT)
public class FishyFiestaClient implements ClientModInitializer {
    private static boolean isModelLayerRegistered = false;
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

            if (!isModelLayerRegistered) {
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.MACKEREL, MackerelEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.GOLDFISH, GoldfishEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.JUNE_SUCKER, JuneSuckerEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.SHRIMP, ShrimpEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.SACABAMBASPIS, SacabambaspisEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.TETRA, TetraEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.RED_SNAPPER, RedSnapperEntityModel::getTexturedModelData);
                isModelLayerRegistered = true;
            }

            EntityRendererRegistry.register(FFEntities.MACKEREL, MackerelEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.GOLDFISH, GoldfishEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.JUNE_SUCKER, JuneSuckerEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.SHRIMP, ShrimpEntityRenderer::new);
            if (Random.create().nextFloat() < 0.01f || (Calendar.getInstance().get(Calendar.MONTH) == Calendar.APRIL && Calendar.getInstance().get(Calendar.DAY_OF_MONTH) == 1)) {
                EntityRendererRegistry.register(FFEntities.SACABAMBASPIS, EvilSacabambaspisEntityRenderer::new);
            } else {
                EntityRendererRegistry.register(FFEntities.SACABAMBASPIS, SacabambaspisEntityRenderer::new);
            }
            EntityRendererRegistry.register(FFEntities.TETRA, TetraEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.RED_SNAPPER, RedSnapperEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.EMPTY_BOTTLE, FlyingItemEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.SWORDFISH, FlyingItemEntityRenderer::new); //todo: move to 3d model
            EntityRendererRegistry.register(FFEntities.LAVA_FISHING_BOBBER, FishingBobberEntityRenderer::new);
        }
    }
}
