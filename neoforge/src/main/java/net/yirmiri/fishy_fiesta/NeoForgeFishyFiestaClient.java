package net.yirmiri.fishy_fiesta;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = FishyFiesta.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class NeoForgeFishyFiestaClient {
    @SubscribeEvent
    public void clientSetup(FMLClientSetupEvent event) {
        FishyFiestaClient.init();
    }
}
