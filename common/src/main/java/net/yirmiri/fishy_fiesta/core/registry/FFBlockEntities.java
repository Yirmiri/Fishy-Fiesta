package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.block.entity.fish_plaque.FishPlaqueBlockEntity;
import net.yirmiri.fishy_fiesta.common.block.entity.PearlLanternBlockEntity;
import net.yirmiri.fishy_fiesta.common.block.entity.valve.ValveBlockEntity;

import java.util.function.Supplier;

public class FFBlockEntities {
    public static final Supplier<BlockEntityType<PearlLanternBlockEntity>> PEARL_LANTERN = RLServices.REGISTRY.registerBlockEntityType(
            FishyFiesta.MOD_ID, "pearl_lantern", () -> RLServices.REGISTRY.createBlockEntity(PearlLanternBlockEntity::new,
                    FFBlocks.SILVER_PEARL_LANTERN.get(), FFBlocks.MURKY_PEARL_LANTERN.get(), FFBlocks.ROSE_PEARL_LANTERN.get()));

    public static final Supplier<BlockEntityType<ValveBlockEntity>> VALVE = RLServices.REGISTRY.registerBlockEntityType(
            FishyFiesta.MOD_ID, "valve", () -> RLServices.REGISTRY.createBlockEntity(ValveBlockEntity::new, FFBlocks.VALVE.get()));

    public static final Supplier<BlockEntityType<FishPlaqueBlockEntity>> FISH_PLAQUE = RLServices.REGISTRY.registerBlockEntityType(
            FishyFiesta.MOD_ID, "fish_plaque", () -> RLServices.REGISTRY.createBlockEntity(FishPlaqueBlockEntity::new, FFBlocks.FISH_PLAQUE.get()));

    public static void load() {
    }
}
