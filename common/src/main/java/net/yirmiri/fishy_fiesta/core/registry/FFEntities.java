package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.entity.fish.goldfish.GoldfishEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.mackerel.MackerelEntity;
import net.yirmiri.fishy_fiesta.common.entity.fish.sacabambaspis.SacabambaspisEntity;

import java.util.function.Supplier;

public class FFEntities {
    //FISH
    public static final Supplier<EntityType<MackerelEntity>> MACKEREL = register("mackerel", () -> EntityType.Builder.of(MackerelEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.5F, 0.3F).build(FishyFiesta.MOD_ID + ":" + "mackerel"));

    public static final Supplier<EntityType<SacabambaspisEntity>> SACABAMBASPIS = register("sacabambaspis", () -> EntityType.Builder.of(SacabambaspisEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(0.5F, 0.3F).build(FishyFiesta.MOD_ID + ":" + "sacabambaspis"));

    public static final Supplier<EntityType<GoldfishEntity>> GOLDFISH = register("goldfish", () -> EntityType.Builder.of(GoldfishEntity::new,
            MobCategory.WATER_AMBIENT).clientTrackingRange(4).sized(1.0F, 0.8F).build(FishyFiesta.MOD_ID + ":" + "goldfish"));

    private static <T extends EntityType<?>> Supplier<T> register(String id, Supplier<T> supplier) {
        return RLServices.REGISTRY.registerEntityType(FishyFiesta.MOD_ID, id, supplier);
    }

    public static void loadEntities() {
    }
}
