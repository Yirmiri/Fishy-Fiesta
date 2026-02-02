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
        RLServices.loadClient().registerBlockRenderType(FFBlocks.SILVER_PEARL_LANTERN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.MURKY_PEARL_LANTERN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.ROSE_PEARL_LANTERN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.PUFFER_BLOCK.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.CHAINED_CRATE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.COD_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.SALMON_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.TROPICAL_FISH_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.PUFFERFISH_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.MACKEREL_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.GOLDFISH_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.SACABAMBASPIS_ROE.get(), RenderType.cutout());

        //CUTOUT MIPPED

        //TRANSLUCENT
    }
}
