package net.azurune.fishy_fiesta.entities.fish.rainbow_trout;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class RainbowTroutEntityModel<T extends RainbowTroutEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart back_body;
    private final ModelPart tail_fin;

    public RainbowTroutEntityModel(ModelPart root) {
        this.root = root;
        this.back_body = root.getChild("back_body");
        this.tail_fin = back_body.getChild("tail").getChild("tail_fin");
    }
    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create().uv(10, 0).cuboid(-1.0F, -1.5F, -1.5F, 2.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.5F, -8.5F));

        ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(1, 17).cuboid(-1.0F, -2.0F, -2.5F, 2.0F, 4.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.0F, -4.5F));

        ModelPartData top_fin = modelPartData.addChild("top_fin", ModelPartBuilder.create().uv(0, 8).cuboid(0.0F, -1.5F, -2.0F, 0.0F, 3.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 18.5F, -3.0F));

        ModelPartData left_fin = modelPartData.addChild("left_fin", ModelPartBuilder.create().uv(5, 0).cuboid(-2.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(-1.0F, 24.0F, -6.0F));

        ModelPartData right_fin = modelPartData.addChild("right_fin", ModelPartBuilder.create().uv(15, 0).cuboid(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(1.0F, 24.0F, -6.0F));

        ModelPartData back_body = modelPartData.addChild("back_body", ModelPartBuilder.create().uv(9, 7).cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.0F, -1.0F));

        ModelPartData small_top_fin = back_body.addChild("small_top_fin", ModelPartBuilder.create().uv(0, 3).cuboid(0.0F, -0.5F, -1.5F, 0.0F, 1.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -2.5F, 2.5F));

        ModelPartData bottom_fin = back_body.addChild("bottom_fin", ModelPartBuilder.create().uv(10, 10).cuboid(0.0F, -2.0F, -1.0F, 0.0F, 3.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 3.0F, 0.0F));

        ModelPartData tail = back_body.addChild("tail", ModelPartBuilder.create().uv(0, 0).cuboid(-1.0F, -1.5F, 0.0F, 2.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -0.5F, 4.0F));

        ModelPartData tail_fin = tail.addChild("tail_fin", ModelPartBuilder.create().uv(0, 3).cuboid(0.0F, -2.5F, 0.0F, 0.0F, 5.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 3.0F));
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
        this.back_body.yaw = -f * 0.2F * MathHelper.sin(0.6F * animationProgress);
        this.tail_fin.yaw = -f * 0.3F * MathHelper.sin(0.6F * animationProgress);
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
