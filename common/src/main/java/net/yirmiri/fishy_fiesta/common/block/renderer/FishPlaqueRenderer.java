package net.yirmiri.fishy_fiesta.common.block.renderer;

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
import net.minecraft.client.renderer.entity.layers.TropicalFishPatternLayer;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.Cod;
import net.minecraft.world.entity.animal.Pufferfish;
import net.minecraft.world.entity.animal.Salmon;
import net.minecraft.world.entity.animal.TropicalFish;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.yirmiri.fishy_fiesta.common.block.entity.FishPlaqueBlockEntity;

import java.util.List;
import java.util.Map;

public class FishPlaqueRenderer implements BlockEntityRenderer<FishPlaqueBlockEntity> {
    private final Map<Item, FishRenderAction<? extends Entity, ? extends EntityModel<? extends Entity>>> renderActionMap;

    public FishPlaqueRenderer(BlockEntityRendererProvider.Context ctx) {
        this.renderActionMap = initMap(ctx);
    }

    @Override
    public void render(FishPlaqueBlockEntity plaque, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int light, int overlay) {
        if (!this.renderActionMap.containsKey(plaque.getItem())) return;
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

        FishRenderAction<? extends Entity, ? extends EntityModel<? extends Entity>> renderAction = this.renderActionMap.get(plaque.getItem());
        renderAction.render(plaque, poseStack, buffer, light, overlay);

        poseStack.popPose();
    }

    //////////////////////////////////////////////////////////////////////////////////////////////////////

    private Map<Item, FishRenderAction<? extends Entity, ? extends EntityModel<? extends Entity>>> initMap(BlockEntityRendererProvider.Context context) {
        Map<Item, FishRenderAction<? extends Entity, ? extends EntityModel<? extends Entity>>> map = Maps.newLinkedHashMap();
        //Cod
        map.put(Items.COD, new FishRenderAction<Cod, CodModel<Cod>>(
            List.of(new CodModel<>(context.bakeLayer(ModelLayers.COD))),
            (models, layers, plaque, poseStack, buffer, light, overlay) -> {
                VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(ResourceLocation.DEFAULT_NAMESPACE, "textures/entity/fish/cod.png")));
                poseStack.translate(0.0, -0.1, 0.0);
                models.getFirst().renderToBuffer(poseStack, consumer, light, overlay);
            }
        ));
        //Salmon
        map.put(Items.SALMON, new FishRenderAction<Salmon, SalmonModel<Salmon>>(
            List.of(new SalmonModel<>(context.bakeLayer(ModelLayers.SALMON))),
            (models, layers, plaque, poseStack, buffer, light, overlay) -> {
                VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(ResourceLocation.DEFAULT_NAMESPACE, "textures/entity/fish/salmon.png")));
                poseStack.translate(0.0, 0.0, -0.3175);
                models.getFirst().renderToBuffer(poseStack, consumer, light, overlay);
            }
        ));
        //Pufferfish
        map.put(Items.PUFFERFISH, new FishRenderAction<Pufferfish, PufferfishBigModel<Pufferfish>>(
            List.of(new PufferfishBigModel<>(context.bakeLayer(ModelLayers.PUFFERFISH_BIG))),
            (models, layers, plaque, poseStack, buffer, light, overlay) -> {
                VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(RunicLib.customid(ResourceLocation.DEFAULT_NAMESPACE, "textures/entity/fish/pufferfish.png")));
                poseStack.mulPose(Axis.YN.rotationDegrees(90F));
                poseStack.translate(0.18, 0.125, 0.0);
                models.getFirst().renderToBuffer(poseStack, consumer, light, overlay);
            }
        ));
        //Tropical Fish (NEVER MIND GUESS WE'LL FIGURE THIS OUT LATER LMAO)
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
        //map.put(Items.TROPICAL_FISH, trop);
        modRecipes(context, map);
        return map;
    }

    /** Here for mod integration and making things easier - the best place to use mixins if you so choose! */
    private static void modRecipes(BlockEntityRendererProvider.Context context, Map<Item, FishRenderAction<? extends Entity, ? extends EntityModel<? extends Entity>>> map) {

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

        public void render(FishPlaqueBlockEntity plaque, PoseStack poseStack, MultiBufferSource buffer, int light, int overlay) {
            this.renderable.render(this.model, this.layers, plaque, poseStack, buffer, light, overlay);
        }

        @FunctionalInterface
        public interface Renderable<E extends Entity, T extends EntityModel<E>> {
            void render(List<T> model, List<RenderLayer<E, T>> layers, FishPlaqueBlockEntity plaque, PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay);
        }
    }
}