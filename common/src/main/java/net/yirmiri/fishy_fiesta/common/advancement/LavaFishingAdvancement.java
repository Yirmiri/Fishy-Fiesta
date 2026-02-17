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

public class LavaFishingAdvancement extends SimpleCriterionTrigger<LavaFishingAdvancement.TriggerInstance> {
    public Codec<TriggerInstance> codec() {
        return LavaFishingAdvancement.TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, (triggerInstance) -> true);
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player) implements SimpleInstance {
        public static final Codec<LavaFishingAdvancement.TriggerInstance> CODEC = RecordCodecBuilder.create((instance) ->
                instance.group(EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player")
                        .forGetter(LavaFishingAdvancement.TriggerInstance::player)).apply(instance, LavaFishingAdvancement.TriggerInstance::new));

        public static Criterion<TriggerInstance> trigger() {
            return ((LavaFishingAdvancement) FFAdvancements.LAVA_FISHING.get())
                    .createCriterion(new LavaFishingAdvancement.TriggerInstance(Optional.empty()));
        }
    }
}