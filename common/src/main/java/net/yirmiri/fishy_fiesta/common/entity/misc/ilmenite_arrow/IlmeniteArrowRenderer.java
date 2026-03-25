package net.yirmiri.fishy_fiesta.common.entity.misc.ilmenite_arrow;

import net.azurune.runiclib.RunicLib;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.yirmiri.fishy_fiesta.FishyFiesta;

public class IlmeniteArrowRenderer extends ArrowRenderer<IlmeniteArrowEntity> {
    public static final ResourceLocation TEXTURE = RunicLib.customid(FishyFiesta.MOD_ID, "textures/entity/ilmenite_arrow.png");

    public IlmeniteArrowRenderer(EntityRendererProvider.Context ctx) {
        super(ctx);
    }

    @Override
    public ResourceLocation getTextureLocation(IlmeniteArrowEntity arrow) {
        return TEXTURE;
    }
}