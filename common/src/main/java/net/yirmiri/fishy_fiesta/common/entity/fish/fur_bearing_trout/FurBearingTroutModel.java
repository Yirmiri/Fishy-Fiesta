package net.yirmiri.fishy_fiesta.common.entity.fish.fur_bearing_trout;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;

public class FurBearingTroutModel<T extends FurBearingTroutEntity> extends EntityModel<T> implements FishPlaqueRenderable {
    private final ModelPart body;
    private final ModelPart back;
    private final ModelPart tail;
    private final ModelPart tail_fin;
    private final ModelPart right_fin;
    private final ModelPart left_fin;

    public FurBearingTroutModel(ModelPart root) {
        this.body = root.getChild("body");
        this.back = this.body.getChild("back");
        this.tail = this.back.getChild("tail");
        this.tail_fin = this.tail.getChild("tail_fin");
        this.right_fin = this.body.getChild("right_fin");
        this.left_fin = this.body.getChild("left_fin");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 9).addBox(-1.5F, -2.0F, 1.0F, 3.0F, 4.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-1.5F, -2.0F, 1.1F, 3.0F, 4.0F, 5.0F, new CubeDeformation(0.15F))
                .texOffs(20, 18).addBox(0.0F, -5.0F, 0.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 19).addBox(-1.5F, -1.0F, 6.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 22.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

        PartDefinition back = body.addOrReplaceChild("back", CubeListBuilder.create().texOffs(11, 4).addBox(-1.5F, -1.5F, -5.0F, 3.0F, 4.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(11, 13).addBox(-1.5F, -1.5F, -5.2F, 3.0F, 4.0F, 5.0F, new CubeDeformation(0.15F))
                .texOffs(0, 0).addBox(0.0F, 2.5F, -2.0F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 21).addBox(0.0F, 1.5F, -7.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(11, 0).addBox(0.0F, -2.5F, -5.0F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -0.5F, 1.0F));

        PartDefinition tail = back.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(22, 0).addBox(-1.5F, -1.5F, -3.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -5.0F));

        PartDefinition tail_fin = tail.addOrReplaceChild("tail_fin", CubeListBuilder.create().texOffs(12, 18).addBox(0.0F, -2.5F, -4.0F, 0.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -3.0F));

        PartDefinition right_fin = body.addOrReplaceChild("right_fin", CubeListBuilder.create(), PartPose.offset(-1.5F, 2.0F, 5.0F));

        PartDefinition right_fin_r1 = right_fin.addOrReplaceChild("right_fin_r1", CubeListBuilder.create().texOffs(14, 0).addBox(-3.0F, 0.0F, -2.0F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5236F));

        PartDefinition left_fin = body.addOrReplaceChild("left_fin", CubeListBuilder.create(), PartPose.offset(1.75F, 2.0F, 5.0F));

        PartDefinition left_fin_r1 = left_fin.addOrReplaceChild("left_fin_r1", CubeListBuilder.create().texOffs(8, 0).addBox(0.0F, 0.0F, -1.0F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.25F, 0.0F, -1.0F, 0.0F, 0.0F, 0.5236F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    public ModelPart root() {
        return this.body;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float speedFactor = entity.isInWater() ? 1.0F : 1.5F;
        this.tail_fin.yRot = -speedFactor * 0.45F * Mth.sin(0.6F * ageInTicks);
    }

    @Override
    public void setupAnimsForFishyPlaque(boolean doingTheGriddy, float ageInTicks) {
        if (doingTheGriddy) {
            float mth1 = Mth.sin(0.4F * ageInTicks);
            this.back.yRot = 1.2F * (0.4F * mth1);
            if (this.back.yRot <= 0.0F) {
                this.body.yRot = this.back.yRot;
                this.body.x = 0.0F - (0.4F * mth1);
                this.body.z = 0.0F - (0.15F * mth1);
                this.back.yRot = -this.body.yRot;
            }
            else {
                this.body.yRot = 0;
                this.body.x = 0.0F;
                this.body.z = 0.0F;
            }
        }
        else {
            this.back.yRot = 0;
            this.body.x = 0.0F;
            this.body.z = 0.0F;
            this.body.yRot = 0;
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int i, int i1, int i2) {
        this.root().render(poseStack, vertexConsumer, i, i1, i2);
    }
}
