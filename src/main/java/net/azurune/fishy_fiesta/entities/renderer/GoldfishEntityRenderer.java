package net.azurune.fishy_fiesta.entities.renderer;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.entities.GoldfishEntity;
import net.azurune.fishy_fiesta.entities.model.GoldfishEntityModel;
import net.azurune.fishy_fiesta.registry.FFModelLayers;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

@Environment(EnvType.CLIENT)
public class GoldfishEntityRenderer extends MobEntityRenderer<GoldfishEntity, GoldfishEntityModel<GoldfishEntity>> {
    private static final Identifier TEXTURE = Identifier.of(FishyFiesta.MOD_ID, "textures/entity/fish/goldfish.png");

    public GoldfishEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new GoldfishEntityModel<>(context.getPart(FFModelLayers.GOLDFISH)), 0.5F);
    }

    @Override
    public Identifier getTexture(GoldfishEntity entity) {
        return TEXTURE;
    }
    protected void setupTransforms(GoldfishEntity goldfishEntity, MatrixStack matrixStack, float f, float g, float h, float i) {
        super.setupTransforms(goldfishEntity, matrixStack, f, g, h, i);
        float j = 4.3F * MathHelper.sin(0.4F * f);
        matrixStack.translate(0, 0.38f, 0);
        matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(j));
        if (!goldfishEntity.isTouchingWater()) {
            matrixStack.translate(0.1F, 0.1F, -0.1F);
            matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(90.0F));
        }

    }
}