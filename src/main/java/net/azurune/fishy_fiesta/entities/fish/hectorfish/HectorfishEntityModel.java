package net.azurune.fishy_fiesta.entities.fish.hectorfish;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class HectorfishEntityModel<T extends HectorfishEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart tail;
    private final ModelPart right_fin;
    private final ModelPart left_fin;

    public HectorfishEntityModel(ModelPart root) {
        this.root = root;
        ModelPart head = root.getChild("head");
        this.body = root.getChild("body");
        this.tail = body.getChild("tail");
        this.right_fin = head.getChild("right_fin");
        this.left_fin = head.getChild("left_fin");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData ModelPartData = modelData.getRoot();
//TODO: rotate model cuz i dumb
        ModelPartData head = ModelPartData.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-6.0F, -4.0F, -1.0F, 6.0F, 7.0F, 2.0F, new Dilation(0.0F))
                .uv(0, 18).cuboid(-7.0F, -3.0F, -1.0F, 1.0F, 5.0F, 2.0F, new Dilation(0.0F))
                .uv(14, 9).cuboid(-4.0F, -6.0F, 0.0F, 8.0F, 2.0F, 0.0F, new Dilation(0.0F))
                .uv(14, 0).cuboid(-4.0F, 3.0F, 0.0F, 8.0F, 2.0F, 0.0F, new Dilation(0.0F)), ModelTransform.pivot(1.0F, 18.0F, 0.0F));

        ModelPartData right_fin = head.addChild("right_fin", ModelPartBuilder.create(), ModelTransform.pivot(-2.0F, 1.0F, -1.0F));

        right_fin.addChild("cube_r1", ModelPartBuilder.create().uv(4, 18).cuboid(-4.0F, -2.0F, -0.91F, 5.0F, 2.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(2.0F, 2.0F, -0.75F, -0.7854F, 0.0F, 0.0F));

        ModelPartData left_fin = head.addChild("left_fin", ModelPartBuilder.create(), ModelTransform.pivot(-2.0F, 1.0F, 1.0F));

        left_fin.addChild("cube_r2", ModelPartBuilder.create().uv(16, 7).cuboid(-1.0F, -2.0F, 0.91F, 5.0F, 2.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(-1.0F, 2.0F, 0.75F, 0.7854F, 0.0F, 0.0F));

        ModelPartData body = ModelPartData.addChild("body", ModelPartBuilder.create().uv(14, 11).cuboid(0.5F, -3.0F, -1.0F, 3.0F, 5.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(0.5F, 18.0F, 0.0F));

        body.addChild("tail", ModelPartBuilder.create().uv(16, 2).cuboid(0.0F, -1.5F, -1.0F, 2.0F, 3.0F, 2.0F, new Dilation(0.0F))
                .uv(0, 9).cuboid(2.0F, -4.5F, 0.0F, 7.0F, 9.0F, 0.0F, new Dilation(0.0F)), ModelTransform.pivot(3.5F, -0.5F, 0.0F));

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
        this.body.yaw = -f * 0.45F * MathHelper.sin(0.4F * animationProgress - 0.4f);
        this.tail.yaw = -f * 0.45F * MathHelper.sin(0.4F * animationProgress - 1.2f);
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
