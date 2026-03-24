package net.yirmiri.fishy_fiesta.common.block.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.RotationSegment;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.block.ValveBlock;
import net.yirmiri.fishy_fiesta.common.block.entity.ValveBlockEntity;

public class ValveRenderer implements BlockEntityRenderer<ValveBlockEntity> {
    private static final String WHEEL_NAME = "wheel";
    private static final String BASE_NAME = "base";

    private static final ResourceLocation TEXTURE = FishyFiesta.id("textures/entity/valve.png");

    private final ModelPart root;
    private final ModelPart wheel;
    private final ModelPart base;

    public ValveRenderer(BlockEntityRendererProvider.Context context) {
        this.root = getTexModel().bakeRoot();
        this.wheel = this.root.getChild(WHEEL_NAME);
        this.base = this.root.getChild(BASE_NAME);
    }

    @Override
    public void render(ValveBlockEntity entity, float v, PoseStack poseStack, MultiBufferSource buffers, int light, int overlay) {
        poseStack.pushPose();
        BlockState blockState = entity.getBlockState();
        float rot = 0.0F;
        if (blockState.getBlock() instanceof ValveBlock) {
            VertexConsumer vertexConsumer = buffers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
            Direction dir = blockState.getValue(ValveBlock.FACING);
            boolean upOrDown = (dir.equals(Direction.UP) || dir.equals(Direction.DOWN));

            if (upOrDown) poseStack.translate(0.5, 0.5, 0.5);
            else poseStack.translate(0.5, 0.0, 0.5);

            switch (dir) {
                case Direction.UP -> poseStack.mulPose(Axis.XP.rotationDegrees(90));
                case Direction.DOWN -> poseStack.mulPose(Axis.XP.rotationDegrees(-90));
                case Direction.NORTH -> poseStack.mulPose(Axis.YP.rotationDegrees(0F));
                case Direction.SOUTH -> poseStack.mulPose(Axis.YP.rotationDegrees(180F));
                case Direction.EAST -> poseStack.mulPose(Axis.YP.rotationDegrees(-90F));
                case Direction.WEST -> poseStack.mulPose(Axis.YP.rotationDegrees(90F));
            }

            if (upOrDown) poseStack.translate(0.0, -2.0, 0.0);
            else {
                poseStack.mulPose(Axis.ZP.rotationDegrees(180F));
                poseStack.translate(0.0, -2.5, 0.0);
            }

            this.base.render(poseStack, vertexConsumer, light, overlay);

            float pre = entity.getTwist() - entity.getDeltaTwist();
            float twist = entity.getDeltaTwist() + pre * v;

            poseStack.rotateAround(Axis.ZP.rotationDegrees(twist), 0F, 2F, 2F);
            this.wheel.render(poseStack, vertexConsumer, light, overlay);
        }
        poseStack.popPose();
    }

    public static LayerDefinition getTexModel() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition wheel = partdefinition.addOrReplaceChild(WHEEL_NAME, CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, 15.0F, -2.0F, 16.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 5).addBox(-6.0F, 2.0F, -2.0F, 16.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 22).addBox(-3.0F, 5.0F, -1.0F, 10.0F, 10.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 0).addBox(-6.0F, 5.0F, -2.0F, 3.0F, 10.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(24, 10).addBox(7.0F, 5.0F, -2.0F, 3.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 22.0F, 2.0F));

        PartDefinition base = partdefinition.addOrReplaceChild(BASE_NAME, CubeListBuilder.create().texOffs(0, 10).addBox(-2.0F, 6.0F, 0.0F, 4.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 32);
    }
}
