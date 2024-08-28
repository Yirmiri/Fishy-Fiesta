package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.entities.fish.goldfish.GoldfishEntity;
import net.azurune.fishy_fiesta.entities.fish.june_sucker.JuneSuckerEntity;
import net.azurune.fishy_fiesta.entities.fish.mackerel.MackerelEntity;
import net.azurune.fishy_fiesta.entities.fish.red_snapper.RedSnapperEntity;
import net.azurune.fishy_fiesta.entities.fish.sacabambaspis.SacabambaspisEntity;
import net.azurune.fishy_fiesta.entities.fish.shrimp.ShrimpEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.attribute.EntityAttributes;

public class FFRegistries {
    public static void loadModMiscs() {
        registerAttributes();
    }

    private static void registerAttributes() {
        FabricDefaultAttributeRegistry.register(FFEntities.MACKEREL, MackerelEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.GOLDFISH, GoldfishEntity.createFishAttributes().add(EntityAttributes.GENERIC_MAX_HEALTH, 6.0F).add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.6F));
        FabricDefaultAttributeRegistry.register(FFEntities.JUNE_SUCKER, JuneSuckerEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.SHRIMP, ShrimpEntity.createFishAttributes().add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, -1.0F));
        FabricDefaultAttributeRegistry.register(FFEntities.SACABAMBASPIS, SacabambaspisEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.RED_SNAPPER, RedSnapperEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.TETRA, SacabambaspisEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.CROWNFISH, GoldfishEntity.createFishAttributes().add(EntityAttributes.GENERIC_MAX_HEALTH, 6.0F).add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.4F).add(EntityAttributes.GENERIC_ARMOR, 4.0f));
    }
}
