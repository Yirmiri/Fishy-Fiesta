package net.yirmiri.fishy_fiesta.common.entity.fish.bass;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;

public class BassModel<T extends BassEntity> extends EntityModel<T> implements FishPlaqueRenderable {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart body_back;
    private final ModelPart tail;
    private final ModelPart tail_fin;
    private final ModelPart bottom_fin;
    private final ModelPart back_fin;
    private final ModelPart body_back_fin;
    private final ModelPart left_fin;
    private final ModelPart right_fin;
    private final ModelPart head;
    private final ModelPart mouth;
    
    public BassModel(ModelPart root) {
        this.root = root.getChild("root");
        this.body = this.root.getChild("body");
        this.body_back = this.root.getChild("body_back");
        this.tail = this.body_back.getChild("tail");
        this.tail_fin = this.tail.getChild("tail_fin");
        this.bottom_fin = this.body_back.getChild("bottom_fin");
        this.back_fin = this.body.getChild("back_fin");
        this.body_back_fin = this.body_back.getChild("body_back_fin");
        this.left_fin = this.body.getChild("left_fin");
        this.right_fin = this.body.getChild("right_fin");
        this.head = this.body.getChild("head");
        this.mouth = this.head.getChild("mouth");
    }
    
    public static LayerDefinition createBodyLayer() {
        MeshDefinition MeshDefinition = new MeshDefinition();
        PartDefinition PartDefinition = MeshDefinition.getRoot();

        PartDefinition root = PartDefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(42, 36).addBox(-2.0F, -3.5F, -7.0F, 4.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.5F, 0.0F));

        PartDefinition right_fin = body.addOrReplaceChild("right_fin", CubeListBuilder.create().texOffs(0, 41).mirror().addBox(0.0F, 0.0F, -1.0F, 0.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.0F, -0.5F, -4.0F, 0.0F, 0.0F, -0.7854F));

        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 21).addBox(-1.5F, -2.5F, -2.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, -9.0F));

        //PartDefinition mouth = head.addOrReplaceChild("mouth", CubeListBuilder.create().texOffs(14, 25).addBox(-1.5F, -4.0F, -1.0F, 3.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.5F, -2.0F, 0.2618F, 0.0F, 0.0F));

        PartDefinition body_back = root.addOrReplaceChild("body_back", CubeListBuilder.create().texOffs(42, 50).addBox(-2.0F, -3.0F, 0.0F, 4.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.0F, 0.0F));

        PartDefinition tail = body_back.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 30).addBox(-1.5F, -2.0F, 0.0F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 7.0F));

        PartDefinition tail_fin = tail.addOrReplaceChild("tail_fin", CubeListBuilder.create().texOffs(0, 32).addBox(0.0F, -3.0F, 0.0F, 0.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 3.0F));

        PartDefinition bottom_fin = body_back.addOrReplaceChild("bottom_fin", CubeListBuilder.create().texOffs(0, 39).addBox(0.0F, -1.5F, -2.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 3.5F, 7.0F));

        PartDefinition body_back_fin = body_back.addOrReplaceChild("body_back_fin", CubeListBuilder.create().texOffs(0, 47).addBox(0.0F, -1.0F, -3.0F, 0.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.0F, 5.0F));

        PartDefinition back_fin = body.addOrReplaceChild("back_fin", CubeListBuilder.create().texOffs(5, 42).addBox(0.0F, -1.0F, -6.0F, 0.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.5F, 0.0F));

        PartDefinition left_fin = body.addOrReplaceChild("left_fin", CubeListBuilder.create().texOffs(0, 41).addBox(0.0F, 0.0F, -1.0F, 0.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -0.5F, -4.0F, 0.0F, 0.0F, 0.7854F));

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
            float mth1 = (Mth.sin(ageInTicks * 0.3F));
            float mth2 = Mth.sin(ageInTicks * 0.5F);
            boolean frontFlop = mth1 <= 0.0F;

            float bodyYRot = 0.0F;
            float bodyZ = 0.0F;
            float bodyY = -3.5F;
            float headYRot = 0.0F;
            float headX = 0.0F;
            float bodyBackYRot = 0.0F;
            float bodyBackZ = 0.0F;
            float tailYRot = 0.0F;
            float tailFinYRot = 0.0F;

            if (frontFlop) {
                mth1 = -mth1;

                bodyYRot = 0.0F - (0.8F * mth1);
                bodyZ = 0.0F - (0.2F * mth1);
                bodyY = -3.5F - (0.04F * mth1);

                headYRot = 0.0F - (0.5F * mth1);
                headX = 0.0F + (0.9F * mth1);
            }
            else {
                bodyBackYRot = 0.0F + (0.8F * mth1);
                bodyBackZ = 0.0F + (0.2F * mth1);
                bodyY = -3.5F - (0.01F * mth1);

                tailYRot = 0.0F + 0.3F * mth1;
                tailFinYRot = 0.0F + 0.3F * mth1;
            }

            this.body.yRot = bodyYRot;
            this.body.z = bodyZ;
            this.body.y = bodyY;

            this.head.yRot = headYRot;
            this.head.x = headX;

            this.body_back.yRot = bodyBackYRot;
            this.body_back.z = bodyBackZ;

            this.tail.yRot = tailYRot;
            this.tail_fin.yRot = tailFinYRot;

            this.mouth.xRot = 0.4F + 0.2F * mth2;

            this.left_fin.zRot = 0.7F + 0.8F * mth1;
            this.right_fin.zRot = -0.7F - 0.8F * mth1;
        }
        else {
            this.body.yRot = 0.0F;
            this.body.z = 0.0F;
            this.body.y = -3.5F;

            this.body_back.yRot = 0.0F;
            this.body_back.z = 0.0F;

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
