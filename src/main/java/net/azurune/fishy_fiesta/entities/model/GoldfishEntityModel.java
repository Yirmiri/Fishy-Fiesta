package net.azurune.fishy_fiesta.entities.model;

import net.azurune.fishy_fiesta.entities.GoldfishEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class GoldfishEntityModel<T extends GoldfishEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart tail;
    private final ModelPart tailFin;
    private final ModelPart rightFin;
    private final ModelPart rightSmallFin;
    private final ModelPart leftFin;
    private final ModelPart leftSmallFin;
    public GoldfishEntityModel(ModelPart root) {
        this.root = root;
        this.tail = root.getChild("tail");
        this.tailFin = root.getChild("tail").getChild("tail_fin");
        this.rightFin = root.getChild("right_fin");
        this.rightSmallFin = root.getChild("right_small_fin");
        this.leftFin = root.getChild("left_fin");
        this.leftSmallFin = root.getChild("left_small_fin");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();

        modelPartData.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -6.0F, -7.0F, 8.0F, 12.0F, 14.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 23.0F, 1.0F));

        ModelPartData tail = modelPartData.addChild("tail", ModelPartBuilder.create().uv(18, 26).cuboid(-3.0F, -3.5F, 0.0F, 6.0F, 7.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.525F, 8.0F));

        tail.addChild("tail_fin", ModelPartBuilder.create().uv(0, 38).cuboid(0.0F, -5.5F, 0.0F, 0.0F, 11.0F, 7.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 5.0F));

        modelPartData.addChild("back_fin", ModelPartBuilder.create().uv(14, 34).cuboid(-4.0F, -3.0F, -13.0F, 0.0F, 3.0F, 10.0F, new Dilation(0.0F)), ModelTransform.pivot(4.0F, 17.0F, 11.0F));

        modelPartData.addChild("left_fin", ModelPartBuilder.create().uv(20, 32).cuboid(0.0F, 0.0F, -2.0F, 0.0F, 4.0F, 6.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(4.0F, 26.0F, -4.0F, 0.0F, 0.0F, -0.7854F));

        modelPartData.addChild("left_small_fin", ModelPartBuilder.create().uv(18, 38).cuboid(0.0F, 0.0F, -1.0F, 0.0F, 2.0F, 4.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(4.0F, 29.0F, 2.0F, 0.0F, 0.0F, -0.7854F));

        modelPartData.addChild("right_fin", ModelPartBuilder.create().uv(14, 32).cuboid(0.0F, 0.0F, -2.0F, 0.0F, 4.0F, 6.0F, new Dilation(0.0F)), ModelTransform.of(-4.0F, 26.0F, -4.0F, 0.0F, 0.0F, 0.7854F));

        modelPartData.addChild("right_small_fin", ModelPartBuilder.create().uv(14, 38).cuboid(0.0F, 0.0F, -1.0F, 0.0F, 2.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(-4.0F, 29.0F, 2.0F, 0.0F, 0.0F, 0.7854F));


        ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create().uv(0, 26).cuboid(-6.0F, -6.0F, -4.0F, 4.0F, 6.0F, 5.0F, new Dilation(0.0F))
                .uv(0, 37).cuboid(-5.5F, -4.0F, -5.0F, 3.0F, 3.0F, 1.0F, new Dilation(0.0F)), ModelTransform.pivot(4.0F, 25.0F, -7.0F));

        head.addChild("left_mustache_r1", ModelPartBuilder.create().uv(0, 40).mirrored().cuboid(0.0F, 0.0F, -0.5F, 0.0F, 4.0F, 1.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(-2.5F, -3.0F, -4.5F, 0.0F, 0.0F, -0.4363F));

        head.addChild("right_mustache_r1", ModelPartBuilder.create().uv(0, 40).cuboid(0.0F, 0.0F, -0.5F, 0.0F, 4.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(-5.5F, -3.0F, -4.5F, 0.0F, 0.0F, 0.4363F));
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
        this.tail.yaw = -f * 0.2F * MathHelper.sin(0.4F * animationProgress);
        this.tailFin.yaw = -f * 0.45F * MathHelper.sin(0.4F * animationProgress);

        this.rightFin.roll = -f * 0.3F * MathHelper.sin(0.1F * animationProgress) + 0.7854F;
        this.leftFin.roll = -f * 0.3F * -MathHelper.sin(0.1F * animationProgress) - 0.7854F;

        this.rightSmallFin.roll = -f * 0.2F * MathHelper.sin(0.1F * animationProgress + 0.5f) + 0.7854F;
        this.leftSmallFin.roll = -f * 0.3F * -MathHelper.sin(0.1F * animationProgress + 0.5f) - 0.7854F;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
