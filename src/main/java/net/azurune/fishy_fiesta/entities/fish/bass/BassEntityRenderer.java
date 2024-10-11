package net.azurune.fishy_fiesta.entities.fish.bass;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.entities.fish.defaults.DirectionalSwimmerRenderer;
import net.azurune.fishy_fiesta.registry.FFModelLayers;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class BassEntityRenderer extends DirectionalSwimmerRenderer<BassEntity, BassEntityModel<BassEntity>> {
    private static final Identifier TEXTURE = Identifier.of(FishyFiesta.MOD_ID, "textures/entity/fish/bass.png");

    public BassEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new BassEntityModel<>(context.getPart(FFModelLayers.BASS)), 0.3F);
    }

    @Override
    public Identifier getTexture(BassEntity entity) {
        return TEXTURE;
    }

}