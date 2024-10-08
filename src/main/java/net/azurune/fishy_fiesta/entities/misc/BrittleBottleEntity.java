package net.azurune.fishy_fiesta.entities.misc;

import net.azurune.fishy_fiesta.registry.FFDamageTypes;
import net.azurune.fishy_fiesta.registry.FFEntities;
import net.azurune.fishy_fiesta.registry.FFItems;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityStatuses;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.particle.ItemStackParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

public class BrittleBottleEntity extends ThrownItemEntity {
    public BrittleBottleEntity(EntityType<? extends BrittleBottleEntity> entityType, World world) {
        super(entityType, world);
    }

    public BrittleBottleEntity(World world, LivingEntity owner) {
        super(FFEntities.BRITTLE_BOTTLE, owner, world);
    }

    public BrittleBottleEntity(World world, double x, double y, double z) {
        super(FFEntities.BRITTLE_BOTTLE, x, y, z, world);
    }

    @Override
    protected Item getDefaultItem() {
        return FFItems.BRITTLE_BOTTLE;
    }

    @Override
    public void handleStatus(byte status) {
        if (status == EntityStatuses.PLAY_DEATH_SOUND_OR_ADD_PROJECTILE_HIT_PARTICLES) {
            for (int i = 0; i < 8; i++) {
                getWorld().addParticle(new ItemStackParticleEffect(ParticleTypes.ITEM, getStack()), getX(), getY(), getZ(),
                        (random.nextFloat() - 0.5) * 0.08, (random.nextFloat() - 0.5) * 0.08, (random.nextFloat() - 0.5) * 0.08);
            }
        }
    }

    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);
        if (!getWorld().isClient) {
            playSound(SoundEvents.BLOCK_GLASS_BREAK, 0.8F, -0.5F);
            getWorld().sendEntityStatus(this, EntityStatuses.PLAY_DEATH_SOUND_OR_ADD_PROJECTILE_HIT_PARTICLES);
            discard();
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
}
