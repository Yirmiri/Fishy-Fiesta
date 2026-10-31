package net.yirmiri.fishy_fiesta.common.entity.fish.goldfish;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;

public class GoldfishModel<T extends GoldfishEntity> extends EntityModel<T> implements FishPlaqueRenderable {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart tail;
    private final ModelPart tailFin;
    private final ModelPart rightFin;
    private final ModelPart rightSmallFin;
    private final ModelPart leftFin;
    private final ModelPart leftSmallFin;
    private final ModelPart head;

    public GoldfishModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
        this.tailFin = this.body.getChild("fin");
        this.tail = this.tailFin.getChild("fin_tail");
        this.leftFin = this.body.getChild("fin_left");
        this.rightFin = this.body.getChild("fin_right");
        this.leftSmallFin = this.body.getChild("fin_left_lower");
        this.rightSmallFin = this.body.getChild("fin_right_lower");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -12.0F, -7.0F, 8.0F, 12.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(14, 34).addBox(0.0F, -15.0F, -3.0F, 0.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 26).addBox(-2.0F, -3.0F, -5.0F, 4.0F, 6.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(0, 37).addBox(-1.5F, -1.0F, -6.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -7.0F, -7.0F));

        PartDefinition cube_r1 = head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 40).mirror().addBox(0.0F, 0.0F, -0.5F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.5F, 0.0F, -5.5F, 0.0F, 0.0F, -0.4363F));
        PartDefinition cube_r2 = head.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 40).addBox(0.0F, 0.0F, -0.5F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 0.0F, -5.5F, 0.0F, 0.0F, 0.4363F));

        PartDefinition fin = body.addOrReplaceChild("fin", CubeListBuilder.create().texOffs(18, 26).addBox(-3.0F, -4.0F, 0.0F, 6.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -8.0F, 7.0F));
        PartDefinition fin_tail = fin.addOrReplaceChild("fin_tail", CubeListBuilder.create().texOffs(0, 38).addBox(0.0F, -6.0F, 0.0F, 0.0F, 11.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 5.0F));

        PartDefinition fin_left = body.addOrReplaceChild("fin_left", CubeListBuilder.create(), PartPose.offset(4.0F, -3.0F, -4.0F));
        PartDefinition cube_r3 = fin_left.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(20, 32).mirror().addBox(0.0F, 0.0F, -2.0F, 0.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.0F, 0.0F, -0.7854F));

        PartDefinition fin_right = body.addOrReplaceChild("fin_right", CubeListBuilder.create(), PartPose.offset(-4.0F, -3.0F, -4.0F));
        PartDefinition cube_r4 = fin_right.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(14, 32).addBox(0.0F, 0.0F, -2.0F, 0.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.0F, 0.0F, 0.7854F));

        PartDefinition fin_left_lower = body.addOrReplaceChild("fin_left_lower", CubeListBuilder.create(), PartPose.offset(4.0F, 0.0F, 1.0F));
        PartDefinition cube_r5 = fin_left_lower.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(18, 38).mirror().addBox(0.0F, 0.0F, -1.0F, 0.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

        PartDefinition fin_right_lower = body.addOrReplaceChild("fin_right_lower", CubeListBuilder.create(), PartPose.offset(-4.0F, 0.0F, 1.0F));
        PartDefinition cube_r6 = fin_right_lower.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(14, 38).addBox(0.0F, 0.0F, -1.0F, 0.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    public ModelPart getPart() {
        return this.root;
    }

    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float f = 1.0F;
        if (!entity.isInWater()) {
            f = 0.5F;
        }

        this.tail.yRot = -f * 0.2F * Mth.sin(0.4F * ageInTicks);
        this.tailFin.yRot = -f * 0.45F * Mth.sin(0.4F * ageInTicks);

        this.rightFin.zRot = -f * 0.3F * Mth.sin(0.1F * ageInTicks) + 0.7854F;
        this.leftFin.zRot = -f * 0.3F * -Mth.sin(0.1F * ageInTicks) - 0.7854F;

        this.rightSmallFin.zRot = -f * 0.2F * Mth.sin(0.1F * ageInTicks + 0.5f) + 0.7854F;
        this.leftSmallFin.zRot = -f * 0.2F * -Mth.sin(0.1F * ageInTicks + 0.5f) - 0.7854F;
    }

    @Override
    public void setupAnimsForFishyPlaque(boolean doingTheGriddy, float ageInTicks) {
        if (doingTheGriddy) {
            float mx1 = (Mth.sin(ageInTicks * 0.4F)) * 0.5F;
            float mx2 = (Mth.sin(ageInTicks * 0.2F));
            float mx3 = Mth.sin(0.3F * ageInTicks);
            float mx4 = Mth.sin(0.3F * (ageInTicks + 5));

            this.head.yRot = -0.0F + (0.8F * mx1);

            this.tail.yRot = 0.0F + (0.2F * mx3);
            this.tailFin.yRot = 0.0F + (0.45F * mx3);

            this.rightFin.zRot = 0.75F - (0.4F * mx2);
            this.leftFin.zRot = -0.75F + (0.4F * mx2);

            this.rightSmallFin.zRot = 0.75F - (0.3F * mx4);
            this.leftSmallFin.zRot = -0.75F + (0.3F * mx4);
        }
        else {
            this.head.x = 0.0F;
            this.head.yRot = 0.0F;

            this.tail.yRot = 0.0F;
            this.tailFin.yRot = 0.0F;

            this.rightFin.zRot = 0.7854F;
            this.leftFin.zRot = -0.7854F;

            this.rightSmallFin.zRot = 0.7854F;
            this.leftSmallFin.zRot = -0.7854F;
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int i, int i1, int i2) {
        this.getPart().render(poseStack, vertexConsumer, i, i1, i2);
    }
}
