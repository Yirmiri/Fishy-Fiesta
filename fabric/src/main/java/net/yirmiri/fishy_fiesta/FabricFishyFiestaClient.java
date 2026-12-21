package net.yirmiri.fishy_fiesta;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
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
import net.yirmiri.fishy_fiesta.common.entity.fish.oarfish.OarfishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.oarfish.OarfishRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.parrotfish.ParrotfishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.parrotfish.ParrotfishRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.rainbow_trout.RainbowTroutModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.rainbow_trout.RainbowTroutRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.razorback.RazorbackModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.razorback.RazorbackRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.herring.red_herring.RedHerringModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.herring.red_herring.RedHerringRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.red_snapper.RedSnapperModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.red_snapper.RedSnapperRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.sacabambaspis.SacabambaspisModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.sacabambaspis.SacabambaspisRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.sandfish.SandfishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.sandfish.SandfishRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.silver_fish.SilverFishRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.stratuspawn.StratuspawnModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.stratuspawn.StratuspawnRenderer;
import net.yirmiri.fishy_fiesta.common.entity.fish.silver_fish.SilverFishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.slimefish.SlimefishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.slimefish.SlimefishRenderer;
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
import net.yirmiri.fishy_fiesta.common.networking.PineapplePayload;
import net.yirmiri.fishy_fiesta.common.networking.UltrakillReferencePayload;
import net.yirmiri.fishy_fiesta.common.util.BiomeFishing;
import net.yirmiri.fishy_fiesta.common.util.FFSeasonalEvents;
import net.yirmiri.fishy_fiesta.core.init.FFModelLayers;
import net.yirmiri.fishy_fiesta.core.registry.*;
import net.yirmiri.fishy_fiesta.core.init.FFPayloads;

@Environment(EnvType.CLIENT)
public class FabricFishyFiestaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        FishyFiestaClient.init();
        registerEvilFish();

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

        //PARTICLES
        ParticleFactoryRegistry.getInstance().register(FFParticles.NOVA_FLAME.get(), FlameParticle.Provider::new);

        //BLOCK ENTITY
        BlockEntityRenderers.register(FFBlockEntities.VALVE.get(), ValveRenderer::new);
        BlockEntityRenderers.register(FFBlockEntities.FISH_PLAQUE.get(), FishPlaqueRenderer::new);

        //ENTITY
        EntityRendererRegistry.register(FFEntities.NOVAJELLY.get(), NovajellyRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.NOVAJELLY, NovajellyModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.SEA_URCHIN.get(), SeaUrchinRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.SEA_URCHIN, SeaUrchinModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.SEA_OTTER.get(), SeaOtterRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.SEA_OTTER, SeaOtterModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.MACKEREL.get(), MackerelRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.MACKEREL, MackerelModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.SACABAMBASPIS.get(), SacabambaspisRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.SACABAMBASPIS, SacabambaspisModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.GOLDFISH.get(), GoldfishRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.GOLDFISH, GoldfishModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.TETRA.get(), TetraRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.TETRA, TetraModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.BASS.get(), BassRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.BASS, BassModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.RED_SNAPPER.get(), RedSnapperRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.RED_SNAPPER, RedSnapperModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.CARBONFIN.get(), CarbonfinRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.CARBONFIN, CarbonfinModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.AMEFISH.get(), AmefishRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.AMEFISH, AmefishModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.CARP.get(), CarpRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.CARP, CarpModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.SANDFISH.get(), SandfishRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.SANDFISH, SandfishModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.PINEAPPLE.get(), RendererForThatStupidJoke::new);

        EntityRendererRegistry.register(FFEntities.NOVAJELLY_ARROW.get(), NovajellyArrowRenderer::new);
        EntityRendererRegistry.register(FFEntities.ILMENITE_ARROW.get(), IlmeniteArrowRenderer::new);

        EntityRendererRegistry.register(FFEntities.SILVER_FISH.get(), SilverFishRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.SILVER_FISH, SilverFishModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.TILAPIA.get(), TilapiaRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.TILAPIA, TilapiaModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.MAGMAFIN.get(), MagmafinRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.MAGMAFIN, MagmafinModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.SLIMEFISH.get(), SlimefishRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.SLIMEFISH, SlimefishModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.STRATUSPAWN.get(), StratuspawnRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.STRATUSPAWN, StratuspawnModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.CUMULONIMBASS.get(), CumulonimbassRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.CUMULONIMBASS, CumulonimbassModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.FUR_BEARING_TROUT.get(), FurBearingTroutRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.FUR_BEARING_TROUT, FurBearingTroutModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.SWORDFISH.get(), SwordfishRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.SWORDFISH, SwordfishModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.HERRING.get(), HerringRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.HERRING, HerringModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.RED_HERRING.get(), RedHerringRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.RED_HERRING, RedHerringModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.RAINBOW_TROUT.get(), RainbowTroutRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.RAINBOW_TROUT, RainbowTroutModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.PARROTFISH.get(), ParrotfishRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.PARROTFISH, ParrotfishModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.BLUEGILL.get(), BluegillRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.BLUEGILL, BluegillModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.CROWNFISH.get(), CrownfishRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.CROWNFISH, CrownfishModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.RAZORBACK.get(), RazorbackRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.RAZORBACK, RazorbackModel::createBodyLayer);

        EntityRendererRegistry.register(FFEntities.OARFISH.get(), OarfishRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(FFModelLayers.OARFISH, OarfishModel::createBodyLayer);

        //SERVER TO CLIENT NETWORKING
        ClientPlayNetworking.registerGlobalReceiver(PineapplePayload.ID, (payload, context) ->
                FFPayloads.Client.areYouReadyKids(payload, context.player())
        );

        ClientPlayNetworking.registerGlobalReceiver(UltrakillReferencePayload.ID, (payload, context) ->
                FFPayloads.Client.sizeOne(payload, context.player())
        );
    }

    public static void registerEvilFish() {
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
    }
}
