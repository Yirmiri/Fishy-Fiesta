package net.azurune.fishy_fiesta.entities.fish.sacabambaspis;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class SacabambaspisEntityModel<T extends SacabambaspisEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart tail;
    private final ModelPart tailFin;
    public SacabambaspisEntityModel(ModelPart root) {
        this.root = root;
        this.tail = root.getChild("tail");
        this.tailFin = root.getChild("tail").getChild("tail_fin");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-3.5F, -2.5F, -6.0F, 7.0F, 5.0F, 12.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 21.5F, -2.0F));

        ModelPartData tail = modelPartData.addChild("tail", ModelPartBuilder.create().uv(0, 17).cuboid(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.525F, 4.0F));

        tail.addChild("tail_fin", ModelPartBuilder.create().uv(0, 20).cuboid(0.0F, -3.5F, 0.0F, 0.0F, 7.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 4.0F));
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

        this.tail.yaw = -f * 0.45F * MathHelper.sin(0.4F * animationProgress - 0.4f);
        this.tailFin.yaw = -f * 0.45F * MathHelper.sin(0.4F * animationProgress - 1.2f);
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
