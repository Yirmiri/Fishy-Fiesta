package net.yirmiri.fishy_fiesta.event;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.HandlerThread;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.yirmiri.fishy_fiesta.common.entity.fish.amefish.AmefishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.bass.BassEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.bluegill.BluegillEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.carbonfin.CarbonfinEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.carp.CarpEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.crownfish.CrownfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.cumulonimbass.CumulonimbassEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.fur_bearing_trout.FurBearingTroutEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.goldfish.GoldfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.herring.HerringEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.mackerel.MackerelEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.magmafin.MagmafinEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.oarfish.OarfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.parrotfish.ParrotfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.rainbow_trout.RainbowTroutEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.razorback.RazorbackEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.herring.red_herring.RedHerringEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.red_snapper.RedSnapperEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.sacabambaspis.SacabambaspisEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.sandfish.SandfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.silver_fish.SilverFishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.slimefish.SlimefishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.stratuspawn.StratuspawnEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.swordfish.SwordfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.tetra.TetraEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.tilapia.TilapiaEntity;
import net.yirmiri.fishy_fiesta.common.entity.misc.novajelly.NovajellyEntity;
import net.yirmiri.fishy_fiesta.common.entity.misc.sea_otter.SeaOtterEntity;
import net.yirmiri.fishy_fiesta.common.entity.misc.sea_urchin.SeaUrchinEntity;
import net.yirmiri.fishy_fiesta.common.networking.BottleMessageWritePayload;
import net.yirmiri.fishy_fiesta.common.networking.PineapplePayload;
import net.yirmiri.fishy_fiesta.common.networking.UltrakillReferencePayload;
import net.yirmiri.fishy_fiesta.core.init.FFPayloads;
import net.yirmiri.fishy_fiesta.core.registry.*;

public class FFEvents {

    @SubscribeEvent
    public static void commonSetup(final FMLCommonSetupEvent event) {
        // Note block post-reg
        FFRegistries.NoteBlockInst.FF_GUITAR.soundEvent = FFSounds.ILMENITE_NOTE.getDelegate();

        FFRegistries.loadRegistries();
        FFBiomes.loadSurfaceRules();
    }

    @SubscribeEvent
    public static void networkingSetup(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar reg = event.registrar("FV1").executesOn(HandlerThread.NETWORK);

        // SERVER 2 CLIENT
        reg.playToClient(
                PineapplePayload.ID,
                PineapplePayload.CODEC,
                (payload, ctx) -> {
                    ctx.enqueueWork(() -> {
                        FFPayloads.Client.areYouReadyKids(payload, (LocalPlayer)ctx.player());
                    });
                }
        );

        reg.playToClient(
                UltrakillReferencePayload.ID,
                UltrakillReferencePayload.CODEC,
                (payload, ctx) -> {
                    ctx.enqueueWork(() -> {
                        FFPayloads.Client.sizeOne(payload, (LocalPlayer)ctx.player());
                    });
                }
        );

        // CLIENT 2 SERVER
        reg.playToServer(
                BottleMessageWritePayload.ID,
                BottleMessageWritePayload.CODEC,
                (payload, ctx) -> {
                    ctx.enqueueWork(() -> {
                        FFPayloads.Server.bottleMessageWrite(payload, (ServerPlayer) ctx.player());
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
        event.put(FFEntities.TILAPIA.get(), TilapiaEntity.createAttributes().build());
        event.put(FFEntities.MAGMAFIN.get(), MagmafinEntity.createAttributes().build());
        event.put(FFEntities.SLIMEFISH.get(), SlimefishEntity.createAttributes().build());
        event.put(FFEntities.CUMULONIMBASS.get(), CumulonimbassEntity.createAttributes().build());
        event.put(FFEntities.STRATUSPAWN.get(), StratuspawnEntity.createAttributes().build());
        event.put(FFEntities.FUR_BEARING_TROUT.get(), FurBearingTroutEntity.createAttributes().build());
        event.put(FFEntities.SWORDFISH.get(), SwordfishEntity.createAttributes().build());
        event.put(FFEntities.HERRING.get(), HerringEntity.createAttributes().build());
        event.put(FFEntities.RED_HERRING.get(), RedHerringEntity.createAttributes().build());
        event.put(FFEntities.RAINBOW_TROUT.get(), RainbowTroutEntity.createAttributes().build());
        event.put(FFEntities.PARROTFISH.get(), ParrotfishEntity.createAttributes().build());
        event.put(FFEntities.BLUEGILL.get(), BluegillEntity.createAttributes().build());
        event.put(FFEntities.CROWNFISH.get(), CrownfishEntity.createAttributes().build());
        event.put(FFEntities.RAZORBACK.get(), RazorbackEntity.createAttributes().build());
        event.put(FFEntities.OARFISH.get(), OarfishEntity.createAttributes().build());
    }

    @SubscribeEvent
    public static void onRegisterSpawnPlacementsEvent(RegisterSpawnPlacementsEvent event) {
        event.register(FFEntities.OARFISH.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                OarfishEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.RAZORBACK.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                RazorbackEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.SLIMEFISH.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                SlimefishEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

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

        event.register(FFEntities.TILAPIA.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                TilapiaEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.MAGMAFIN.get(), SpawnPlacementTypes.IN_LAVA, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                MagmafinEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.CUMULONIMBASS.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                CumulonimbassEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.STRATUSPAWN.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                StratuspawnEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.FUR_BEARING_TROUT.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                FurBearingTroutEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.HERRING.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                HerringEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.RAINBOW_TROUT.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                RainbowTroutEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.PARROTFISH.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                ParrotfishEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.BLUEGILL.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                BluegillEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(FFEntities.CROWNFISH.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                CrownfishEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.OR);
    }
}