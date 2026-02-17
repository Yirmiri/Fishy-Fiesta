package net.yirmiri.fishy_fiesta;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.yirmiri.fishy_fiesta.event.FFCommonSetupEvents;
import net.yirmiri.fishy_fiesta.event.NeoForgeItemGroupAdditions;

@Mod(FishyFiesta.MOD_ID)
public class NeoForgeFishyFiesta {

    public NeoForgeFishyFiesta(IEventBus eventBus) {
        FishyFiesta.init();
        eventBus.addListener(FFCommonSetupEvents::commonSetup);
        eventBus.addListener(FFCommonSetupEvents::registerEntityAttributes);
        eventBus.addListener(FFCommonSetupEvents::onRegisterSpawnPlacementsEvent);
        eventBus.addListener(NeoForgeItemGroupAdditions::buildCreativeTabs);
    }
}