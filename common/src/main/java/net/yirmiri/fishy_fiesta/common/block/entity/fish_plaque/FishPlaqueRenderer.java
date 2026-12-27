package net.yirmiri.fishy_fiesta.common.block.entity.fish_plaque;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.azurune.runiclib.RunicLib;
import net.minecraft.client.model.*;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.Cod;
import net.minecraft.world.entity.animal.Pufferfish;
import net.minecraft.world.entity.animal.Salmon;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.FishyFiestaClient;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;
import net.yirmiri.fishy_fiesta.common.entity.fish.amefish.AmefishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.amefish.AmefishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.bass.BassEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.bass.BassModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.bluegill.BluegillEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.bluegill.BluegillModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.carbonfin.CarbonfinEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.carbonfin.CarbonfinModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.carp.CarpEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.carp.CarpModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.crownfish.CrownfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.crownfish.CrownfishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.cumulonimbass.CumulonimbassEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.cumulonimbass.CumulonimbassModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.fur_bearing_trout.FurBearingTroutEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.fur_bearing_trout.FurBearingTroutModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.goldfish.GoldfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.goldfish.GoldfishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.herring.HerringEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.herring.HerringModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.mackerel.MackerelEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.mackerel.MackerelModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.magmafin.MagmafinEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.magmafin.MagmafinModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.parrotfish.ParrotfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.parrotfish.ParrotfishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.rainbow_trout.RainbowTroutEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.rainbow_trout.RainbowTroutModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.razorback.RazorbackEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.razorback.RazorbackModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.herring.red_herring.RedHerringEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.herring.red_herring.RedHerringModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.red_snapper.RedSnapperEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.red_snapper.RedSnapperModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.sacabambaspis.SacabambaspisEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.sacabambaspis.SacabambaspisModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.sandfish.SandfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.sandfish.SandfishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.silver_fish.SilverFishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.silver_fish.SilverFishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.slimefish.SlimefishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.slimefish.SlimefishModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.stratuspawn.StratuspawnEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.stratuspawn.StratuspawnModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.tetra.TetraEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.tetra.TetraModel;
import net.yirmiri.fishy_fiesta.common.entity.fish.tilapia.TilapiaEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.tilapia.TilapiaModel;
import net.yirmiri.fishy_fiesta.common.util.FFSeasonalEvents;
import net.yirmiri.fishy_fiesta.core.init.FFModelLayers;

import java.util.List;
import java.util.Locale;
import java.util.Map;

public class FishPlaqueRenderer implements BlockEntityRenderer<FishPlaqueBlockEntity> {
    private final Map<String, FishRenderAction<? extends Entity, ? extends EntityModel<? extends Entity>>> renderActionMap;

    public FishPlaqueRenderer(BlockEntityRendererProvider.Context ctx) {
        this.renderActionMap = initMap(ctx);
    }

    @Override
    public void render(FishPlaqueBlockEntity plaque, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int light, int overlay) {
        if (!this.renderActionMap.containsKey(plaque.getItemString())) return;
        Direction facing = plaque.getBlockState().getValue(BlockStateProperties.HORIZONTAL_FACING);

        float rotation = switch (facing) {
            case NORTH -> 270F;
            case EAST -> 180F;
            case WEST -> 0F;
            default -> 90F;
        };

        poseStack.pushPose();

        double x = 0.5 - 0.3 * facing.getStepX();
        double z = 0.5 - 0.3 * facing.getStepZ();

        poseStack.translate(x, 1.75, z);

        poseStack.mulPose(Axis.YP.rotationDegrees(rotation));
        poseStack.mulPose(Axis.ZP.rotationDegrees(180F));

        poseStack.translate(0.0, 0.0, -0.1875F);

        FishRenderAction<? extends Entity, ? extends EntityModel<? extends Entity>> renderAction = this.renderActionMap.get(plaque.getItemString());
        renderAction.render(plaque, poseStack, buffer, partialTicks, light, overlay);

        poseStack.popPose();
    }

    //////////////////////////////////////////////////////////////////////////////////////////////////////

    private Map<String, FishRenderAction<? extends Entity, ? extends EntityModel<? extends Entity>>> initMap(BlockEntityRendererProvider.Context context) {
        Map<String, FishRenderAction<? extends Entity, ? extends EntityModel<? extends Entity>>> map = Maps.newLinkedHashMap();

        //COD
        map.put(FishPlaqueRenderable.basicNames[0], new FishRenderAction<Cod, CodModel<Cod>>(
            List.of(new CodModel<>(context.bakeLayer(ModelLayers.COD))),
            (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(ResourceLocation.DEFAULT_NAMESPACE, "textures/entity/fish/cod.png")));
                poseStack.translate(0.0, -0.1, 0.045);

                CodModel<Cod> model = models.getFirst();
                if (model instanceof FishPlaqueRenderable plaquer) plaquer.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                model.renderToBuffer(poseStack, consumer, light, overlay);
            }
        ));
        //SALMON
        map.put(FishPlaqueRenderable.basicNames[1], new FishRenderAction<Salmon, SalmonModel<Salmon>>(
            List.of(new SalmonModel<>(context.bakeLayer(ModelLayers.SALMON))),
            (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(ResourceLocation.DEFAULT_NAMESPACE, "textures/entity/fish/salmon.png")));
                poseStack.translate(0.0, 0.0, -0.3175);

                SalmonModel<Salmon> model = models.getFirst();
                if (model instanceof FishPlaqueRenderable plaquer) plaquer.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                model.renderToBuffer(poseStack, consumer, light, overlay);
            }
        ));
        //PUFFERFISH
        map.put(FishPlaqueRenderable.basicNames[3], new FishRenderAction<Pufferfish, PufferfishBigModel<Pufferfish>>(
            List.of(new PufferfishBigModel<>(context.bakeLayer(ModelLayers.PUFFERFISH_BIG))),
            (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(ResourceLocation.DEFAULT_NAMESPACE, "textures/entity/fish/pufferfish.png")));
                poseStack.mulPose(Axis.YN.rotationDegrees(90F));
                poseStack.translate(0.18, 0.125, 0.0);

                PufferfishBigModel<Pufferfish> model = models.getFirst();
                if (model instanceof FishPlaqueRenderable plaquer) plaquer.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                model.renderToBuffer(poseStack, consumer, light, overlay);
            }
        ));
        //FF BASS
        map.put(FishPlaqueRenderable.basicNames[4], new FishRenderAction<>(
                List.of(new BassModel<>(context.bakeLayer(FFModelLayers.BASS))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/bass.png")));
                    poseStack.translate(0.04, -0.06F, 0.18);

                    BassModel<BassEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));
        //FF MAGMAFIN
        map.put(FishPlaqueRenderable.basicNames[5], new FishRenderAction<>(
                List.of(new MagmafinModel<>(context.bakeLayer(FFModelLayers.MAGMAFIN))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/magmafin.png")));
                    //poseStack.mulPose(Axis.YN.rotationDegrees(90F));
                    poseStack.translate(0.175, 0.0, 0.25);

                    MagmafinModel<MagmafinEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));
        //FF MACKEREL
        map.put(FishPlaqueRenderable.basicNames[6], new FishRenderAction<>(
                List.of(new MackerelModel<>(context.bakeLayer(FFModelLayers.MACKEREL))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    String fishID = (FFSeasonalEvents.isAprilFools()) ? "textures/entity/fish/mackerel_april_fools.png" : "textures/entity/fish/mackerel.png";

                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, fishID)));
                    poseStack.translate(0.0, -0.1, 0.15);

                    MackerelModel<MackerelEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));
        //FF SACABAMBASPIS
        map.put(FishPlaqueRenderable.basicNames[7], new FishRenderAction<>(
                List.of(new SacabambaspisModel<>(context.bakeLayer(FFModelLayers.SACABAMBASPIS))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    String evilString = "textures/entity/fish/sacabambaspis" + ((FishyFiestaClient.EVILbool) ? "_layer0.png" : ".png");
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, evilString)));
                    poseStack.translate(0.14, -0.125, 0.25);

                    SacabambaspisModel<SacabambaspisEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));
        //FF GOLDFISH
        map.put(FishPlaqueRenderable.basicNames[8], new FishRenderAction<>(
                List.of(new GoldfishModel<>(context.bakeLayer(FFModelLayers.GOLDFISH))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/goldfish.png")));
                    poseStack.translate(0.15, 0.12, 0.18);

                    GoldfishModel<GoldfishEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));
        //FF TETRA
        map.put(FishPlaqueRenderable.basicNames[9], new FishRenderAction<>(
                List.of(new TetraModel<>(context.bakeLayer(FFModelLayers.TETRA))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/tetra.png")));
                    poseStack.translate(-0.05, -0.15, 0.23);

                    TetraModel<TetraEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));
        //FF RED SNAPPER
        map.put(FishPlaqueRenderable.basicNames[10], new FishRenderAction<>(
                List.of(new RedSnapperModel<>(context.bakeLayer(FFModelLayers.RED_SNAPPER))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/red_snapper.png")));
                    poseStack.translate(0.02, -0.22F, 0.185);

                    RedSnapperModel<RedSnapperEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));
        //FF SILVER FISH
        map.put(FishPlaqueRenderable.basicNames[11], new FishRenderAction<>(
                List.of(new SilverFishModel<>(context.bakeLayer(FFModelLayers.SILVER_FISH))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/silver_fish.png")));
                    poseStack.translate(0.02, -0.06F, 0.15);

                    SilverFishModel<SilverFishEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));
        //FF CARBONFIN
        map.put(FishPlaqueRenderable.basicNames[12], new FishRenderAction<>(
                List.of(new CarbonfinModel<>(context.bakeLayer(FFModelLayers.CARBONFIN))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/carbonfin.png")));
                    poseStack.translate(1.5, 1.25F, 0.12);
                    poseStack.mulPose(Axis.ZP.rotationDegrees(90F));

                    CarbonfinModel<CarbonfinEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));
        //FF AMEFISH
        map.put(FishPlaqueRenderable.basicNames[13], new FishRenderAction<>(
                List.of(new AmefishModel<>(context.bakeLayer(FFModelLayers.AMEFISH))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/amefish.png")));
                    poseStack.translate(0.0, -0.2F, 0.12625);

                    AmefishModel<AmefishEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));
        //FF CARP
        map.put(FishPlaqueRenderable.basicNames[14], new FishRenderAction<>(
                List.of(new CarpModel<>(context.bakeLayer(FFModelLayers.CARP))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/carp.png")));
                    poseStack.translate(0.05, -0.14F, 0.18);

                    CarpModel<CarpEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));
        //FF SANDFISH
        map.put(FishPlaqueRenderable.basicNames[15], new FishRenderAction<>(
                List.of(new SandfishModel<>(context.bakeLayer(FFModelLayers.SANDFISH))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/sandfish.png")));
                    poseStack.translate(0.02, -0.22F, 0.25);

                    SandfishModel<SandfishEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));
        //FF TILAPIA
        map.put(FishPlaqueRenderable.basicNames[16], new FishRenderAction<>(
                List.of(new TilapiaModel<>(context.bakeLayer(FFModelLayers.TILAPIA))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/tilapia.png")));
                    poseStack.translate(-0.01, -0.31F, 0.25);

                    TilapiaModel<TilapiaEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));
        //FF FUR BEARING TROUT
        map.put(FishPlaqueRenderable.basicNames[17], new FishRenderAction<>(
                List.of(new FurBearingTroutModel<>(context.bakeLayer(FFModelLayers.FUR_BEARING_TROUT))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/fur_bearing_trout.png")));
                    poseStack.mulPose(Axis.YN.rotationDegrees(180F));
                    poseStack.translate(-0.03F, -0.11F, -0.25);

                    FurBearingTroutModel<FurBearingTroutEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));
        //FF SLIMEFISH
        map.put(FishPlaqueRenderable.basicNames[18], new FishRenderAction<>(
                List.of(new SlimefishModel<>(context.bakeLayer(FFModelLayers.SLIMEFISH))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/slimefish.png")));
                    poseStack.translate(0.05, -0.28F, 0.225);

                    SlimefishModel<SlimefishEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));
        //FF CUMULONIMBASS
        map.put(FishPlaqueRenderable.basicNames[19], new FishRenderAction<>(
                List.of(new CumulonimbassModel<>(context.bakeLayer(FFModelLayers.CUMULONIMBASS))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/cumulonimbass.png")));
                    poseStack.translate(0.05F, -0.25F, 0.125F);

                    CumulonimbassModel<CumulonimbassEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));
        //FF STRATUSPAWN
        map.put(FishPlaqueRenderable.basicNames[20], new FishRenderAction<>(
                List.of(new StratuspawnModel<>(context.bakeLayer(FFModelLayers.STRATUSPAWN))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/stratuspawn.png")));
                    poseStack.translate(1.61F, 1.25F, 0.12F);
                    poseStack.mulPose(Axis.ZP.rotationDegrees(90F));

                    StratuspawnModel<StratuspawnEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));

        //ZEUS FOR SOME REASON IDK
        //map.put(FishPlaqueRenderable.basicNames[x], new FishRenderAction<>(
        //        List.of(new StratuspawnModel<>(context.bakeLayer(FFModelLayers.SLIMEFISH))), // TODO: CHANGE RENDERLAYER
        //        (models, layers, plaque, poseStack, buffer, light, overlay) -> {
        //            VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/drzeus.png")));
        //            poseStack.translate(0.05, 0.0F, 0.25);

        //            StratuspawnModel<StratuspawnEntity> model = models.getFirst();
        //            model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
        //            model.renderToBuffer(poseStack, consumer, light, overlay);
        //        }
        //));

        //FF HERRING
        map.put(FishPlaqueRenderable.basicNames[21], new FishRenderAction<>(
                List.of(new HerringModel<>(context.bakeLayer(FFModelLayers.HERRING))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/herring.png")));
                    poseStack.translate(-0.01, -0.535F, 0.25);

                    HerringModel<HerringEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));

        //FF RED HERRING
        map.put(FishPlaqueRenderable.basicNames[22], new FishRenderAction<>(
                List.of(new RedHerringModel<>(context.bakeLayer(FFModelLayers.RED_HERRING))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/red_herring.png")));
                    poseStack.translate(-0.01, -0.535F, 0.25);

                    RedHerringModel<RedHerringEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));

        //FF RAINBOW TROUT
        map.put(FishPlaqueRenderable.basicNames[23], new FishRenderAction<>(
                List.of(new RainbowTroutModel<>(context.bakeLayer(FFModelLayers.RAINBOW_TROUT))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/rainbow_trout.png")));
                    poseStack.translate(-0.01, -0.3F, 0.25);

                    RainbowTroutModel<RainbowTroutEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));

        //FF PARROTFISH
        map.put(FishPlaqueRenderable.basicNames[24], new FishRenderAction<>(
                List.of(new ParrotfishModel<>(context.bakeLayer(FFModelLayers.PARROTFISH))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    String fishID = (ParrotfishEntity.isAParrot(plaque.getTheItem().getHoverName().getString().toLowerCase(Locale.ROOT)))
                            ? "textures/entity/fish/parrot_fish.png"
                            : "textures/entity/fish/parrotfish.png";

                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, fishID)));
                    poseStack.translate(-0.01, -0.3F, 0.25);

                    ParrotfishModel<ParrotfishEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));

        //FF BLUEGILL
        map.put(FishPlaqueRenderable.basicNames[25], new FishRenderAction<>(
                List.of(new BluegillModel<>(context.bakeLayer(FFModelLayers.BLUEGILL))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/bluegill.png")));
                    poseStack.translate(-0.01, -0.3F, 0.25);

                    BluegillModel<BluegillEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));

        //FF CROWNFISH
        map.put(FishPlaqueRenderable.basicNames[26], new FishRenderAction<>(
                List.of(new CrownfishModel<>(context.bakeLayer(FFModelLayers.CROWNFISH))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/crownfish.png")));
                    poseStack.translate(-0.01, -0.3F, 0.25);

                    CrownfishModel<CrownfishEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));

        //FF RAZORBACK
        map.put(FishPlaqueRenderable.basicNames[27], new FishRenderAction<>(
                List.of(new RazorbackModel<>(context.bakeLayer(FFModelLayers.RAZORBACK))),
                (models, layers, plaque, poseStack, buffer, partialTicks, light, overlay) -> {
                    VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/fish/razorback.png")));
                    poseStack.translate(-0.01, -0.3F, 0.25);

                    RazorbackModel<RazorbackEntity> model = models.getFirst();
                    model.setupAnimsForFishyPlaque(plaque.isDancing(), plaque.danceTicks(partialTicks));
                    model.renderToBuffer(poseStack, consumer, light, overlay);
                }
        ));

        //TROPICAL FISH (NEVER MIND GUESS WE'LL FIGURE THIS OUT LATER LMAO)
        //FishRenderAction<TropicalFish, TropicalFishModelA<TropicalFish>> trop = new FishRenderAction<>(List.of(new TropicalFishModelA<>(context.bakeLayer(ModelLayers.TROPICAL_FISH_LARGE))),
        //        (models, layers, plaque, poseStack, buffer, light, overlay) -> {
        //            VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(ResourceLocation.DEFAULT_NAMESPACE, "textures/entity/fish/tropical_a.png")));
        //            poseStack.mulPose(Axis.YN.rotationDegrees(90F));
        //            models.getFirst().setColor(plaque.getColorA());
        //            models.getFirst().renderToBuffer(poseStack, consumer, light, overlay);
        //            if (!layers.isEmpty()) {
        //                for (RenderLayer<TropicalFish, TropicalFishModelA<TropicalFish>> layer : layers) {
        //                    layer.render(poseStack, buffer, light, overlay);
        //                }
        //            }
        //            models.getFirst().setColor(-1);
        //        }
        //);
        //trop.addLayer(new TropicalFishPatternLayer(this, context.getModelSet()));
        //map.put(FishPlaqueRenderable.basicNames[2], trop);

        modRecipes(context, map);
        return map;
    }

    /**
     * Here for mod integration and making things easier - the best place to use mixins if you so choose!
     * <p>
     * Please see {@link FishPlaqueBlock#integrationEntryPoint(Map) this method here as well} - you'll need to register your item-string mappings here; MAKE SURE THEY MATCH!
     */
    private static void modRecipes(BlockEntityRendererProvider.Context context, Map<String, FishRenderAction<? extends Entity, ? extends EntityModel<? extends Entity>>> map) {

    }

    //////////////////////////////////////////////////////////////////////////////////////////////////////

    public static class FishRenderAction<E extends Entity, T extends EntityModel<E>> {
        private final List<T> model;
        private final Renderable<E, T> renderable;
        protected final List<RenderLayer<E, T>> layers = Lists.newArrayList();

        public FishRenderAction(List<T> model, Renderable<E, T> renderable) {
            this.model = model;
            this.renderable = renderable;
        }

        public void addLayer(RenderLayer<E, T> layer) { this.layers.add(layer); }

        public void render(FishPlaqueBlockEntity plaque, PoseStack poseStack, MultiBufferSource buffer, float partialTicks, int light, int overlay) {
            this.renderable.render(this.model, this.layers, plaque, poseStack, buffer, partialTicks, light, overlay);
        }

        @FunctionalInterface
        public interface Renderable<E extends Entity, T extends EntityModel<E>> {
            void render(List<T> model, List<RenderLayer<E, T>> layers, FishPlaqueBlockEntity plaque, PoseStack poseStack, MultiBufferSource buffer, float partialTicks, int packedLight, int packedOverlay);
        }
    }
}