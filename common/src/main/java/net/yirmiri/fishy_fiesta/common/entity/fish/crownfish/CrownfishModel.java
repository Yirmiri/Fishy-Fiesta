package net.yirmiri.fishy_fiesta.common.entity.fish.crownfish;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;

public class CrownfishModel<T extends CrownfishEntity> extends EntityModel<T> implements FishPlaqueRenderable {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart bottom_right_fin;
    private final ModelPart bottom_left_fin;
    private final ModelPart head;
    private final ModelPart left_fin;
    private final ModelPart right_fin;
    private final ModelPart top_fin_head;
    private final ModelPart top_fin_body;
    private final ModelPart tail;

    public CrownfishModel(ModelPart root) {
        this.root = root.getChild("root");
        this.body = this.root.getChild("body");
        this.bottom_right_fin = this.body.getChild("bottom_right_fin");
        this.bottom_left_fin = this.body.getChild("bottom_left_fin");
        this.head = this.body.getChild("head");
        this.left_fin = this.head.getChild("left_fin");
        this.right_fin = this.head.getChild("right_fin");
        this.top_fin_head = this.head.getChild("top_fin_head");
        this.top_fin_body = this.top_fin_head.getChild("top_fin_body");
        this.tail = this.body.getChild("tail");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 27.0F, 0.0F));

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 10).addBox(-2.0F, -2.0F, 0.0F, 3.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, 0.0F));

        PartDefinition bottom_right_fin = body.addOrReplaceChild("bottom_right_fin", CubeListBuilder.create(), PartPose.offset(1.0F, 2.0F, 3.0F));

        PartDefinition cube_r1 = bottom_right_fin.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

        PartDefinition bottom_left_fin = body.addOrReplaceChild("bottom_left_fin", CubeListBuilder.create(), PartPose.offset(-2.0F, 2.0F, 3.0F));

        PartDefinition cube_r2 = bottom_left_fin.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(14, 15).addBox(-2.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -4.0F, -6.0F, 3.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 2.0F, 0.0F));

        PartDefinition cube_r3 = head.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, -1.5F, -1.5F, 0.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -4.0F, -6.0F, 0.9553F, -0.5236F, -0.6155F));

        PartDefinition cube_r4 = head.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 16).addBox(0.0F, -1.5F, -1.5F, 0.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -4.0F, -6.0F, 0.9553F, 0.5236F, 0.6155F));

        PartDefinition left_fin = head.addOrReplaceChild("left_fin", CubeListBuilder.create().texOffs(9, 0).addBox(-3.0F, 0.0F, -1.0F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 0.0F, -3.0F));

        PartDefinition right_fin = head.addOrReplaceChild("right_fin", CubeListBuilder.create().texOffs(9, 3).addBox(0.0F, 0.0F, -1.0F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 0.0F, -3.0F));

        PartDefinition top_fin_head = head.addOrReplaceChild("top_fin_head", CubeListBuilder.create().texOffs(11, 7).addBox(-0.5F, -5.0F, -4.0F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition top_fin_body = top_fin_head.addOrReplaceChild("top_fin_body", CubeListBuilder.create().texOffs(18, 7).addBox(-0.5F, -5.0F, -1.0F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(11, 6).addBox(0.0F, -2.0F, 0.0F, 0.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.5F, -1.0F, 5.0F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float speedFactor = entity.isInWater() ? 1.0F : 1.5F;

        this.body.yRot = -speedFactor * 0.2F * Mth.sin(0.4F * ageInTicks);
        this.tail.yRot = -speedFactor * 0.45F * Mth.sin(0.4F * ageInTicks);

        this.right_fin.zRot = -speedFactor * 0.3F * Mth.sin(0.1F * ageInTicks) + 0.7854F;
        this.left_fin.zRot = -speedFactor * 0.3F * -Mth.sin(0.1F * ageInTicks) - 0.7854F;

        this.bottom_right_fin.zRot = -speedFactor * 0.3F * Mth.sin(0.2F * ageInTicks - 1.2f) - 0.19F;
        this.bottom_left_fin.zRot = -speedFactor * 0.3F * -Mth.sin(0.2F * ageInTicks - 1.2f) + 0.19F;
    }

    @Override
    public void setupAnimsForFishyPlaque(boolean doingTheGriddy, float ageInTicks) {
        if (doingTheGriddy) {
            float mth1 = (Mth.sin(ageInTicks * 0.4F) + 1.0F);
            float mth2 = Mth.sin(ageInTicks * 0.4F);

            this.tail.yRot = 0.0F + (0.25F * mth1);

            this.right_fin.zRot = 0.5F - (0.3F * mth2);
            this.left_fin.zRot = -0.5F + (0.3F * mth2);
        }
        else {
            this.tail.yRot = 0.0F;

            this.right_fin.zRot = 0.3927F;
            this.left_fin.zRot = -0.3927F;
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int i, int i1, int i2) {
        this.root().render(poseStack, vertexConsumer, i, i1, i2);
    }
}
