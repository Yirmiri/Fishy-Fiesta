package net.yirmiri.fishy_fiesta.common.entity.fish.silver_fish;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;

public class SilverFishModel<T extends SilverFishEntity> extends EntityModel<T> implements FishPlaqueRenderable {
    private final ModelPart root;
    private final ModelPart tail;
    private final ModelPart tail_fin;
    private final ModelPart mouth;
    private final ModelPart right_front_fin;
    private final ModelPart right_back_fin;
    private final ModelPart left_front_fin;
    private final ModelPart left_back_fin;

    public SilverFishModel(ModelPart root) {
        this.root = root;
        this.tail = root.getChild("tail");
        this.tail_fin = tail.getChild("tail_fin");
        this.mouth = root.getChild("mouth");
        this.right_front_fin = root.getChild("right_front_fin");
        this.right_back_fin = root.getChild("right_back_fin");
        this.left_front_fin = root.getChild("left_front_fin");
        this.left_back_fin = root.getChild("left_back_fin");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, -2.0F, -9.5F, 3.0F, 4.0F, 19.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 21.0F, -1.5F));

        PartDefinition tail = modelPartData.addOrReplaceChild("tail",
                CubeListBuilder.create().texOffs(16, 23).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 19.0F, 8.0F));

        tail.addOrReplaceChild("tail_fin",
                CubeListBuilder.create().texOffs(-4, 42).addBox(-4.5F, 0.0F, 0.0F, 9.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 1.0F, 6.0F));

        modelPartData.addOrReplaceChild("mouth",
                CubeListBuilder.create().texOffs(0, 23).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)),
                PartPose.offset(0.0F, 23.0F, -6.0F));

        modelPartData.addOrReplaceChild("back_fin",
                CubeListBuilder.create().texOffs(0, 15).addBox(0.0F, -2.0F, -8.0F, 0.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 17.0F, 1.0F));

        modelPartData.addOrReplaceChild("left_front_fin",
                CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -1.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-1.5F, 21.0F, -3.0F, -0.7854F, 0.0F, 1.0472F));

        modelPartData.addOrReplaceChild("left_back_fin",
                CubeListBuilder.create().texOffs(0, 32).addBox(0.0F, 0.0F, -1.0F, 0.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-1.5F, 22.0F, 2.0F, -0.3491F, 0.0F, 0.6109F));

        modelPartData.addOrReplaceChild("right_front_fin",
                CubeListBuilder.create().texOffs(8, 31).mirror().addBox(0.0F, 0.0F, -1.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false),
                PartPose.offsetAndRotation(1.5F, 21.0F, -3.0F, -0.7854F, 0.0F, -0.7854F));

        modelPartData.addOrReplaceChild("right_back_fin",
                CubeListBuilder.create().texOffs(12, 32).mirror().addBox(0.0F, 0.0F, -1.0F, 0.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false),
                PartPose.offsetAndRotation(1.5F, 22.0F, 2.0F, -0.3491F, 0.0F, -0.6109F));

        return LayerDefinition.create(modelData, 64, 64);
    }

    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float f = 1.0F;
        if (!entity.isInWater()) {
            f = 0.5F;
        }

        this.tail.xRot = -f * 0.3F * Mth.sin(0.2F * animationProgress + 0.8f);
        this.tail_fin.xRot = -f * 0.2F * Mth.sin(0.2F * animationProgress);
        this.right_front_fin.zRot = -f * 0.3F * Mth.sin(0.1F * animationProgress + 1f) - 0.7854F;
        this.right_front_fin.xRot = -f * 0.2F * Mth.cos(0.1F * animationProgress + 1.2f) - 0.7854F;
        this.right_back_fin.zRot = -f * 0.3F * Mth.sin(0.1F * animationProgress) - 0.6109F;
        this.right_back_fin.xRot = -f * 0.2F * Mth.cos(0.1F * animationProgress + 0.2f) - 0.3491F;

        this.left_front_fin.zRot = -f * 0.3F * -Mth.sin(0.1F * animationProgress + 1f) + 0.7854F;
        this.left_front_fin.xRot = -f * 0.2F * Mth.cos(0.1F * animationProgress + 1.2f) - 0.7854F;
        this.left_back_fin.zRot = -f * 0.3F * -Mth.sin(0.1F * animationProgress) + 0.6109F;
        this.left_back_fin.xRot = -f * 0.2F * Mth.cos(0.1F * animationProgress + 0.2f) - 0.3491F;
    }

    @Override
    public void setupAnimsForFishyPlaque(boolean doingTheGriddy, float ageInTicks) {
        // ...nah
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int i, int i1, int i2) {
        this.root().render(poseStack, vertexConsumer, i, i1, i2);
    }
}