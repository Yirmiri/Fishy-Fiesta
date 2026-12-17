package net.yirmiri.fishy_fiesta;

import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.yirmiri.fishy_fiesta.common.block.entity.fish_plaque.FishPlaqueRenderer;
import net.yirmiri.fishy_fiesta.common.block.entity.valve.ValveRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.amefish.AmefishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.amefish.AmefishRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.bass.BassModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.bass.BassRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.bluegill.BluegillModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.bluegill.BluegillRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.carbonfin.CarbonfinModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.carbonfin.CarbonfinRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.carp.CarpModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.carp.CarpRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.crownfish.CrownfishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.crownfish.CrownfishRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.cumulonimbass.CumulonimbassModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.cumulonimbass.CumulonimbassRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.fur_bearing_trout.FurBearingTroutModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.fur_bearing_trout.FurBearingTroutRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.goldfish.GoldfishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.goldfish.GoldfishRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.herring.HerringModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.herring.HerringRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.mackerel.MackerelModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.mackerel.MackerelRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.magmafin.MagmafinModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.magmafin.MagmafinRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.oarfish.OarfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.oarfish.OarfishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.oarfish.OarfishRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.parrotfish.ParrotfishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.parrotfish.ParrotfishRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.rainbow_trout.RainbowTroutModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.rainbow_trout.RainbowTroutRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.razorback.RazorbackModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.razorback.RazorbackRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.red_herring.RedHerringModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.red_herring.RedHerringRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.red_snapper.RedSnapperModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.red_snapper.RedSnapperRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.sacabambaspis.SacabambaspisModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.sacabambaspis.SacabambaspisRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.sandfish.SandfishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.sandfish.SandfishRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.silver_fish.SilverFishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.silver_fish.SilverFishRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.slimefish.SlimefishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.slimefish.SlimefishRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.stratuspawn.StratuspawnModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.stratuspawn.StratuspawnRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.swordfish.SwordfishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.swordfish.SwordfishRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.tetra.TetraModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.tetra.TetraRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.tilapia.TilapiaModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.tilapia.TilapiaRenderer;
import net.yirmiri.fishy_fiesta.common.entity.misc.ilmenite_arrow.IlmeniteArrowRenderer;
import net.yirmiri.fishy_fiesta.common.entity.misc.novajelly.NovajellyModel;
import net.yirmiri.fishy_fiesta.common.entity.misc.novajelly.NovajellyRenderer;
import net.yirmiri.fishy_fiesta.common.entity.misc.novajelly_arrow.NovajellyArrowRenderer;
import net.yirmiri.fishy_fiesta.common.entity.misc.pineapple.RendererForThatStupidJoke;
import net.yirmiri.fishy_fiesta.common.entity.misc.sea_otter.SeaOtterModel;
import net.yirmiri.fishy_fiesta.common.entity.misc.sea_otter.SeaOtterRenderer;
import net.yirmiri.fishy_fiesta.common.entity.misc.sea_urchin.SeaUrchinModel;
import net.yirmiri.fishy_fiesta.common.entity.misc.sea_urchin.SeaUrchinRenderer;
import net.yirmiri.fishy_fiesta.common.util.BiomeFishing;
import net.yirmiri.fishy_fiesta.common.util.FFSeasonalEvents;
import net.yirmiri.fishy_fiesta.core.init.FFModelLayers;
import net.yirmiri.fishy_fiesta.core.registry.*;

@EventBusSubscriber(modid = FishyFiesta.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class NeoForgeFishyFiestaClient {
    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {
        FishyFiestaClient.init();

        event.enqueueWork(() -> {
            ItemProperties.register(FFItems.MOON_DIAL.get(), ResourceLocation.parse("moon_phase"),
                    (stack, level, entity, seed) -> {
                        if (entity == null || level == null) return -1.0F;
                        return level.getMoonPhase();
                    });

            ItemProperties.register(FFItems.MOON_DIAL.get(), ResourceLocation.parse("is_raining"),
                    (stack, level, entity, seed) -> {
                        if (entity == null || level == null) return 0.0F;
                        return (level.isRaining() || level.isThundering()) ? 1.0F : 0.0F;
                    });

            ItemProperties.register(FFItems.MOON_DIAL.get(), ResourceLocation.parse("height"),
                    (stack, level, entity, seed) -> {
                        if (entity == null || level == null) return 2.0F;
                        double y = entity.getY();

                        if (y <= BiomeFishing.CAVERN_START) {
                            return 1.0F;
                        }

                        if (y >= BiomeFishing.SKY_START) {
                            return 3.0F;
                        }
                        return 2.0F;
                    });

            ResourceLocation EVIL_ID = ResourceLocation.parse("evil");
            ResourceLocation APRIL_FOOLS_ID = ResourceLocation.parse("april_fools");

            ItemProperties.register(FFItems.SACABAMBASPIS.get(), EVIL_ID,
                    (itemStack, clientWorld, livingEntity, seed) -> FishyFiestaClient.EVILbool ? 1.0F : 0.0F);

            ItemProperties.register(FFItems.COOKED_SACABAMBASPIS.get(), EVIL_ID,
                    (itemStack, clientWorld, livingEntity, seed) -> FishyFiestaClient.EVILbool ? 1.0F : 0.0F);

            ItemProperties.register(FFItems.SACABAMBASPIS_BUCKET.get(), EVIL_ID,
                    (itemStack, clientWorld, livingEntity, seed) -> FishyFiestaClient.EVILbool ? 1.0F : 0.0F);

            ItemProperties.register(FFItems.SACABAMBASPIS_SPAWN_EGG.get(), EVIL_ID,
                    (itemStack, clientWorld, livingEntity, seed) -> FishyFiestaClient.EVILbool ? 1.0F : 0.0F);

            ItemProperties.register(FFBlocks.SACABAMBASPIS_ROE.get().asItem(), EVIL_ID,
                    (itemStack, clientWorld, livingEntity, seed) -> FishyFiestaClient.EVILbool ? 1.0F : 0.0F);

            ItemProperties.register(FFItems.MACKEREL.get(), APRIL_FOOLS_ID,
                    (itemStack, clientWorld, livingEntity, seed) -> FFSeasonalEvents.isAprilFools() ? 1.0F : 0.0F);

            ItemProperties.register(FFItems.COOKED_MACKEREL.get(), APRIL_FOOLS_ID,
                    (itemStack, clientWorld, livingEntity, seed) -> FFSeasonalEvents.isAprilFools() ? 1.0F : 0.0F);

            ItemProperties.register(FFItems.MACKEREL_BUCKET.get(), APRIL_FOOLS_ID,
                    (itemStack, clientWorld, livingEntity, seed) -> FFSeasonalEvents.isAprilFools() ? 1.0F : 0.0F);
        });
    }

    @SubscribeEvent
    public static void onRegisterRenderersEvent(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(FFEntities.MACKEREL.get(), MackerelRenderer::new);
        event.registerEntityRenderer(FFEntities.SACABAMBASPIS.get(), SacabambaspisRenderer::new);
        event.registerEntityRenderer(FFEntities.GOLDFISH.get(), GoldfishRenderer::new);
        event.registerEntityRenderer(FFEntities.TETRA.get(), TetraRenderer::new);
        event.registerEntityRenderer(FFEntities.BASS.get(), BassRenderer::new);
        event.registerEntityRenderer(FFEntities.RED_SNAPPER.get(), RedSnapperRenderer::new);
        event.registerEntityRenderer(FFEntities.CARBONFIN.get(), CarbonfinRenderer::new);
        event.registerEntityRenderer(FFEntities.AMEFISH.get(), AmefishRenderer::new);
        event.registerEntityRenderer(FFEntities.CARP.get(), CarpRenderer::new);
        event.registerEntityRenderer(FFEntities.SANDFISH.get(), SandfishRenderer::new);
        event.registerEntityRenderer(FFEntities.SEA_OTTER.get(), SeaOtterRenderer::new);
        event.registerEntityRenderer(FFEntities.SEA_URCHIN.get(), SeaUrchinRenderer::new);
        event.registerEntityRenderer(FFEntities.PINEAPPLE.get(), RendererForThatStupidJoke::new);
        event.registerEntityRenderer(FFEntities.NOVAJELLY_ARROW.get(), NovajellyArrowRenderer::new);
        event.registerEntityRenderer(FFEntities.ILMENITE_ARROW.get(), IlmeniteArrowRenderer::new);
        event.registerEntityRenderer(FFEntities.NOVAJELLY.get(), NovajellyRenderer::new);
        event.registerEntityRenderer(FFEntities.SILVER_FISH.get(), SilverFishRenderer::new);
        event.registerEntityRenderer(FFEntities.TILAPIA.get(), TilapiaRenderer::new);
        event.registerEntityRenderer(FFEntities.MAGMAFIN.get(), MagmafinRenderer::new);
        event.registerEntityRenderer(FFEntities.SLIMEFISH.get(), SlimefishRenderer::new);
        event.registerEntityRenderer(FFEntities.CUMULONIMBASS.get(), CumulonimbassRenderer::new);
        event.registerEntityRenderer(FFEntities.STRATUSPAWN.get(), StratuspawnRenderer::new);
        event.registerEntityRenderer(FFEntities.FUR_BEARING_TROUT.get(), FurBearingTroutRenderer::new);
        event.registerEntityRenderer(FFEntities.SWORDFISH.get(), SwordfishRenderer::new);
        event.registerEntityRenderer(FFEntities.HERRING.get(), HerringRenderer::new);
        event.registerEntityRenderer(FFEntities.RED_HERRING.get(), RedHerringRenderer::new);
        event.registerEntityRenderer(FFEntities.RAINBOW_TROUT.get(), RainbowTroutRenderer::new);
        event.registerEntityRenderer(FFEntities.PARROTFISH.get(), ParrotfishRenderer::new);
        event.registerEntityRenderer(FFEntities.BLUEGILL.get(), BluegillRenderer::new);
        event.registerEntityRenderer(FFEntities.CROWNFISH.get(), CrownfishRenderer::new);
        event.registerEntityRenderer(FFEntities.RAZORBACK.get(), RazorbackRenderer::new);
        event.registerEntityRenderer(FFEntities.OARFISH.get(), OarfishRenderer::new);
    }

    @SubscribeEvent
    public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(FFModelLayers.MACKEREL, MackerelModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.SACABAMBASPIS, SacabambaspisModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.GOLDFISH, GoldfishModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.TETRA, TetraModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.BASS, BassModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.RED_SNAPPER, RedSnapperModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.CARBONFIN, CarbonfinModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.AMEFISH, AmefishModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.CARP, CarpModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.SANDFISH, SandfishModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.SEA_OTTER, SeaOtterModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.SEA_URCHIN, SeaUrchinModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.NOVAJELLY, NovajellyModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.SILVER_FISH, SilverFishModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.TILAPIA, TilapiaModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.MAGMAFIN, MagmafinModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.SLIMEFISH, SlimefishModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.CUMULONIMBASS, CumulonimbassModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.STRATUSPAWN, StratuspawnModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.FUR_BEARING_TROUT, FurBearingTroutModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.SWORDFISH, SwordfishModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.HERRING, HerringModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.RED_HERRING, RedHerringModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.RAINBOW_TROUT, RainbowTroutModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.PARROTFISH, ParrotfishModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.BLUEGILL, BluegillModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.CROWNFISH, CrownfishModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.RAZORBACK, RazorbackModel::createBodyLayer);
        event.registerLayerDefinition(FFModelLayers.OARFISH, OarfishModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(FFBlockEntities.VALVE.get(), ValveRenderer::new);
        event.registerBlockEntityRenderer(FFBlockEntities.FISH_PLAQUE.get(), FishPlaqueRenderer::new);
    }

    @SubscribeEvent
    public static void onRegisterParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(FFParticles.NOVA_FLAME.get(), FlameParticle.Provider::new);
    }
}
