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

public class DoubleFishAdvancement extends SimpleCriterionTrigger<DoubleFishAdvancement.TriggerInstance> {
    public Codec<TriggerInstance> codec() {
        return DoubleFishAdvancement.TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, (triggerInstance) -> true);
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player) implements SimpleInstance {
        public static final Codec<DoubleFishAdvancement.TriggerInstance> CODEC = RecordCodecBuilder.create((instance) ->
                instance.group(EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player")
                        .forGetter(DoubleFishAdvancement.TriggerInstance::player)).apply(instance, DoubleFishAdvancement.TriggerInstance::new));

        public static Criterion<TriggerInstance> trigger() {
            return ((DoubleFishAdvancement) FFAdvancements.DOUBLE_FISH.get())
                    .createCriterion(new DoubleFishAdvancement.TriggerInstance(Optional.empty()));
        }
    }
}