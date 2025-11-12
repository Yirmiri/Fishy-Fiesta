package net.yirmiri.fishy_fiesta.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

import java.util.concurrent.CompletableFuture;

public class FFItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public FFItemTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> future) {
        super(output, future);
    }

    @Override
    protected void addTags(HolderLookup.Provider arg) {
        appendFishingHooks();
        appendFishes();
        appendTrimMaterials();
        appendTrimTemplates();
        appendWalls();
    }

    private void appendFishingHooks() {
        getOrCreateTagBuilder(FFTags.ItemT.FISHING_HOOKS)
                .add(FFItems.IRON_HOOK.get())
                .add(FFItems.GOLDEN_HOOK.get())
        ;
    }

    private void appendFishes() {
        getOrCreateTagBuilder(ItemTags.FISHES)
                .add(FFItems.MACKEREL.get())
                .add(FFItems.SACABAMBASPIS.get())
                .add(FFItems.GOLDFISH.get())
        ;
    }

    private void appendWalls() {
        getOrCreateTagBuilder(ItemTags.WALLS)
                .add(FFBlocks.RED_MOSSY_COBBLESTONE_WALL.get().asItem())
                .add(FFBlocks.BLUEPETRA_BRICK_WALL.get().asItem())
                .add(FFBlocks.WARM_THERMOSLATE_WALL.get().asItem())
                .add(FFBlocks.COLD_THERMOSLATE_WALL.get().asItem())
                .add(FFBlocks.COLD_THERMOSLATE_BRICK_WALL.get().asItem())
                .add(FFBlocks.POLISHED_BLUEPETRA_WALL.get().asItem())
                .add(FFBlocks.BLUEPETRA_WALL.get().asItem())
                .add(FFBlocks.WARM_THERMOSLATE_BRICK_WALL.get().asItem())
        ;
    }

    private void appendTrimTemplates() {
        getOrCreateTagBuilder(ItemTags.TRIM_TEMPLATES)
                .add(FFItems.WAVE_ARMOR_TRIM_SMITHING_TEMPLATE.get())
        ;
    }

    private void appendTrimMaterials() {
        getOrCreateTagBuilder(ItemTags.TRIM_MATERIALS)
                .add(FFItems.SILVER_PEARL.get())
                .add(FFItems.MURKY_PEARL.get())
                .add(FFItems.ROSE_PEARL.get())
        ;
    }
}
