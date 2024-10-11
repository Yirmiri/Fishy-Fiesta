package net.azurune.fishy_fiesta.entities.fish.parrotfish;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.entities.fish.defaults.DirectionalSwimmerRenderer;
import net.azurune.fishy_fiesta.registry.FFModelLayers;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.util.Identifier;

import java.util.Locale;

@Environment(EnvType.CLIENT)
public class ParrotfishEntityRenderer extends DirectionalSwimmerRenderer<ParrotfishEntity, ParrotfishEntityModel<ParrotfishEntity>> {
    private static final Identifier TEXTURE = Identifier.of(FishyFiesta.MOD_ID, "textures/entity/fish/parrotfish.png");
    private static final Identifier PARROT_TEXTURE = Identifier.of(FishyFiesta.MOD_ID, "textures/entity/fish/parrot_fish.png");

    public ParrotfishEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new ParrotfishEntityModel<>(context.getPart(FFModelLayers.PARROTFISH)), 0.6F);
    }

    @Override
    public Identifier getTexture(ParrotfishEntity entity) {
        if (entity.getName().getString().toLowerCase(Locale.ROOT).equals("parrot fish")) {
            return PARROT_TEXTURE;
        }
        return TEXTURE;
    }
}