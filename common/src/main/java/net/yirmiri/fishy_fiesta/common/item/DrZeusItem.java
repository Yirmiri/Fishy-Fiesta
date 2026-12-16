package net.yirmiri.fishy_fiesta.common.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;
import net.yirmiri.fishy_fiesta.core.registry.FFSounds;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class DrZeusItem extends Item {
    static final HashMap<String, Event> registered = new HashMap<>();

    public DrZeusItem(Properties properties) {
        super(properties);
    }

    static void registerEvents() {
        register("boom", ((player, level) -> {
            var lightning = new LightningBolt(EntityType.LIGHTNING_BOLT, level);
            lightning.moveTo(player.position());
            level.addFreshEntity(lightning);
        }));
        //register("mitosis", ((player, level) -> player.addItem(FFItems.DRZEUS.get().getDefaultInstance())));
        register("inspo", ((player, level) -> {
            var random = level.getRandom();
            var pickOptional = BuiltInRegistries.MOB_EFFECT.entrySet().stream()
                            .filter((effect) -> effect.getValue().isBeneficial()
                                    && random.nextFloat() >= 0.9F
                                    && effect.getKey().location().getNamespace().equals("minecraft")
                            ).findFirst();
            var pick = pickOptional.map(Map.Entry::getKey).orElse(null);
            if (pick == null) return;
            var effect = level.registryAccess().lookupOrThrow(Registries.MOB_EFFECT).getOrThrow(pick);
            var afflicted = new MobEffectInstance(effect, 20 * 60);
            player.addEffect(afflicted);
        }));
        register("sleep", ((player, level) -> {
            var bedWorks = level.dimensionType().bedWorks();
            if (!bedWorks) level.explode(
                    null,
                    level.damageSources().badRespawnPointExplosion(player.position()),
                    null,
                    player.position(),
                    5.0F,
                    true,
                    Level.ExplosionInteraction.BLOCK);
            else {
                level.setBlockAndUpdate(player.blockPosition(), Blocks.PURPLE_BED.defaultBlockState());
                player.startSleepInBed(player.blockPosition());
            }
        }));
        register("look", ((player, level) -> {
            if (!(level instanceof ServerLevel serverLevel)) return;
            player.teleportTo(serverLevel, player.getX(), player.getY(), player.getZ(), Set.of(), player.yHeadRot + 180, player.getXRot());
        }));
    }

    static void register(String id, Event event) {
        registered.put(id, event);
    }

    void setupEvent(ItemStack stack, float ticks, String id) {
        var data = stack.get(DataComponents.CUSTOM_DATA);
        // should never happen but eh --Zeus
        if (data == null) return;
        data = data.update((tag) -> {
            tag.putInt("ticks", (int) ticks);
            tag.putString("event", id);
        });
        stack.set(DataComponents.CUSTOM_DATA, data);
    }

    void triggerEvent(String id, Level level, Player player) {
        if (id.isBlank()) return;
        var event = registered.get(id);
        if (event == null) return;
        event.trigger(player, level);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        var itemStack = player.getItemInHand(usedHand);
        if (usedHand.equals(InteractionHand.OFF_HAND)) return InteractionResultHolder.fail(itemStack);
        var rand = level.getRandom().nextFloat();
        var event = FFSounds.MISC.value();
        if (rand <= 0.02F) event = setupTimedEvent(itemStack, level, player);
        else if (rand <= 0.2F) event = FFSounds.RARE.value();
        else if (rand <= 0.5F) event = FFSounds.FUN_FACTS.value();
        level.playSound(null, player.blockPosition(), event, SoundSource.PLAYERS, 1.0F, 1.0F);
        player.getCooldowns().addCooldown(this, 20 * 15);
        return super.use(level, player, usedHand);
    }

    public SoundEvent setupTimedEvent(ItemStack stack, Level level, Player player) {
        var data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return FFSounds.MISC.value();
        var rand = level.getRandom().nextFloat();
        if (rand <= 0.1F) {
            var useAlt = level.getRandom().nextFloat() >= 0.5F;
            var tickCount = useAlt ? 1.6F : 4.3F;
            setupEvent(stack, tickCount * 20, "boom");
            return useAlt ? FFSounds.BOOM_2.value() : FFSounds.BOOM_1.value();
        } else if (rand <= 0.3F) {
            setupEvent(stack, 0.8F * 20, "look");
            return FFSounds.LOOK.value();
        } else if (rand <= 0.5F) {
            setupEvent(stack, 6.0F * 20, "mitosis");
            return FFSounds.MITOSIS.value();
        } else if (rand <= 0.8F) {
            setupEvent(stack, 5.5F * 20, "inspo");
            return FFSounds.INSPO.value();
        } else if (rand <= 1.0F) {
            setupEvent(stack, 12.5F * 20, "sleep");
            return FFSounds.SLEEP.value();
        }
        return FFSounds.MISC.value();
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        var data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return;
        if (!(entity instanceof ServerPlayer player)) return;
        data = data.update((tag) -> {
            if (!tag.contains("ticks")) return;
            var tickCount = tag.getInt("ticks");
            if (tickCount > 0) tickCount--;
            else if (tickCount == 0) {
                tickCount = -1;
                triggerEvent(tag.getString("event"), level, player);
            }
            tag.putInt("ticks", tickCount);
        });
        stack.set(DataComponents.CUSTOM_DATA, data);
    }

    @FunctionalInterface
    public interface Event {
        void trigger(Player player, Level level);
    }

    static {
        registerEvents();
    }
}
