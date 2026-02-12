package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.core.registries.BuiltInRegistries;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.advancement.FillIlmeniteBucketAdvancement;
import net.yirmiri.fishy_fiesta.common.advancement.OpenCrateAdvancement;
import net.yirmiri.fishy_fiesta.common.advancement.RoeHatchAdvancement;
import net.yirmiri.fishy_fiesta.common.advancement.RoeHatchSacAdvancement;

import java.util.function.Supplier;

public class FFAdvancements {
    public static final Supplier<CriterionTrigger<?>> ROE_HATCH = RLServices.REGISTRY.register(
            BuiltInRegistries.TRIGGER_TYPES, FishyFiesta.MOD_ID, "roe_hatch", RoeHatchAdvancement::new);

    public static final Supplier<CriterionTrigger<?>> FILL_ILMENITE_BUCKET = RLServices.REGISTRY.register(
            BuiltInRegistries.TRIGGER_TYPES, FishyFiesta.MOD_ID, "fill_ilmenite_bucket", FillIlmeniteBucketAdvancement::new);

    public static final Supplier<CriterionTrigger<?>> OPEN_CRATE = RLServices.REGISTRY.register(
            BuiltInRegistries.TRIGGER_TYPES, FishyFiesta.MOD_ID, "open_crate", OpenCrateAdvancement::new);

    public static final Supplier<CriterionTrigger<?>> ROE_HATCH_SAC = RLServices.REGISTRY.register(
            BuiltInRegistries.TRIGGER_TYPES, FishyFiesta.MOD_ID, "roe_hatch_sac", RoeHatchSacAdvancement::new);

    public static void load() {
    }
}
