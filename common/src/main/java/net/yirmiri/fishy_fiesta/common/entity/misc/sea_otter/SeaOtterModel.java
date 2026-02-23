package net.yirmiri.fishy_fiesta.common.entity.misc.sea_otter;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class SeaOtterModel<T extends SeaOtterEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart left_leg;
    private final ModelPart right_left;
    private final ModelPart body_lower;
    private final ModelPart tail;
    private final ModelPart left_flipper;
    private final ModelPart left_foot;
    private final ModelPart right_flipper;
    private final ModelPart right_foot;

    public SeaOtterModel(ModelPart root) {
        this.root = root.getChild("root");
        this.body = this.root.getChild("body");
        this.head = this.body.getChild("head");
        this.left_leg = this.body.getChild("left_leg");
        this.right_left = this.body.getChild("right_left");
        this.body_lower = this.root.getChild("body_lower");
        this.tail = this.body_lower.getChild("tail");
        this.left_flipper = this.body_lower.getChild("left_flipper");
        this.left_foot = this.left_flipper.getChild("left_foot");
        this.right_flipper = this.body_lower.getChild("right_flipper");
        this.right_foot = this.right_flipper.getChild("right_foot");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(22, 0).addBox(-4.0F, -3.0F, -6.75F, 8.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -7.0F, -1.25F));

        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 10).addBox(-2.0F, 0.75F, -6.0F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-3.0F, -2.25F, -5.0F, 6.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.75F, -6.75F));

        PartDefinition left_leg = body.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 28).mirror().addBox(-1.0F, 0.0F, -1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(3.0F, 3.0F, -5.25F));

        PartDefinition right_left = body.addOrReplaceChild("right_left", CubeListBuilder.create().texOffs(0, 28).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, 3.0F, -5.25F));

        PartDefinition body_lower = root.addOrReplaceChild("body_lower", CubeListBuilder.create().texOffs(0, 13).addBox(-4.5F, -3.0F, 0.0F, 9.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -7.0F, -1.0F));

        PartDefinition tail = body_lower.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(34, 13).addBox(-2.0F, -1.0F, 0.0F, 4.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, 8.0F));

        PartDefinition left_flipper = body_lower.addOrReplaceChild("left_flipper", CubeListBuilder.create().texOffs(10, 28).mirror().addBox(-1.0F, -1.0F, -2.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(4.0F, 3.0F, 7.0F));

        PartDefinition left_foot = left_flipper.addOrReplaceChild("left_foot", CubeListBuilder.create(), PartPose.offset(0.0F, 2.0F, 1.0F));

        PartDefinition cube_r1 = left_foot.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(22, 28).mirror().addBox(-1.5F, -0.5F, -5.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.3491F, 0.0F, 0.0F));

        PartDefinition right_flipper = body_lower.addOrReplaceChild("right_flipper", CubeListBuilder.create().texOffs(10, 28).addBox(-1.0F, -1.0F, -2.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0F, 3.0F, 7.0F));

        PartDefinition right_foot = right_flipper.addOrReplaceChild("right_foot", CubeListBuilder.create(), PartPose.offset(0.0F, 2.0F, 1.0F));

        PartDefinition cube_r2 = right_foot.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(22, 28).addBox(-1.5F, -0.5F, -5.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.3491F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int i, int i1, int i2) {
        this.root().render(poseStack, vertexConsumer, i, i1, i2);
    }
}
