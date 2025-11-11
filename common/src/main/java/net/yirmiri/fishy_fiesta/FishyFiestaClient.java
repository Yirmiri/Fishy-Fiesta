package net.yirmiri.fishy_fiesta;

import net.azurune.runiclib.core.platform.Services;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.RandomSource;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

import java.util.Calendar;

public class FishyFiestaClient {
    public static final boolean EVILbool = RandomSource.create().nextFloat() < 0.01F
            || (Calendar.getInstance().get(Calendar.MONTH) == Calendar.APRIL && Calendar.getInstance().get(Calendar.DAY_OF_MONTH) == 1);

    public static void init() {
        //CUTOUT
        Services.loadClient().registerBlockRenderType(FFBlocks.CLAM.get(), RenderType.cutout());
        Services.loadClient().registerBlockRenderType(FFBlocks.DEAD_SEAGRASS.get(), RenderType.cutout());
        Services.loadClient().registerBlockRenderType(FFBlocks.SILVER_PEARL_LANTERN.get(), RenderType.cutout());
        Services.loadClient().registerBlockRenderType(FFBlocks.MURKY_PEARL_LANTERN.get(), RenderType.cutout());
        Services.loadClient().registerBlockRenderType(FFBlocks.ROSE_PEARL_LANTERN.get(), RenderType.cutout());
        Services.loadClient().registerBlockRenderType(FFBlocks.RED_SEAGRASS.get(), RenderType.cutout());
        Services.loadClient().registerBlockRenderType(FFBlocks.TALL_RED_SEAGRASS.get(), RenderType.cutout());
        Services.loadClient().registerBlockRenderType(FFBlocks.RED_KELP.get(), RenderType.cutout());
        Services.loadClient().registerBlockRenderType(FFBlocks.RED_KELP_PLANT.get(), RenderType.cutout());
        Services.loadClient().registerBlockRenderType(FFBlocks.RED_MOSS_CARPET.get(), RenderType.cutout());

        //TRANSLUCENT
        Services.loadClient().registerBlockRenderType(FFBlocks.SILVER_ENAMELED_GLASS.get(), RenderType.translucent());
        Services.loadClient().registerBlockRenderType(FFBlocks.MURKY_ENAMELED_GLASS.get(), RenderType.translucent());
        Services.loadClient().registerBlockRenderType(FFBlocks.ROSE_ENAMELED_GLASS.get(), RenderType.translucent());
    }
}
