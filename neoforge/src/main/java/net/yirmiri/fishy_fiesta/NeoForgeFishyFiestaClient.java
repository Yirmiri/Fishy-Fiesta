package net.yirmiri.fishy_fiesta;

import net.azurune.runiclib.RunicLib;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.yirmiri.fishy_fiesta.common.entity.fish.goldfish.GoldfishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.goldfish.GoldfishRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.mackerel.MackerelModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.mackerel.MackerelRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.sacabambaspis.SacabambaspisModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.sacabambaspis.SacabambaspisRenderer;
import net.yirmiri.fishy_fiesta.core.init.FFModelLayers;
import net.yirmiri.fishy_fiesta.common.util.misc.AllurementHypnosis;
import net.yirmiri.fishy_fiesta.core.registry.FFEntities;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

@EventBusSubscriber(modid = FishyFiesta.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class NeoForgeFishyFiestaClient {
    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {
        FishyFiestaClient.init();

        event.enqueueWork(() -> {
            ResourceLocation EVIL_ID = RunicLib.customid(FishyFiesta.MOD_ID, "evil");

            ItemProperties.register(FFItems.SACABAMBASPIS.get(), EVIL_ID,
                    (itemStack, clientWorld, livingEntity, seed) -> FishyFiestaClient.EVILbool ? 1.0F : 0.0F);

            ItemProperties.register(FFItems.SACABAMBASPIS_BUCKET.get(), EVIL_ID,
                    (itemStack, clientWorld, livingEntity, seed) -> FishyFiestaClient.EVILbool ? 1.0F : 0.0F);

            ItemProperties.register(FFItems.SACABAMBASPIS_SPAWN_EGG.get(), EVIL_ID,
                    (itemStack, clientWorld, livingEntity, seed) -> FishyFiestaClient.EVILbool ? 1.0F : 0.0F);
        });
    }

    @SubscribeEvent
    public static void onRegisterRenderersEvent(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(FFEntities.MACKEREL.get(), MackerelRenderer::new);
        event.registerEntityRenderer(FFEntities.SACABAMBASPIS.get(), SacabambaspisRenderer::new);
        event.registerEntityRenderer(FFEntities.GOLDFISH.get(), GoldfishRenderer::new);
    }

    @SubscribeEvent
    public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(FFModelLayers.MACKEREL, MackerelModel::createModel);
        event.registerLayerDefinition(FFModelLayers.SACABAMBASPIS, SacabambaspisModel::createModel);
        event.registerLayerDefinition(FFModelLayers.GOLDFISH, GoldfishModel::createModel);
    }

//    @SubscribeEvent
//    public static void onClientTick(ClientTickEvent event) {
//        AllurementHypnosis.onTick(Minecraft.getInstance());
//    }
}
