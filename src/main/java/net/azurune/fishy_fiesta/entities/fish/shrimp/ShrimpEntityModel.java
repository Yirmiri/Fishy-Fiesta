package net.azurune.fishy_fiesta.entities.fish.shrimp;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class ShrimpEntityModel<T extends ShrimpEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart tail;
    private final ModelPart right_antenna;
    private final ModelPart left_antenna;
    private final ModelPart right_legs;
    private final ModelPart left_legs;
    public ShrimpEntityModel(ModelPart root) {
        this.root = root;
        this.tail = root.getChild("tail");
        this.right_antenna = root.getChild("right_antenna");
        this.left_antenna = root.getChild("left_antenna");
        this.right_legs = root.getChild("right_legs");
        this.left_legs = root.getChild("left_legs");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-1.0F, -2.0F, -3.0F, 3.0F, 2.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(-0.5F, 24.0F, 0.0F));

        modelPartData.addChild("right_eye", ModelPartBuilder.create().uv(0, 0).cuboid(-1.0F, -0.985F, 0.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F)), ModelTransform.pivot(-1.0F, 22.975F, -2.0F));

        modelPartData.addChild("left_eye", ModelPartBuilder.create().uv(0, 0).cuboid(-1.0F, -0.985F, 0.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F)), ModelTransform.pivot(2.0F, 22.975F, -2.0F));

        modelPartData.addChild("right_antenna", ModelPartBuilder.create().uv(13, 6).cuboid(0.0F, 0.0F, -3.0F, 1.0F, 0.0F, 3.0F, new Dilation(0.0F))
                .uv(16, 1).cuboid(0.0F, -4.0F, -3.0F, 1.0F, 4.0F, 0.0F, new Dilation(0.0F))
                .uv(15, 0).cuboid(0.0F, -4.0F, -3.0F, 1.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(0.5F, 23.0F, -3.0F, 0.0F, -0.3491F, 0.0F));

        modelPartData.addChild("left_antenna", ModelPartBuilder.create().uv(13, 6).cuboid(-1.0F, 0.0F, -3.0F, 1.0F, 0.0F, 3.0F, new Dilation(0.0F))
                .uv(16, 1).cuboid(-1.0F, -4.0F, -3.0F, 1.0F, 4.0F, 0.0F, new Dilation(0.0F))
                .uv(15, 0).cuboid(-1.0F, -4.0F, -3.0F, 1.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(-0.5F, 23.0F, -3.0F, 0.0F, 0.3491F, 0.0F));

        modelPartData.addChild("right_legs", ModelPartBuilder.create().uv(0, 10).cuboid(0.0F, 0.0F, -2.5F, 0.0F, 2.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(1.5F, 24.0F, 0.5F, 0.0F, 0.0F, -0.4363F));

        modelPartData.addChild("left_legs", ModelPartBuilder.create().uv(0, 10).mirrored().cuboid(0.0F, 0.0F, -2.5F, 0.0F, 2.0F, 5.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(-1.5F, 24.0F, 0.5F, 0.0F, 0.0F, 0.4363F));

        modelPartData.addChild("tail", ModelPartBuilder.create().uv(0, 7).cuboid(-1.5F, 0.0F, 0.0F, 3.0F, 2.0F, 6.0F, new Dilation(-0.01F)), ModelTransform.of(0.0F, 21.975F, 2.0F, -0.5236F, 0.0F, 0.0F));

        return TexturedModelData.of(modelData, 32, 32);
    }

    public ModelPart getPart() {
        return this.root;
    }

    public void setAngles(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float f = 1.0F;
        float t = 0.5236F;
        if (!entity.isTouchingWater()) {
            f = 1.5F;
        }
            this.tail.pitch = -f * 0.2F * MathHelper.sin(0.1F * animationProgress) - t;

            this.right_antenna.pitch = -f * 0.2F * MathHelper.sin(0.2F * animationProgress + 1) - 0.3f;
            this.right_antenna.yaw = -f * 0.1F * MathHelper.cos(0.2F * animationProgress + 1) - 0.3491F;

            this.left_antenna.pitch = -f * 0.2F * MathHelper.sin(0.2F * animationProgress + 2) - 0.3f;
            this.left_antenna.yaw = -f * 0.1F * MathHelper.cos(0.2F * animationProgress + 2) + 0.3491F;

            this.right_legs.roll = -f * 0.1F * MathHelper.sin(0.4F * animationProgress + 2) - 0.4363F;
            this.left_legs.roll = -f * 0.1F * -MathHelper.sin(0.4F * animationProgress + 2) + 0.4363F;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
