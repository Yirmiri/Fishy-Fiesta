package net.yirmiri.fishy_fiesta.common.entity.fish.red_snapper;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;

public class RedSnapperModel<T extends RedSnapperEntity> extends EntityModel<T> implements FishPlaqueRenderable {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart left_bottom_fin;
    private final ModelPart right_bottom_fin;
    private final ModelPart left_fin;
    private final ModelPart right_fin;
    private final ModelPart tail;
    private final ModelPart tail_fin;

    public RedSnapperModel(ModelPart root) {
        this.root = root.getChild("root");
        this.body = this.root.getChild("body");
        this.left_bottom_fin = this.root.getChild("left_bottom_fin");
        this.right_bottom_fin = this.root.getChild("right_bottom_fin");
        this.left_fin = this.root.getChild("left_fin");
        this.right_fin = this.root.getChild("right_fin");
        this.tail = this.root.getChild("tail");
        this.tail_fin = this.tail.getChild("tail_fin");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 26.5F, 0.0F));

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, -4.0F, -5.0F, 3.0F, 7.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(0, 21).addBox(0.0F, -6.0F, -3.0F, 0.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(16, 0).addBox(-1.5F, -2.0F, -8.0F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(7, 11).addBox(0.0F, 2.0F, 2.0F, 0.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.0F, 0.0F));

        PartDefinition left_bottom_fin = root.addOrReplaceChild("left_bottom_fin", CubeListBuilder.create(), PartPose.offset(0.5F, 0.0F, -2.0F));

        PartDefinition cube_r1 = left_bottom_fin.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(24, 17).mirror().addBox(0.0F, 0.0F, -2.0F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.0F, 0.0F, -1.0908F));

        PartDefinition right_bottom_fin = root.addOrReplaceChild("right_bottom_fin", CubeListBuilder.create(), PartPose.offset(-0.5F, 0.0F, -2.0F));

        PartDefinition cube_r2 = right_bottom_fin.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(24, 17).addBox(0.0F, 0.0F, -2.0F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 1.0908F));

        PartDefinition left_fin = root.addOrReplaceChild("left_fin", CubeListBuilder.create(), PartPose.offset(1.5F, -2.0F, 0.0F));

        PartDefinition cube_r3 = left_fin.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(22, 13).mirror().addBox(0.0F, 0.0F, -2.0F, 0.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.5708F));

        PartDefinition right_fin = root.addOrReplaceChild("right_fin", CubeListBuilder.create(), PartPose.offset(-1.5F, -2.0F, 0.0F));

        PartDefinition cube_r4 = right_fin.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(22, 13).addBox(0.0F, 0.0F, -2.0F, 0.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));

        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 17).addBox(-1.0F, -1.5F, 0.0F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.5F, 5.0F));

        PartDefinition tail_fin = tail.addOrReplaceChild("tail_fin", CubeListBuilder.create().texOffs(0, 19).addBox(0.0F, -2.5F, 0.0F, 0.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 3.0F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float speedFactor = entity.isInWater() ? 1.0F : 1.5F;

        this.tail.yRot = -speedFactor * 0.2F * Mth.sin(0.4F * ageInTicks);
        this.tail_fin.yRot = -speedFactor * 0.45F * Mth.sin(0.4F * ageInTicks);

        this.right_fin.zRot = -speedFactor * 0.3F * Mth.sin(0.2F * ageInTicks - 1.2f) - 0.22F;
        this.left_fin.zRot = -speedFactor * 0.3F * -Mth.sin(0.2F * ageInTicks - 1.2f) + 0.22F;

        this.right_bottom_fin.zRot = -speedFactor * 0.3F * Mth.sin(0.2F * ageInTicks - 1.2f) - 0.19F;
        this.left_bottom_fin.zRot = -speedFactor * 0.3F * -Mth.sin(0.2F * ageInTicks - 1.2f) + 0.19F;
    }

    @Override
    public void setupAnimsForFishyPlaque(boolean doingTheGriddy, float ageInTicks) {
        if (doingTheGriddy) {
            float mth1 = (Mth.sin(ageInTicks * 0.4F) - 1.0F);
            this.tail.yRot = 0.0F - (0.1F * mth1);
            this.tail_fin.yRot = 0.0F - (0.15F * mth1);

            this.left_fin.zRot  = 0.0F - (0.4F * mth1);
        }
        else {
            this.tail.yRot = 0.0F;
            this.tail_fin.yRot = 0.0F;

            this.left_fin.zRot  = 0.22F;
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int i, int i1, int i2) {
        this.root().render(poseStack, vertexConsumer, i, i1, i2);
    }
}
