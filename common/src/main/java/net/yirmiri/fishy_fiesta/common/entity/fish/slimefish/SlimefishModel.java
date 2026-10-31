package net.yirmiri.fishy_fiesta.common.entity.fish.slimefish;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;

public class SlimefishModel<T extends SlimefishEntity> extends EntityModel<T> implements FishPlaqueRenderable {
    private final ModelPart body;
    private final ModelPart left_fin;
    private final ModelPart right_fin;
    private final ModelPart tail;
    private final ModelPart tail_fin;

    public SlimefishModel(ModelPart root) {
        this.body = root.getChild("body");
        this.left_fin = this.body.getChild("left_fin");
        this.right_fin = this.body.getChild("right_fin");
        this.tail = this.body.getChild("tail");
        this.tail_fin = this.tail.getChild("tail_fin");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -1.0F, -8.0F, 4.0F, 3.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(0, 13).addBox(-2.0F, -1.0F, -8.0F, 4.0F, 3.0F, 10.0F, new CubeDeformation(0.5F))
                .texOffs(18, -4).addBox(0.0F, -3.0F, -5.0F, 0.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(18, 0).addBox(0.0F, -3.0F, 2.0F, 0.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(18, 2).addBox(0.0F, 2.0F, 1.0F, 0.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition cube_r1 = body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(-2, 8).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 2.0F, 1.0F, 0.0F, 0.0F, -0.3927F));

        PartDefinition cube_r2 = body.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(2, 8).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 2.0F, 1.0F, 0.0F, 0.0F, 0.3927F));

        PartDefinition left_fin = body.addOrReplaceChild("left_fin", CubeListBuilder.create().texOffs(-4, 4).addBox(0.0F, 0.0F, -2.0F, 4.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, 2.0F, -4.0F));

        PartDefinition right_fin = body.addOrReplaceChild("right_fin", CubeListBuilder.create().texOffs(-4, 0).addBox(-4.0F, 0.0F, -2.0F, 4.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 2.0F, -4.0F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(18, 13).addBox(-1.0F, -1.5F, -0.5F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.5F, 2.5F));

        PartDefinition tail_fin = tail.addOrReplaceChild("tail_fin", CubeListBuilder.create().texOffs(18, -5).addBox(0.0F, -1.5F, 0.0F, 0.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 4.5F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    public ModelPart root() {
        return this.body;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float speedFactor = entity.isInWater() ? 1.0F : 1.5F;

        this.tail.yRot = -speedFactor * 0.2F * Mth.sin(0.4F * ageInTicks);
        this.tail_fin.yRot = -speedFactor * 0.45F * Mth.sin(0.4F * ageInTicks);

        this.right_fin.zRot = -speedFactor * 0.3F * -Mth.sin(0.1F * ageInTicks) - 0.7854F;
        this.left_fin.zRot = -speedFactor * 0.3F * Mth.sin(0.1F * ageInTicks) + 0.7854F;
    }

    @Override
    public void setupAnimsForFishyPlaque(boolean doingTheGriddy, float ageInTicks) {
        if (doingTheGriddy) {
            float mth1 = (Mth.sin(ageInTicks * 0.3F));
            float mth2 = (Mth.sin(ageInTicks * 0.4F) - 1.0F);

            this.left_fin.zRot = 0.4F - (0.25F * mth1);

            this.tail.yRot = 0.0F - (0.1F * mth2);
            this.tail_fin.yRot = 0.0F - (0.25F * mth2);
        }
        else {
            this.left_fin.zRot = 0.5F;
            this.right_fin.zRot = -0.5F;

            this.tail.yRot = 0.0F;
            this.tail_fin.yRot = 0.0F;
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int i, int i1, int i2) {
        this.root().render(poseStack, vertexConsumer, i, i1, i2);
    }
}
