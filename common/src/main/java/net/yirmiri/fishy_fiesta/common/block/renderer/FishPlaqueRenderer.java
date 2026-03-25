package net.yirmiri.fishy_fiesta.common.block.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.azurune.runiclib.RunicLib;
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
        Direction facing = blockEntity.getBlockState().getValue(BlockStateProperties.HORIZONTAL_FACING);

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

        VertexConsumer consumer;

        if (blockEntity.getFishType() == FishPlaqueBlockEntity.FishType.COD) {
            consumer = buffer.getBuffer(RenderType.entityCutout(RunicLib.customid("minecraft", "textures/entity/fish/cod.png")));
            poseStack.translate(0.0, -0.1, 0.0);
            codModel.renderToBuffer(poseStack, consumer, light, overlay);
        }
        if (blockEntity.getFishType() == FishPlaqueBlockEntity.FishType.SALMON) {
            consumer = buffer.getBuffer(RenderType.entityCutout(RunicLib.customid("minecraft", "textures/entity/fish/salmon.png")));
            salmonModel.renderToBuffer(poseStack, consumer, light, overlay);
        }
        poseStack.popPose();
    }
}