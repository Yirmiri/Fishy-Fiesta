package net.yirmiri.fishy_fiesta;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class FabricFishyFiestaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        FishyFiestaClient.init();
    }
}
