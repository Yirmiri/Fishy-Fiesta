package net.azurune.fishy_fiesta.item;

import net.azurune.fishy_fiesta.entities.misc.BrittleBottleEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ProjectileItem;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.world.World;

public class BrittleBottleItem extends Item implements ProjectileItem {
    public BrittleBottleItem(Item.Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);
        world.playSound(null, user.getX(), user.getY(), user.getZ(),
                SoundEvents.ENTITY_SNOWBALL_THROW, SoundCategory.NEUTRAL, 0.5F, 0.4F / (world.random.nextFloat() * 0.4F + 0.8F));

        if (!world.isClient) {
            BrittleBottleEntity emptyBottleEntity = new BrittleBottleEntity(world, user);
            emptyBottleEntity.setItem(itemStack);
            emptyBottleEntity.setVelocity(user, user.getPitch(), user.getYaw(), 0.0F, 0.25F + world.random.nextFloat(), 3.0F);
            world.spawnEntity(emptyBottleEntity);
        }

        user.incrementStat(Stats.USED.getOrCreateStat(this));
        itemStack.decrementUnlessCreative(1, user);
        if (!world.isClient && user instanceof PlayerEntity player) {
            player.getItemCooldownManager().set(this, 10);
        }
        return TypedActionResult.success(itemStack, world.isClient());
    }

    @Override
    public ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction) {
        BrittleBottleEntity brittleBottleEntity = new BrittleBottleEntity(world, pos.getX(), pos.getY(), pos.getZ());
        brittleBottleEntity.setItem(stack);
        return brittleBottleEntity;
    }
}
