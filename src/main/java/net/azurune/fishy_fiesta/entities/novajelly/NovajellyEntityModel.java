package net.azurune.fishy_fiesta.entities.novajelly;

import com.google.common.collect.ImmutableList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

import java.util.List;

@Environment(EnvType.CLIENT)
public class NovajellyEntityModel<T extends NovajellyEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart star1;
    private final ModelPart star2;
    private final ModelPart star3;
    private final ModelPart star4;
    private final ModelPart star5;
    private final ModelPart star6;
    private final ModelPart hood1;
    private final ModelPart hood2;
    private final ModelPart hood3;
    private final ModelPart hood4;
    private final ModelPart under_hood1;
    private final ModelPart under_hood2;
    private final ModelPart under_hood3;
    private final ModelPart under_hood4;
    private final ModelPart tentacles;
    private final ModelPart tentacle_1;
    private final ModelPart tentacle_bend_1;
    private final ModelPart tentacle_2;
    private final ModelPart tentacle_bend_2;
    private final ModelPart tentacle_3;
    private final ModelPart tentacle_bend_3;
    private final ModelPart tentacle_4;
    private final ModelPart tentacle_bend_4;
    private List<ModelPart> model;

    public NovajellyEntityModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.star1 = body.getChild("star1");
        this.star2 = body.getChild("star2");
        this.star3 = body.getChild("star3");
        this.star4 = body.getChild("star4");
        this.star5 = body.getChild("star5");
        this.star6 = body.getChild("star6");
        this.hood1 = body.getChild("hood1");
        this.hood2 = body.getChild("hood2");
        this.hood3 = body.getChild("hood3");
        this.hood4 = body.getChild("hood4");
        this.under_hood1 = body.getChild("under_hood1");
        this.under_hood2 = body.getChild("under_hood2");
        this.under_hood3 = body.getChild("under_hood3");
        this.under_hood4 = body.getChild("under_hood4");
        this.tentacles = root.getChild("tentacles");
        this.tentacle_1 = tentacles.getChild("tentacle_1");
        this.tentacle_bend_1 = tentacle_1.getChild("tentacle_bend_1");
        this.tentacle_2 = tentacles.getChild("tentacle_2");
        this.tentacle_bend_2 = tentacle_2.getChild("tentacle_bend_2");
        this.tentacle_3 = tentacles.getChild("tentacle_3");
        this.tentacle_bend_3 = tentacle_3.getChild("tentacle_bend_3");
        this.tentacle_4 = tentacles.getChild("tentacle_4");
        this.tentacle_bend_4 = tentacle_4.getChild("tentacle_bend_4");
        this.model = ImmutableList.of(body, tentacle_1, tentacle_bend_1, tentacle_2, tentacle_bend_2, tentacle_3, tentacle_bend_3, tentacle_4, tentacle_bend_4, hood1, hood2, hood3, hood4, under_hood1, under_hood2, under_hood3, under_hood4, star1, star2, star3, star4, star5, star6);
    }
    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create().uv(-16, 0).cuboid(-8.0F, -5.0F, -8.0F, 16.0F, 0.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, -19.0F, -8.0F, 16.0F, 0.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 16).cuboid(-8.0F, -19.0F, 8.0F, 16.0F, 14.0F, 0.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(8.0F, -19.0F, -8.0F, 0.0F, 14.0F, 16.0F, new Dilation(0.0F))
                .uv(16, 16).cuboid(-8.0F, -19.0F, -8.0F, 16.0F, 14.0F, 0.0F, new Dilation(0.0F))
                .uv(16, 0).cuboid(-8.0F, -19.0F, -8.0F, 0.0F, 14.0F, 16.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 18.0F, 0.0F));

        ModelPartData star1 = body.addChild("star1", ModelPartBuilder.create().uv(0, 92).cuboid(-4.5F, -4.5F, 0.0F, 9.0F, 9.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(-3.0F, -13.5F, -3.0F, -0.3491F, 0.7854F, 0.0F));

        ModelPartData star2 = body.addChild("star2", ModelPartBuilder.create().uv(0, 101).cuboid(-3.5F, -3.5F, 0.0F, 7.0F, 7.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(4.0F, -11.5F, -4.0F, -0.3491F, -0.7854F, 0.0F));

        ModelPartData star3 = body.addChild("star3", ModelPartBuilder.create().uv(0, 101).cuboid(-3.5F, -3.5F, 0.0F, 7.0F, 7.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(-3.0F, -10.5F, 4.0F, 0.3927F, 2.618F, 0.0F));

        ModelPartData star4 = body.addChild("star4", ModelPartBuilder.create().uv(0, 92).cuboid(-4.5F, -4.5F, 0.0F, 9.0F, 9.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(3.0F, -14.5F, 4.0F, -0.3491F, -2.618F, 0.0F));

        ModelPartData star5 = body.addChild("star5", ModelPartBuilder.create().uv(-15, 108).cuboid(-7.0F, 0.0F, -8.0F, 14.0F, 0.0F, 15.0F, new Dilation(0.0F)), ModelTransform.of(0.5F, -13.0F, 0.0F, 1.0472F, 0.0F, 0.0F));

        ModelPartData star6 = body.addChild("star6", ModelPartBuilder.create().uv(20, 109).cuboid(-7.0F, 0.0F, -7.0F, 15.0F, 0.0F, 14.0F, new Dilation(0.0F)), ModelTransform.of(0.5F, -13.0F, 0.0F, 0.0F, 0.0F, 0.8727F));

        ModelPartData hood1 = body.addChild("hood1", ModelPartBuilder.create().uv(0, 30).cuboid(-10.0F, 0.0F, 0.0F, 20.0F, 9.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -6.0F, -8.0F, -0.5236F, 0.0F, 0.0F));

        ModelPartData hood2 = body.addChild("hood2", ModelPartBuilder.create().uv(0, 10).cuboid(0.0F, 0.0F, -10.0F, 0.0F, 9.0F, 20.0F, new Dilation(0.0F)), ModelTransform.of(-8.0F, -6.0F, 0.0F, 0.0F, 0.0F, 0.5236F));

        ModelPartData hood3 = body.addChild("hood3", ModelPartBuilder.create().uv(0, 30).cuboid(-10.0F, 0.0F, 0.0F, 20.0F, 9.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -6.0F, 8.0F, 0.5236F, 0.0F, 0.0F));

        ModelPartData hood4 = body.addChild("hood4", ModelPartBuilder.create().uv(0, 10).cuboid(0.0F, 0.0F, -10.0F, 0.0F, 9.0F, 20.0F, new Dilation(0.0F)), ModelTransform.of(8.0F, -6.0F, 0.0F, 0.0F, 0.0F, -0.4363F));

        ModelPartData under_hood1 = body.addChild("under_hood1", ModelPartBuilder.create().uv(0, 39).cuboid(-8.0F, 0.0F, 0.0F, 16.0F, 13.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -5.0F, -4.0F, -0.5236F, 0.0F, 0.0F));

        ModelPartData under_hood2 = body.addChild("under_hood2", ModelPartBuilder.create().uv(0, 23).cuboid(0.0F, 0.0F, -8.0F, 0.0F, 13.0F, 16.0F, new Dilation(0.0F)), ModelTransform.of(-4.0F, -5.0F, 0.0F, 0.0F, 0.0F, 0.5236F));

        ModelPartData under_hood3 = body.addChild("under_hood3", ModelPartBuilder.create().uv(0, 39).cuboid(-8.0F, 0.0F, 0.0F, 16.0F, 13.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -5.0F, 4.0F, 0.5236F, 0.0F, 0.0F));

        ModelPartData under_hood4 = body.addChild("under_hood4", ModelPartBuilder.create().uv(0, 23).cuboid(0.0F, 0.0F, -8.0F, 0.0F, 13.0F, 16.0F, new Dilation(0.0F)), ModelTransform.of(4.0F, -5.0F, 0.0F, 0.0F, 0.0F, -0.5236F));

        ModelPartData tentacles = modelPartData.addChild("tentacles", ModelPartBuilder.create(), ModelTransform.of(0.0F, 24.0F, 1.0F, 0.0F, -0.7854F, 0.0F));

        ModelPartData tentacle_1 = tentacles.addChild("tentacle_1", ModelPartBuilder.create().uv(0, 40).cuboid(-2.847F, -10.6252F, -6.0F, 0.0F, 20.0F, 12.0F, new Dilation(0.0F)), ModelTransform.of(-2.75F, 0.0F, -0.75F, 0.0F, 0.0F, 0.2618F));

        ModelPartData tentacle_bend_1 = tentacle_1.addChild("tentacle_bend_1", ModelPartBuilder.create().uv(0, 60).cuboid(0.0F, 0.0F, -6.0F, 0.0F, 20.0F, 12.0F, new Dilation(0.0F)), ModelTransform.pivot(-2.847F, 9.3748F, 0.0F));

        ModelPartData tentacle_2 = tentacles.addChild("tentacle_2", ModelPartBuilder.create().uv(0, 52).cuboid(-6.0F, -10.6252F, 2.847F, 12.0F, 20.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(-0.75F, 0.0F, 1.25F, 0.2618F, 0.0F, 0.0F));

        ModelPartData tentacle_bend_2 = tentacle_2.addChild("tentacle_bend_2", ModelPartBuilder.create().uv(0, 72).cuboid(-6.0F, -10.6252F, 2.847F, 12.0F, 20.0F, 0.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.0F, 0.0F));

        ModelPartData tentacle_3 = tentacles.addChild("tentacle_3", ModelPartBuilder.create().uv(0, 40).cuboid(2.847F, -10.6252F, -6.0F, 0.0F, 20.0F, 12.0F, new Dilation(0.0F)), ModelTransform.of(1.25F, 0.0F, -0.75F, 0.0F, 0.0F, -0.2618F));

        ModelPartData tentacle_bend_3 = tentacle_3.addChild("tentacle_bend_3", ModelPartBuilder.create().uv(0, 60).cuboid(2.847F, -10.6252F, -6.0F, 0.0F, 20.0F, 12.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.0F, 0.0F));

        ModelPartData tentacle_4 = tentacles.addChild("tentacle_4", ModelPartBuilder.create().uv(0, 52).cuboid(-6.0F, -10.6252F, -2.847F, 12.0F, 20.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(-0.75F, 0.0F, -2.75F, -0.2618F, 0.0F, 0.0F));

        ModelPartData tentacle_bend_4 = tentacle_4.addChild("tentacle_bend_4", ModelPartBuilder.create().uv(0, 72).cuboid(-6.0F, -10.6252F, -2.847F, 12.0F, 20.0F, 0.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 20.0F, 0.0F));
        return TexturedModelData.of(modelData, 128, 128);
    }

    public ModelPart getPart() {
        return this.root;
    }

    public List<ModelPart> getModel() {
        return model;
    }

    @Override
    public void setAngles(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        this.star1.xScale = 0.1F * MathHelper.sin(0.12F * animationProgress + 0.2f) + 0.7f;
        this.star1.yaw = 0.1F * MathHelper.sin(0.12F * animationProgress + 0.2f) + 0.7854F;
        this.star1.yScale = 0.1F * MathHelper.cos(0.12F * animationProgress + 0.2f) + 0.7f;

        this.star2.xScale = 0.05F * MathHelper.sin(0.12F * animationProgress + 0.3f) + 0.6f;
        this.star2.yaw = 0.05F * MathHelper.sin(0.12F * animationProgress + 0.3f) - 0.7854F;
        this.star2.yScale = 0.05F * MathHelper.cos(0.12F * animationProgress + 0.3f) + 0.6f;

        this.star3.xScale = 0.05F * MathHelper.sin(0.12F * animationProgress + 0.4f) + 0.6f;
        this.star3.yaw = 0.05F * MathHelper.sin(0.12F * animationProgress + 0.4f) + 2.618F;
        this.star3.yScale = 0.05F * MathHelper.cos(0.12F * animationProgress + 0.4f) + 0.6f;

        this.star4.xScale = 0.1F * MathHelper.sin(0.12F * animationProgress + 0.5f) + 0.7f;
        this.star4.yaw = 0.1F * MathHelper.sin(0.12F * animationProgress + 0.5f)-2.618F;
        this.star4.yScale = 0.1F * MathHelper.cos(0.12F * animationProgress + 0.5f) + 0.7f;

        this.hood1.pitch = 0.2F * MathHelper.sin(0.1F * animationProgress + 0.5f) -0.5236F;
        this.hood2.roll = -0.2F * MathHelper.sin(0.1F * animationProgress + 0.5f) + 0.5236F;
        this.hood3.pitch = -0.2F * MathHelper.sin(0.1F * animationProgress + 0.5f) + 0.5236F;
        this.hood4.roll = 0.2F * MathHelper.sin(0.1F * animationProgress + 0.5f) -0.5236F;

        this.under_hood1.pitch = 0.2F * MathHelper.sin(0.1F * animationProgress + 0.1f) -0.5236F;
        this.under_hood2.roll = -0.2F * MathHelper.sin(0.1F * animationProgress + 0.1f) + 0.5236F;
        this.under_hood3.pitch = -0.2F * MathHelper.sin(0.1F * animationProgress + 0.1f) + 0.5236F;
        this.under_hood4.roll = 0.2F * MathHelper.sin(0.1F * animationProgress + 0.1f) -0.5236F;

        this.root.xScale = 0.03F * MathHelper.sin(0.1F * animationProgress) + 0.7f;
        this.root.zScale = 0.03F * MathHelper.sin(0.1F * animationProgress) + 0.7f;
        this.root.yScale = 0.03F * MathHelper.cos(0.1F * animationProgress) + 0.7f;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
