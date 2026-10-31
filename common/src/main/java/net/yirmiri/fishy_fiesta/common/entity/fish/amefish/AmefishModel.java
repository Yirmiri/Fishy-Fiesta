package net.yirmiri.fishy_fiesta.common.entity.fish.amefish;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;

public class AmefishModel<T extends AmefishEntity> extends EntityModel<T> implements FishPlaqueRenderable {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart left_fin;
    private final ModelPart right_fin;
    private final ModelPart body;
    private final ModelPart tail;
    private final ModelPart tail_fin;

    public AmefishModel(ModelPart root) {
        this.root = root.getChild("root");
        this.head = this.root.getChild("head");
        this.left_fin = this.head.getChild("left_fin");
        this.right_fin = this.head.getChild("right_fin");
        this.body = this.head.getChild("body");
        this.tail = this.body.getChild("tail");
        this.tail_fin = this.tail.getChild("tail_fin");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 25.0F, -1.0F));

        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, -2.0F, -6.0F, 3.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, 0.0F));

        PartDefinition cube_r1 = head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(14, 16).addBox(0.0F, -9.0F, 0.0F, 0.0F, 9.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, -6.0F, -1.0036F, 0.0F, 0.0F));

        PartDefinition left_fin = head.addOrReplaceChild("left_fin", CubeListBuilder.create().texOffs(14, 0).addBox(0.0F, 0.0F, -2.0F, 3.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 2.0F, -2.0F, 0.0F, 0.0F, 0.3927F));

        PartDefinition right_fin = head.addOrReplaceChild("right_fin", CubeListBuilder.create().texOffs(8, 0).addBox(-3.0F, 0.0F, -2.0F, 3.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 2.0F, -2.0F, 0.0F, 0.0F, -0.3927F));

        PartDefinition body = head.addOrReplaceChild("body", CubeListBuilder.create().texOffs(10, 11).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(14, 4).addBox(0.0F, -3.0F, 0.0F, 0.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition body_fin = body.addOrReplaceChild("body_fin", CubeListBuilder.create().texOffs(18, 1).addBox(0.0F, 0.0F, 0.0F, 0.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.5236F, 0.0F, 0.0F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 15).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(0.0F, 1.5F, 0.0F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -0.5F, 4.0F));

        PartDefinition tail_fin = tail.addOrReplaceChild("tail_fin", CubeListBuilder.create().texOffs(0, 3).addBox(0.0F, -2.5F, 0.0F, 0.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 4.0F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float speedFactor = entity.isInWater() ? 1.0F : 1.5F;

        this.body.yRot = -speedFactor * 0.2F * Mth.sin(0.4F * ageInTicks);

        this.tail.yRot = -speedFactor * 0.2F * Mth.sin(0.4F * ageInTicks);
        this.tail_fin.yRot = -speedFactor * 0.45F * Mth.sin(0.4F * ageInTicks);

        this.right_fin.zRot = -speedFactor * 0.3F * Mth.sin(0.2F * ageInTicks - 1.2f) - 0.8727F;
        this.left_fin.zRot = -speedFactor * 0.3F * -Mth.sin(0.2F * ageInTicks - 1.2f) + 0.8727F;
    }

    @Override
    public void setupAnimsForFishyPlaque(boolean doingTheGriddy, float ageInTicks) {
        if (doingTheGriddy) {
            float mth1 = (Mth.sin(ageInTicks * 0.5F) - 1.0F);
            float mth2 = (Mth.sin(ageInTicks * 0.4F));
            float mult1 = (0.4F * mth1);
            float mult2 = (0.4F * mth2);

            this.head.yRot = 0.0F + mult1;
            this.body.yRot = 0.0F - (0.35F * mth1);

            this.tail.yRot = 0.0F - (0.2F * mth1);
            this.tail_fin.yRot = 0.0F - mult1;

            this.left_fin.zRot = 0.5F + mult2;
            this.right_fin.zRot = -0.5F - mult2;
        }
        else {
            this.head.yRot = 0.0F;
            this.body.yRot = 0.0F;

            this.tail.yRot = 0.0F;
            this.tail_fin.yRot = 0.0F;

            this.left_fin.zRot = 0.3927F;
            this.right_fin.zRot = -0.3927F;
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int i, int i1, int i2) {
        this.root().render(poseStack, vertexConsumer, i, i1, i2);
    }
}
