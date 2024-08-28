package net.azurune.fishy_fiesta.entities.sacabambaspis;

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
import net.minecraft.util.math.random.Random;
import org.intellij.lang.annotations.JdkConstants;

import java.util.Calendar;

@Environment(EnvType.CLIENT)
public class SacabambaspisEntityRenderer extends MobEntityRenderer<SacabambaspisEntity, SacabambaspisEntityModel<SacabambaspisEntity>> {
    private static final Identifier TEXTURE = Identifier.of(FishyFiesta.MOD_ID, "textures/entity/fish/sacabambaspis.png");
    public SacabambaspisEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new SacabambaspisEntityModel<>(context.getPart(FFModelLayers.SACABAMBASPIS)), 0.3F);
    }

    @Override
    public Identifier getTexture(SacabambaspisEntity entity) {
        return TEXTURE;
    }
    protected void setupTransforms(SacabambaspisEntity mackerelEntity, MatrixStack matrixStack, float f, float g, float h, float i) {
        super.setupTransforms(mackerelEntity, matrixStack, f, g, h, i);
        float j = 4.3F * MathHelper.sin(0.4F * f);
        matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(j));
        if (!mackerelEntity.isTouchingWater()) {
            matrixStack.translate(0.1F, 0.1F, -0.1F);
            matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(90.0F));
        }

    }
}