package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.core.registries.BuiltInRegistries;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.advancement.*;

import java.util.function.Supplier;

public class FFAdvancements {
    public static final Supplier<CriterionTrigger<?>> ROE_HATCH = RLServices.REGISTRY.register(
            BuiltInRegistries.TRIGGER_TYPES, FishyFiesta.MOD_ID, "roe_hatch", RoeHatchAdvancement::new);

    public static final Supplier<CriterionTrigger<?>> FILL_ILMENITE_BUCKET = RLServices.REGISTRY.register(
            BuiltInRegistries.TRIGGER_TYPES, FishyFiesta.MOD_ID, "fill_ilmenite_bucket", FillIlmeniteBucketAdvancement::new);

    public static final Supplier<CriterionTrigger<?>> OPEN_CRATE = RLServices.REGISTRY.register(
            BuiltInRegistries.TRIGGER_TYPES, FishyFiesta.MOD_ID, "open_crate", OpenCrateAdvancement::new);

    public static final Supplier<CriterionTrigger<?>> APPLY_HOOK = RLServices.REGISTRY.register(
            BuiltInRegistries.TRIGGER_TYPES, FishyFiesta.MOD_ID, "apply_hook", ApplyHookAdvancement::new);

    public static final Supplier<CriterionTrigger<?>> DOUBLE_FISH = RLServices.REGISTRY.register(
            BuiltInRegistries.TRIGGER_TYPES, FishyFiesta.MOD_ID, "double_fish", DoubleFishAdvancement::new);

    public static final Supplier<CriterionTrigger<?>> APPLY_MOLD = RLServices.REGISTRY.register(
            BuiltInRegistries.TRIGGER_TYPES, FishyFiesta.MOD_ID, "apply_mold", ApplyMoldAdvancement::new);

    public static void load() {
    }
}
