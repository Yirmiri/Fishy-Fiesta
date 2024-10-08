package net.azurune.fishy_fiesta.entities.fish.oarfish;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class OarfishEntityModel<T extends OarfishEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart mouth;
    private final ModelPart right_fin;
    private final ModelPart left_fin;
    private final ModelPart right_ribbon;
    private final ModelPart left_ribbon;
    private final ModelPart body;
    private final ModelPart tail;
    private final ModelPart tail_end;
    public OarfishEntityModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.mouth = this.head.getChild("mouth");
        this.right_fin = this.head.getChild("right_fin");
        this.left_fin = this.head.getChild("left_fin");
        this.right_ribbon = this.head.getChild("right_ribbon");
        this.left_ribbon = this.head.getChild("left_ribbon");
        this.body = root.getChild("body");
        this.tail = this.body.getChild("tail");
        this.tail_end = this.tail.getChild("tail_end");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-3.5F, -5.0F, -16.0F, 7.0F, 10.0F, 32.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 19.0F, -8.0F));

        head.addChild("mouth", ModelPartBuilder.create().uv(46, 26).cuboid(-1.5F, -5.0F, 0.0F, 4.0F, 5.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(-0.5F, 5.0F, -16.0F, 0.3491F, 0.0F, 0.0F));

        head.addChild("mouth_inside", ModelPartBuilder.create().uv(56, 24).cuboid(-1.5F, -2.5F, -1.5F, 3.0F, 5.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 2.49F, -14.5F));

        head.addChild("right_fin", ModelPartBuilder.create().uv(0, 113).cuboid(0.0F, 0.0F, 0.0F, 0.0F, 3.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(3.5F, 3.0F, -6.0F, 0.0F, 0.0F, -0.6109F));

        head.addChild("left_fin", ModelPartBuilder.create().uv(8, 113).mirrored().cuboid(0.0F, 0.0F, 0.0F, 0.0F, 3.0F, 4.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(-3.5F, 3.0F, -6.0F, 0.0F, 0.0F, 0.6109F));

        head.addChild("right_ribbon", ModelPartBuilder.create().uv(124, 88).cuboid(0.0F, 0.0F, 0.0F, 0.0F, 24.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(1.5F, 5.0F, -11.0F, 0.8727F, 0.0F, -0.5236F));

        head.addChild("left_ribbon", ModelPartBuilder.create().uv(120, 88).mirrored().cuboid(0.0F, 0.0F, 0.0F, 0.0F, 24.0F, 2.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(-1.5F, 5.0F, -11.0F, 0.8727F, 0.0F, 0.5236F));

        head.addChild("head_dorsal_fin", ModelPartBuilder.create().uv(64, 82).cuboid(0.0F, -14.0F, -16.0F, 0.0F, 14.0F, 32.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -5.0F, 0.0F));

        head.addChild("right_eye", ModelPartBuilder.create().uv(29, 30).cuboid(0.0F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new Dilation(0.0F)), ModelTransform.pivot(3.75F, 0.0F, -12.0F));

        head.addChild("left_eye", ModelPartBuilder.create().uv(29, 30).cuboid(0.0F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new Dilation(0.0F)), ModelTransform.pivot(-3.75F, 0.0F, -12.0F));

        ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 42).cuboid(-3.5F, -5.0F, 0.0F, 7.0F, 10.0F, 32.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 19.0F, 8.0F));

        body.addChild("body_dorsal_fin", ModelPartBuilder.create().uv(0, 93).cuboid(0.0F, -3.0F, -16.0F, 0.0F, 3.0F, 32.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -5.0F, 16.0F));

        ModelPartData tail = body.addChild("tail", ModelPartBuilder.create().uv(0, 84).cuboid(-2.0F, -3.0F, 0.0F, 4.0F, 6.0F, 12.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -1.0F, 32.0F));

        tail.addChild("tail_dorsal_fin", ModelPartBuilder.create().uv(0, 110).cuboid(0.0F, -3.0F, -6.0F, 0.0F, 3.0F, 12.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -3.0F, 6.0F));

        ModelPartData tail_end = tail.addChild("tail_end", ModelPartBuilder.create().uv(0, 102).cuboid(-1.0F, -2.0F, 0.0F, 2.0F, 4.0F, 10.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 12.0F));

        tail_end.addChild("tail_end_dorsal_fin", ModelPartBuilder.create().uv(0, 110).cuboid(0.0F, -2.0F, -5.0F, 0.0F, 2.0F, 10.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -2.0F, 5.0F));
        return TexturedModelData.of(modelData, 128, 128);
    }

    public ModelPart getPart() {
        return this.root;
    }

    public void setAngles(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float f = 1.0F;
        float j = 1.0F;
        if (!entity.isTouchingWater()) {
            f = 0.3F;
            j = 1.5F;
        }

        this.body.yaw = -f * 0.2F * MathHelper.sin(0.2F * animationProgress + 2);
        this.tail.yaw = -f * 0.2F * MathHelper.sin(0.2F * animationProgress + 1);
        this.tail_end.yaw = -f * 0.2F * MathHelper.sin(0.2F * animationProgress);
        this.right_fin.roll = -f * 0.2F * MathHelper.sin(0.2F * animationProgress - 2) - 0.6109F;
        this.left_fin.roll = -f * 0.2F * -MathHelper.sin(0.2F * animationProgress - 2) + 0.6109F;
        this.mouth.pitch = -j * 0.2F * MathHelper.sin(0.1F * animationProgress) + (0.3491F + (!entity.isTouchingWater() ? 0.2f : 0.0f));
        this.right_ribbon.pitch = (float) (-j * 0.2F * MathHelper.sin(0.1F * animationProgress) + 0.8727F);
        this.right_ribbon.roll = -j * 0.1F * MathHelper.cos(0.135F * animationProgress) - 0.5236F;
        this.left_ribbon.pitch = -j * 0.2F * MathHelper.sin(0.1F * animationProgress) + 0.8727F;
        this.left_ribbon.roll = -j * 0.1F * -MathHelper.cos(0.2F * animationProgress + 1f) + 0.5236F;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
