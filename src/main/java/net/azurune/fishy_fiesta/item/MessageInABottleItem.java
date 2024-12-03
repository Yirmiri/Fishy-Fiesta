package net.azurune.fishy_fiesta.item;

import net.azurune.fishy_fiesta.FFConfig;
import net.azurune.fishy_fiesta.registry.FFItems;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsage;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.UseAction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class MessageInABottleItem extends Item {
    public MessageInABottleItem(Settings settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        if (!world.isClient && user instanceof ServerPlayerEntity player) {
            Criteria.CONSUME_ITEM.trigger(player, stack);
            player.incrementStat(Stats.USED.getOrCreateStat(this));
            world.playSound(null, user.getBlockPos(), SoundEvents.BLOCK_GLASS_BREAK, user.getSoundCategory(), 0.8F, -0.5F);
            if (Random.create().nextFloat() < 0.069F) {
                player.sendMessage(Text.translatable("bottle_message.fishy_fiesta.red_msg"), true);
                player.getItemCooldownManager().set(this, 20);

                PlayerEntity playerEntity = (PlayerEntity) user;
                if (!playerEntity.isInCreativeMode()) {
                    ItemStack itemStack = new ItemStack(FFItems.RED_FISH);
                    if (!playerEntity.getInventory().insertStack(itemStack)) {
                        playerEntity.dropItem(itemStack, false);
                    }
                }

            } else {
                player.sendMessage(Text.translatable("bottle_message.fishy_fiesta.msg" + world.random.nextInt(FFConfig.BOTTLED_MESSAGES_COUNT.get())), true);
                player.getItemCooldownManager().set(this, 20);
            }
        }

        stack.decrementUnlessCreative(1, user);

        if (stack.isEmpty()) {
            return new ItemStack(FFItems.BRITTLE_BOTTLE);
        } else {
            if (user instanceof PlayerEntity playerEntity && !playerEntity.isInCreativeMode()) {
                ItemStack itemStack = new ItemStack(FFItems.BRITTLE_BOTTLE);
                if (!playerEntity.getInventory().insertStack(itemStack)) {
                    playerEntity.dropItem(itemStack, false);
                }
            }

            return stack;
        }
    }

    @Override
    public int getMaxUseTime(ItemStack stack, LivingEntity user) {
        return 1;
    }

    @Override
    public UseAction getUseAction(ItemStack stack) {
        return UseAction.NONE;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        return ItemUsage.consumeHeldItem(world, user, hand);
    }
}
