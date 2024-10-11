package net.azurune.fishy_fiesta;

import net.azurune.fishy_fiesta.entities.fish.bass.BassEntityModel;
import net.azurune.fishy_fiesta.entities.fish.bass.BassEntityRenderer;
import net.azurune.fishy_fiesta.entities.fish.carp.CarpEntityModel;
import net.azurune.fishy_fiesta.entities.fish.carp.CarpEntityRenderer;
import net.azurune.fishy_fiesta.entities.fish.cornetfish.CornetfishEntityModel;
import net.azurune.fishy_fiesta.entities.fish.cornetfish.CornetfishEntityRenderer;
import net.azurune.fishy_fiesta.entities.fish.crownfish.CrownfishEntityModel;
import net.azurune.fishy_fiesta.entities.fish.crownfish.CrownfishEntityRenderer;
import net.azurune.fishy_fiesta.entities.fish.goldfish.GoldfishEntityModel;
import net.azurune.fishy_fiesta.entities.fish.goldfish.GoldfishEntityRenderer;
import net.azurune.fishy_fiesta.entities.fish.hectorfish.HectorfishEntityModel;
import net.azurune.fishy_fiesta.entities.fish.hectorfish.HectorfishEntityRenderer;
import net.azurune.fishy_fiesta.entities.fish.june_sucker.JuneSuckerEntityModel;
import net.azurune.fishy_fiesta.entities.fish.june_sucker.JuneSuckerEntityRenderer;
import net.azurune.fishy_fiesta.entities.fish.koi.KoiEntityModel;
import net.azurune.fishy_fiesta.entities.fish.koi.KoiEntityRenderer;
import net.azurune.fishy_fiesta.entities.fish.mackerel.MackerelEntityModel;
import net.azurune.fishy_fiesta.entities.fish.mackerel.MackerelEntityRenderer;
import net.azurune.fishy_fiesta.entities.fish.mossfin.MossfinEntityModel;
import net.azurune.fishy_fiesta.entities.fish.mossfin.MossfinEntityRenderer;
import net.azurune.fishy_fiesta.entities.fish.oarfish.OarfishEntityModel;
import net.azurune.fishy_fiesta.entities.fish.oarfish.OarfishEntityRenderer;
import net.azurune.fishy_fiesta.entities.fish.parrotfish.ParrotfishEntityModel;
import net.azurune.fishy_fiesta.entities.fish.parrotfish.ParrotfishEntityRenderer;
import net.azurune.fishy_fiesta.entities.fish.rainbow_trout.RainbowTroutEntityModel;
import net.azurune.fishy_fiesta.entities.fish.rainbow_trout.RainbowTroutEntityRenderer;
import net.azurune.fishy_fiesta.entities.fish.red_snapper.RedSnapperEntityModel;
import net.azurune.fishy_fiesta.entities.fish.red_snapper.RedSnapperEntityRenderer;
import net.azurune.fishy_fiesta.entities.fish.sacabambaspis.SacabambaspisEntityModel;
import net.azurune.fishy_fiesta.entities.fish.sacabambaspis.SacabambaspisEntityRenderer;
import net.azurune.fishy_fiesta.entities.fish.shrimp.ShrimpEntityModel;
import net.azurune.fishy_fiesta.entities.fish.shrimp.ShrimpEntityRenderer;
import net.azurune.fishy_fiesta.entities.fish.silver_fish.SilverFishEntityModel;
import net.azurune.fishy_fiesta.entities.fish.silver_fish.SilverFishEntityRenderer;
import net.azurune.fishy_fiesta.entities.fish.tetra.TetraEntityModel;
import net.azurune.fishy_fiesta.entities.fish.tetra.TetraEntityRenderer;
import net.azurune.fishy_fiesta.entities.novajelly.NovajellyEntityModel;
import net.azurune.fishy_fiesta.entities.novajelly.NovajellyEntityRenderer;
import net.azurune.fishy_fiesta.registry.FFBlocks;
import net.azurune.fishy_fiesta.registry.FFEntities;
import net.azurune.fishy_fiesta.registry.FFModelLayers;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.item.ModelPredicateProviderRegistry;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.FishingBobberEntityRenderer;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;
import net.minecraft.data.client.ModelProvider;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.random.Random;

import java.util.Calendar;

import static net.azurune.fishy_fiesta.registry.FFItems.*;

@Environment(EnvType.CLIENT)
public class FishyFiestaClient implements ClientModInitializer {
    public static final boolean EVILbool = Random.create().nextFloat() < 0.01F || (Calendar.getInstance().get(Calendar.MONTH) == Calendar.APRIL && Calendar.getInstance().get(Calendar.DAY_OF_MONTH) == 1);
    private static boolean isModelLayerRegistered = false;

    @Override
    public void onInitializeClient() {
        for (String string : FFBlocks.CRATE_TYPES) {
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.PUFFER_BLOCK, RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.FISHING_CRATES.get("mossy_" + string + "_crate"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.FISHING_CRATES.get("chained_" + string + "_crate"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CRATES.get(string + "_crate"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.SILVER_PEARL_LANTERN, RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.MURKY_PEARL_LANTERN, RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.ROSE_PEARL_LANTERN, RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("sun_coral"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("dead_sun_coral"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("sun_coral_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("dead_sun_coral_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("sun_coral_wall_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("dead_sun_coral_wall_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("hammer_coral"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("dead_hammer_coral"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("hammer_coral_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("dead_hammer_coral_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("hammer_coral_wall_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("dead_hammer_coral_wall_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("leaf_coral"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("dead_leaf_coral"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("leaf_coral_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("dead_leaf_coral_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("leaf_coral_wall_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("dead_leaf_coral_wall_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("flower_coral"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("dead_flower_coral"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("flower_coral_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("dead_flower_coral_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("flower_coral_wall_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("dead_flower_coral_wall_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("pillar_coral"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("dead_pillar_coral"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("pillar_coral_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("dead_pillar_coral_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("pillar_coral_wall_fan"), RenderLayer.getCutout());
            BlockRenderLayerMap.INSTANCE.putBlock(FFBlocks.CORALS.get("dead_pillar_coral_wall_fan"), RenderLayer.getCutout());

            if (!isModelLayerRegistered) {
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.MACKEREL, MackerelEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.GOLDFISH, GoldfishEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.JUNE_SUCKER, JuneSuckerEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.SHRIMP, ShrimpEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.SACABAMBASPIS, SacabambaspisEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.TETRA, TetraEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.RED_SNAPPER, RedSnapperEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.CROWNFISH, CrownfishEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.MOSSFIN, MossfinEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.RAINBOW_TROUT, RainbowTroutEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.NOVAJELLY, NovajellyEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.CARP, CarpEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.PARROTFISH, ParrotfishEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.SILVER_FISH, SilverFishEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.KOI, KoiEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.HECTORFISH, HectorfishEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.BASS, BassEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.CORNETFISH, CornetfishEntityModel::getTexturedModelData);
                EntityModelLayerRegistry.registerModelLayer(FFModelLayers.OARFISH, OarfishEntityModel::getTexturedModelData);
                isModelLayerRegistered = true;
            }

            EntityRendererRegistry.register(FFEntities.SACABAMBASPIS, SacabambaspisEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.BRITTLE_BOTTLE, FlyingItemEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.SWORDFISH, FlyingItemEntityRenderer::new); //todo: move to 3d model
            EntityRendererRegistry.register(FFEntities.LAVA_FISHING_BOBBER, FishingBobberEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.MACKEREL, MackerelEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.GOLDFISH, GoldfishEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.JUNE_SUCKER, JuneSuckerEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.SHRIMP, ShrimpEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.TETRA, TetraEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.RED_SNAPPER, RedSnapperEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.CROWNFISH, CrownfishEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.MOSSFIN, MossfinEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.RAINBOW_TROUT, RainbowTroutEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.NOVAJELLY, NovajellyEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.CARP, CarpEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.PARROTFISH, ParrotfishEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.SILVER_FISH, SilverFishEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.KOI, KoiEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.HECTORFISH, HectorfishEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.BASS, BassEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.CORNETFISH, CornetfishEntityRenderer::new);
            EntityRendererRegistry.register(FFEntities.OARFISH, OarfishEntityRenderer::new);

            ModelPredicateProviderRegistry.register(SACABAMBASPIS, Identifier.of("evil"), (itemStack, clientWorld, livingEntity, seed) -> EVILbool ? 1.0f : 0.0f);
            ModelPredicateProviderRegistry.register(SACABAMBASPIS_BUCKET, Identifier.of("evil"), (itemStack, clientWorld, livingEntity, seed) -> EVILbool ? 1.0f : 0.0f);
            ModelPredicateProviderRegistry.register(SACABAMBASPIS_SPAWN_EGG, Identifier.of("evil"), (itemStack, clientWorld, livingEntity, seed) -> EVILbool ? 1.0f : 0.0f);
        }
    }
}
