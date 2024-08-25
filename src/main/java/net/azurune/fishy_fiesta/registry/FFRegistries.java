package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.entities.mackerel.MackerelEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.attribute.EntityAttributes;

public class FFRegistries {
    public static void loadModMiscs() {
        registerAttributes();
    }

    private static void registerAttributes() {
        FabricDefaultAttributeRegistry.register(FFEntities.MACKEREL, MackerelEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.GOLDFISH, MackerelEntity.createFishAttributes().add(EntityAttributes.GENERIC_MAX_HEALTH, 6.0).add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.6f));
        FabricDefaultAttributeRegistry.register(FFEntities.JUNE_SUCKER, MackerelEntity.createFishAttributes());
    }
}
