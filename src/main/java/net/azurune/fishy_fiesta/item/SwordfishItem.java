package net.azurune.fishy_fiesta.item;

import net.azurune.fishy_fiesta.entities.misc.EmptyBottleEntity;
import net.azurune.fishy_fiesta.entities.misc.SwordfishEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ProjectileItem;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.world.World;

import java.util.List;

public class SwordfishItem extends Item implements ProjectileItem {
    public SwordfishItem(Item.Settings settings) {
        super(settings);
    }

    @Override
    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType options) {
        super.appendTooltip(stack, context, tooltip, options);
        tooltip.add(ScreenTexts.EMPTY);
        tooltip.add(Text.translatable("tooltip.item.when_impact").formatted(Formatting.GRAY));
        tooltip.add(ScreenTexts.space().append(Text.translatable("tooltip.item.swordfish_chance_to_drop").formatted(Formatting.BLUE)));
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);
        world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.ITEM_TRIDENT_THROW, SoundCategory.NEUTRAL, 1.0F, 1.0F);

        if (!world.isClient) {
            SwordfishEntity swordfishEntity = new SwordfishEntity(world, user);
            swordfishEntity.setItem(itemStack);
            swordfishEntity.setVelocity(user, user.getPitch(), user.getYaw(), 0.0F, 1.0F, 0.5F);
            world.spawnEntity(swordfishEntity);
        }

        user.incrementStat(Stats.USED.getOrCreateStat(this));
        itemStack.decrementUnlessCreative(1, user);
        if (!world.isClient && user instanceof PlayerEntity player) {
            player.getItemCooldownManager().set(this, 8);
        }
        return TypedActionResult.success(itemStack, world.isClient());
    }

    @Override
    public ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction) {
        SwordfishEntity swordfishEntity = new SwordfishEntity(world, pos.getX(), pos.getY(), pos.getZ());
        swordfishEntity.setItem(stack);
        return swordfishEntity;
    }
}
