package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.core.registries.BuiltInRegistries;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.advancement.*;

import java.util.function.Supplier;

public class FFAdvancements {
    public static final Supplier<CriterionTrigger<?>> ROE_HATCH = register("roe_hatch", RoeHatchAdvancement::new);
    public static final Supplier<CriterionTrigger<?>> FILL_ILMENITE_BUCKET = register("fill_ilmenite_bucket", FillIlmeniteBucketAdvancement::new);
    public static final Supplier<CriterionTrigger<?>> OPEN_CRATE = register("open_crate", OpenCrateAdvancement::new);
    public static final Supplier<CriterionTrigger<?>> APPLY_HOOK = register("apply_hook", ApplyHookAdvancement::new);
    public static final Supplier<CriterionTrigger<?>> DOUBLE_FISH = register("double_fish", DoubleFishAdvancement::new);
    public static final Supplier<CriterionTrigger<?>> APPLY_MOLD = register("apply_mold", ApplyMoldAdvancement::new);
    public static final Supplier<CriterionTrigger<?>> OPEN_RUSTY_CRATE = register("open_rusty_crate", OpenRustyCrateAdvancement::new);
    public static final Supplier<CriterionTrigger<?>> INTERACT_CLAM = register("interact_clam", InteractClamAdvancement::new);
    public static final Supplier<CriterionTrigger<?>> LAVA_FISHING = register("lava_fishing", LavaFishingAdvancement::new);
    public static final Supplier<CriterionTrigger<?>> ILMENITE_GOLEM = register("ilmenite_golem", IlmeniteGolemAdvancement::new); //todo
    public static final Supplier<CriterionTrigger<?>> FISH_PLAQUE = register("fish_plaque", FishPlaqueAdvancement::new);
    public static final Supplier<CriterionTrigger<?>> DISTURBANCE_RAIL = register("disturbance_rail", DisturbanceRailAdvancement::new);
    public static final Supplier<CriterionTrigger<?>> NOVAJELLY_ARROW = register("novajelly_arrow", NovajellyArrowAdvancement::new); //todo

    public static Supplier<CriterionTrigger<?>> register(String id, Supplier<CriterionTrigger<?>> supplier) {
        return RLServices.REGISTRY.register(BuiltInRegistries.TRIGGER_TYPES, FishyFiesta.MOD_ID, id, supplier);
    }

    public static void load() {
    }
}
