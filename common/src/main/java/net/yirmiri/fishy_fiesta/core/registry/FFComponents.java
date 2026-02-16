package net.yirmiri.fishy_fiesta.core.registry;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.util.ExtraCodecs;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.component.HookTypeComponent;
import net.yirmiri.fishy_fiesta.common.component.MoldTypeComponent;
import net.yirmiri.fishy_fiesta.common.component.OxidationComponent;

import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class FFComponents {
    public static final Supplier<DataComponentType<Integer>> USES_LEFT = registerComponent("uses_left", (builder)
            -> builder.persistent(ExtraCodecs.NON_NEGATIVE_INT).networkSynchronized(ByteBufCodecs.VAR_INT));

    public static final Supplier<DataComponentType<HookTypeComponent>> HOOK_TYPE = registerComponent("hook_type", (builder)
            -> builder.persistent(HookTypeComponent.CODEC).networkSynchronized(HookTypeComponent.STREAM_CODEC));

    public static final Supplier<DataComponentType<MoldTypeComponent>> MOLD_TYPE = registerComponent("mold_type", (builder)
            -> builder.persistent(MoldTypeComponent.CODEC).networkSynchronized(MoldTypeComponent.STREAM_CODEC));

    public static final Supplier<DataComponentType<OxidationComponent>> OXIDATION = registerComponent("oxidation", (builder)
            -> builder.persistent(OxidationComponent.CODEC).networkSynchronized(OxidationComponent.STREAM_CODEC));

    private static <T> Supplier<DataComponentType<T>> registerComponent(String id, UnaryOperator<DataComponentType.Builder<T>> builder) {
        return RLServices.REGISTRY.registerComponentType(FishyFiesta.MOD_ID, id, builder);
    }

    public static void load() {
    }
}