package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.entities.MackerelEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;

public class FFRegistries {
    public static void loadModMiscs() {
        registerAttributes();
    }

    private static void registerAttributes() {
        FabricDefaultAttributeRegistry.register(FFEntities.MACKEREL, MackerelEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.GOLDFISH, MackerelEntity.createFishAttributes());
    }
}
