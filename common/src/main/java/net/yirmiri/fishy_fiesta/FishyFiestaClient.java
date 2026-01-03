package net.yirmiri.fishy_fiesta;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.RandomSource;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

import java.util.Calendar;

public class FishyFiestaClient {
    public static final boolean EVILbool = RandomSource.create().nextFloat() < 0.01F
            || (Calendar.getInstance().get(Calendar.MONTH) == Calendar.APRIL && Calendar.getInstance().get(Calendar.DAY_OF_MONTH) == 1);

    public static void init() {
        //CUTOUT
        RLServices.loadClient().registerBlockRenderType(FFBlocks.CLAM.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.DEAD_SEAGRASS.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.SILVER_PEARL_LANTERN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.MURKY_PEARL_LANTERN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.ROSE_PEARL_LANTERN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.RED_SEAGRASS.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.TALL_RED_SEAGRASS.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.RED_KELP.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.RED_KELP_PLANT.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.RED_MOSS_CARPET.get(), RenderType.cutout());

        //TRANSLUCENT
        RLServices.loadClient().registerBlockRenderType(FFBlocks.SILVER_ENAMELED_GLASS.get(), RenderType.translucent());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.MURKY_ENAMELED_GLASS.get(), RenderType.translucent());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.ROSE_ENAMELED_GLASS.get(), RenderType.translucent());
    }
}
