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

            this.rotate(poseStack, dir);

            this.wheel.render(poseStack, vertexConsumer, light, overlay);
            this.base.render(poseStack, vertexConsumer, light, overlay);
        }
        poseStack.popPose();
    }

    private void rotate(PoseStack stack, Direction dir) {
        switch (dir) {
            case Direction.UP: {
                stack.mulPose(Axis.XP.rotationDegrees(90));
                break;
            }
            case Direction.DOWN: {
                stack.mulPose(Axis.XP.rotationDegrees(-90));
                break;
            }
            case Direction.NORTH: {
                stack.translate(0.5F, -1.5F, 0.5F);
                break;
            }
            case Direction.SOUTH: {
                stack.mulPose(Axis.ZN.rotationDegrees(90));
                //stack.translate(0.5F, -1.5F, 0.5F);
                break;
            }
            case Direction.EAST: {
                stack.mulPose(Axis.YN.rotationDegrees(90));
                stack.translate(0.5F, -0.5F, -0.5F);
                break;
            }
            case Direction.WEST: {
                stack.mulPose(Axis.YP.rotationDegrees(90));
                stack.translate(-0.5F, -0.5F, 0.5F);
                break;
            }
        }
    }

    public static LayerDefinition getTexModel() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition wheel = partdefinition.addOrReplaceChild(WHEEL_NAME, CubeListBuilder.create().texOffs(0, 0).addBox(-8.0F, 5.0F, 0.0F, 16.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 5).addBox(-8.0F, -8.0F, 0.0F, 16.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 22).addBox(-5.0F, -5.0F, 1.0F, 10.0F, 10.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 0).addBox(-8.0F, -5.0F, 0.0F, 3.0F, 10.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(24, 10).addBox(5.0F, -5.0F, 0.0F, 3.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 16.0F, 0.0F));

        PartDefinition base = partdefinition.addOrReplaceChild(BASE_NAME, CubeListBuilder.create().texOffs(0, 10).addBox(-2.0F, -10.0F, 0.0F, 4.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 32);
    }
}
