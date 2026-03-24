package net.yirmiri.fishy_fiesta.common.block.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.CodModel;
import net.minecraft.client.model.SalmonModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.yirmiri.fishy_fiesta.common.block.entity.FishPlaqueBlockEntity;

public class FishPlaqueRenderer implements BlockEntityRenderer<FishPlaqueBlockEntity> {
    private final CodModel<Entity> codModel;
    private final SalmonModel<Entity> salmonModel;

    public FishPlaqueRenderer(BlockEntityRendererProvider.Context ctx) {
        this.codModel = new CodModel<>(ctx.bakeLayer(ModelLayers.COD));
        this.salmonModel = new SalmonModel<>(ctx.bakeLayer(ModelLayers.SALMON));
    }

    @Override
    public void render(FishPlaqueBlockEntity blockEntity, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int light, int overlay) {
        if (blockEntity.getFishType() == FishPlaqueBlockEntity.FishType.NONE) return;

        poseStack.pushPose();
        poseStack.translate(0.5, 0.5, 0.5);

        float rotation = switch (blockEntity.getBlockState().getValue(BlockStateProperties.HORIZONTAL_FACING)) {
            case NORTH -> 180F;
            case WEST -> 90F;
            case EAST -> -90F;
            default -> 0F;
        };

        poseStack.mulPose(Axis.YP.rotationDegrees(rotation));
        poseStack.scale(0.7F, 0.7F, 0.7F);

        VertexConsumer consumer;

        if (blockEntity.getFishType() == FishPlaqueBlockEntity.FishType.COD) {
            consumer = buffer.getBuffer(RenderType.entityCutout(ResourceLocation.withDefaultNamespace("textures/entity/fish/cod.png")));
            codModel.renderToBuffer(poseStack, consumer, light, overlay);
        }
        if (blockEntity.getFishType() == FishPlaqueBlockEntity.FishType.SALMON) {
            poseStack.translate(0.0, -0.2, 0.0);
            consumer = buffer.getBuffer(RenderType.entityCutout(ResourceLocation.withDefaultNamespace("textures/entity/fish/salmon.png")));
            salmonModel.renderToBuffer(poseStack, consumer, light, overlay);
        }
        poseStack.popPose();
    }
}