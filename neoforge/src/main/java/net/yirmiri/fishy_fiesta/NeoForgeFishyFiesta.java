package net.yirmiri.fishy_fiesta;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.yirmiri.fishy_fiesta.event.CommonSetupEvents;

@Mod(FishyFiesta.MOD_ID)
public class NeoForgeFishyFiesta {

    public NeoForgeFishyFiesta(IEventBus eventBus) {
        FishyFiesta.init();
        eventBus.addListener(CommonSetupEvents::commonSetup);
        eventBus.addListener(CommonSetupEvents::registerEntityAttributes);
        eventBus.addListener(CommonSetupEvents::onRegisterSpawnPlacementsEvent);
    }
}