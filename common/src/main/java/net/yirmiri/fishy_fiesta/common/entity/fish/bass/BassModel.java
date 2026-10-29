package net.yirmiri.fishy_fiesta.common.entity.fish.bass;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;

public class BassModel<T extends BassEntity> extends EntityModel<T> implements FishPlaqueRenderable {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart tail;
    private final ModelPart tail_fin;
    private final ModelPart bottom_fin;
    private final ModelPart back_fin;
    private final ModelPart left_fin;
    private final ModelPart right_fin;
    private final ModelPart head;
    private final ModelPart mouth;
    
    public BassModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.tail = root.getChild("tail");
        this.tail_fin = this.tail.getChild("tail_fin");
        this.bottom_fin = root.getChild("bottom_fin");
        this.back_fin = root.getChild("back_fin");
        this.left_fin = root.getChild("left_fin");
        this.right_fin = root.getChild("right_fin");
        this.head = root.getChild("head");
        this.mouth = this.head.getChild("mouth");
    }
    
    public static LayerDefinition createBodyLayer() {
        MeshDefinition MeshDefinition = new MeshDefinition();
        PartDefinition PartDefinition = MeshDefinition.getRoot();

        PartDefinition body = PartDefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -3.5F, -7.0F, 4.0F, 7.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 20.5F, 0.0F));

        PartDefinition tail = PartDefinition.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 30).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 19.0F, 7.0F));

        PartDefinition tail_fin = tail.addOrReplaceChild("tail_fin", CubeListBuilder.create().texOffs(0, 32).addBox(0.0F, -3.0F, 0.0F, 0.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 3.0F));

        PartDefinition bottom_fin = PartDefinition.addOrReplaceChild("bottom_fin", CubeListBuilder.create().texOffs(0, 39).addBox(0.0F, -1.5F, -2.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 23.5F, 7.0F));

        PartDefinition back_fin = PartDefinition.addOrReplaceChild("back_fin", CubeListBuilder.create().texOffs(0, 37).addBox(0.0F, -1.0F, -6.0F, 0.0F, 2.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 16.0F, 0.0F));

        PartDefinition left_fin = PartDefinition.addOrReplaceChild("left_fin", CubeListBuilder.create().texOffs(0, 41).addBox(0.0F, 0.0F, -1.0F, 0.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 20.0F, -4.0F, 0.0F, 0.0F, 0.7854F));

        PartDefinition right_fin = PartDefinition.addOrReplaceChild("right_fin", CubeListBuilder.create().texOffs(0, 41).mirror().addBox(0.0F, 0.0F, -1.0F, 0.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.0F, 20.0F, -4.0F, 0.0F, 0.0F, -0.7854F));

        PartDefinition head = PartDefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 21).addBox(-1.5F, -2.5F, -2.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 19.5F, -9.0F));

        PartDefinition mouth = head.addOrReplaceChild("mouth", CubeListBuilder.create().texOffs(14, 25).addBox(-1.5F, -4.0F, -1.0F, 3.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.5F, -2.0F, 0.2618F, 0.0F, 0.0F));
        return LayerDefinition.create(MeshDefinition, 64, 64);
    }

    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float speedFactor = entity.isInWater() ? 1.0F : 1.5F;

        this.tail.yRot = -speedFactor * 0.2F * Mth.sin(0.4F * ageInTicks);
        this.tail_fin.yRot = -speedFactor * 0.45F * Mth.sin(0.4F * ageInTicks);

        this.right_fin.zRot = -speedFactor * 0.3F * -Mth.sin(0.1F * ageInTicks) - 0.7854F;
        this.left_fin.zRot = -speedFactor * 0.3F * Mth.sin(0.1F * ageInTicks) + 0.7854F;

        this.mouth.xRot = -speedFactor * 0.2F * Mth.sin(0.18F * ageInTicks + 0.5F) + 0.2618F;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int i, int i1, int i2) {
        this.root().render(poseStack, vertexConsumer, i, i1, i2);
    }

    @Override
    public void setupAnimsForFishyPlaque(boolean doingTheGriddy, float ageInTicks) {
        if (doingTheGriddy) {
            float headmove = (Mth.sin(ageInTicks * 0.2F) + 1.0F) * 0.5F;
            this.head.yRot = 0.0F - (0.8F * headmove);
            this.head.x = 0.0F + (1.2F * headmove);

            this.tail.yRot = 0.0F + 0.15F * Mth.sin(ageInTicks * 0.5F);
            this.tail_fin.yRot = 0.0F + 0.15F * Mth.sin(ageInTicks * 0.5F);

            this.mouth.xRot = 0.4F + 0.2F * Mth.sin(ageInTicks * 0.5F);

            this.left_fin.zRot = 0.9F + 0.4F * Mth.sin(ageInTicks * 0.25F);
            this.right_fin.zRot = -0.9F - 0.4F * Mth.sin(ageInTicks * 0.25F);
        }
        else {
            this.head.x = 0.0F;
            this.head.yRot = 0.0F;

            this.tail.yRot = 0.0F;
            this.tail_fin.yRot = 0.0F;

            this.mouth.xRot = 0.2618F;

            this.left_fin.zRot = 0.7854F;
            this.right_fin.zRot = -0.7854F;
        }
    }
}
