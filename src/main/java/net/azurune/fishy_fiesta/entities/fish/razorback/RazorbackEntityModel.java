package net.azurune.fishy_fiesta.entities.fish.razorback;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class RazorbackEntityModel<T extends RazorbackEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart right_fin;
    private final ModelPart left_fin;
    private final ModelPart body;
    //private final ModelPart tail;

    public RazorbackEntityModel(ModelPart root) {
        this.root = root;
        ModelPart head = root.getChild("head");
        this.right_fin = head.getChild("right_fin");
        this.left_fin = head.getChild("left_fin");
        this.body = root.getChild("body");
        //this.tail = root.getChild("tail");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();

        ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create().uv(0, 11).cuboid(-1.5F, -2.0F, -7.0F, 3.0F, 4.0F, 7.0F, new Dilation(0.0F))
                .uv(16, 18).cuboid(-1.0F, -4.0F, -4.0F, 2.0F, 2.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(-0.5F, 22.0F, -1.0F));

        head.addChild("right_fin", ModelPartBuilder.create().uv(9, 14).cuboid(-3.0F, 0.0F, -1.0F, 3.0F, 0.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(-1.5F, 2.0F, -3.0F));

        head.addChild("left_fin", ModelPartBuilder.create().uv(15, 14).cuboid(0.0F, 0.0F, -1.0F, 3.0F, 0.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(1.5F, 2.0F, -3.0F));

        ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-1.25F, -1.5F, -4.0F, 3.0F, 4.0F, 7.0F, new Dilation(0.0F))
                .uv(6, 23).cuboid(-0.75F, -3.5F, -4.0F, 2.0F, 2.0F, 4.0F, new Dilation(0.0F))
                .uv(13, 5).cuboid(0.25F, -4.5F, -3.0F, 0.0F, 3.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(-0.75F, 21.5F, 3.0F));

        body.addChild("cube_r1", ModelPartBuilder.create().uv(0, 0).cuboid(-2.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-1.25F, 2.5F, 1.0F, 0.0F, 0.0F, -0.7854F));

        body.addChild("cube_r2", ModelPartBuilder.create().uv(0, 5).cuboid(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(1.75F, 2.5F, 1.0F, 0.0F, 0.0F, 0.7854F));

        modelPartData.addChild("tail", ModelPartBuilder.create().uv(0, 17).cuboid(0.0F, -2.5F, 4.0F, 0.0F, 5.0F, 5.0F, new Dilation(0.0F))
                .uv(13, 0).cuboid(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 4.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(0.0F, 1.5F, 0.0F, 0.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(-0.5F, 21.5F, 6.0F));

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

        this.body.yaw = -f * 0.3F * MathHelper.sin(0.6F * animationProgress);
        //this.tail.yaw = -f * 0.45F * MathHelper.sin(0.6F * animationProgress);

        this.right_fin.roll = -f * 0.3F * MathHelper.sin(0.1F * animationProgress) + 0.7854F;
        this.left_fin.roll = -f * 0.3F * -MathHelper.sin(0.1F * animationProgress) - 0.7854F;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
//TODO: FIX TAIL