package net.yirmiri.fishy_fiesta.common.entity.fish.oarfish;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.yirmiri.fishy_fiesta.common.entity.fish.FishPlaqueRenderable;

public class OarfishModel<T extends OarfishEntity> extends EntityModel<T> implements FishPlaqueRenderable {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart body_dorsal_fin;
    private final ModelPart tail;
    private final ModelPart tail_dorsal_fin;
    private final ModelPart tail_end;
    private final ModelPart tail_end_dorsal_fin;
    private final ModelPart head;
    private final ModelPart mouth;
    private final ModelPart mouth_inside;
    private final ModelPart right_fin;
    private final ModelPart left_fin;
    private final ModelPart right_ribbon;
    private final ModelPart left_ribbon;
    private final ModelPart head_dorsal_fin;
    private final ModelPart eyes;

    public OarfishModel(ModelPart root) {
        this.root = root.getChild("root");
        this.body = this.root.getChild("body");
        this.body_dorsal_fin = this.body.getChild("body_dorsal_fin");
        this.tail = this.body.getChild("tail");
        this.tail_dorsal_fin = this.tail.getChild("tail_dorsal_fin");
        this.tail_end = this.tail.getChild("tail_end");
        this.tail_end_dorsal_fin = this.tail_end.getChild("tail_end_dorsal_fin");
        this.head = this.body.getChild("head");
        this.mouth = this.head.getChild("mouth");
        this.mouth_inside = this.head.getChild("mouth_inside");
        this.right_fin = this.head.getChild("right_fin");
        this.left_fin = this.head.getChild("left_fin");
        this.right_ribbon = this.head.getChild("right_ribbon");
        this.left_ribbon = this.head.getChild("left_ribbon");
        this.head_dorsal_fin = this.head.getChild("head_dorsal_fin");
        this.eyes = this.head.getChild("eyes");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 31.0F, 0.0F));

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 42).addBox(-3.5F, -5.0F, 0.0F, 7.0F, 10.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -5.0F, 8.0F));

        PartDefinition body_dorsal_fin = body.addOrReplaceChild("body_dorsal_fin", CubeListBuilder.create().texOffs(0, 93).addBox(0.0F, -3.0F, -16.0F, 0.0F, 3.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -5.0F, 16.0F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 84).addBox(-2.0F, -3.0F, 0.0F, 4.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 32.0F));

        PartDefinition tail_dorsal_fin = tail.addOrReplaceChild("tail_dorsal_fin", CubeListBuilder.create().texOffs(0, 110).addBox(0.0F, -3.0F, -6.0F, 0.0F, 3.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.0F, 6.0F));

        PartDefinition tail_end = tail.addOrReplaceChild("tail_end", CubeListBuilder.create().texOffs(0, 102).addBox(-1.0F, -2.0F, 0.0F, 2.0F, 4.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 12.0F));

        PartDefinition tail_end_dorsal_fin = tail_end.addOrReplaceChild("tail_end_dorsal_fin", CubeListBuilder.create().texOffs(0, 110).addBox(0.0F, -2.0F, -5.0F, 0.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, 5.0F));

        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -5.0F, -16.0F, 7.0F, 10.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -16.0F));

        PartDefinition mouth = head.addOrReplaceChild("mouth", CubeListBuilder.create().texOffs(46, 26).addBox(-1.5F, -5.0F, 0.0F, 4.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 5.0F, -16.0F, 0.3491F, 0.0F, 0.0F));

        PartDefinition mouth_inside = head.addOrReplaceChild("mouth_inside", CubeListBuilder.create().texOffs(56, 24).addBox(-1.5F, -2.5F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 2.49F, -14.5F));

        PartDefinition right_fin = head.addOrReplaceChild("right_fin", CubeListBuilder.create().texOffs(0, 113).addBox(0.0F, 0.0F, 0.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5F, 3.0F, -6.0F, 0.0F, 0.0F, -0.6109F));

        PartDefinition left_fin = head.addOrReplaceChild("left_fin", CubeListBuilder.create().texOffs(8, 113).mirror().addBox(0.0F, 0.0F, 0.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.5F, 3.0F, -6.0F, 0.0F, 0.0F, 0.6109F));

        PartDefinition right_ribbon = head.addOrReplaceChild("right_ribbon", CubeListBuilder.create().texOffs(124, 88).addBox(0.0F, 0.0F, 0.0F, 0.0F, 24.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 5.0F, -11.0F, 1.3963F, 0.0F, -0.5236F));

        PartDefinition left_ribbon = head.addOrReplaceChild("left_ribbon", CubeListBuilder.create().texOffs(120, 88).mirror().addBox(0.0F, 0.0F, 0.0F, 0.0F, 24.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.5F, 5.0F, -11.0F, 1.3963F, 0.0F, 0.5236F));

        PartDefinition head_dorsal_fin = head.addOrReplaceChild("head_dorsal_fin", CubeListBuilder.create().texOffs(64, 82).addBox(0.0F, -14.0F, -16.0F, 0.0F, 14.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -5.0F, 0.0F));

        PartDefinition eyes = head.addOrReplaceChild("eyes", CubeListBuilder.create().texOffs(29, 30).addBox(3.75F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(29, 30).addBox(-3.75F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -12.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        Entity cameraEntity = Minecraft.getInstance().getCameraEntity();

        float f = 1.0F;
        float j = 1.0F;
        if (!entity.isInWater()) {
            f = 0.3F;
            j = 1.5F;
        }

        this.body.yRot = -f * 0.2F * Mth.sin(0.2F * ageInTicks + 2);
        this.tail.yRot = -f * 0.2F * Mth.sin(0.2F * ageInTicks + 1);
        this.tail_end.yRot = -f * 0.2F * Mth.sin(0.2F * ageInTicks);
        this.right_fin.zRot = -f * 0.2F * Mth.sin(0.2F * ageInTicks - 2) - 0.6109F;
        this.left_fin.zRot = -f * 0.2F * -Mth.sin(0.2F * ageInTicks - 2) + 0.6109F;
        this.mouth.xRot = -j * 0.2F * Mth.sin(0.1F * ageInTicks) + (0.3491F + (!entity.isInWater() ? 0.2f : 0.0f));
        this.right_ribbon.xRot = -j * 0.2F * Mth.sin(0.1F * ageInTicks) + 0.8727F;
        this.right_ribbon.zRot = -j * 0.1F * Mth.cos(0.135F * ageInTicks) - 0.5236F;
        this.left_ribbon.xRot = -j * 0.2F * Mth.sin(0.1F * ageInTicks) + 0.8727F;
        this.left_ribbon.zRot = -j * 0.1F * -Mth.cos(0.2F * ageInTicks + 1f) + 0.5236F;

//        if (cameraEntity != null) {
//            Vec3 vec3 = cameraEntity.getEyePosition(0.0F);
//            Vec3 vec31 = entity.getEyePosition(0.0F);
//            double v = vec3.y - vec31.y;
//            if (v > (double) 0.0F) {
//                eyes.y = -0.75F;
//            } else {
//                eyes.y = 0.75F;
//            }
//
//            Vec3 vec32 = entity.getViewVector(0.0F);
//            vec32 = new Vec3(vec32.x, 0.0F, vec32.z);
//            Vec3 vec33 = (new Vec3(vec31.x - vec3.x, 0.0F, vec31.z - vec3.z)).normalize().yRot(((float) Math.PI / 2F));
//            double d1 = vec32.dot(vec33);
//            eyes.x = Mth.sqrt((float) Math.abs(d1)) * 1.0F * (float) Math.signum(d1);
//        }
    }

    @Override
    public void setupAnimsForFishyPlaque(boolean doingTheGriddy, float ageInTicks) {
        if (doingTheGriddy) {
            float mth1 = (Mth.sin(ageInTicks * 0.4F) + 1.0F);
            float mth2 = Mth.sin(ageInTicks * 0.4F);

            this.tail.yRot = 0.0F + (0.25F * mth1);

            this.right_fin.zRot = 0.5F - (0.3F * mth2);
            this.left_fin.zRot = -0.5F + (0.3F * mth2);
        }
        else {
            this.tail.yRot = 0.0F;

            this.right_fin.zRot = 0.3927F;
            this.left_fin.zRot = -0.3927F;
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int i, int i1, int i2) {
        this.root().render(poseStack, vertexConsumer, i, i1, i2);
    }
}
