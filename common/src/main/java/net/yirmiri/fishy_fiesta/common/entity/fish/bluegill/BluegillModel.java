package net.yirmiri.fishy_fiesta.common.entity.fish.bluegill;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;

public class BluegillModel<T extends BluegillEntity> extends EntityModel<T> implements FishPlaqueRenderable {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart rightfin;
    private final ModelPart leftfin;
    private final ModelPart tail;

    public BluegillModel(ModelPart root) {
        this.root = root.getChild("root");
        this.body = this.root.getChild("body");
        this.rightfin = this.body.getChild("rightfin");
        this.leftfin = this.body.getChild("leftfin");
        this.tail = this.body.getChild("tail");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 27.0F, 0.0F));

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(14, 0).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(3, 0).addBox(-1.0F, -2.0F, -4.0F, 2.0F, 5.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(0, 4).addBox(0.0F, -4.0F, -4.0F, 0.0F, 3.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(0, 8).addBox(0.0F, 2.0F, -3.0F, 0.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.0F, -1.0F));

        PartDefinition rightfin = body.addOrReplaceChild("rightfin", CubeListBuilder.create().texOffs(13, 12).addBox(-2.0F, 0.0F, -1.0F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, 2.0F, -3.0F));

        PartDefinition leftfin = body.addOrReplaceChild("leftfin", CubeListBuilder.create().texOffs(13, 12).mirror().addBox(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(1.0F, 2.0F, -3.0F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, -5).addBox(0.0F, -2.5F, 0.0F, 0.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.5F, 3.0F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float speedFactor = entity.isInWater() ? 1.0F : 1.5F;

        this.body.yRot = -speedFactor * 0.2F * Mth.sin(0.4F * ageInTicks);
        this.tail.yRot = -speedFactor * 0.45F * Mth.sin(0.4F * ageInTicks);

        //backwards
        this.rightfin.zRot = -speedFactor * 0.3F * Mth.sin(0.1F * ageInTicks) - 0.7854F;
        this.leftfin.zRot = -speedFactor * 0.3F * -Mth.sin(0.1F * ageInTicks) + 0.7854F;
    }

    @Override
    public void setupAnimsForFishyPlaque(boolean doingTheGriddy, float ageInTicks) {
        if (doingTheGriddy) {
            float mth1 = (Mth.sin(ageInTicks * 0.4F) + 1.0F);
            float mth2 = Mth.sin(ageInTicks * 0.4F);

            this.tail.yRot = 0.0F + (0.25F * mth1);

            this.rightfin.zRot = 0.5F - (0.3F * mth2);
            this.leftfin.zRot = -0.5F + (0.3F * mth2);
        }
        else {
            this.tail.yRot = 0.0F;

            this.rightfin.zRot = 0.3927F;
            this.leftfin.zRot = -0.3927F;
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int i, int i1, int i2) {
        this.root().render(poseStack, vertexConsumer, i, i1, i2);
    }
}
