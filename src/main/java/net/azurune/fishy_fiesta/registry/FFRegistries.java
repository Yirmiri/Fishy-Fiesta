package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.entities.fish.goldfish.GoldfishEntity;
import net.azurune.fishy_fiesta.entities.fish.june_sucker.JuneSuckerEntity;
import net.azurune.fishy_fiesta.entities.fish.mackerel.MackerelEntity;
import net.azurune.fishy_fiesta.entities.fish.mossfin.MossfinEntity;
import net.azurune.fishy_fiesta.entities.fish.red_snapper.RedSnapperEntity;
import net.azurune.fishy_fiesta.entities.fish.sacabambaspis.SacabambaspisEntity;
import net.azurune.fishy_fiesta.entities.fish.shrimp.ShrimpEntity;
import net.azurune.fishy_fiesta.entities.novajelly.NovajellyEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.attribute.EntityAttributes;

import static net.minecraft.block.ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE;

public class FFRegistries {
    public static void loadMiscRegistries() {
        registerAttributes();
        registerCompostables();
    }

    private static void registerCompostables() {
        ITEM_TO_LEVEL_INCREASE_CHANCE.put(FFItems.CLUMP_OF_MOSS.asItem(), 0.16f); //65 / 4 = 16.5 (4 clump of moss = 1 moss block)
    }

    private static void registerAttributes() {
        FabricDefaultAttributeRegistry.register(FFEntities.MACKEREL, MackerelEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.GOLDFISH, GoldfishEntity.createFishAttributes().add(EntityAttributes.GENERIC_MAX_HEALTH, 6.0F).add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.6F));
        FabricDefaultAttributeRegistry.register(FFEntities.JUNE_SUCKER, JuneSuckerEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.SHRIMP, ShrimpEntity.createFishAttributes().add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, -1.0F));
        FabricDefaultAttributeRegistry.register(FFEntities.SACABAMBASPIS, SacabambaspisEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.RED_SNAPPER, RedSnapperEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.TETRA, SacabambaspisEntity.createFishAttributes().add(EntityAttributes.GENERIC_MAX_HEALTH, 2.0F).add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, -1.0F));
        FabricDefaultAttributeRegistry.register(FFEntities.CROWNFISH, GoldfishEntity.createFishAttributes().add(EntityAttributes.GENERIC_MAX_HEALTH, 6.0F).add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.4F).add(EntityAttributes.GENERIC_ARMOR, 4.0f));
        FabricDefaultAttributeRegistry.register(FFEntities.MOSSFIN, MossfinEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.RAINBOW_TROUT, MossfinEntity.createFishAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.NOVAJELLY, NovajellyEntity.createNovajellyAttributes());
        FabricDefaultAttributeRegistry.register(FFEntities.CARP, MackerelEntity.createFishAttributes());
    }
}
