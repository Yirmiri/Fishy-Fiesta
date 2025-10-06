package net.yirmiri.fishy_fiesta;

import net.azurune.runiclib.core.platform.Services;
import net.minecraft.client.renderer.RenderType;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

public class FishyFiestaClient {
    public static void init() {
        //CUTOUT
        Services.loadClient().registerBlockRenderType(FFBlocks.CLAM.get(), RenderType.cutout());
    }
}
