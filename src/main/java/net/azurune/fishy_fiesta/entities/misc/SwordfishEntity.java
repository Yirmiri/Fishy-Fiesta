package net.azurune.fishy_fiesta.entities.misc;

import net.azurune.fishy_fiesta.registry.FFDamageTypes;
import net.azurune.fishy_fiesta.registry.FFEntities;
import net.azurune.fishy_fiesta.registry.FFItems;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityStatuses;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

public class SwordfishEntity extends ThrownItemEntity {
    public SwordfishEntity(EntityType<? extends SwordfishEntity> entityType, World world) {
        super(entityType, world);
    }

    public SwordfishEntity(World world, LivingEntity owner) {
        super(FFEntities.SWORDFISH, owner, world);
    }

    public SwordfishEntity(World world, double x, double y, double z) {
        super(FFEntities.SWORDFISH, x, y, z, world);
    }

    @Override
    protected Item getDefaultItem() {
        return FFItems.SWORDFISH;
    }

//    @Override
//    public void handleStatus(byte status) {
//        if (status == EntityStatuses.PLAY_DEATH_SOUND_OR_ADD_PROJECTILE_HIT_PARTICLES) {
//            for (int i = 0; i < 8; i++) {
//                getWorld().addParticle(new ItemStackParticleEffect(ParticleTypes.ITEM, getStack()), getX(), getY(), getZ(),
//                        (random.nextFloat() - 0.5) * 0.08, (random.nextFloat() - 0.5) * 0.08, (random.nextFloat() - 0.5) * 0.08);
//            }
//        }
//    }

    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);
        if (!getWorld().isClient) {
            getWorld().sendEntityStatus(this, EntityStatuses.PLAY_DEATH_SOUND_OR_ADD_PROJECTILE_HIT_PARTICLES);
        }
    }

    @Override
    protected void onEntityHit(EntityHitResult hitResult) {
        Entity entity = hitResult.getEntity();
        DamageSource swordfishDamage = FFDamageTypes.of(entity.getWorld(), FFDamageTypes.SWORDFISH);
        playSound(SoundEvents.ITEM_TRIDENT_HIT, 1.0F, 1.0F);
        super.onEntityHit(hitResult);
        int i = entity instanceof LivingEntity ? 6 : 0;
        entity.damage(swordfishDamage, (float)i);
        if (Math.random() < 0.25) { //25% chance to pierce entity
            discard();
        }
    }

    @Override
    protected void onBlockHit(BlockHitResult hitResult) {
        super.onBlockHit(hitResult);
        playSound(SoundEvents.ITEM_TRIDENT_HIT_GROUND, 1.0F, 1.0F);
        if (Math.random() < 0.44) { //44% chance to drop
            dropItem(FFItems.SWORDFISH);
        }
        discard();
    }
}
