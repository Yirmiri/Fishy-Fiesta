package net.azurune.fishy_fiesta.entities.fish.tetra;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class TetraEntityModel<T extends TetraEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart tail;
    public TetraEntityModel(ModelPart root) {
        this.root = root;
        this.tail = root.getChild("tail");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-0.5F, -1.0F, -1.5F, 1.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.5F, -1.0F));

        modelPartData.addChild("fins", ModelPartBuilder.create().uv(9, -1).cuboid(0.0F, -1.5F, -0.5F, 0.0F, 3.0F, 1.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.5F, -1.0F));

        modelPartData.addChild("left_eye", ModelPartBuilder.create().uv(0, -1).cuboid(0.0F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new Dilation(0.0F)), ModelTransform.pivot(-0.6F, 22.75F, -1.5F));

        modelPartData.addChild("right_eye", ModelPartBuilder.create().uv(0, -1).mirrored().cuboid(0.0F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.pivot(0.6F, 22.75F, -1.5F));

        modelPartData.addChild("tail", ModelPartBuilder.create().uv(5, -2).cuboid(0.0F, -1.5F, 0.0F, 0.0F, 3.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.5F, 0.5F));
        return TexturedModelData.of(modelData, 16, 16);
    }

    public ModelPart getPart() {
        return this.root;
    }

    public void setAngles(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float f = 1.0F;
        if (!entity.isTouchingWater()) {
            f = 1.5F;
        }

        this.tail.yaw = -f * 0.45F * MathHelper.sin(0.8F * animationProgress);
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
