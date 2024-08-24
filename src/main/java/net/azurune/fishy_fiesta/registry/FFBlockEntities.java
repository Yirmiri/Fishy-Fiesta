package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.block.entity.PearlLanternBlockEntity;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

@SuppressWarnings("deprecated")
public class FFBlockEntities {
    public static final BlockEntityType<PearlLanternBlockEntity> PEARL_LANTERN = Registry.register(Registries.BLOCK_ENTITY_TYPE,
            Identifier.of(FishyFiesta.MOD_ID, "pearl_lantern"), FabricBlockEntityTypeBuilder.create(PearlLanternBlockEntity::new,
                    FFBlocks.SILVER_PEARL_LANTERN, FFBlocks.MURKY_PEARL_LANTERN, FFBlocks.ROSE_PEARL_LANTERN
            ).build());

    public static void loadBlockEntities() {
    }
}
