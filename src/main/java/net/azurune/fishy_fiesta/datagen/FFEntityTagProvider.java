package net.azurune.fishy_fiesta.datagen;

import net.azurune.fishy_fiesta.registry.FFEntities;
import net.azurune.fishy_fiesta.util.FFTags;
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
        appendModFish();
        appendSensitiveToBaneOfArthropods();
        appendShockingImmune();
    }

    public void appendModFish() {
        getOrCreateTagBuilder(FFTags.EntityT.MOD_FISH)
                .add(FFEntities.MACKEREL)
                .add(FFEntities.GOLDFISH)
                .add(FFEntities.JUNE_SUCKER)
                .add(FFEntities.SACABAMBASPIS)
                .add(FFEntities.TETRA)
                .add(FFEntities.RED_SNAPPER)
                .add(FFEntities.CROWNFISH)
                .add(FFEntities.MOSSFIN)
                .add(FFEntities.RAINBOW_TROUT)
                .add(FFEntities.CARP)
                .add(FFEntities.PARROTFISH)
                .add(FFEntities.SILVER_FISH)
                .add(FFEntities.KOI)
                .add(FFEntities.BASS)
                .add(FFEntities.CORNETFISH)
        ;
    }

    public void appendShockingImmune() {
        getOrCreateTagBuilder(FFTags.EntityT.SHOCKING_IMMUNE)
                .add(FFEntities.NOVAJELLY)
        ;
    }

    public void appendSensitiveToBaneOfArthropods() {
        getOrCreateTagBuilder(EntityTypeTags.SENSITIVE_TO_BANE_OF_ARTHROPODS)
                .add(FFEntities.SHRIMP)
        ;
    }

    public void appendAquatic() {
        getOrCreateTagBuilder(EntityTypeTags.AQUATIC)
                .addTag(FFTags.EntityT.MOD_FISH)
                .add(FFEntities.SHRIMP)
                .add(FFEntities.NOVAJELLY)
                .add(FFEntities.HECTORFISH) //not in mod_fish cuz hector is half axolotl which would cause it to be harmed by axos
                .add(FFEntities.OARFISH) //same reason, too big :(
        ;
    }

    public void appendAxolotlHuntTargets() {
        getOrCreateTagBuilder(EntityTypeTags.AXOLOTL_HUNT_TARGETS)
                .addTag(FFTags.EntityT.MOD_FISH)
                .add(FFEntities.SHRIMP)
        ;
    }

    public void appendFallDamageImmune() {
        getOrCreateTagBuilder(EntityTypeTags.FALL_DAMAGE_IMMUNE)
                .add(FFEntities.MOSSFIN)
        ;
    }

    public void appendImpactProjectile() {
        getOrCreateTagBuilder(EntityTypeTags.IMPACT_PROJECTILES)
                .add(FFEntities.BRITTLE_BOTTLE)
                .add(FFEntities.SWORDFISH)
        ;
    }
}
