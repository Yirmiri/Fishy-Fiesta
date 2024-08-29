package net.azurune.fishy_fiesta.entities.fish.june_sucker;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class JuneSuckerEntityModel<T extends JuneSuckerEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart tail;
    private final ModelPart tailFin;
    private final ModelPart rightFin;
    private final ModelPart leftFin;
    public JuneSuckerEntityModel(ModelPart root) {
        this.root = root;
        this.tail = root.getChild("tail");
        this.tailFin = root.getChild("tail").getChild("tail_fin");
        this.rightFin = root.getChild("head_fin_right");
        this.leftFin = root.getChild("head_fin_left");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        modelPartData.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-1.0F, -1.5F, -5.0F, 2.0F, 3.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.5F, -1.0F));

        modelPartData.addChild("sucker", ModelPartBuilder.create().uv(0, 0).cuboid(-1.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 24.0F, -6.0F, -0.7854F, 0.0F, 0.0F));

        modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 8).cuboid(-1.0F, -1.5F, 0.0F, 2.0F, 3.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.5F, -1.0F));

        ModelPartData tail = modelPartData.addChild("tail", ModelPartBuilder.create().uv(9, 0).cuboid(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.0F, 4.0F));

        tail.addChild("tail_fin", ModelPartBuilder.create().uv(0, 13).cuboid(0.0F, -2.0F, 0.0F, 0.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 3.0F));

        modelPartData.addChild("head_fin_right", ModelPartBuilder.create().uv(6, 8).cuboid(0.0F, 0.0F, -1.5F, 2.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(1.0F, 24.0F, -2.5F));

        modelPartData.addChild("head_fin_left", ModelPartBuilder.create().uv(10, 8).cuboid(-2.0F, 0.0F, -1.5F, 2.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(-1.0F, 24.0F, -2.5F));

        modelPartData.addChild("body_fin", ModelPartBuilder.create().uv(9, 8).cuboid(0.0F, -1.0F, -1.0F, 0.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 24.0F, 4.0F));

        modelPartData.addChild("body_fin_right", ModelPartBuilder.create().uv(0, 6).cuboid(0.0F, 0.0F, -1.5F, 0.0F, 2.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 24.0F, 1.5F, 0.0F, 0.0F, -0.7854F));

        modelPartData.addChild("body_fin_left", ModelPartBuilder.create().uv(0, 8).cuboid(0.0F, 0.0F, -1.5F, 0.0F, 2.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 24.0F, 1.5F, 0.0F, 0.0F, 0.7854F));

        modelPartData.addChild("back_fin", ModelPartBuilder.create().uv(6, 13).cuboid(0.0F, -2.0F, -1.5F, 0.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 21.0F, -0.5F));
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

        this.tail.yaw = -f * 0.2F * MathHelper.sin(0.5F * animationProgress);
        this.tailFin.yaw = -f * 0.45F * MathHelper.sin(0.5F * animationProgress);

        this.rightFin.roll = -f * 0.2F * MathHelper.sin(0.2F * animationProgress);
        this.leftFin.roll = -f * 0.2F * -MathHelper.sin(0.2F * animationProgress);
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
