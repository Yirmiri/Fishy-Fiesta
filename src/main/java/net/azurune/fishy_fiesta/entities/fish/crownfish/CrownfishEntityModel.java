package net.azurune.fishy_fiesta.entities.fish.crownfish;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class CrownfishEntityModel<T extends CrownfishEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart tail;

    public CrownfishEntityModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.tail = root.getChild("tail");
    }
    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 10).cuboid(-2.0F, -4.0F, 0.0F, 3.0F, 4.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 24.0F, 0.0F));

        ModelPartData bottom_right_fin = body.addChild("bottom_right_fin", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        bottom_right_fin.addChild("cube_r1", ModelPartBuilder.create().uv(0, 0).cuboid(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(1.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.7854F));

        ModelPartData bottom_left_fin = body.addChild("bottom_left_fin", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        bottom_left_fin.addChild("cube_r2", ModelPartBuilder.create().uv(14, 15).cuboid(-2.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-2.0F, 0.0F, 3.0F, 0.0F, 0.0F, -0.7854F));

        body.addChild("top_fin_body", ModelPartBuilder.create().uv(18, 7).cuboid(-0.5F, -5.0F, -1.0F, 0.0F, 1.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        modelPartData.addChild("tail", ModelPartBuilder.create().uv(11, 6).cuboid(-0.5F, -5.0F, 5.0F, 0.0F, 4.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 24.0F, 0.0F));

        ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-2.0F, -4.0F, -6.0F, 3.0F, 4.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 24.0F, 0.0F));

        head.addChild("cube_r3", ModelPartBuilder.create().uv(0, 0).cuboid(0.0F, -1.5F, -1.5F, 0.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(-0.5F, -4.0F, -6.0F, 0.9553F, -0.5236F, -0.6155F));

        head.addChild("cube_r4", ModelPartBuilder.create().uv(0, 16).cuboid(0.0F, -1.5F, -1.5F, 0.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(-0.5F, -4.0F, -6.0F, 0.9553F, 0.5236F, 0.6155F));

        head.addChild("left_fin", ModelPartBuilder.create().uv(9, 0).cuboid(-5.0F, 0.0F, -4.0F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        head.addChild("right_fin", ModelPartBuilder.create().uv(9, 3).cuboid(1.0F, 0.0F, -4.0F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

        head.addChild("top_fin_head", ModelPartBuilder.create().uv(11, 7).cuboid(-0.5F, -5.0F, -4.0F, 0.0F, 1.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));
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
        this.body.yaw = -f * 0.2F * MathHelper.sin(0.5F * animationProgress);
        this.tail.yaw = -f * 0.45F * MathHelper.sin(0.6F * animationProgress);
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
