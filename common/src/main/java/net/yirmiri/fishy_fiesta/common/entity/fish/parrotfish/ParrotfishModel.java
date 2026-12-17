package net.yirmiri.fishy_fiesta.common.entity.fish.parrotfish;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;

public class ParrotfishModel<T extends ParrotfishEntity> extends EntityModel<T> implements FishPlaqueRenderable {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart tail;
    private final ModelPart tail_fin;
    private final ModelPart back_fin;
    private final ModelPart bottom_fin;
    private final ModelPart right_fin;
    private final ModelPart left_fin;
    private final ModelPart right_bottom_fin;
    private final ModelPart left_bottom_fin;
    private final ModelPart head;
    private final ModelPart mouth;
    private final ModelPart alt_head;
    private final ModelPart beak;

    public ParrotfishModel(ModelPart root) {
        this.root = root.getChild("root");
        this.body = this.root.getChild("body");
        this.tail = this.body.getChild("tail");
        this.tail_fin = this.tail.getChild("tail_fin");
        this.back_fin = this.body.getChild("back_fin");
        this.bottom_fin = this.body.getChild("bottom_fin");
        this.right_fin = this.body.getChild("right_fin");
        this.left_fin = this.body.getChild("left_fin");
        this.right_bottom_fin = this.body.getChild("right_bottom_fin");
        this.left_bottom_fin = this.body.getChild("left_bottom_fin");
        this.head = this.body.getChild("head");
        this.mouth = this.head.getChild("mouth");
        this.alt_head = this.head.getChild("alt_head");
        this.beak = this.alt_head.getChild("beak");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 30.0F, 0.0F));

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -5.5F, -8.0F, 5.0F, 11.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -5.5F, 0.0F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(26, 3).addBox(-1.5F, -3.0F, 0.0F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.5F, 8.0F));

        PartDefinition tail_fin = tail.addOrReplaceChild("tail_fin", CubeListBuilder.create().texOffs(20, 19).addBox(0.0F, -6.5F, 0.0F, 0.0F, 13.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 6.0F));

        PartDefinition back_fin = body.addOrReplaceChild("back_fin", CubeListBuilder.create().texOffs(0, 48).addBox(0.0F, -1.0F, -7.0F, 0.0F, 2.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.5F, 1.0F));

        PartDefinition bottom_fin = body.addOrReplaceChild("bottom_fin", CubeListBuilder.create().texOffs(0, 50).addBox(0.0F, -1.5F, -4.5F, 0.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 6.5F));

        PartDefinition right_fin = body.addOrReplaceChild("right_fin", CubeListBuilder.create().texOffs(0, -6).addBox(0.0F, 0.0F, 0.0F, 0.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 2.5F, -5.0F, 0.0F, 0.0F, -0.8727F));

        PartDefinition left_fin = body.addOrReplaceChild("left_fin", CubeListBuilder.create().texOffs(0, -1).addBox(0.0F, 0.0F, 0.0F, 0.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, 2.5F, -5.0F, 0.0F, 0.0F, 0.8727F));

        PartDefinition right_bottom_fin = body.addOrReplaceChild("right_bottom_fin", CubeListBuilder.create().texOffs(0, 6).addBox(0.0F, 0.0F, 0.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.5F, -4.0F, 0.0F, 0.0F, -0.7854F));

        PartDefinition left_bottom_fin = body.addOrReplaceChild("left_bottom_fin", CubeListBuilder.create().texOffs(0, 9).addBox(0.0F, 0.0F, 0.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.5F, -4.0F, 0.0F, 0.0F, 0.7854F));

        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 27).addBox(-2.5F, -3.0F, -2.5F, 5.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -0.5F, -10.5F));

        PartDefinition mouth = head.addOrReplaceChild("mouth", CubeListBuilder.create().texOffs(0, 38).addBox(-2.5F, -1.5F, -1.5F, 5.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 4.5F, 1.0F));

        PartDefinition alt_head = head.addOrReplaceChild("alt_head", CubeListBuilder.create().texOffs(40, 46).addBox(-2.0F, 0.0F, -7.0F, 5.0F, 3.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(48, 37).addBox(-2.0F, 3.0F, -3.0F, 5.0F, 6.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(50, 28).addBox(-1.0F, 3.0F, -7.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.5F, -5.0F, 2.5F));

        PartDefinition cube_r1 = alt_head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(54, 51).addBox(0.0F, -8.0F, 0.0F, 0.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, -5.0F, -0.1745F, 0.0F, 0.0F));

        PartDefinition beak = alt_head.addOrReplaceChild("beak", CubeListBuilder.create().texOffs(0, 44).addBox(-2.5F, -1.5F, -1.0F, 5.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 9.5F, -4.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }


    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float speedFactor = entity.isInWater() ? 1.0F : 1.5F;

        this.body.yRot = -speedFactor * 0.2F * Mth.sin(0.4F * ageInTicks);
        this.tail.yRot = -speedFactor * 0.45F * Mth.sin(0.4F * ageInTicks);

        //reversed fins, w
        this.left_fin.zRot = -speedFactor * 0.3F * Mth.sin(0.1F * ageInTicks) + 0.7854F;
        this.right_fin.zRot = -speedFactor * 0.3F * -Mth.sin(0.1F * ageInTicks) - 0.7854F;
    }

    @Override
    public void setupAnimsForFishyPlaque(boolean doingTheGriddy, float ageInTicks) {
        if (doingTheGriddy) {
            float mth1 = (Mth.sin(ageInTicks * 0.4F) + 1.0F);
            float mth2 = Mth.sin(ageInTicks * 0.4F);

            this.tail.yRot = 0.0F + (0.25F * mth1);

            //reversed fins, w
            this.left_fin.zRot = 0.5F - (0.3F * mth2);
            this.right_fin.zRot = -0.5F + (0.3F * mth2);
        }
        else {
            this.tail.yRot = 0.0F;

            this.left_bottom_fin.zRot = 0.3927F;
            this.right_fin.zRot = -0.3927F;
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int i, int i1, int i2) {
        this.root().render(poseStack, vertexConsumer, i, i1, i2);
    }
}
