package net.azurune.fishy_fiesta.entities.shrimp;

import net.azurune.fishy_fiesta.FishyFiesta;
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
public class ShrimpEntityRenderer extends MobEntityRenderer<ShrimpEntity, ShrimpEntityModel<ShrimpEntity>> {
    private static final Identifier TEXTURE = Identifier.of(FishyFiesta.MOD_ID, "textures/entity/fish/shrimp.png");

    public ShrimpEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new ShrimpEntityModel<>(context.getPart(FFModelLayers.SHRIMP)), 0.2F);
    }

    @Override
    public Identifier getTexture(ShrimpEntity entity) {
        return TEXTURE;
    }
    protected void setupTransforms(ShrimpEntity mackerelEntity, MatrixStack matrixStack, float f, float g, float h, float i) {
        super.setupTransforms(mackerelEntity, matrixStack, f, g, h, i);
        if (mackerelEntity.isTouchingWater()) {
            float j = 2F * MathHelper.sin(0.4F * f);
            matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(j));
        }
        if (!mackerelEntity.isTouchingWater()) {
            matrixStack.translate(0, 0.1f, 0);
        }

    }
}