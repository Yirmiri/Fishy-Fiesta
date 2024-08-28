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
    private final ModelPart back;
    private final ModelPart tail2;

    public RainbowTroutEntityModel(ModelPart root) {
        this.root = root;
        this.back = root.getChild("back");
        this.tail2 = root.getChild("tail2");
    }
    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create().uv(10, 0).cuboid(-1.0F, -1.0F, 5.0F, 2.0F, 3.0F, 3.0F, new Dilation(0.0F))
                .uv(1, 17).cuboid(-1.0F, -2.0F, 0.0F, 2.0F, 4.0F, 5.0F, new Dilation(0.0F))
                .uv(0, 8).cuboid(0.0F, -5.0F, -1.0F, 0.0F, 3.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 22.0F, -2.0F, 0.0F, 3.1416F, 0.0F));

        head.addChild("left_fin", ModelPartBuilder.create().uv(5, 0).cuboid(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(1.0F, 2.0F, 4.0F));

        head.addChild("right_fin", ModelPartBuilder.create().uv(15, 0).cuboid(-2.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(-1.0F, 2.0F, 4.0F));

        ModelPartData back = modelPartData.addChild("back", ModelPartBuilder.create().uv(9, 7).cuboid(-1.0F, -2.0F, -5.0F, 2.0F, 4.0F, 5.0F, new Dilation(0.0F))
                .uv(10, 14).cuboid(0.0F, 2.0F, -2.0F, 0.0F, 2.0F, 2.0F, new Dilation(0.0F))
                .uv(0, 12).cuboid(0.0F, 1.0F, -6.0F, 0.0F, 3.0F, 3.0F, new Dilation(0.0F))
                .uv(0, 3).cuboid(0.0F, -3.0F, -5.0F, 0.0F, 1.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 22.0F, -2.0F, 0.0F, 3.1416F, 0.0F));

        back.addChild("tail", ModelPartBuilder.create().uv(0, 0).cuboid(-1.0F, -1.0F, -1.0F, 2.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -1.0F, -7.0F));

        modelPartData.addChild("tail2", ModelPartBuilder.create().uv(0, 3).cuboid(0.0F, -2.5F, -4.0F, 0.0F, 5.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 21.5F, 6.0F, 0.0F, 3.1416F, 0.0F));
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
        this.back.yaw = -f * 0.2F * MathHelper.sin(0.6F * animationProgress);
        this.tail2.yaw = -f * 0.45F * MathHelper.sin(0.6F * animationProgress);
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
