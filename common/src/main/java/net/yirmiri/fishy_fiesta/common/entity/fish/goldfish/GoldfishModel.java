package net.yirmiri.fishy_fiesta.common.entity.fish.goldfish;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.*;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class GoldfishModel<T extends GoldfishEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart tail;
    private final ModelPart tailFin;
    private final ModelPart rightFin;
    private final ModelPart rightSmallFin;
    private final ModelPart leftFin;
    private final ModelPart leftSmallFin;

    public GoldfishModel(ModelPart root) {
        this.root = root;
        this.tail = root.getChild("tail");
        this.tailFin = root.getChild("tail").getChild("tail_fin");
        this.rightFin = root.getChild("right_fin");
        this.rightSmallFin = root.getChild("right_small_fin");
        this.leftFin = root.getChild("left_fin");
        this.leftSmallFin = root.getChild("left_small_fin");
    }

    public static LayerDefinition getTexturedMeshDefinition() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -6.0F, -7.0F, 8.0F, 12.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 23.0F, 1.0F));

        PartDefinition tail = modelPartData.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(18, 26).addBox(-3.0F, -3.5F, 0.0F, 6.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 20.525F, 8.0F));

        tail.addOrReplaceChild("tail_fin", CubeListBuilder.create().texOffs(0, 38).addBox(0.0F, -5.5F, 0.0F, 0.0F, 11.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 5.0F));

        modelPartData.addOrReplaceChild("back_fin", CubeListBuilder.create().texOffs(14, 34).addBox(-4.0F, -3.0F, -13.0F, 0.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, 17.0F, 11.0F));

        modelPartData.addOrReplaceChild("left_fin", CubeListBuilder.create().texOffs(20, 32).addBox(0.0F, 0.0F, -2.0F, 0.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.0F, 26.0F, -4.0F, 0.0F, 0.0F, -0.7854F));

        modelPartData.addOrReplaceChild("left_small_fin", CubeListBuilder.create().texOffs(18, 38).addBox(0.0F, 0.0F, -1.0F, 0.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.0F, 29.0F, 2.0F, 0.0F, 0.0F, -0.7854F));

        modelPartData.addOrReplaceChild("right_fin", CubeListBuilder.create().texOffs(14, 32).addBox(0.0F, 0.0F, -2.0F, 0.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, 26.0F, -4.0F, 0.0F, 0.0F, 0.7854F));

        modelPartData.addOrReplaceChild("right_small_fin", CubeListBuilder.create().texOffs(14, 38).addBox(0.0F, 0.0F, -1.0F, 0.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, 29.0F, 2.0F, 0.0F, 0.0F, 0.7854F));


        PartDefinition head = modelPartData.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 26).addBox(-6.0F, -6.0F, -4.0F, 4.0F, 6.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(0, 37).addBox(-5.5F, -4.0F, -5.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, 25.0F, -7.0F));

        head.addOrReplaceChild("left_mustache_r1", CubeListBuilder.create().texOffs(0, 40).mirror().addBox(0.0F, 0.0F, -0.5F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.5F, -3.0F, -4.5F, 0.0F, 0.0F, -0.4363F));

        head.addOrReplaceChild("right_mustache_r1", CubeListBuilder.create().texOffs(0, 40).addBox(0.0F, 0.0F, -0.5F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.5F, -3.0F, -4.5F, 0.0F, 0.0F, 0.4363F));
        return LayerDefinition.create(modelData, 64, 64);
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
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int i, int i1, int i2) {
        this.getPart().render(poseStack, vertexConsumer, i, i1, i2);
    }
}
