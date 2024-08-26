package net.azurune.fishy_fiesta.datagen;

import net.azurune.fishy_fiesta.registry.FFEnchantments;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.data.server.tag.EnchantmentTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.EnchantmentTags;

import java.util.concurrent.CompletableFuture;

public class FFEnchantmentTagProvider extends EnchantmentTagProvider {
    public FFEnchantmentTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> future) {
        super(output, future);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {
        appendTreasure();
    }

    public void appendTreasure() {
        getOrCreateTagBuilder(EnchantmentTags.TREASURE)
                .add(FFEnchantments.CRATE_CATCHER)
        ;
    }
}
