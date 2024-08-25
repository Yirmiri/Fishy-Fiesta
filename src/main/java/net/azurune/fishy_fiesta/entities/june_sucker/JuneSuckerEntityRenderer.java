package net.azurune.fishy_fiesta.entities.june_sucker;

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
public class JuneSuckerEntityRenderer extends MobEntityRenderer<JuneSuckerEntity, JuneSuckerEntityModel<JuneSuckerEntity>> {
    private static final Identifier TEXTURE = Identifier.of(FishyFiesta.MOD_ID, "textures/entity/fish/june_sucker.png");

    public JuneSuckerEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new JuneSuckerEntityModel<>(context.getPart(FFModelLayers.JUNE_SUCKER)), 0.3F);
    }

    @Override
    public Identifier getTexture(JuneSuckerEntity entity) {
        return TEXTURE;
    }
    protected void setupTransforms(JuneSuckerEntity mackerelEntity, MatrixStack matrixStack, float f, float g, float h, float i) {
        super.setupTransforms(mackerelEntity, matrixStack, f, g, h, i);
        float j = 4.3F * MathHelper.sin(0.5F * f);
        matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(j));
        if (!mackerelEntity.isTouchingWater()) {
            matrixStack.translate(0.1F, 0.1F, -0.1F);
            matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(90.0F));
        }

    }
}