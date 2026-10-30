package net.yirmiri.fishy_fiesta.common.entity.fish.mackerel;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;

public class MackerelModel<T extends MackerelEntity> extends EntityModel<T> implements FishPlaqueRenderable {
    private final ModelPart root;
    private final ModelPart tailFin;
    private final ModelPart leftFin;
    private final ModelPart rightFin;

    public MackerelModel(ModelPart root) {
        this.root = root;
        this.tailFin = root.getChild("tail_fin");
        this.leftFin = root.getChild("left_fin");
        this.rightFin = root.getChild("right_fin");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-1.0F, -4.0F, -9.0F, 2.0F, 4.0F, 10.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 24.0F, 4.0F));

        root.addOrReplaceChild("tail_fin", CubeListBuilder.create()
                        .texOffs(24, 1)
                        .addBox(0.0F, -2.0F, 0.0F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 22.0F, 5.0F));

        root.addOrReplaceChild("back_fin", CubeListBuilder.create()
                        .texOffs(24, -4)
                        .addBox(0.0F, -2.0F, -3.0F, 0.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 20.0F, 1.0F));

        root.addOrReplaceChild("left_fin", CubeListBuilder.create()
                        .texOffs(24, 0)
                        .addBox(0.0F, 0.0F, -1.0F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(1.0F, 22.0F, 0.0F, 0.0F, 0.0F, -0.5236F));

        root.addOrReplaceChild("right_fin", CubeListBuilder.create()
                        .texOffs(24, 0)
                        .mirror()
                        .addBox(0.0F, 0.0F, -1.0F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                        .mirror(false),
                PartPose.offsetAndRotation(-1.0F, 22.0F, 0.0F, 0.0F, 0.0F, 0.5236F));

        return LayerDefinition.create(mesh, 32, 32);
    }

    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float speedFactor = entity.isInWater() ? 1.0F : 1.5F;
        this.tailFin.yRot = -speedFactor * 0.45F * Mth.sin(0.6F * ageInTicks);
    }

    @Override
    public void setupAnimsForFishyPlaque(boolean doingTheGriddy, float ageInTicks) {
        if (doingTheGriddy) {
            float mth = Mth.sin(0.6F * ageInTicks);

            this.tailFin.yRot = 1.0F * 0.45F * mth;
            this.leftFin.zRot = -0.75F + (0.25F * mth);
            this.rightFin.zRot = 0.75F - (0.25F * mth);
            //this.root.yRot =  0.2F * 0.45F * mth;
            //this.root.xRot =  0.05F * 0.45F * mth;
        }
        else {
            this.tailFin.yRot = 0F;
            this.leftFin.zRot = -0.5236F;
            this.rightFin.zRot = 0.5236F;
            //this.root.yRot = 0;
            //this.root.xRot = 0;
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int i, int i1, int i2) {
        this.root().render(poseStack, vertexConsumer, i, i1, i2);
    }
}
