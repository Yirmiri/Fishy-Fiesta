package net.yirmiri.fishy_fiesta.common.entity.misc.novajelly_arrow;

import net.azurune.runiclib.RunicLib;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.yirmiri.fishy_fiesta.FishyFiesta;

public class NovajellyArrowRenderer extends ArrowRenderer<NovajellyArrowEntity> {
    public static final ResourceLocation TEXTURE = RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/novajelly_arrow.png");

    public NovajellyArrowRenderer(EntityRendererProvider.Context ctx) {
        super(ctx);
    }

    @Override
    public ResourceLocation getTextureLocation(NovajellyArrowEntity arrow) {
        return TEXTURE;
    }
}