package net.yirmiri.fishy_fiesta.common.entity.fish.sandfish;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;

public class SandfishModel<T extends SandfishEntity> extends EntityModel<T> implements FishPlaqueRenderable {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body_front;
    private final ModelPart right_fin;
    private final ModelPart left_fin;
    private final ModelPart fin_back_1;
    private final ModelPart fin_back_2;
    private final ModelPart body;
    private final ModelPart tail;

    public SandfishModel(ModelPart root) {
        this.root = root.getChild("root");
        this.head = this.root.getChild("head");
        this.body_front = this.head.getChild("body_front");
        this.right_fin = this.body_front.getChild("right_fin");
        this.left_fin = this.body_front.getChild("left_fin");
        this.fin_back_1 = this.root.getChild("fin_back_1");
        this.fin_back_2 = this.root.getChild("fin_back_2");
        this.body = this.root.getChild("body");
        this.tail = this.body.getChild("tail");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 29.0F, -4.0F));

        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(18, 22).addBox(-1.5F, -2.5F, -9.0F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(8, 29).addBox(-1.5F, -2.5F, -10.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 23).addBox(-1.5F, 2.5F, -9.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, 4.0F));

        PartDefinition body_front = head.addOrReplaceChild("body_front", CubeListBuilder.create().texOffs(0, 12).addBox(-1.5F, -2.5F, 0.0F, 3.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -6.0F));

        PartDefinition right_fin = body_front.addOrReplaceChild("right_fin", CubeListBuilder.create().texOffs(16, 30).addBox(-2.0F, -1.0F, 0.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 1.5F, 2.0F, -1.5708F, 0.0F, -0.7854F));

        PartDefinition left_fin = body_front.addOrReplaceChild("left_fin", CubeListBuilder.create().texOffs(20, 30).addBox(0.0F, -1.0F, 0.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 1.5F, 2.0F, -1.5708F, 0.0F, 0.7854F));

        PartDefinition fin_back_1 = root.addOrReplaceChild("fin_back_1", CubeListBuilder.create().texOffs(12, 23).addBox(0.0F, -1.0F, 0.0F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -10.5F, 1.0F));

        PartDefinition fin_back_2 = root.addOrReplaceChild("fin_back_2", CubeListBuilder.create().texOffs(0, 29).addBox(0.0F, -1.0F, 1.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -10.5F, 3.0F));

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, -2.5F, 0.0F, 3.0F, 5.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(18, 12).addBox(0.0F, 2.5F, 0.0F, 0.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, 4.0F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(20, 0).addBox(0.0F, -2.5F, 0.0F, 0.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 7.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float speedFactor = entity.isInWater() ? 0.75F : 0.33F;

        this.body.yRot = -speedFactor * 0.2F * Mth.sin(0.4F * ageInTicks);
        this.tail.yRot = -speedFactor * 0.45F * Mth.sin(0.4F * ageInTicks);

        this.right_fin.zRot = -speedFactor * 0.3F * Mth.sin(0.2F * ageInTicks - 1.2f) - 0.8727F;
        this.left_fin.zRot = -speedFactor * 0.3F * -Mth.sin(0.2F * ageInTicks - 1.2f) + 0.8727F;
    }

    @Override
    public void setupAnimsForFishyPlaque(boolean doingTheGriddy, float ageInTicks) {
        if (doingTheGriddy) {
            float mth1 = (Mth.sin(ageInTicks * 0.3F) - 1.0F);
            float mth2 = (Mth.sin(ageInTicks * 0.15F) - 1.0F);
            this.tail.yRot = 0.0F - (0.25F * mth1);

            this.left_fin.zRot  = 0.0F - (0.4F * mth2);
        }
        else {
            this.tail.yRot = 0.0F;

            this.left_fin.zRot  = 0.8727F;
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int i, int i1, int i2) {
        this.root().render(poseStack, vertexConsumer, i, i1, i2);
    }
}
