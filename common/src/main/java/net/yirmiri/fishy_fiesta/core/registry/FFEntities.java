package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.entity.fish.amefish.AmefishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.bass.BassEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.bluegill.BluegillEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.carbonfin.CarbonfinEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.carp.CarpEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.crownfish.CrownfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.cumulonimbass.CumulonimbassEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.drzeus.DrZeusFish;
import net.yirmiri.fishy_fiesta.common.entity.fish.fur_bearing_trout.FurBearingTroutEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.goldfish.GoldfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.herring.HerringEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.mackerel.MackerelEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.magmafin.MagmafinEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.oarfish.OarfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.parrotfish.ParrotfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.rainbow_trout.RainbowTroutEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.razorback.RazorbackEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.red_herring.RedHerringEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.red_snapper.RedSnapperEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.sacabambaspis.SacabambaspisEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.sandfish.SandfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.silver_fish.SilverFishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.slimefish.SlimefishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.stratuspawn.StratuspawnEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.swordfish.SwordfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.tetra.TetraEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.tilapia.TilapiaEntity;
import net.yirmiri.fishy_fiesta.common.entity.misc.ilmenite_arrow.IlmeniteArrowEntity;
import net.yirmiri.fishy_fiesta.common.entity.misc.novajelly.NovajellyEntity;
import net.yirmiri.fishy_fiesta.common.entity.misc.novajelly_arrow.NovajellyArrowEntity;
import net.yirmiri.fishy_fiesta.common.entity.misc.pineapple.PineappleEntity;
import net.yirmiri.fishy_fiesta.common.entity.misc.sea_otter.SeaOtterEntity;
import net.yirmiri.fishy_fiesta.common.entity.misc.sea_urchin.SeaUrchinEntity;

import java.util.function.Supplier;

public class FFEntities {
    //MISC
    public static final Supplier<EntityType<SeaOtterEntity>> SEA_OTTER = register("sea_otter", () -> EntityType.Builder.of(SeaOtterEntity::new,
            MobCategory.WATER_CREATURE).sized(0.9F, 0.6F).build(FishyFiesta.MOD_ID + ":" + "sea_otter"));

    public static final Supplier<EntityType<SeaUrchinEntity>> SEA_URCHIN = register("sea_urchin", () -> EntityType.Builder.of(SeaUrchinEntity::new,
            MobCategory.WATER_CREATURE).sized(0.5F, 0.5F).build(FishyFiesta.MOD_ID + ":" + "sea_urchin"));

    public static final Supplier<EntityType<PineappleEntity>> PINEAPPLE = register("pineapple", () -> EntityType.Builder.<PineappleEntity>of(PineappleEntity::new,
            MobCategory.MISC).sized(0.8F, 0.8F).build(FishyFiesta.MOD_ID + ":" + "pineapple"));

    public static final Supplier<EntityType<NovajellyEntity>> NOVAJELLY = register("novajelly", () -> EntityType.Builder.of(NovajellyEntity::new,
            MobCategory.UNDERGROUND_WATER_CREATURE).sized(1.0F, 1.0F).canSpawnFarFromPlayer().clientTrackingRange(16)
            .build(FishyFiesta.MOD_ID + ":" + "novajelly"));

    public static final Supplier<EntityType<NovajellyArrowEntity>> NOVAJELLY_ARROW = register("novajelly_arrow", () ->
            EntityType.Builder.<NovajellyArrowEntity>of(NovajellyArrowEntity::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20).build(FishyFiesta.MOD_ID + ":" + "novajelly_arrow"));

    public static final Supplier<EntityType<IlmeniteArrowEntity>> ILMENITE_ARROW = register("ilmenite_arrow", () ->
            EntityType.Builder.<IlmeniteArrowEntity>of(IlmeniteArrowEntity::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20).build(FishyFiesta.MOD_ID + ":" + "ilmenite_arrow"));

    //FISH
    public static final Supplier<EntityType<MackerelEntity>> MACKEREL = register("mackerel", () -> EntityType.Builder.of(MackerelEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.5F, 0.3F).build(FishyFiesta.MOD_ID + ":" + "mackerel"));

    public static final Supplier<EntityType<SacabambaspisEntity>> SACABAMBASPIS = register("sacabambaspis", () -> EntityType.Builder.of(SacabambaspisEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.6F, 0.3F).build(FishyFiesta.MOD_ID + ":" + "sacabambaspis"));

    public static final Supplier<EntityType<GoldfishEntity>> GOLDFISH = register("goldfish", () -> EntityType.Builder.of(GoldfishEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(1.0F, 0.8F).build(FishyFiesta.MOD_ID + ":" + "goldfish"));

    public static final Supplier<EntityType<TetraEntity>> TETRA = register("tetra", () -> EntityType.Builder.of(TetraEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.3F, 0.2F).build(FishyFiesta.MOD_ID + ":" + "tetra"));

    public static final Supplier<EntityType<BassEntity>> BASS = register("bass", () -> EntityType.Builder.of(BassEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.8F, 0.5F).build(FishyFiesta.MOD_ID + ":" + "bass"));

    public static final Supplier<EntityType<RedSnapperEntity>> RED_SNAPPER = register("red_snapper", () -> EntityType.Builder.of(RedSnapperEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.5F, 0.5F).build(FishyFiesta.MOD_ID + ":" + "red_snapper"));

    public static final Supplier<EntityType<CarbonfinEntity>> CARBONFIN = register("carbonfin", () -> EntityType.Builder.of(CarbonfinEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.4F, 0.3F).build(FishyFiesta.MOD_ID + ":" + "carbonfin"));

    public static final Supplier<EntityType<AmefishEntity>> AMEFISH = register("amefish", () -> EntityType.Builder.of(AmefishEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.55F, 0.35F).build(FishyFiesta.MOD_ID + ":" + "amefish"));

    public static final Supplier<EntityType<CarpEntity>> CARP = register("carp", () -> EntityType.Builder.of(CarpEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.7F, 0.5F).build(FishyFiesta.MOD_ID + ":" + "carp"));

    public static final Supplier<EntityType<SandfishEntity>> SANDFISH = register("sandfish", () -> EntityType.Builder.of(SandfishEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.65F, 0.4F).build(FishyFiesta.MOD_ID + ":" + "sandfish"));

    //public static final Supplier<EntityType<DrZeusFish>> DRZEUS = register("drzeus", () -> EntityType.Builder.of(DrZeusFish::new,
            //MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.65F, 0.4F).build(FishyFiesta.MOD_ID + ":" + "drzeus"));

    public static final Supplier<EntityType<SilverFishEntity>> SILVER_FISH = register("silver_fish", () -> EntityType.Builder.of(SilverFishEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.6F, 0.4F).build(FishyFiesta.MOD_ID + ":" + "silver_fish"));

    public static final Supplier<EntityType<TilapiaEntity>> TILAPIA = register("tilapia", () -> EntityType.Builder.of(TilapiaEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.5F, 0.5F).build(FishyFiesta.MOD_ID + ":" + "tilapia"));

    public static final Supplier<EntityType<RainbowTroutEntity>> RAINBOW_TROUT = register("rainbow_trout", () -> EntityType.Builder.of(RainbowTroutEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.6F, 0.4F).build(FishyFiesta.MOD_ID + ":" + "rainbow_trout"));

    public static final Supplier<EntityType<ParrotfishEntity>> PARROTFISH = register("parrotfish", () -> EntityType.Builder.of(ParrotfishEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.6F, 0.5F).build(FishyFiesta.MOD_ID + ":" + "parrotfish"));

    public static final Supplier<EntityType<BluegillEntity>> BLUEGILL = register("bluegill", () -> EntityType.Builder.of(BluegillEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.5F, 0.4F).build(FishyFiesta.MOD_ID + ":" + "bluegill"));

    public static final Supplier<EntityType<CrownfishEntity>> CROWNFISH = register("crownfish", () -> EntityType.Builder.of(CrownfishEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.4F, 0.3F).build(FishyFiesta.MOD_ID + ":" + "crownfish"));

    public static final Supplier<EntityType<RazorbackEntity>> RAZORBACK = register("razorback", () -> EntityType.Builder.of(RazorbackEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.6F, 0.4F).build(FishyFiesta.MOD_ID + ":" + "razorback"));

    public static final Supplier<EntityType<OarfishEntity>> OARFISH = register("oarfish", () -> EntityType.Builder.of(OarfishEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(2.0F, 0.7F).build(FishyFiesta.MOD_ID + ":" + "oarfish"));

    public static final Supplier<EntityType<MagmafinEntity>> MAGMAFIN = register("magmafin", () -> EntityType.Builder.of(MagmafinEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.75F, 0.45F).build(FishyFiesta.MOD_ID + ":" + "magmafin"));

    public static final Supplier<EntityType<SlimefishEntity>> SLIMEFISH = register("slimefish", () -> EntityType.Builder.of(SlimefishEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.65F, 0.4F).build(FishyFiesta.MOD_ID + ":" + "slimefish"));

    public static final Supplier<EntityType<CumulonimbassEntity>> CUMULONIMBASS = register("cumulonimbass", () -> EntityType.Builder.of(CumulonimbassEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.7F, 0.6F).build(FishyFiesta.MOD_ID + ":" + "cumulonimbass"));

    public static final Supplier<EntityType<StratuspawnEntity>> STRATUSPAWN = register("stratuspawn", () -> EntityType.Builder.of(StratuspawnEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.45F, 0.2F).build(FishyFiesta.MOD_ID + ":" + "stratuspawn"));

    public static final Supplier<EntityType<FurBearingTroutEntity>> FUR_BEARING_TROUT = register("fur_bearing_trout", () -> EntityType.Builder.of(FurBearingTroutEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.6F, 0.3F).build(FishyFiesta.MOD_ID + ":" + "fur_bearing_trout"));

    public static final Supplier<EntityType<SwordfishEntity>> SWORDFISH = register("swordfish", () -> EntityType.Builder.of(SwordfishEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(1.0F, 0.5F).build(FishyFiesta.MOD_ID + ":" + "swordfish"));

    public static final Supplier<EntityType<HerringEntity>> HERRING = register("herring", () -> EntityType.Builder.of(HerringEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.5F, 0.3F).build(FishyFiesta.MOD_ID + ":" + "herring"));

    public static final Supplier<EntityType<RedHerringEntity>> RED_HERRING = register("red_herring", () -> EntityType.Builder.of(RedHerringEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.5F, 0.3F).build(FishyFiesta.MOD_ID + ":" + "red_herring"));

    private static <T extends EntityType<?>> Supplier<T> register(String id, Supplier<T> supplier) {
        return RLServices.REGISTRY.registerEntityType(FishyFiesta.MOD_ID, id, supplier);
    }

    public static void load() {
    }
}
