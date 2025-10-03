package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.Services;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.item.Item;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.component.FishingHook;

import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class FFComponents {
    public static final Supplier<DataComponentType<FishingHook>> FISHING_HOOK = register("fishing_hook",
            build -> build.persistent(FishingHook.CODEC).networkSynchronized(FishingHook.STREAM_CODEC).cacheEncoding());

    public static <T> Supplier<DataComponentType<T>> register(String id, UnaryOperator<DataComponentType.Builder<T>> supplier) {
        return Services.REGISTRY.registerComponentType(FishyFiesta.MOD_ID, id, supplier);
    }

    public static void loadComponents() {
    }
}
