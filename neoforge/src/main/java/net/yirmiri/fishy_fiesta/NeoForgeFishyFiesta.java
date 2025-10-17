package net.yirmiri.fishy_fiesta;

import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.yirmiri.fishy_fiesta.common.entity.fish.goldfish.GoldfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.mackerel.MackerelEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.sacabambaspis.SacabambaspisEntity;
import net.yirmiri.fishy_fiesta.core.init.FFBiomePlacements;
import net.yirmiri.fishy_fiesta.core.registry.FFBlockEntities;
import net.yirmiri.fishy_fiesta.core.registry.FFEntities;

@Mod(FishyFiesta.MOD_ID)
public class NeoForgeFishyFiesta {

    public NeoForgeFishyFiesta(IEventBus eventBus) {
        FishyFiesta.init();
    }

    @SubscribeEvent
    public void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(FFBlockEntities::loadBlockEntities);
        event.enqueueWork(FFBiomePlacements::loadBiomePlacements);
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