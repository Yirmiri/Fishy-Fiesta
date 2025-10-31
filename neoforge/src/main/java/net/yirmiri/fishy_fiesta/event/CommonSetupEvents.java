package net.yirmiri.fishy_fiesta.event;

import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.entity.fish.goldfish.GoldfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.mackerel.MackerelEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.sacabambaspis.SacabambaspisEntity;
import net.yirmiri.fishy_fiesta.core.registry.FFEntities;
import net.yirmiri.fishy_fiesta.core.registry.FFRegistries;

public class CommonSetupEvents {

    @SubscribeEvent
    public static void commonSetup(final FMLCommonSetupEvent event) {
        FFRegistries.loadRegistries();
        FishyFiesta.loadBiomePlacements();
        FishyFiesta.loadSurfaceRules();
    }

    @SubscribeEvent
    public static void registerEntityAttributes(final EntityAttributeCreationEvent event) {
        event.put(FFEntities.MACKEREL.get(), MackerelEntity.createAttributes().build());
        event.put(FFEntities.SACABAMBASPIS.get(), SacabambaspisEntity.createAttributes().build());
        event.put(FFEntities.GOLDFISH.get(), GoldfishEntity.createAttributes().build());
    }

    @SubscribeEvent
    public static void onRegisterSpawnPlacementsEvent(RegisterSpawnPlacementsEvent event) {
        event.register(FFEntities.MACKEREL.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                MackerelEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.SACABAMBASPIS.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                SacabambaspisEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.GOLDFISH.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                GoldfishEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);
    }
}
