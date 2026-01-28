package net.yirmiri.fishy_fiesta.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;

import java.util.concurrent.CompletableFuture;

public class FFDynamicRegistryProvider extends FabricDynamicRegistryProvider {
    public FFDynamicRegistryProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void configure(HolderLookup.Provider provider, Entries entries) {
        var biomeLookup = provider.lookupOrThrow(Registries.BIOME);
    }

    @Override
    public String getName() {
        return "Fishy Fiesta Registry Provider";
    }
}
