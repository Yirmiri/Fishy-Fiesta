package net.yirmiri.fishy_fiesta;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.yirmiri.fishy_fiesta.common.entity.fish.mackerel.MackerelModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.mackerel.MackerelRenderer;
import net.yirmiri.fishy_fiesta.common.util.FFModelLayers;
import net.yirmiri.fishy_fiesta.common.util.misc.AllurementHypnosis;
import net.yirmiri.fishy_fiesta.core.registry.FFEntities;

@EventBusSubscriber(modid = FishyFiesta.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class NeoForgeFishyFiestaClient {
    @SubscribeEvent
    public void clientSetup(FMLClientSetupEvent event) {
        FishyFiestaClient.init();
    }

    @SubscribeEvent
    public static void onRegisterRenderersEvent(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(FFEntities.MACKEREL.get(), MackerelRenderer::new);
    }

    @SubscribeEvent
    public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(FFModelLayers.MACKEREL, MackerelModel::createModel);
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent event) {
        AllurementHypnosis.onTick(Minecraft.getInstance());
    }
}
