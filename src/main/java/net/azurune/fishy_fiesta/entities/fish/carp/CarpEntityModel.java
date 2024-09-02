package net.azurune.fishy_fiesta.entities.fish.carp;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class CarpEntityModel<T extends CarpEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart tail;
    private final ModelPart right_fin;
    private final ModelPart left_fin;

    public CarpEntityModel(ModelPart root) {
        this.root = root;
        this.tail = root.getChild("tail");
        this.right_fin = root.getChild("right_fin");
        this.left_fin = root.getChild("left_fin");
    }
    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        modelPartData.addChild("head", ModelPartBuilder.create().uv(15, 0).cuboid(-2.0F, -2.0F, -10.0F, 4.0F, 4.0F, 3.0F, new Dilation(0.0F))
                .uv(0, 13).cuboid(-2.0F, -4.0F, -7.0F, 4.0F, 6.0F, 7.0F, new Dilation(0.0F))
                .uv(0, 10).cuboid(0.0F, -6.0F, -3.0F, 0.0F, 2.0F, 3.0F, new Dilation(0.0F))
                .uv(0, 22).cuboid(0.0F, -6.0F, 0.0F, 0.0F, 2.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.0F, 0.0F));

        modelPartData.addChild("right_fin", ModelPartBuilder.create().uv(19, 10).cuboid(0.0F, 0.0F, -2.0F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(2.0F, 24.0F, -4.0F));

        modelPartData.addChild("left_fin", ModelPartBuilder.create().uv(19, 7).cuboid(-3.0F, 0.0F, -2.0F, 3.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(-2.0F, 24.0F, -4.0F));

        ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(0.0F, 1.0F, 6.0F, 0.0F, 3.0F, 3.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-2.0F, -4.0F, 0.0F, 4.0F, 6.0F, 7.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.0F, 0.0F));

        body.addChild("cube_r1", ModelPartBuilder.create().uv(0, 0).cuboid(-2.0F, 0.0F, 0.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-2.0F, 2.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

        body.addChild("cube_r2", ModelPartBuilder.create().uv(0, 15).cuboid(0.0F, 0.0F, 0.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(2.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

        modelPartData.addChild("tail", ModelPartBuilder.create().uv(22, 15).cuboid(-1.0F, -2.0F, 0.0F, 2.0F, 4.0F, 3.0F, new Dilation(0.0F))
                .uv(15, 8).cuboid(0.0F, -3.0F, 3.0F, 0.0F, 5.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.0F, 7.0F));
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
        this.right_fin.roll = -f * 0.3F * MathHelper.sin(0.15F * animationProgress) + 0.8F;
        this.left_fin.roll = -f * 0.3F * -MathHelper.sin(0.15F * animationProgress) - 0.8F;
        this.tail.yaw = -f * 0.45F * MathHelper.sin(0.6F * animationProgress);
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
