package net.azurune.fishy_fiesta.entities.fish.koi;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.registry.FFModelLayers;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.AxolotlEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

import java.util.Locale;

@Environment(EnvType.CLIENT)
public class KoiEntityRenderer extends MobEntityRenderer<KoiEntity, KoiEntityModel<KoiEntity>> {
    private static final Identifier RED_BLACK = Identifier.of(FishyFiesta.MOD_ID, "textures/entity/fish/koi/red_black.png");
    private static final Identifier RED = Identifier.of(FishyFiesta.MOD_ID, "textures/entity/fish/koi/red.png");
    private static final Identifier ORANGE = Identifier.of(FishyFiesta.MOD_ID, "textures/entity/fish/koi/orange.png");
    private static final Identifier ORANGE_WHITE = Identifier.of(FishyFiesta.MOD_ID, "textures/entity/fish/koi/orange_white.png");
    private static final Identifier ORANGE_BLACK = Identifier.of(FishyFiesta.MOD_ID, "textures/entity/fish/koi/orange_black.png");

    public KoiEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new KoiEntityModel<>(context.getPart(FFModelLayers.KOI)), 0.3F);
    }

    @Override
    public Identifier getTexture(KoiEntity entity) {
        KoiEntity.Variant[] variants = KoiEntity.Variant.values();
        for (KoiEntity.Variant variant : variants) {
            if (variant == entity.getVariant()) {
                return Identifier.of(FishyFiesta.MOD_ID, "textures/entity/fish/koi/" + variant.getName() + ".png");
            }
        }
        return RED_BLACK;
    }
    protected void setupTransforms(KoiEntity entity, MatrixStack matrixStack, float f, float g, float h, float i) {
        super.setupTransforms(entity, matrixStack, f, g, h, i);
        float j = 4.3F * MathHelper.sin(0.4F * f);
        matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(j));
        if (!entity.isTouchingWater()) {
            matrixStack.translate(0.1F, 0.1F, -0.1F);
            matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(90.0F));
        }
    }
}