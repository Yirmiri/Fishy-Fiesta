package net.yirmiri.fishy_fiesta.common.entity.misc.novajelly;

import com.google.common.collect.ImmutableList;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

import java.util.List;

public class NovajellyModel<T extends NovajellyEntity> extends EntityModel<T> {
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

    public NovajellyModel(ModelPart root) {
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

    public static LayerDefinition createBodyLayer() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();
        PartDefinition body = modelPartData.addOrReplaceChild("body", CubeListBuilder.create().texOffs(-16, 0).addBox(-8.0F, -5.0F, -8.0F, 16.0F, 0.0F, 16.0F)
                .texOffs(0, 0).addBox(-8.0F, -19.0F, -8.0F, 16.0F, 0.0F, 16.0F)
                .texOffs(0, 16).addBox(-8.0F, -19.0F, 8.0F, 16.0F, 14.0F, 0.0F)
                .texOffs(0, 0).addBox(8.0F, -19.0F, -8.0F, 0.0F, 14.0F, 16.0F)
                .texOffs(16, 16).addBox(-8.0F, -19.0F, -8.0F, 16.0F, 14.0F, 0.0F)
                .texOffs(16, 0).addBox(-8.0F, -19.0F, -8.0F, 0.0F, 14.0F, 16.0F), PartPose.offset(0.0F, 18.0F, 0.0F));

        PartDefinition star1 = body.addOrReplaceChild("star1", CubeListBuilder.create().texOffs(0, 92).addBox(-4.5F, -4.5F, 0.0F, 9.0F, 9.0F, 0.0F), PartPose.offsetAndRotation(-3.0F, -13.5F, -3.0F, -0.3491F, 0.7854F, 0.0F));
        PartDefinition star2 = body.addOrReplaceChild("star2", CubeListBuilder.create().texOffs(0, 101).addBox(-3.5F, -3.5F, 0.0F, 7.0F, 7.0F, 0.0F), PartPose.offsetAndRotation(4.0F, -11.5F, -4.0F, -0.3491F, -0.7854F, 0.0F));
        PartDefinition star3 = body.addOrReplaceChild("star3", CubeListBuilder.create().texOffs(0, 101).addBox(-3.5F, -3.5F, 0.0F, 7.0F, 7.0F, 0.0F), PartPose.offsetAndRotation(-3.0F, -10.5F, 4.0F, 0.3927F, 2.618F, 0.0F));
        PartDefinition star4 = body.addOrReplaceChild("star4", CubeListBuilder.create().texOffs(0, 92).addBox(-4.5F, -4.5F, 0.0F, 9.0F, 9.0F, 0.0F), PartPose.offsetAndRotation(3.0F, -14.5F, 4.0F, -0.3491F, -2.618F, 0.0F));
        PartDefinition star5 = body.addOrReplaceChild("star5", CubeListBuilder.create().texOffs(-15, 108).addBox(-7.0F, 0.0F, -8.0F, 14.0F, 0.0F, 15.0F), PartPose.offsetAndRotation(0.5F, -13.0F, 0.0F, 1.0472F, 0.0F, 0.0F));
        PartDefinition star6 = body.addOrReplaceChild("star6", CubeListBuilder.create().texOffs(20, 109).addBox(-7.0F, 0.0F, -7.0F, 15.0F, 0.0F, 14.0F), PartPose.offsetAndRotation(0.5F, -13.0F, 0.0F, 0.0F, 0.0F, 0.8727F));

        PartDefinition hood1 = body.addOrReplaceChild("hood1", CubeListBuilder.create().texOffs(0, 30).addBox(-10.0F, 0.0F, 0.0F, 20.0F, 9.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -6.0F, -8.0F, -0.5236F, 0.0F, 0.0F));
        PartDefinition hood2 = body.addOrReplaceChild("hood2", CubeListBuilder.create().texOffs(0, 10).addBox(0.0F, 0.0F, -10.0F, 0.0F, 9.0F, 20.0F), PartPose.offsetAndRotation(-8.0F, -6.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
        PartDefinition hood3 = body.addOrReplaceChild("hood3", CubeListBuilder.create().texOffs(0, 30).addBox(-10.0F, 0.0F, 0.0F, 20.0F, 9.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -6.0F, 8.0F, 0.5236F, 0.0F, 0.0F));
        PartDefinition hood4 = body.addOrReplaceChild("hood4", CubeListBuilder.create().texOffs(0, 10).addBox(0.0F, 0.0F, -10.0F, 0.0F, 9.0F, 20.0F), PartPose.offsetAndRotation(8.0F, -6.0F, 0.0F, 0.0F, 0.0F, -0.4363F));

        PartDefinition under_hood1 = body.addOrReplaceChild("under_hood1", CubeListBuilder.create().texOffs(0, 39).addBox(-8.0F, 0.0F, 0.0F, 16.0F, 13.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -5.0F, -4.0F, -0.5236F, 0.0F, 0.0F));
        PartDefinition under_hood2 = body.addOrReplaceChild("under_hood2", CubeListBuilder.create().texOffs(0, 23).addBox(0.0F, 0.0F, -8.0F, 0.0F, 13.0F, 16.0F), PartPose.offsetAndRotation(-4.0F, -5.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
        PartDefinition under_hood3 = body.addOrReplaceChild("under_hood3", CubeListBuilder.create().texOffs(0, 39).addBox(-8.0F, 0.0F, 0.0F, 16.0F, 13.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -5.0F, 4.0F, 0.5236F, 0.0F, 0.0F));
        PartDefinition under_hood4 = body.addOrReplaceChild("under_hood4", CubeListBuilder.create().texOffs(0, 23).addBox(0.0F, 0.0F, -8.0F, 0.0F, 13.0F, 16.0F), PartPose.offsetAndRotation(4.0F, -5.0F, 0.0F, 0.0F, 0.0F, -0.5236F));

        PartDefinition tentacles = modelPartData.addOrReplaceChild("tentacles", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 24.0F, 1.0F, 0.0F, -0.7854F, 0.0F));

        PartDefinition tentacle_1 = tentacles.addOrReplaceChild("tentacle_1", CubeListBuilder.create().texOffs(0, 40).addBox(-2.847F, -10.6252F, -6.0F, 0.0F, 20.0F, 12.0F), PartPose.offsetAndRotation(-2.75F, 0.0F, -0.75F, 0.0F, 0.0F, 0.2618F));
        PartDefinition tentacle_bend_1 = tentacle_1.addOrReplaceChild("tentacle_bend_1", CubeListBuilder.create().texOffs(0, 60).addBox(0.0F, 0.0F, -6.0F, 0.0F, 20.0F, 12.0F), PartPose.offset(-2.847F, 9.3748F, 0.0F));

        PartDefinition tentacle_2 = tentacles.addOrReplaceChild("tentacle_2", CubeListBuilder.create().texOffs(0, 52).addBox(-6.0F, -10.6252F, 2.847F, 12.0F, 20.0F, 0.0F), PartPose.offsetAndRotation(-0.75F, 0.0F, 1.25F, 0.2618F, 0.0F, 0.0F));
        PartDefinition tentacle_bend_2 = tentacle_2.addOrReplaceChild("tentacle_bend_2", CubeListBuilder.create().texOffs(0, 72).addBox(-6.0F, -10.6252F, 2.847F, 12.0F, 20.0F, 0.0F), PartPose.offset(0.0F, 20.0F, 0.0F));

        PartDefinition tentacle_3 = tentacles.addOrReplaceChild("tentacle_3", CubeListBuilder.create().texOffs(0, 40).addBox(2.847F, -10.6252F, -6.0F, 0.0F, 20.0F, 12.0F), PartPose.offsetAndRotation(1.25F, 0.0F, -0.75F, 0.0F, 0.0F, -0.2618F));
        PartDefinition tentacle_bend_3 = tentacle_3.addOrReplaceChild("tentacle_bend_3", CubeListBuilder.create().texOffs(0, 60).addBox(2.847F, -10.6252F, -6.0F, 0.0F, 20.0F, 12.0F), PartPose.offset(0.0F, 20.0F, 0.0F));

        PartDefinition tentacle_4 = tentacles.addOrReplaceChild("tentacle_4", CubeListBuilder.create().texOffs(0, 52).addBox(-6.0F, -10.6252F, -2.847F, 12.0F, 20.0F, 0.0F), PartPose.offsetAndRotation(-0.75F, 0.0F, -2.75F, -0.2618F, 0.0F, 0.0F));
        PartDefinition tentacle_bend_4 = tentacle_4.addOrReplaceChild("tentacle_bend_4", CubeListBuilder.create().texOffs(0, 72).addBox(-6.0F, -10.6252F, -2.847F, 12.0F, 20.0F, 0.0F), PartPose.offset(0.0F, 20.0F, 0.0F));

        return LayerDefinition.create(modelData, 128, 128);
    }

    public ModelPart root() {
        return this.root;
    }

    public List<ModelPart> getModel() {
        return model;
    }

    @Override
    public void setupAnim(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        this.star1.xScale = 0.1F * Mth.sin(0.12F * animationProgress + 0.2f) + 0.7f;
        this.star1.yRot = 0.1F * Mth.sin(0.12F * animationProgress + 0.2f) + 0.7854F;
        this.star1.yScale = 0.1F * Mth.cos(0.12F * animationProgress + 0.2f) + 0.7f;

        this.star2.xScale = 0.05F * Mth.sin(0.12F * animationProgress + 0.3f) + 0.6f;
        this.star2.yRot = 0.05F * Mth.sin(0.12F * animationProgress + 0.3f) - 0.7854F;
        this.star2.yScale = 0.05F * Mth.cos(0.12F * animationProgress + 0.3f) + 0.6f;

        this.star3.xScale = 0.05F * Mth.sin(0.12F * animationProgress + 0.4f) + 0.6f;
        this.star3.yRot = 0.05F * Mth.sin(0.12F * animationProgress + 0.4f) + 2.618F;
        this.star3.yScale = 0.05F * Mth.cos(0.12F * animationProgress + 0.4f) + 0.6f;

        this.star4.xScale = 0.1F * Mth.sin(0.12F * animationProgress + 0.5f) + 0.7f;
        this.star4.yRot = 0.1F * Mth.sin(0.12F * animationProgress + 0.5f) - 2.618F;
        this.star4.yScale = 0.1F * Mth.cos(0.12F * animationProgress + 0.5f) + 0.7f;

        this.hood1.xRot = 0.2F * Mth.sin(0.1F * animationProgress + 0.5f) - 0.5236F;
        this.hood2.zRot = -0.2F * Mth.sin(0.1F * animationProgress + 0.5f) + 0.5236F;
        this.hood3.xRot = -0.2F * Mth.sin(0.1F * animationProgress + 0.5f) + 0.5236F;
        this.hood4.zRot = 0.2F * Mth.sin(0.1F * animationProgress + 0.5f) - 0.5236F;

        this.under_hood1.xRot = 0.2F * Mth.sin(0.1F * animationProgress + 0.1f) - 0.5236F;
        this.under_hood2.zRot = -0.2F * Mth.sin(0.1F * animationProgress + 0.1f) + 0.5236F;
        this.under_hood3.xRot = -0.2F * Mth.sin(0.1F * animationProgress + 0.1f) + 0.5236F;
        this.under_hood4.zRot = 0.2F * Mth.sin(0.1F * animationProgress + 0.1f) - 0.5236F;

        this.root.xScale = 0.03F * Mth.sin(0.1F * animationProgress) + 0.7f;
        this.root.zScale = 0.03F * Mth.sin(0.1F * animationProgress) + 0.7f;
        this.root.yScale = 0.03F * Mth.cos(0.1F * animationProgress) + 0.7f;
    }

    @Override
    public void renderToBuffer(PoseStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.root().render(matrices, vertices, light, overlay, color);
    }
}