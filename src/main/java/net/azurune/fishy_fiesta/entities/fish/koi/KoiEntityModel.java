package net.azurune.fishy_fiesta.entities.fish.koi;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class KoiEntityModel<T extends KoiEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart tail_fin;
    private final ModelPart left_fin;
    private final ModelPart right_fin;
    private final ModelPart left_back_fin;
    private final ModelPart right_back_fin;
    public KoiEntityModel(ModelPart root) {
        this.root = root;
        this.tail_fin = root.getChild("tail_fin");
        this.left_fin = root.getChild("left_fin");
        this.right_fin = root.getChild("right_fin");
        this.left_back_fin = root.getChild("left_back_fin");
        this.right_back_fin = root.getChild("right_back_fin");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        modelPartData.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-1.5F, -2.0F, -3.0F, 3.0F, 4.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.0F, -5.0F));

        modelPartData.addChild("back_fin", ModelPartBuilder.create().uv(0, 15).cuboid(0.0F, -1.0F, -2.5F, 0.0F, 2.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 19.0F, -2.5F));

        modelPartData.addChild("left_fin", ModelPartBuilder.create().uv(14, 6).cuboid(-3.0F, 0.0F, -1.0F, 3.0F, 0.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(-1.5F, 23.0F, -4.0F, 0.0F, 0.0F, -0.3491F));

        modelPartData.addChild("right_fin", ModelPartBuilder.create().uv(14, 15).cuboid(0.0F, 0.0F, -1.0F, 3.0F, 0.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(1.5F, 23.0F, -4.0F, 0.0F, 0.0F, 0.3491F));

        modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 10).cuboid(-1.5F, -2.0F, -3.0F, 3.0F, 4.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.0F, 1.0F));

        modelPartData.addChild("tail", ModelPartBuilder.create().uv(12, 0).cuboid(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.5F, 5.5F));

        modelPartData.addChild("right_back_fin", ModelPartBuilder.create().uv(0, 0).cuboid(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(1.5F, 24.0F, 2.0F, 0.0F, 0.0F, 0.7854F));

        modelPartData.addChild("left_back_fin", ModelPartBuilder.create().uv(0, 2).cuboid(-2.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-1.5F, 24.0F, 2.0F, 0.0F, 0.0F, -0.7854F));

        modelPartData.addChild("tail_fin", ModelPartBuilder.create().uv(12, 4).cuboid(0.0F, -2.5F, -1.0F, 0.0F, 5.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.5F, 7.0F));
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

        this.tail_fin.yaw = -f * 0.45F * MathHelper.sin(0.4F * animationProgress);

        this.right_fin.roll = -f * 0.3F * MathHelper.sin(0.2F * animationProgress + 1f) + 0.3491F;
        this.left_fin.roll = -f * 0.3F * -MathHelper.sin(0.2F * animationProgress + 1f) - 0.3491F;

        this.right_back_fin.roll = -f * 0.3F * MathHelper.sin(0.2F * animationProgress) + 0.7854F;
        this.left_back_fin.roll = -f * 0.3F * -MathHelper.sin(0.2F * animationProgress) - 0.7854F;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
