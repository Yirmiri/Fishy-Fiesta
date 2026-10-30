package net.yirmiri.fishy_fiesta.common.entity.fish.carp;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;

public class CarpModel<T extends CarpEntity> extends EntityModel<T> implements FishPlaqueRenderable {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart right_fin;
    private final ModelPart left_fin;
    private final ModelPart body;
    private final ModelPart tail;

    public CarpModel(ModelPart root) {
        this.root = root.getChild("root");
        this.head = this.root.getChild("head");
        this.right_fin = this.root.getChild("right_fin");
        this.left_fin = this.root.getChild("left_fin");
        this.body = this.root.getChild("body");
        this.tail = this.body.getChild("tail");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 25.0F, 0.0F));

        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(15, 0).addBox(-2.0F, -2.0F, -10.0F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 13).addBox(-2.0F, -4.0F, -7.0F, 4.0F, 6.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(0, 10).addBox(0.0F, -6.0F, -3.0F, 0.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 22).addBox(0.0F, -6.0F, 0.0F, 0.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, 0.0F));

        PartDefinition right_fin = root.addOrReplaceChild("right_fin", CubeListBuilder.create().texOffs(19, 10).addBox(0.0F, 0.0F, -2.0F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, -4.0F, 0.0F, 0.0F, 0.3927F));

        PartDefinition left_fin = root.addOrReplaceChild("left_fin", CubeListBuilder.create().texOffs(19, 7).addBox(-3.0F, 0.0F, -2.0F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, -4.0F, 0.0F, 0.0F, -0.3927F));

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 2.0F, 6.0F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-2.0F, -3.0F, 0.0F, 4.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.0F, 0.0F));

        PartDefinition cube_r1 = body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, 0.0F, 0.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 3.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

        PartDefinition cube_r2 = body.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 15).addBox(0.0F, 0.0F, 0.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(22, 15).addBox(-1.0F, -2.0F, 0.0F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(15, 8).addBox(0.0F, -3.0F, 3.0F, 0.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 7.0F));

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
