package net.azurune.fishy_fiesta.entities.novajelly;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;

@Environment(EnvType.CLIENT)
public class NovajellyEntityModel<T extends NovajellyEntity> extends EntityModel<T> {
    private final ModelPart root;

    public NovajellyEntityModel(ModelPart root) {
        this.root = root;
    }
    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-8.0F, -19.0F, -8.0F, 16.0F, 14.0F, 16.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 18.0F, 0.0F));

        body.addChild("cube_r1", ModelPartBuilder.create().uv(0, 23).cuboid(0.0F, 0.0F, -8.0F, 0.0F, 13.0F, 16.0F, new Dilation(0.0F)), ModelTransform.of(4.0F, -5.0F, 0.0F, 0.0F, 0.0F, -0.5236F));

        body.addChild("cube_r2", ModelPartBuilder.create().uv(0, 39).cuboid(-8.0F, 0.0F, 0.0F, 16.0F, 13.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -5.0F, 4.0F, 0.5236F, 0.0F, 0.0F));

        body.addChild("cube_r3", ModelPartBuilder.create().uv(0, 23).cuboid(0.0F, 0.0F, -8.0F, 0.0F, 13.0F, 16.0F, new Dilation(0.0F)), ModelTransform.of(-4.0F, -5.0F, 0.0F, 0.0F, 0.0F, 0.5236F));

        body.addChild("cube_r4", ModelPartBuilder.create().uv(0, 39).cuboid(-8.0F, 0.0F, 0.0F, 16.0F, 13.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -5.0F, -4.0F, -0.5236F, 0.0F, 0.0F));

        body.addChild("cube_r5", ModelPartBuilder.create().uv(0, 10).cuboid(0.0F, 0.0F, -10.0F, 0.0F, 9.0F, 20.0F, new Dilation(0.0F)), ModelTransform.of(8.0F, -6.0F, 0.0F, 0.0F, 0.0F, -0.5236F));

        body.addChild("cube_r6", ModelPartBuilder.create().uv(0, 30).cuboid(-10.0F, 0.0F, 0.0F, 20.0F, 9.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -6.0F, 8.0F, 0.5236F, 0.0F, 0.0F));

        body.addChild("cube_r7", ModelPartBuilder.create().uv(0, 10).cuboid(0.0F, 0.0F, -10.0F, 0.0F, 9.0F, 20.0F, new Dilation(0.0F)), ModelTransform.of(-8.0F, -6.0F, 0.0F, 0.0F, 0.0F, 0.5236F));

        body.addChild("cube_r8", ModelPartBuilder.create().uv(0, 30).cuboid(-10.0F, 0.0F, 0.0F, 20.0F, 9.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -6.0F, -8.0F, -0.5236F, 0.0F, 0.0F));

        ModelPartData tentacles = modelPartData.addChild("tentacles", ModelPartBuilder.create(), ModelTransform.of(0.0F, 24.0F, 1.0F, 0.0F, -0.7854F, 0.0F));

        ModelPartData tentacle_1 = tentacles.addChild("tentacle_1", ModelPartBuilder.create().uv(0, 40).cuboid(-2.847F, -10.6252F, -6.0F, 0.0F, 20.0F, 12.0F, new Dilation(0.0F)), ModelTransform.of(-2.75F, 0.0F, -0.75F, 0.0F, 0.0F, 0.2618F));

        tentacle_1.addChild("tentacle_bend_1", ModelPartBuilder.create().uv(0, 60).cuboid(-2.847F, -10.6252F, -6.0F, 0.0F, 20.0F, 12.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.0F, 0.0F));

        ModelPartData tentacle_2 = tentacles.addChild("tentacle_2", ModelPartBuilder.create().uv(0, 52).cuboid(-6.0F, -10.6252F, 2.847F, 12.0F, 20.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(-0.75F, 0.0F, 1.25F, 0.2618F, 0.0F, 0.0F));

        tentacle_2.addChild("tentacle_bend_2", ModelPartBuilder.create().uv(0, 72).cuboid(-6.0F, -10.6252F, 2.847F, 12.0F, 20.0F, 0.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.0F, 0.0F));

        ModelPartData tentacle_3 = tentacles.addChild("tentacle_3", ModelPartBuilder.create().uv(0, 40).cuboid(2.847F, -10.6252F, -6.0F, 0.0F, 20.0F, 12.0F, new Dilation(0.0F)), ModelTransform.of(1.25F, 0.0F, -0.75F, 0.0F, 0.0F, -0.2618F));

        tentacle_3.addChild("tentacle_bend_3", ModelPartBuilder.create().uv(0, 60).cuboid(2.847F, -10.6252F, -6.0F, 0.0F, 20.0F, 12.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.0F, 0.0F));

        ModelPartData tentacle_4 = tentacles.addChild("tentacle_4", ModelPartBuilder.create().uv(0, 52).cuboid(-6.0F, -10.6252F, -2.847F, 12.0F, 20.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(-0.75F, 0.0F, -2.75F, -0.2618F, 0.0F, 0.0F));

        tentacle_4.addChild("tentacle_bend_4", ModelPartBuilder.create().uv(0, 72).cuboid(-6.0F, -10.6252F, -2.847F, 12.0F, 20.0F, 0.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.0F, 0.0F));
        return TexturedModelData.of(modelData, 128, 128);
    }

    public ModelPart getPart() {
        return this.root;
    }

    @Override
    public void setAngles(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {

    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
