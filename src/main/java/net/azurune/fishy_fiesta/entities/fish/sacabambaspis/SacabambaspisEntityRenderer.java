package net.azurune.fishy_fiesta.entities.fish.sacabambaspis;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.FishyFiestaClient;
import net.azurune.fishy_fiesta.entities.fish.defaults.DirectionalSwimmerRenderer;
import net.azurune.fishy_fiesta.registry.FFModelLayers;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class SacabambaspisEntityRenderer extends DirectionalSwimmerRenderer<SacabambaspisEntity, SacabambaspisEntityModel<SacabambaspisEntity>> {
    private static final Identifier TEXTURE = Identifier.of(FishyFiesta.MOD_ID, "textures/entity/fish/sacabambaspis.png");
    private static final Identifier EVIL_TEXTURE = Identifier.of(FishyFiesta.MOD_ID, "textures/entity/fish/sacabambaspis_layer0.png");

    public SacabambaspisEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new SacabambaspisEntityModel<>(context.getPart(FFModelLayers.SACABAMBASPIS)), 0.3F);
    }

    @Override
    public Identifier getTexture(SacabambaspisEntity entity) {
        if (FishyFiestaClient.EVILbool) {
            return EVIL_TEXTURE;
        }

        return TEXTURE;
    }
}