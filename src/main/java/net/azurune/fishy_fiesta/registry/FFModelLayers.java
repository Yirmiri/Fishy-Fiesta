package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.util.Identifier;

public class FFModelLayers {
    public static final EntityModelLayer LAYER = new EntityModelLayer(Identifier.of(FishyFiesta.MOD_ID, "mackerel"), "main");

    public static void registerModelLayers() {
    }
}
