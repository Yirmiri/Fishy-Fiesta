package net.yirmiri.fishy_fiesta.common.entity.misc.novajelly;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.model.EntityModel;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import java.util.List;

public class NovajellyFeatureRenderer<T extends NovajellyEntity, M extends NovajellyModel<T>> extends RenderLayer<T, M> {
    private final ResourceLocation texture;
    private final NovajellyFeatureRenderer.AnimationAngleAdjuster<T> animationAngleAdjuster;
    private final NovajellyFeatureRenderer.ModelPartVisibility<T, M> modelPartVisibility;

    public NovajellyFeatureRenderer(RenderLayerParent<T, M> context, ResourceLocation texture, NovajellyFeatureRenderer.AnimationAngleAdjuster<T> animationAngleAdjuster, NovajellyFeatureRenderer.ModelPartVisibility<T, M> modelPartVisibility) {
        super(context);
        this.texture = texture;
        this.animationAngleAdjuster = animationAngleAdjuster;
        this.modelPartVisibility = modelPartVisibility;
    }

    @Override
    public void render(PoseStack matrixStack, MultiBufferSource buffer, int i, T entity, float f, float g, float h, float j, float k, float l) {
        if (!entity.isInvisible()) {
            this.updateModelPartVisibility();
            VertexConsumer vertexConsumer = buffer.getBuffer(RenderType.beaconBeam(this.texture, true));
            int light = (int)Mth.clamp(Mth.lerp(1.0F - (float)entity.getDarkTicksRemaining() / 10.0F, 0.0F, 255.0F), 0.0F, 255.0F);
            int n = (light << 24) | 0xFFFFFF;
            this.getParentModel().renderToBuffer(matrixStack, vertexConsumer, i, LivingEntityRenderer.getOverlayCoords(entity, 0.0F), n);
            this.unhideAllModelParts();
        }
    }

    private void updateModelPartVisibility() {
        List<ModelPart> list = this.modelPartVisibility.getPartsToDraw(this.getParentModel());
        this.getParentModel().root().getAllParts().forEach(part -> part.visible = false);
        list.forEach(part -> part.visible = true);
    }

    private void unhideAllModelParts() {
        this.getParentModel().root().getAllParts().forEach(part -> part.visible = true);
    }

    public interface AnimationAngleAdjuster<T extends NovajellyEntity> {
        float apply(T entity, float tickDelta, float animationProgress);
    }

    public interface ModelPartVisibility<T extends NovajellyEntity, M extends EntityModel<T>> {
        List<ModelPart> getPartsToDraw(M model);
    }
}