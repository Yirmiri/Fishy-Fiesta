package net.yirmiri.fishy_fiesta.event;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.BasicItemListing;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.village.VillagerTradesEvent;
import net.neoforged.neoforge.event.village.WandererTradesEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.HandlerThread;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.yirmiri.fishy_fiesta.common.entity.fish.amefish.AmefishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.bass.BassEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.carbonfin.CarbonfinEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.carp.CarpEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.drzeus.DrZeusFish;
import net.yirmiri.fishy_fiesta.common.entity.fish.goldfish.GoldfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.mackerel.MackerelEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.red_snapper.RedSnapperEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.sacabambaspis.SacabambaspisEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.sandfish.SandfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.silver_fish.SilverFishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.tetra.TetraEntity;
import net.yirmiri.fishy_fiesta.common.entity.misc.novajelly.NovajellyEntity;
import net.yirmiri.fishy_fiesta.common.entity.misc.sea_otter.SeaOtterEntity;
import net.yirmiri.fishy_fiesta.common.entity.misc.sea_urchin.SeaUrchinEntity;
import net.yirmiri.fishy_fiesta.common.networking.PineapplePayload;
import net.yirmiri.fishy_fiesta.core.registry.*;

import java.util.List;

public class FFCommonSetupEvents {

    @SubscribeEvent
    public static void commonSetup(final FMLCommonSetupEvent event) {
        // Note block post-reg
        FFRegistries.NoteBlockInst.FF_GUITAR.soundEvent = FFSounds.ILMENITE_NOTE.getDelegate();

        FFRegistries.loadRegistries();
    }

    @SubscribeEvent
    public static void networkingSetup(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar reg = event.registrar("FV1").executesOn(HandlerThread.NETWORK);

        // Sanity
        reg.playToClient(
                PineapplePayload.ID,
                PineapplePayload.CODEC,
                (payload, ctx) -> {
                    ctx.enqueueWork(() -> {
                        FFPayloads.areYouReadyKids(payload, (LocalPlayer)ctx.player());
                    });
                }
        );
    }

    @SubscribeEvent
    public static void registerEntityAttributes(final EntityAttributeCreationEvent event) {
        event.put(FFEntities.MACKEREL.get(), MackerelEntity.createAttributes().build());
        event.put(FFEntities.SACABAMBASPIS.get(), SacabambaspisEntity.createAttributes().build());
        event.put(FFEntities.GOLDFISH.get(), GoldfishEntity.createAttributes().build());
        event.put(FFEntities.TETRA.get(), TetraEntity.createAttributes().build());
        event.put(FFEntities.BASS.get(), BassEntity.createAttributes().build());
        event.put(FFEntities.RED_SNAPPER.get(), RedSnapperEntity.createAttributes().build());
        event.put(FFEntities.CARBONFIN.get(), CarbonfinEntity.createAttributes().build());
        event.put(FFEntities.AMEFISH.get(), AmefishEntity.createAttributes().build());
        event.put(FFEntities.CARP.get(), CarpEntity.createAttributes().build());
        event.put(FFEntities.SANDFISH.get(), SandfishEntity.createAttributes().build());
        event.put(FFEntities.SEA_OTTER.get(), SeaOtterEntity.createAttributes().build());
        event.put(FFEntities.SEA_URCHIN.get(), SeaUrchinEntity.createAttributes().build());
        event.put(FFEntities.NOVAJELLY.get(), NovajellyEntity.createAttributes().build());
        event.put(FFEntities.SILVER_FISH.get(), SilverFishEntity.createAttributes().build());
    }

    @SubscribeEvent
    public static void onRegisterSpawnPlacementsEvent(RegisterSpawnPlacementsEvent event) {
        event.register(FFEntities.NOVAJELLY.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                NovajellyEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.MACKEREL.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                MackerelEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.GOLDFISH.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                GoldfishEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.TETRA.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                TetraEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.BASS.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                BassEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.RED_SNAPPER.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                RedSnapperEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.CARBONFIN.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                CarbonfinEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.AMEFISH.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                AmefishEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.CARP.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                CarpEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.SANDFISH.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                SandfishEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.SILVER_FISH.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                SilverFishEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);
    }
}