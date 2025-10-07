package net.yirmiri.fishy_fiesta;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.yirmiri.fishy_fiesta.common.entity.fish.mackerel.MackerelModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.mackerel.MackerelRenderer;
import net.yirmiri.fishy_fiesta.common.util.FFModelLayers;
import net.yirmiri.fishy_fiesta.common.util.misc.AllurementHypnosis;
import net.yirmiri.fishy_fiesta.core.registry.FFEntities;

@Environment(EnvType.CLIENT)
public class FabricFishyFiestaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        FishyFiestaClient.init();

        EntityRendererRegistry.register(FFEntities.MACKEREL.get(), MackerelRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.MACKEREL, MackerelModel::createModel);

        ClientTickEvents.END_CLIENT_TICK.register(AllurementHypnosis::onTick);
    }
}
