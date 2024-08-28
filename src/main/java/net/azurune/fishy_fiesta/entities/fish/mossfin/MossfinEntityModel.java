package net.azurune.fishy_fiesta.entities.fish.mossfin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class MossfinEntityModel<T extends MossfinEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart tail;

    public MossfinEntityModel(ModelPart root) {
        this.root = root;
        this.tail = root.getChild("tail");
    }
    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        modelPartData.addChild("head", ModelPartBuilder.create().uv(0, 12).cuboid(-4.0F, 2.0F, -2.0F, 2.0F, 3.0F, 5.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-7.0F, 5.0F, -1.0F, 3.0F, 0.0F, 6.0F, new Dilation(0.0F))
                .uv(0, 3).cuboid(-3.0F, 1.0F, 0.0F, 0.0F, 1.0F, 3.0F, new Dilation(0.0F))
                .uv(6, 0).cuboid(-2.0F, 5.0F, -1.0F, 3.0F, 0.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(3.0F, 19.0F, -4.0F));

        ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(6, 3).cuboid(1.0F, 1.0F, -2.5F, 0.0F, 1.0F, 3.0F, new Dilation(0.0F))
                .uv(14, 12).cuboid(0.0F, 2.0F, -2.5F, 2.0F, 3.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(-1.0F, 19.0F, 1.5F));

        body.addChild("cube_r1", ModelPartBuilder.create().uv(9, 6).cuboid(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

        body.addChild("cube_r2", ModelPartBuilder.create().uv(9, 11).cuboid(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(2.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

        modelPartData.addChild("tail", ModelPartBuilder.create().uv(0, 0).cuboid(0.0F, -4.0F, 3.0F, 0.0F, 5.0F, 7.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 24.0F, 0.0F));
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
        this.tail.yaw = -f * 0.45F * MathHelper.sin(0.6F * animationProgress);
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
