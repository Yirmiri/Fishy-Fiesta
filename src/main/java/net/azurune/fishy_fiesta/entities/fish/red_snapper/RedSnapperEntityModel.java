package net.azurune.fishy_fiesta.entities.fish.red_snapper;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class RedSnapperEntityModel<T extends RedSnapperEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart tail;
    private final ModelPart tail_fin;
    private final ModelPart left_body_fin;
    private final ModelPart right_body_fin;

    public RedSnapperEntityModel(ModelPart root) {
        this.root = root;
        this.tail = root.getChild("tail");
        this.tail_fin = root.getChild("tail").getChild("tail_fin");
        this.right_body_fin = root.getChild("right_body_fin");
        this.left_body_fin = root.getChild("left_body_fin");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();

        modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-1.5F, -3.5F, -5.0F, 3.0F, 7.0F, 10.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.5F, 0.0F));

        ModelPartData tail = modelPartData.addChild("tail", ModelPartBuilder.create().uv(0, 17).cuboid(-1.0F, -1.5F, 0.0F, 2.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.5F, 5.0F));

        tail.addChild("tail_fin", ModelPartBuilder.create().uv(0, 19).cuboid(0.0F, -2.5F, 0.0F, 0.0F, 5.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 3.0F));

        modelPartData.addChild("top_fin", ModelPartBuilder.create().uv(0, 21).cuboid(0.0F, -1.0F, -3.5F, 0.0F, 2.0F, 7.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 16.0F, 0.5F));

        modelPartData.addChild("left_fin", ModelPartBuilder.create().uv(22, 13).cuboid(0.0F, 0.0F, -2.0F, 0.0F, 2.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(-1.5F, 22.0F, 0.0F, 0.0F, 0.0F, 1.0472F));

        modelPartData.addChild("left_body_fin", ModelPartBuilder.create().uv(24, 17).cuboid(0.0F, 0.0F, -2.0F, 0.0F, 3.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-0.5F, 24.0F, -1.0F, 0.0F, 0.0F, 0.6981F));

        modelPartData.addChild("right_fin", ModelPartBuilder.create().uv(22, 13).mirrored().cuboid(0.0F, 0.0F, -2.0F, 0.0F, 2.0F, 4.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(1.5F, 22.0F, 0.0F, 0.0F, 0.0F, -1.0472F));

        modelPartData.addChild("right_body_fin", ModelPartBuilder.create().uv(24, 17).mirrored().cuboid(0.0F, 0.0F, -2.0F, 0.0F, 3.0F, 2.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(0.5F, 24.0F, -1.0F, 0.0F, 0.0F, -0.6981F));

        modelPartData.addChild("under_fin", ModelPartBuilder.create().uv(7, 11).cuboid(0.0F, -1.5F, -3.0F, 0.0F, 3.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 24.5F, 5.0F));

        modelPartData.addChild("head", ModelPartBuilder.create().uv(16, 0).cuboid(-1.5F, -2.5F, -1.5F, 3.0F, 5.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 21.5F, -6.5F));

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

        this.tail.yaw = -f * 0.3F * MathHelper.sin(0.6F * animationProgress);
        this.tail_fin.yaw = -f * 0.45F * MathHelper.sin(0.6F * animationProgress);

        this.right_body_fin.roll = -f * 0.3F * MathHelper.sin(0.1F * animationProgress) + 0.7854F;
        this.left_body_fin.roll = -f * 0.3F * -MathHelper.sin(0.1F * animationProgress) - 0.7854F;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
