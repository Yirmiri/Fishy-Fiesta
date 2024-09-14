package net.azurune.fishy_fiesta.entities.fish.silver_fish;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class SilverFishEntityModel<T extends SilverFishEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart tail;
    private final ModelPart tail_fin;
    private final ModelPart right_front_fin;
    private final ModelPart right_back_fin;
    private final ModelPart left_front_fin;
    private final ModelPart left_back_fin;
    public SilverFishEntityModel(ModelPart root) {
        this.root = root;
        this.tail = root.getChild("tail");
        this.tail_fin = tail.getChild("tail_fin");
        this.right_front_fin = root.getChild("right_front_fin");
        this.right_back_fin = root.getChild("right_back_fin");
        this.left_front_fin = root.getChild("left_front_fin");
        this.left_back_fin = root.getChild("left_back_fin");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-1.5F, -2.0F, -9.5F, 3.0F, 4.0F, 19.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 21.0F, -1.5F));

        ModelPartData tail = modelPartData.addChild("tail", ModelPartBuilder.create().uv(16, 23).cuboid(-1.0F, 0.0F, 0.0F, 2.0F, 2.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 19.0F, 8.0F));

        tail.addChild("tail_fin", ModelPartBuilder.create().uv(-4, 42).cuboid(-4.5F, 0.0F, 0.0F, 9.0F, 0.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 1.0F, 6.0F));

        modelPartData.addChild("mouth", ModelPartBuilder.create().uv(0, 23).cuboid(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 5.0F, new Dilation(-0.001F)), ModelTransform.pivot(0.0F, 23.0F, -6.0F));

        modelPartData.addChild("back_fin", ModelPartBuilder.create().uv(0, 15).cuboid(0.0F, -2.0F, -8.0F, 0.0F, 4.0F, 16.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 17.0F, 1.0F));

        modelPartData.addChild("left_front_fin", ModelPartBuilder.create().uv(0, 31).cuboid(0.0F, 0.0F, -1.0F, 0.0F, 3.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(-1.5F, 21.0F, -3.0F, -0.7854F, 0.0F, 1.0472F));

        modelPartData.addChild("left_back_fin", ModelPartBuilder.create().uv(0, 32).cuboid(0.0F, 0.0F, -1.0F, 0.0F, 4.0F, 6.0F, new Dilation(0.0F)), ModelTransform.of(-1.5F, 22.0F, 2.0F, -0.3491F, 0.0F, 0.6109F));

        modelPartData.addChild("right_front_fin", ModelPartBuilder.create().uv(8, 31).mirrored().cuboid(0.0F, 0.0F, -1.0F, 0.0F, 3.0F, 4.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(1.5F, 21.0F, -3.0F, -0.7854F, 0.0F, -0.7854F));

        modelPartData.addChild("right_back_fin", ModelPartBuilder.create().uv(12, 32).mirrored().cuboid(0.0F, 0.0F, -1.0F, 0.0F, 4.0F, 6.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(1.5F, 22.0F, 2.0F, -0.3491F, 0.0F, -0.6109F));
        return TexturedModelData.of(modelData, 64, 64);
    }

    public ModelPart getPart() {
        return this.root;
    }

    public void setAngles(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float f = 1.0F;
        if (!entity.isTouchingWater()) {
            f = 0.5F;
        }

        this.tail.pitch = -f * 0.3F * MathHelper.sin(0.2F * animationProgress + 0.8f);
        this.tail_fin.pitch = -f * 0.2F * MathHelper.sin(0.2F * animationProgress);
        this.right_front_fin.roll = -f * 0.3F * MathHelper.sin(0.1F * animationProgress + 1f) -0.7854F;
        this.right_front_fin.pitch = -f * 0.2F * MathHelper.cos(0.1F * animationProgress + 1.2f) -0.7854F;
        this.right_back_fin.roll = -f * 0.3F * MathHelper.sin(0.1F * animationProgress) -0.6109F;
        this.right_back_fin.pitch = -f * 0.2F * MathHelper.cos(0.1F * animationProgress + 0.2f) -0.3491F;

        this.left_front_fin.roll = -f * 0.3F * -MathHelper.sin(0.1F * animationProgress + 1f) +0.7854F;
        this.left_front_fin.pitch = -f * 0.2F * MathHelper.cos(0.1F * animationProgress + 1.2f) -0.7854F;
        this.left_back_fin.roll = -f * 0.3F * -MathHelper.sin(0.1F * animationProgress) +0.6109F;
        this.left_back_fin.pitch = -f * 0.2F * MathHelper.cos(0.1F * animationProgress + 0.2f) -0.3491F;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
