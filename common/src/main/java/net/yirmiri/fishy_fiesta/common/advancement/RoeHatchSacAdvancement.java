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

public class RoeHatchSacAdvancement extends SimpleCriterionTrigger<RoeHatchSacAdvancement.TriggerInstance> {
    public Codec<TriggerInstance> codec() {
        return RoeHatchSacAdvancement.TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, (triggerInstance) -> true);
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player) implements SimpleInstance {
        public static final Codec<RoeHatchSacAdvancement.TriggerInstance> CODEC = RecordCodecBuilder.create((instance) ->
                instance.group(EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player")
                        .forGetter(RoeHatchSacAdvancement.TriggerInstance::player)).apply(instance, RoeHatchSacAdvancement.TriggerInstance::new));

        public static Criterion<TriggerInstance> trigger() {
            return ((RoeHatchSacAdvancement) FFAdvancements.ROE_HATCH_SAC.get())
                    .createCriterion(new RoeHatchSacAdvancement.TriggerInstance(Optional.empty()));
        }
    }
}