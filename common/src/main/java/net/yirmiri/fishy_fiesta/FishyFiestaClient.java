package net.yirmiri.fishy_fiesta;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.RandomSource;
import net.yirmiri.fishy_fiesta.common.util.FFSeasonalEvents;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

import java.util.Calendar;

public class FishyFiestaClient {
    public static final boolean EVILbool = RandomSource.create().nextFloat() < 0.001F || FFSeasonalEvents.isAprilFools();

    public static void init() {
        //CUTOUT
        RLServices.loadClient().registerBlockRenderType(FFBlocks.HERRING_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.RED_HERRING_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.FUR_BEARING_TROUT_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.ILMENITE_SCAFFOLDING.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.STRATUSPAWN_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.CUMULONIMBASS_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.SLIMEFISH_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.MAGMAFIN_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.DISTURBANCE_RAIL.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.TILAPIA_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.SILVER_FISH_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.ILMENITE_LADDER.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.ILMENITE_DOOR.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.ILMENITE_TRAPDOOR.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.ILMENITE_CHAIN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.ILMENITE_BARS.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.PINEAPPLE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.PINEAPPLE_CROWN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.SANDFISH_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.CARP_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.AMEFISH_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.CARBONFIN_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.RED_SNAPPER_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.BASS_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.BARNACLES.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.TETRA_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.ILMENITE_GRATE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.VALVE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.CLAM.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.SILVER_PEARL_LANTERN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.MURKY_PEARL_LANTERN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.ROSE_PEARL_LANTERN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.PUFFER_BLOCK.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.CHAINED_CRATE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.CHAINED_RUSTY_CRATE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.CHAINED_METAL_CRATE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.COD_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.SALMON_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.TROPICAL_FISH_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.PUFFERFISH_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.MACKEREL_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.GOLDFISH_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.SACABAMBASPIS_ROE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.FLOWER_CORAL.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.SUN_CORAL.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.LEAF_CORAL.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.HAMMER_CORAL.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.PILLAR_CORAL.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.FLOWER_CORAL_FAN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.SUN_CORAL_FAN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.LEAF_CORAL_FAN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.HAMMER_CORAL_FAN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.PILLAR_CORAL_FAN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.FLOWER_CORAL_WALL_FAN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.SUN_CORAL_WALL_FAN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.LEAF_CORAL_WALL_FAN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.HAMMER_CORAL_WALL_FAN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.PILLAR_CORAL_WALL_FAN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.DEAD_FLOWER_CORAL.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.DEAD_SUN_CORAL.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.DEAD_LEAF_CORAL.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.DEAD_HAMMER_CORAL.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.DEAD_PILLAR_CORAL.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.DEAD_FLOWER_CORAL_FAN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.DEAD_SUN_CORAL_FAN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.DEAD_LEAF_CORAL_FAN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.DEAD_HAMMER_CORAL_FAN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.DEAD_PILLAR_CORAL_FAN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.DEAD_FLOWER_CORAL_WALL_FAN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.DEAD_SUN_CORAL_WALL_FAN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.DEAD_LEAF_CORAL_WALL_FAN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.DEAD_HAMMER_CORAL_WALL_FAN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.DEAD_PILLAR_CORAL_WALL_FAN.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.NOVAJELLY_CANDLE.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.VIOLA_BELLS.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.BROMELIAD.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.SCARLET_ROTALA.get(), RenderType.cutout());
        //RLServices.loadClient().registerBlockRenderType(FFBlocks.SCARLET_SEAGRASS.get(), RenderType.cutout());
        //RLServices.loadClient().registerBlockRenderType(FFBlocks.TALL_SCARLET_SEAGRASS.get(), RenderType.cutout());
        //RLServices.loadClient().registerBlockRenderType(FFBlocks.SCARLET_KELP.get(), RenderType.cutout());
        //RLServices.loadClient().registerBlockRenderType(FFBlocks.SCARLET_KELP_PLANT.get(), RenderType.cutout());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.MYCELIUM_INCLINATA.get(), RenderType.cutout());

        //TRANSLUCENT
        RLServices.loadClient().registerBlockRenderType(FFBlocks.SILVER_SEA_GLASS.get(), RenderType.translucent());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.MURKY_SEA_GLASS.get(), RenderType.translucent());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.ROSE_SEA_GLASS.get(), RenderType.translucent());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.NOVAJELLY_TORCH.get(), RenderType.translucent());
        RLServices.loadClient().registerBlockRenderType(FFBlocks.WALL_NOVAJELLY_TORCH.get(), RenderType.translucent());
        //RLServices.loadClient().registerBlockRenderType(FFBlocks.SCARLET_MOSS_CARPET.get(), RenderType.translucent());
    }
}
