package net.azurune.fishy_fiesta.entities.fish.bass;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class BassEntityModel<T extends BassEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart tail_fin;
    private final ModelPart tail;
    private final ModelPart mouth;

    public BassEntityModel(ModelPart root) {
        this.root = root;
        this.tail = root.getChild("tail");
        this.tail_fin = tail.getChild("tail_fin");
        this.mouth = root.getChild("mouth");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        modelPartData.addChild("Body", ModelPartBuilder.create().uv(0, 0).cuboid(-2.0F, -3.5F, -7.0F, 4.0F, 7.0F, 14.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.5F, 0.0F));

        ModelPartData tail = modelPartData.addChild("tail", ModelPartBuilder.create().uv(0, 30).cuboid(-1.5F, -2.0F, 0.0F, 3.0F, 4.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 19.0F, 7.0F));

        tail.addChild("tail_fin", ModelPartBuilder.create().uv(0, 32).cuboid(0.0F, -3.0F, 0.0F, 0.0F, 6.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 3.0F));

        modelPartData.addChild("bottom_fin", ModelPartBuilder.create().uv(0, 39).cuboid(0.0F, -1.5F, -2.0F, 0.0F, 3.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 23.5F, 7.0F));

        modelPartData.addChild("back_fin", ModelPartBuilder.create().uv(0, 37).cuboid(0.0F, -1.0F, -6.0F, 0.0F, 2.0F, 12.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 16.0F, 0.0F));

        modelPartData.addChild("left_fin", ModelPartBuilder.create().uv(0, 41).cuboid(0.0F, 0.0F, -1.0F, 0.0F, 3.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(-2.0F, 20.0F, -4.0F, 0.0F, 0.0F, 0.7854F));

        modelPartData.addChild("right_fin", ModelPartBuilder.create().uv(0, 41).mirrored().cuboid(0.0F, 0.0F, -1.0F, 0.0F, 3.0F, 5.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(2.0F, 20.0F, -4.0F, 0.0F, 0.0F, -0.7854F));

        modelPartData.addChild("head", ModelPartBuilder.create().uv(0, 21).cuboid(-1.5F, -2.5F, -2.0F, 3.0F, 5.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 19.5F, -9.0F));

        modelPartData.addChild("mouth", ModelPartBuilder.create().uv(14, 25).cuboid(-1.5F, -4.0F, -1.0F, 3.0F, 4.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 22.0F, -11.0F, 0.2618F, 0.0F, 0.0F));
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

        this.tail.yaw = -f * 0.3F * MathHelper.sin(0.4F * animationProgress + 1f);
        this.tail_fin.yaw = -f * 0.6F * MathHelper.sin(0.4F * animationProgress);
        this.mouth.pitch = -f * 0.2F * MathHelper.sin(0.18F * animationProgress + 0.5f) + 0.2618F;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
