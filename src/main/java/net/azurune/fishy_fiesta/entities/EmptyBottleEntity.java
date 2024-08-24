package net.azurune.fishy_fiesta.entities;

import net.azurune.fishy_fiesta.registry.FFDamageTypes;
import net.azurune.fishy_fiesta.registry.FFEntities;
import net.azurune.fishy_fiesta.registry.FFItems;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityStatuses;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageSources;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ItemStackParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

public class EmptyBottleEntity extends ThrownItemEntity {
    public EmptyBottleEntity(EntityType<? extends EmptyBottleEntity> entityType, World world) {
        super(entityType, world);
    }

    public EmptyBottleEntity(World world, LivingEntity owner) {
        super(FFEntities.EMPTY_BOTTLE, owner, world);
    }

    public EmptyBottleEntity(World world, double x, double y, double z) {
        super(FFEntities.EMPTY_BOTTLE, x, y, z, world);
    }

    @Override
    protected Item getDefaultItem() {
        return FFItems.EMPTY_BOTTLE;
    }

    @Override
    public void handleStatus(byte status) {
        if (status == EntityStatuses.PLAY_DEATH_SOUND_OR_ADD_PROJECTILE_HIT_PARTICLES) {
            for (int i = 0; i < 8; i++) {
                getWorld().addParticle(new ItemStackParticleEffect(ParticleTypes.ITEM, this.getStack()), getX(), getY(), getZ(),
                        (random.nextFloat() - 0.5) * 0.08, (random.nextFloat() - 0.5) * 0.08, (random.nextFloat() - 0.5) * 0.08);
            }
        }
    }

    @Override
    protected void onEntityHit(EntityHitResult entityHitResult) {
        Entity entity = entityHitResult.getEntity();
        DamageSource bottleDamage = FFDamageTypes.of(entity.getWorld(), FFDamageTypes.BOTTLE);
        super.onEntityHit(entityHitResult);
        int i = entity instanceof LivingEntity ? 4 : 0;
        entity.damage(bottleDamage, (float)i);
    }

    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);
        if (!this.getWorld().isClient) {
            this.playSound(SoundEvents.BLOCK_GLASS_BREAK, 0.8F, -0.5F);
            this.getWorld().sendEntityStatus(this, EntityStatuses.PLAY_DEATH_SOUND_OR_ADD_PROJECTILE_HIT_PARTICLES);
            this.discard();
        }
    }
}
