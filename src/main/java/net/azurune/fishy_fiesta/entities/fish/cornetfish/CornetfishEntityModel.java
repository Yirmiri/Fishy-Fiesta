package net.azurune.fishy_fiesta.entities.fish.cornetfish;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

import java.util.ArrayList;
import java.util.List;

@Environment(EnvType.CLIENT)
public class CornetfishEntityModel<T extends CornetfishEntity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart tail;
    private final List<ModelPart> bodyList = new ArrayList<>();
    public CornetfishEntityModel(ModelPart root) {

        this.root = root;
        this.head = root.getChild("head");
        this.bodyList.add(head.getChild("body0"));
        this.tail = bodyList.get(0).getChild("tail");
    }
//TODO: add random length to cornetfish model, recursive modelpart creation?
    public static TexturedModelData getTexturedModelData() {
        List<ModelPartData> bodyList = new ArrayList<>();
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-0.5F, -0.5F, -3.0F, 1.0F, 1.0F, 10.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 22.5F, -9.0F));

        head.addChild("head_fin", ModelPartBuilder.create().uv(0, 24).cuboid(0.0F, -0.5F, -2.0F, 0.0F, 1.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -1.0F, 5.0F));

        bodyList.add(head.addChild("body0", ModelPartBuilder.create().uv(0, 11).cuboid(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 14.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 7.0F)));

        bodyList.get(0).addChild("body_fin", ModelPartBuilder.create().uv(0, 17).cuboid(0.0F, -0.5F, -5.0F, 0.0F, 1.0F, 10.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -1.0F, 5.0F));

//        for (int i = 1; i <= length; i++) {
//            bodyList.add(bodyList.get(i-1).addChild("body" + i, ModelPartBuilder.create().uv(0, 11).cuboid(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 14.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 14)));
//        }
//        ModelPartData body = head.addChild("body", ModelPartBuilder.create().uv(0, 11).cuboid(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 14.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 7.0F));

        bodyList.get(0).addChild("tail", ModelPartBuilder.create().uv(0, 18).cuboid(0.0F, -0.5F, 0.0F, 0.0F, 1.0F, 8.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 14.0F));
        return TexturedModelData.of(modelData, 32, 32);
    }

    public ModelPart getPart() {
        return this.root;
    }

    public void setAngles(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float f = 1.0F;
        if (!entity.isTouchingWater()) {
            f = 2F;
        }

        this.bodyList.get(0).yaw = -f * 0.2F * MathHelper.sin(0.3f * animationProgress);
//        for (int i = 1; i <= length; i++) {
//            this.bodyList.get(i).yaw = -f * 0.2F * MathHelper.sin(0.3f * (animationProgress - (i * 3)));
////            FishyFiesta.LOGGER.info(0.4F + (i/20f) + "");
//        }
        this.tail.yaw = -f * 0.2F * MathHelper.sin(0.3F * (animationProgress - (1)));
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        this.getPart().render(matrices, vertices, light, overlay, color);
    }
}
