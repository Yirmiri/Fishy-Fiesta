package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.azurune.fishy_fiesta.entities.fish.bass.BassEntity;
import net.azurune.fishy_fiesta.entities.fish.carp.CarpEntity;
import net.azurune.fishy_fiesta.entities.fish.cornetfish.CornetfishEntity;
import net.azurune.fishy_fiesta.entities.fish.crownfish.CrownfishEntity;
import net.azurune.fishy_fiesta.entities.fish.hectorfish.HectorfishEntity;
import net.azurune.fishy_fiesta.entities.fish.june_sucker.JuneSuckerEntity;
import net.azurune.fishy_fiesta.entities.fish.koi.KoiEntity;
import net.azurune.fishy_fiesta.entities.fish.mossfin.MossfinEntity;
import net.azurune.fishy_fiesta.entities.fish.oarfish.OarfishEntity;
import net.azurune.fishy_fiesta.entities.fish.parrotfish.ParrotfishEntity;
import net.azurune.fishy_fiesta.entities.fish.rainbow_trout.RainbowTroutEntity;
import net.azurune.fishy_fiesta.entities.fish.silver_fish.SilverFishEntity;
import net.azurune.fishy_fiesta.entities.misc.BrittleBottleEntity;
import net.azurune.fishy_fiesta.entities.fish.goldfish.GoldfishEntity;
import net.azurune.fishy_fiesta.entities.fish.mackerel.MackerelEntity;
import net.azurune.fishy_fiesta.entities.misc.lava_fishing.LavaFishingBobberEntity;
import net.azurune.fishy_fiesta.entities.misc.SwordfishEntity;
import net.azurune.fishy_fiesta.entities.fish.red_snapper.RedSnapperEntity;
import net.azurune.fishy_fiesta.entities.fish.sacabambaspis.SacabambaspisEntity;
import net.azurune.fishy_fiesta.entities.fish.shrimp.ShrimpEntity;
import net.azurune.fishy_fiesta.entities.fish.tetra.TetraEntity;
import net.azurune.fishy_fiesta.entities.novajelly.NovajellyEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class FFEntities {

    public static final EntityType<MackerelEntity> MACKEREL = register("mackerel", EntityType.Builder.create(MackerelEntity::new, SpawnGroup.WATER_AMBIENT)
            .maxTrackingRange(4).dimensions(0.5F, 0.3F).build("mackerel"));

    public static final EntityType<GoldfishEntity> GOLDFISH = register("goldfish", EntityType.Builder.create(GoldfishEntity::new, SpawnGroup.WATER_AMBIENT)
            .maxTrackingRange(4).dimensions(1F, 0.8F).build("goldfish"));

    public static final EntityType<JuneSuckerEntity> JUNE_SUCKER = register("june_sucker", EntityType.Builder.create(JuneSuckerEntity::new, SpawnGroup.WATER_AMBIENT)
            .maxTrackingRange(4).dimensions(0.5F, 0.3F).build("june_sucker"));

    public static final EntityType<ShrimpEntity> SHRIMP = register("shrimp", EntityType.Builder.create(ShrimpEntity::new, SpawnGroup.WATER_AMBIENT)
            .maxTrackingRange(10).dimensions(0.4F, 0.2F).build("shrimp"));

    public static final EntityType<SacabambaspisEntity> SACABAMBASPIS = register("sacabambaspis", EntityType.Builder.create(SacabambaspisEntity::new, SpawnGroup.WATER_AMBIENT)
            .maxTrackingRange(4).dimensions(0.5F, 0.3F).build("sacabambaspis"));

    public static final EntityType<TetraEntity> TETRA = register("tetra", EntityType.Builder.create(TetraEntity::new, SpawnGroup.WATER_AMBIENT)
            .maxTrackingRange(4).dimensions(0.3F, 0.2F).build("tetra"));

    public static final EntityType<RedSnapperEntity> RED_SNAPPER = register("red_snapper", EntityType.Builder.create(RedSnapperEntity::new, SpawnGroup.WATER_AMBIENT)
            .maxTrackingRange(4).dimensions(0.5F, 0.4F).build("red_snapper"));

    public static final EntityType<CrownfishEntity> CROWNFISH = register("crownfish", EntityType.Builder.create(CrownfishEntity::new, SpawnGroup.WATER_AMBIENT)
            .maxTrackingRange(4).spawnableFarFromPlayer().dimensions(0.5F, 0.3F).build("crownfish"));

    public static final EntityType<MossfinEntity> MOSSFIN = register("mossfin", EntityType.Builder.create(MossfinEntity::new, SpawnGroup.WATER_AMBIENT)
            .maxTrackingRange(4).dimensions(0.5F, 0.3F).build("mossfin"));

    public static final EntityType<RainbowTroutEntity> RAINBOW_TROUT = register("rainbow_trout", EntityType.Builder.create(RainbowTroutEntity::new, SpawnGroup.WATER_AMBIENT)
            .maxTrackingRange(4).dimensions(0.5F, 0.4F).build("rainbow_trout"));

    public static final EntityType<CarpEntity> CARP = register("carp", EntityType.Builder.create(CarpEntity::new, SpawnGroup.WATER_AMBIENT)
            .maxTrackingRange(4).dimensions(0.5F, 0.4F).build("carp"));

    public static final EntityType<ParrotfishEntity> PARROTFISH = register("parrotfish", EntityType.Builder.create(ParrotfishEntity::new, SpawnGroup.WATER_AMBIENT)
            .maxTrackingRange(4).dimensions(1.0F, 0.7F).build("parrotfish"));

    public static final EntityType<SilverFishEntity> SILVER_FISH = register("silver_fish", EntityType.Builder.create(SilverFishEntity::new, SpawnGroup.UNDERGROUND_WATER_CREATURE)
            .maxTrackingRange(4).dimensions(1.0F, 0.4F).build("silver_fish"));

    public static final EntityType<KoiEntity> KOI = register("koi", EntityType.Builder.create(KoiEntity::new, SpawnGroup.WATER_AMBIENT)
            .maxTrackingRange(4).dimensions(0.5F, 0.3F).build("koi"));

    public static final EntityType<HectorfishEntity> HECTORFISH = register("hectorfish", EntityType.Builder.create(HectorfishEntity::new, SpawnGroup.WATER_AMBIENT)
            .maxTrackingRange(4).dimensions(0.5F, 0.4F).build("hectorfish"));

    public static final EntityType<BassEntity> BASS = register("bass", EntityType.Builder.create(BassEntity::new, SpawnGroup.WATER_AMBIENT)
            .maxTrackingRange(4).dimensions(0.8F, 0.5F).build("bass"));

    public static final EntityType<CornetfishEntity> CORNETFISH = register("cornetfish", EntityType.Builder.create(CornetfishEntity::new, SpawnGroup.WATER_AMBIENT)
            .maxTrackingRange(4).dimensions(0.8F, 0.2F).build("cornetfish"));

    public static final EntityType<OarfishEntity> OARFISH = register("oarfish", EntityType.Builder.create(OarfishEntity::new, SpawnGroup.WATER_AMBIENT)
            .maxTrackingRange(8).dimensions(2.0F, 0.7F).build("oarfish"));

    public static final EntityType<NovajellyEntity> NOVAJELLY = register("novajelly", EntityType.Builder.create(NovajellyEntity::new, SpawnGroup.UNDERGROUND_WATER_CREATURE)
            .maxTrackingRange(16).dimensions(1.0F, 1.0F).build("novajelly"));

    public static final EntityType<BrittleBottleEntity> BRITTLE_BOTTLE = register("brittle_bottle", EntityType.Builder.<BrittleBottleEntity>create(BrittleBottleEntity::new, SpawnGroup.MISC)
            .maxTrackingRange(4).dimensions(0.25F, 0.25F).build("brittle_bottle"));

    public static final EntityType<SwordfishEntity> SWORDFISH = register("swordfish", EntityType.Builder.<SwordfishEntity>create(SwordfishEntity::new, SpawnGroup.MISC)
            .maxTrackingRange(4).dimensions(0.25F, 0.25F).build("swordfish"));

    public static final EntityType<LavaFishingBobberEntity> LAVA_FISHING_BOBBER = register("lava_fishing_bobber", EntityType.Builder.<LavaFishingBobberEntity>create(LavaFishingBobberEntity::new, SpawnGroup.MISC)
            .maxTrackingRange(4).trackingTickInterval(5).dimensions(0.25F, 0.25F).disableSaving().disableSummon().makeFireImmune().build("lava_fishing_bobber"));

    private static <T extends Entity, E extends EntityType<T>> EntityType<T> register(String id, E entity) {
        return Registry.register(Registries.ENTITY_TYPE, Identifier.of(FishyFiesta.MOD_ID, id), entity);
    }

    public static void loadEntities() {
    }
}
