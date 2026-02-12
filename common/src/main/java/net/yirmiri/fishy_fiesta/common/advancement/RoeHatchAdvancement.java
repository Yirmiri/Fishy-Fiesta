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

public class RoeHatchAdvancement extends SimpleCriterionTrigger<RoeHatchAdvancement.TriggerInstance> {
    public Codec<TriggerInstance> codec() {
        return RoeHatchAdvancement.TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, (triggerInstance) -> true);
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player) implements SimpleInstance {
        public static final Codec<RoeHatchAdvancement.TriggerInstance> CODEC = RecordCodecBuilder.create((instance) ->
                instance.group(EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player")
                        .forGetter(RoeHatchAdvancement.TriggerInstance::player)).apply(instance, RoeHatchAdvancement.TriggerInstance::new));

        public static Criterion<TriggerInstance> trigger() {
            return ((RoeHatchAdvancement) FFAdvancements.ROE_HATCH.get())
                    .createCriterion(new RoeHatchAdvancement.TriggerInstance(Optional.empty()));
        }
    }
}