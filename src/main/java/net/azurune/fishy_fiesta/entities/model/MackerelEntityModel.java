package net.azurune.fishy_fiesta.entities.model;

import net.azurune.fishy_fiesta.entities.MackerelEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class MackerelEntityModel<T extends MackerelEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart tailFin;
    public MackerelEntityModel(ModelPart root) {
        this.root = root;
        this.tailFin = root.getChild("tail_fin");
    }

//    public static TexturedModelData getTexturedModelData() {
//        ModelData modelData = new ModelData();
//        ModelPartData modelPartData = modelData.getRoot();
//        modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-1.0F, -4.0F, -9.0F, 2.0F, 4.0F, 10.0F), ModelTransform.pivot(0.0F, 2.0F, 4.0F));
//        modelPartData.addChild("top_fin", ModelPartBuilder.create().uv(24, -4).cuboid(0.0F, -2.0F, -3.0F, 0.0F, 2.0F, 4.0F), ModelTransform.pivot(0.0F, -2.0F, 1.0F));
//        modelPartData.addChild("tail_fin", ModelPartBuilder.create().uv(24, 1).cuboid(0.0F, -2.0F, 0.0F, 0.0F, 4.0F, 3.0F), ModelTransform.pivot(0.0F, 0.0F, 5.0F));
//        modelPartData.addChild("left_fin", ModelPartBuilder.create().uv(24, 0).cuboid(0.0F, 0.0F, -1.0F, 0.0F, 2.0F, 2.0F), ModelTransform.of(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5236F));
//        modelPartData.addChild("right_fin", ModelPartBuilder.create().uv(24, 0).mirrored().cuboid(0.0F, 0.0F, -1.0F, 0.0F, 2.0F, 2.0F), ModelTransform.of(-1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
//        return TexturedModelData.of(modelData, 32, 32);
//    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-1.0F, -4.0F, -9.0F, 2.0F, 4.0F, 10.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 24.0F, 4.0F));
        modelPartData.addChild("tail_fin", ModelPartBuilder.create().uv(24, 1).cuboid(0.0F, -2.0F, 0.0F, 0.0F, 4.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.0F, 5.0F));
        modelPartData.addChild("back_fin", ModelPartBuilder.create().uv(24, -4).cuboid(0.0F, -2.0F, -3.0F, 0.0F, 2.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.0F, 1.0F));
        modelPartData.addChild("left_fin", ModelPartBuilder.create().uv(24, 0).cuboid(0.0F, 0.0F, -1.0F, 0.0F, 2.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(1.0F, 22.0F, 0.0F, 0.0F, 0.0F, -0.5236F));
        modelPartData.addChild("right_fin", ModelPartBuilder.create().uv(24, 0).mirrored().cuboid(0.0F, 0.0F, -1.0F, 0.0F, 2.0F, 2.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(-1.0F, 22.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
        return TexturedModelData.of(modelData, 32, 32);
    }

    public ModelPart getPart() {
        return this.root;
    }

    public void setAngles(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float f = 1.0F;
        if (!entity.isTouchingWater()) {
            f = 1.5F;
        }

        this.tailFin.yaw = -f * 0.45F * MathHelper.sin(0.6F * animationProgress);
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
