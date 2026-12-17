package net.yirmiri.fishy_fiesta.datagen.tag;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.EntityTypeTags;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFEntities;

import java.util.concurrent.CompletableFuture;

public class FFEntityTypeTagProvider extends FabricTagProvider.EntityTypeTagProvider {
    public FFEntityTypeTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        appendAquatic();
        appendFishyFiestaFishes();
        appendAxolotlHuntTargets();
        appendNotScaryForPufferfish();
        appendArrows();
        appendFrogFood();
    }

    private void appendFishyFiestaFishes() {
        getOrCreateTagBuilder(FFTags.EntityTypeT.FISHY_FIESTA_FISHES)
                .add(FFEntities.MACKEREL.get())
                .add(FFEntities.SACABAMBASPIS.get())
                .add(FFEntities.GOLDFISH.get())
                .add(FFEntities.TETRA.get())
                .add(FFEntities.BASS.get())
                .add(FFEntities.RED_SNAPPER.get())
                .add(FFEntities.CARBONFIN.get())
                .add(FFEntities.AMEFISH.get())
                .add(FFEntities.CARP.get())
                .add(FFEntities.SANDFISH.get())
                .add(FFEntities.SILVER_FISH.get())
                .add(FFEntities.MAGMAFIN.get())
                .add(FFEntities.SLIMEFISH.get())
                .add(FFEntities.CUMULONIMBASS.get())
                .add(FFEntities.STRATUSPAWN.get())
                .add(FFEntities.FUR_BEARING_TROUT.get())
                .add(FFEntities.SWORDFISH.get())
                .add(FFEntities.RAINBOW_TROUT.get())
                .add(FFEntities.PARROTFISH.get())
                .add(FFEntities.BLUEGILL.get())
                .add(FFEntities.CROWNFISH.get())
                .add(FFEntities.RAZORBACK.get())
                .add(FFEntities.OARFISH.get())
        ;
    }

    private void appendAquatic() {
        getOrCreateTagBuilder(EntityTypeTags.AQUATIC)
                .addTag(FFTags.EntityTypeT.FISHY_FIESTA_FISHES)
                .add(FFEntities.SEA_OTTER.get())
                .add(FFEntities.SEA_URCHIN.get())
                .add(FFEntities.NOVAJELLY.get())
        ;
    }

    private void appendAxolotlHuntTargets() {
        getOrCreateTagBuilder(EntityTypeTags.AXOLOTL_HUNT_TARGETS)
                .addTag(FFTags.EntityTypeT.FISHY_FIESTA_FISHES)
        ;
    }

    private void appendNotScaryForPufferfish() {
        getOrCreateTagBuilder(EntityTypeTags.NOT_SCARY_FOR_PUFFERFISH)
                .add(FFEntities.SEA_OTTER.get())
                .add(FFEntities.SEA_URCHIN.get())
        ;
    }

    private void appendArrows() {
        getOrCreateTagBuilder(EntityTypeTags.ARROWS)
                .add(FFEntities.NOVAJELLY_ARROW.get())
        ;
    }

    private void appendFrogFood() {
        getOrCreateTagBuilder(EntityTypeTags.FROG_FOOD)
                .add(FFEntities.MAGMAFIN.get())
                .add(FFEntities.SLIMEFISH.get())
        ;
    }
}
