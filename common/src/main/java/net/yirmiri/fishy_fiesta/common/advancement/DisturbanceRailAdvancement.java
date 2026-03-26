package net.yirmiri.fishy_fiesta.common.advancement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.server.level.ServerPlayer;
import net.yirmiri.fishy_fiesta.core.registry.FFAdvancements;

import java.util.Optional;

public class DisturbanceRailAdvancement extends SimpleCriterionTrigger<DisturbanceRailAdvancement.TriggerInstance> {
    public Codec<TriggerInstance> codec() {
        return DisturbanceRailAdvancement.TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, (triggerInstance) -> true);
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player) implements SimpleInstance {
        public static final Codec<DisturbanceRailAdvancement.TriggerInstance> CODEC = RecordCodecBuilder.create((instance) ->
                instance.group(EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player")
                        .forGetter(DisturbanceRailAdvancement.TriggerInstance::player)).apply(instance, DisturbanceRailAdvancement.TriggerInstance::new));

        public static Criterion<TriggerInstance> trigger() {
            return ((DisturbanceRailAdvancement) FFAdvancements.DISTURBANCE_RAIL.get())
                    .createCriterion(new DisturbanceRailAdvancement.TriggerInstance(Optional.empty()));
        }
    }
}