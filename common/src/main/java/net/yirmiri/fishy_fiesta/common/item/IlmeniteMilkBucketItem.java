package net.yirmiri.fishy_fiesta.common.item;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.stats.Stats;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.animal.goat.Goat;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.yirmiri.fishy_fiesta.core.registry.FFComponents;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;
import org.apache.commons.lang3.math.Fraction;

public class IlmeniteMilkBucketItem extends UseTimeItem {
    private final int barColor;
    public static final int MAX_USES = 8;

    public IlmeniteMilkBucketItem(int barColor, Properties properties) {
        super(64, properties.component(FFComponents.USES_LEFT.get(), 0));
        this.barColor = barColor;
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        int usesLeft = stack.getOrDefault(FFComponents.USES_LEFT.get(), 0);
        return stack.getItem() != FFItems.ILMENITE_BUCKET.get() && usesLeft > 0 && usesLeft < MAX_USES;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return Math.min(1 + Mth.mulAndTruncate(Fraction.getFraction(stack.getOrDefault(FFComponents.USES_LEFT.get(), 0), MAX_USES), 12), 13);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return barColor;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        int usesLeft = stack.getOrDefault(FFComponents.USES_LEFT.get(), 0);

        if (player.isCrouching()) {
            for (LivingEntity entity : level.getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(2.0D))) {
                if (entity instanceof Cow || entity instanceof Goat) {
                    if (usesLeft < MAX_USES) {
                        stack.set(FFComponents.USES_LEFT.get(), usesLeft + 1);
                        player.playSound(SoundEvents.COW_MILK, 1.0F, 1.0F);
                        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
                    }
                    return InteractionResultHolder.pass(stack);
                }
            }
        } else {
            if (usesLeft > 0) {
                return ItemUtils.startUsingInstantly(level, player, hand);
            }
        }
        return InteractionResultHolder.pass(stack);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity living) {
        int usesLeft = stack.getOrDefault(FFComponents.USES_LEFT.get(), 0);

        if (living instanceof ServerPlayer serverplayer) {
            CriteriaTriggers.CONSUME_ITEM.trigger(serverplayer, stack);
            serverplayer.awardStat(Stats.ITEM_USED.get(this));
            //serverplayer.getCooldowns().addCooldown(this, 400);
        }

        if (!level.isClientSide) {
            living.removeAllEffects();
        }

        if (usesLeft > 0) {
            if ((living instanceof Player player && !player.isCreative())) {
                usesLeft--;
            }
            if (usesLeft <= 0) {
                if (living instanceof Player player) {
                    return ItemUtils.createFilledResult(stack, player, new ItemStack(FFItems.ILMENITE_BUCKET.get()), false);
                }
                return new ItemStack(FFItems.ILMENITE_BUCKET.get());
            } else {
                stack.set(FFComponents.USES_LEFT.get(), usesLeft);
            }
        }
        return stack;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.DRINK;
    }
}