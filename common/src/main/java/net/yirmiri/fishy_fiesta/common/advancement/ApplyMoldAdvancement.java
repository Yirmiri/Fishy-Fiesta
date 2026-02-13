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

public class ApplyMoldAdvancement extends SimpleCriterionTrigger<ApplyMoldAdvancement.TriggerInstance> {
    public Codec<TriggerInstance> codec() {
        return ApplyMoldAdvancement.TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, (triggerInstance) -> true);
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player) implements SimpleInstance {
        public static final Codec<ApplyMoldAdvancement.TriggerInstance> CODEC = RecordCodecBuilder.create((instance) ->
                instance.group(EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player")
                        .forGetter(ApplyMoldAdvancement.TriggerInstance::player)).apply(instance, ApplyMoldAdvancement.TriggerInstance::new));

        public static Criterion<TriggerInstance> trigger() {
            return ((ApplyMoldAdvancement) FFAdvancements.APPLY_MOLD.get())
                    .createCriterion(new ApplyMoldAdvancement.TriggerInstance(Optional.empty()));
        }
    }
}