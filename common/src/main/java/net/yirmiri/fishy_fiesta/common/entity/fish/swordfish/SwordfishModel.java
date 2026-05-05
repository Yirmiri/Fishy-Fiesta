package net.yirmiri.fishy_fiesta.common.entity.fish.swordfish;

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

public class SwordfishModel<T extends SwordfishEntity> extends EntityModel<T> implements FishPlaqueRenderable {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart sword;
    private final ModelPart eyes;
    private final ModelPart tail;
    private final ModelPart tail_fin;

    public SwordfishModel(ModelPart root) {
        this.root = root.getChild("root");
        this.body = this.root.getChild("body");
        this.head = this.body.getChild("head");
        this.sword = this.head.getChild("sword");
        this.eyes = this.head.getChild("eyes");
        this.tail = this.body.getChild("tail");
        this.tail_fin = this.tail.getChild("tail_fin");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 25.0F, 0.0F));

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -4.0F, -9.0F, 4.0F, 7.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 25).addBox(-2.0F, -2.5F, -6.0F, 4.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.5F, -9.0F));

        PartDefinition sword = head.addOrReplaceChild("sword", CubeListBuilder.create().texOffs(0, 51).addBox(-1.0F, -1.0F, -10.0F, 2.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(24, 54).addBox(-0.5F, -1.0F, -18.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.5F, -6.0F));

        PartDefinition eyes = head.addOrReplaceChild("eyes", CubeListBuilder.create().texOffs(0, -1).addBox(2.25F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, -1).mirror().addBox(-2.25F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, -0.5F, -2.0F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 36).addBox(-1.0F, -2.0F, 0.0F, 2.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, 9.0F));

        PartDefinition tail_fin = tail.addOrReplaceChild("tail_fin", CubeListBuilder.create().texOffs(20, 18).addBox(0.0F, -8.0F, 0.0F, 0.0F, 16.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 8.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    public ModelPart root() {
        return this.body;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float speedFactor = entity.isInWater() ? 1.0F : 1.5F;
        Entity cameraEntity = Minecraft.getInstance().getCameraEntity();

        this.tail.yRot = -speedFactor * 0.2F * Mth.sin(0.4F * ageInTicks);
        this.tail_fin.yRot = -speedFactor * 0.45F * Mth.sin(0.4F * ageInTicks);

        if (cameraEntity != null) {
            Vec3 vec3 = cameraEntity.getEyePosition(0.0F);
            Vec3 vec31 = entity.getEyePosition(0.0F);
            double v = vec3.y - vec31.y;
            if (v > (double) 0.0F) {
                eyes.y = -0.75F;
            } else {
                eyes.y = 0.75F;
            }

            Vec3 vec32 = entity.getViewVector(0.0F);
            vec32 = new Vec3(vec32.x, 0.0F, vec32.z);
            Vec3 vec33 = (new Vec3(vec31.x - vec3.x, 0.0F, vec31.z - vec3.z)).normalize().yRot(((float) Math.PI / 2F));
            double d1 = vec32.dot(vec33);
            eyes.x = Mth.sqrt((float) Math.abs(d1)) * 1.0F * (float) Math.signum(d1);
        }
    }

    @Override
    public void setupAnimsForFishyPlaque(boolean doingTheGriddy, float ageInTicks) {

    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int i, int i1, int i2) {
        this.root().render(poseStack, vertexConsumer, i, i1, i2);
    }
}
