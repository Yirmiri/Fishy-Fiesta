package net.azurune.fishy_fiesta.entities.fish.parrotfish;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class ParrotfishEntityModel<T extends ParrotfishEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart tail;
    private final ModelPart tailFin;
    private final ModelPart rightFin;
    private final ModelPart leftFin;
    public ParrotfishEntityModel(ModelPart root) {
        this.root = root;
        this.tail = root.getChild("tail");
        this.tailFin = tail.getChild("tail_fin");
        this.rightFin = root.getChild("right_fin");
        this.leftFin = root.getChild("left_fin");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-2.5F, -5.5F, -8.0F, 5.0F, 11.0F, 16.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 18.5F, 0.0F));

        ModelPartData back_fin = modelPartData.addChild("back_fin", ModelPartBuilder.create().uv(0, 48).cuboid(0.0F, -1.0F, -7.0F, 0.0F, 2.0F, 14.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 12.0F, 1.0F));

        ModelPartData bottom_fin = modelPartData.addChild("bottom_fin", ModelPartBuilder.create().uv(0, 50).cuboid(0.0F, -1.5F, -4.5F, 0.0F, 3.0F, 9.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 23.5F, 6.5F));

        ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create().uv(0, 27).cuboid(-2.5F, -3.0F, -2.5F, 5.0F, 6.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 18.0F, -10.5F));

        ModelPartData mouth = modelPartData.addChild("mouth", ModelPartBuilder.create().uv(0, 38).cuboid(-2.5F, -1.5F, -1.5F, 5.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.5F, -9.5F));

        ModelPartData beak = modelPartData.addChild("beak", ModelPartBuilder.create().uv(0, 44).cuboid(-2.5F, -1.5F, -1.0F, 5.0F, 3.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.5F, -12.0F));

        ModelPartData tail = modelPartData.addChild("tail", ModelPartBuilder.create().uv(26, 3).cuboid(-1.5F, -3.0F, 0.0F, 3.0F, 6.0F, 7.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 19.0F, 8.0F));

        ModelPartData tail_fin = tail.addChild("tail_fin", ModelPartBuilder.create().uv(20, 19).cuboid(0.0F, -6.5F, 0.0F, 0.0F, 13.0F, 8.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 6.0F));

        ModelPartData right_fin = modelPartData.addChild("right_fin", ModelPartBuilder.create().uv(0, -6).cuboid(0.0F, 0.0F, 0.0F, 0.0F, 5.0F, 6.0F, new Dilation(0.0F)), ModelTransform.of(2.5F, 21.0F, -5.0F, 0.0F, 0.0F, -0.8727F));

        ModelPartData left_fin = modelPartData.addChild("left_fin", ModelPartBuilder.create().uv(0, -1).cuboid(0.0F, 0.0F, 0.0F, 0.0F, 5.0F, 6.0F, new Dilation(0.0F)), ModelTransform.of(-2.5F, 21.0F, -5.0F, 0.0F, 0.0F, 0.8727F));

        ModelPartData right_bottom_fin = modelPartData.addChild("right_bottom_fin", ModelPartBuilder.create().uv(0, 6).cuboid(0.0F, 0.0F, 0.0F, 0.0F, 3.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 24.0F, -4.0F, 0.0F, 0.0F, -0.7854F));

        ModelPartData left_bottom_fin = modelPartData.addChild("left_bottom_fin", ModelPartBuilder.create().uv(0, 9).cuboid(0.0F, 0.0F, 0.0F, 0.0F, 3.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 24.0F, -4.0F, 0.0F, 0.0F, 0.7854F));

        ModelPartData alt_head = modelPartData.addChild("alt_head", ModelPartBuilder.create().uv(40, 46).cuboid(-2.0F, 0.0F, -7.0F, 5.0F, 3.0F, 7.0F, new Dilation(0.0F))
                .uv(48, 37).cuboid(-2.0F, 3.0F, -3.0F, 5.0F, 6.0F, 3.0F, new Dilation(0.0F))
                .uv(50, 28).cuboid(-1.0F, 3.0F, -7.0F, 3.0F, 5.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(-0.5F, 13.0F, -8.0F));

        ModelPartData cube_r1 = alt_head.addChild("cube_r1", ModelPartBuilder.create().uv(54, 51).cuboid(0.0F, -8.0F, 0.0F, 0.0F, 8.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(0.5F, 0.0F, -5.0F, -0.1745F, 0.0F, 0.0F));
        return TexturedModelData.of(modelData, 64, 64);
    }

    public ModelPart getPart() {
        return this.root;
    }

    public void setAngles(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float f = 1.0F;
        if (!entity.isTouchingWater()) {
            f = 1.5F;
        }

        this.tail.yaw = -f * 0.3F * MathHelper.sin(0.4F * animationProgress);
        this.tailFin.yaw = -f * 0.45F * MathHelper.sin(0.4F * animationProgress - 0.8f);
        this.rightFin.roll = -f * 0.3F * MathHelper.sin(0.2F * animationProgress - 1.2f)-0.8727F;
        this.leftFin.roll = -f * 0.3F * -MathHelper.sin(0.2F * animationProgress - 1.2f)+0.8727F;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
