package net.azurune.fishy_fiesta.datagen;

import net.azurune.fishy_fiesta.registry.FFEntities;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.EntityTypeTags;

import java.util.concurrent.CompletableFuture;

public class FFEntityTagProvider extends FabricTagProvider.EntityTypeTagProvider {
    public FFEntityTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> future) {
        super(output, future);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {
        appendAquatic();
        appendAxolotlHuntTargets();
        appendImpactProjectile();
        appendFallDamageImmune();
    }

    public void appendAquatic() {
        getOrCreateTagBuilder(EntityTypeTags.AQUATIC)
                .add(FFEntities.MACKEREL)
                .add(FFEntities.GOLDFISH)
                .add(FFEntities.JUNE_SUCKER)
                .add(FFEntities.SACABAMBASPIS)
                .add(FFEntities.SHRIMP)
                .add(FFEntities.TETRA)
                .add(FFEntities.RED_SNAPPER)
                .add(FFEntities.CROWNFISH)
                .add(FFEntities.MOSSFIN)
                .add(FFEntities.RAINBOW_TROUT)
        ;
    }

    public void appendAxolotlHuntTargets() {
        getOrCreateTagBuilder(EntityTypeTags.AXOLOTL_HUNT_TARGETS)
                .add(FFEntities.MACKEREL)
                .add(FFEntities.GOLDFISH)
                .add(FFEntities.JUNE_SUCKER)
                .add(FFEntities.SACABAMBASPIS)
                .add(FFEntities.SHRIMP)
                .add(FFEntities.TETRA)
                .add(FFEntities.RED_SNAPPER)
                .add(FFEntities.CROWNFISH)
                .add(FFEntities.MOSSFIN)
                .add(FFEntities.RAINBOW_TROUT)
        ;
    }

    public void appendFallDamageImmune() {
        getOrCreateTagBuilder(EntityTypeTags.FALL_DAMAGE_IMMUNE)
                .add(FFEntities.MOSSFIN)
        ;
    }

    public void appendImpactProjectile() {
        getOrCreateTagBuilder(EntityTypeTags.IMPACT_PROJECTILES)
                .add(FFEntities.EMPTY_BOTTLE)
                .add(FFEntities.SWORDFISH)
        ;
    }
}
