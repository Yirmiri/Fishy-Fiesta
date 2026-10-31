package net.yirmiri.fishy_fiesta.common.entity.fish.stratuspawn;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;

public class StratuspawnModel<T extends StratuspawnEntity> extends EntityModel<T> implements FishPlaqueRenderable {
    private final ModelPart body;
    private final ModelPart left_fin;
    private final ModelPart right_fin;
    private final ModelPart tail;

    public StratuspawnModel(ModelPart root) {
        this.body = root.getChild("body");
        this.left_fin = this.body.getChild("left_fin");
        this.right_fin = this.body.getChild("right_fin");
        this.tail = this.body.getChild("tail");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -1.0F, -6.0F, 6.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(0, 19).addBox(-2.0F, -2.0F, -7.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 26.0F, 0.0F));

        PartDefinition left_fin = body.addOrReplaceChild("left_fin", CubeListBuilder.create().texOffs(-5, 0).addBox(0.0F, 0.0F, -2.0F, 5.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, 0.0F, -2.0F));

        PartDefinition right_fin = body.addOrReplaceChild("right_fin", CubeListBuilder.create().texOffs(-5, 5).addBox(-5.0F, 0.0F, -2.0F, 5.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, 0.0F, -2.0F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(-7, 12).addBox(-3.5F, 0.0F, 0.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 4.0F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    public ModelPart root() {
        return this.body;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float speedFactor = entity.isInWater() ? 1.0F : 1.5F;

        this.tail.xRot = -speedFactor * 0.2F * Mth.sin(0.4F * ageInTicks);

        this.right_fin.zRot = -speedFactor * 0.3F * -Mth.sin(0.1F * ageInTicks) - 0.7854F;
        this.left_fin.zRot = -speedFactor * 0.3F * Mth.sin(0.1F * ageInTicks) + 0.7854F;
    }

    @Override
    public void setupAnimsForFishyPlaque(boolean doingTheGriddy, float ageInTicks) {
        if (doingTheGriddy) {
            float mth1 = (Mth.sin(ageInTicks * 0.1F) - 1.0F);
            float mth2 = (Mth.sin(ageInTicks * 0.3F) - 1.0F);
            this.tail.xRot = 0.0F - (0.25F * mth1);

            this.left_fin.zRot  = 0.0F - (0.1F * mth2);
            this.right_fin.zRot = 0.0F + (0.1F * mth2);
        }
        else {
            this.tail.xRot = 0.0F;

            this.left_fin.zRot  = 0.0F;
            this.right_fin.zRot = 0.0F;
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int i, int i1, int i2) {
        this.root().render(poseStack, vertexConsumer, i, i1, i2);
    }
}
