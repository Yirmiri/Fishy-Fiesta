package net.yirmiri.fishy_fiesta.common.entity.misc.novajelly;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.animal.Bucketable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.tags.FluidTags;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.yirmiri.fishy_fiesta.core.init.FFDamageTypes;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

public class NovajellyEntity extends WaterAnimal implements Bucketable {
    public static final EntityDataAccessor<Integer> DARK_TICKS_REMAINING = SynchedEntityData.defineId(NovajellyEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> FROM_BUCKET = SynchedEntityData.defineId(NovajellyEntity.class, EntityDataSerializers.BOOLEAN);
    public float tiltAngle;
    public float prevTiltAngle;
    public float rollAngle;
    public float prevRollAngle;
    public float thrustTimer;
    private float swimVelocityScale;
    private float thrustTimerSpeed;
    private float turningSpeed;
    private float swimX;
    private float swimY;
    private float swimZ;

    public NovajellyEntity(EntityType<? extends NovajellyEntity> entityType, Level level) {
        super(entityType, level);
        random.setSeed(getId());
        thrustTimerSpeed = 1.0F / (random.nextFloat() + 1.0F) * 0.2F;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0)
                ;
    }

    @Override
    public int getMaxAirSupply() {
        return 800;
    }

    public static boolean canSpawn(EntityType<? extends NovajellyEntity> type, ServerLevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random) {
        int i = 24;
        int j = -64;
        return pos.getY() >= j && pos.getY() <= i && level.getFluidState(pos.below()).is(FluidTags.WATER) && level.getBlockState(pos.above()).is(Blocks.WATER);
    }

    @Override
    public boolean hurt(DamageSource damageSource, float amount) {
        if (super.hurt(damageSource, amount) && getLastHurtByMob() != null) {
            if (!level().isClientSide && level().getDifficulty() != Difficulty.PEACEFUL) {
                shockNearbyEntities(damageSource, amount);
                setDarkTicksRemaining(100);
            }
            return true;
        } else {
            return false;
        }
    }

    private void shockNearbyEntities(DamageSource damageSource, float amount) {
        Entity attacker = damageSource.getEntity();
        DamageSource shockDamage = FFDamageTypes.getDamageSource(level(), FFDamageTypes.SHOCK);
        int darkTicksRemaining = getDarkTicksRemaining();

        if (attacker != null && darkTicksRemaining == 0 && attacker.isInWaterRainOrBubble() && amount > 2) {
            attacker.hurt(shockDamage, 8);
            attacker.playSound(SoundEvents.FIRE_EXTINGUISH, 1.0F, 1.0F);
            if (attacker.isInWaterRainOrBubble()) {
                for (LivingEntity shockVictim : level().getEntitiesOfClass(LivingEntity.class, attacker.getBoundingBox().inflate(6.0, 6.0, 6.0))) {
                    if (shockVictim != this && shockVictim != attacker && distanceToSqr(shockVictim) < 9.0) {
                        shockVictim.hurt(shockDamage, 4);
                        shockVictim.playSound(SoundEvents.FIRE_EXTINGUISH, 1.0F, 1.0F);
                    }
                }
            }
        }
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DARK_TICKS_REMAINING, 0);
        builder.define(FROM_BUCKET, false);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag nbt) {
        super.addAdditionalSaveData(nbt);
        nbt.putInt("DarkTicksRemaining", getDarkTicksRemaining());
        nbt.putBoolean("FromBucket", this.fromBucket());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag nbt) {
        super.readAdditionalSaveData(nbt);
        setDarkTicksRemaining(nbt.getInt("DarkTicksRemaining"));
        this.setFromBucket(nbt.getBoolean("FromBucket"));
    }

    public void setDarkTicksRemaining(int ticks) {
        entityData.set(DARK_TICKS_REMAINING, ticks);
    }

    public int getDarkTicksRemaining() {
        return entityData.get(DARK_TICKS_REMAINING);
    }

    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        DamageSource damageSource = FFDamageTypes.getDamageSource(level(), FFDamageTypes.SHOCK);
        if (getDarkTicksRemaining() == 0) {
            super.mobInteract(player, hand);
            for (LivingEntity shockVictim : level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(8.0, 4.0, 8.0))) {
                if (shockVictim != this && distanceToSqr(shockVictim) < 18.0) {
                    shockVictim.hurt(damageSource, 6);
                    shockVictim.playSound(SoundEvents.FIRE_EXTINGUISH, 1.0F, 1.0F);
                    setDarkTicksRemaining(80);
                }
            }
        } else return Bucketable.bucketMobPickup(player, hand, this).orElse(super.mobInteract(player, hand));
        return super.mobInteract(player, hand);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new NovaJellySwimGoal(this));
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.GLOW_SQUID_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.GLOW_SQUID_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.GLOW_SQUID_DEATH;
    }

    @Override
    protected float getSoundVolume() {
        return 0.69F;
    }

    @Override
    protected Entity.MovementEmission getMovementEmission() {
        return Entity.MovementEmission.EVENTS;
    }

    @Override
    protected double getDefaultGravity() {
        return 0.08;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        int i = getDarkTicksRemaining();
        if (i > 0) {
            setDarkTicksRemaining(i - 1);
        }
        prevTiltAngle = tiltAngle;
        prevRollAngle = rollAngle;
        thrustTimer = thrustTimer + thrustTimerSpeed;
        if ((double)thrustTimer > Math.PI * 2) {
            if (level().isClientSide) {
                thrustTimer = (float)(Math.PI * 2);
            } else {
                thrustTimer -= (float)(Math.PI * 2);
                if (random.nextInt(10) == 0) {
                    thrustTimerSpeed = 1.0F / (random.nextFloat() + 1.0F) * 0.2F;
                }
                level().broadcastEntityEvent(this, (byte)19);
            }
        }

        if (isInWaterOrBubble()) {
            if (thrustTimer < (float)Math.PI) {
                float f = thrustTimer / (float)Math.PI;
                if ((double)f > 0.75) {
                    swimVelocityScale = 1.0F;
                    turningSpeed = 1.0F;
                } else {
                    turningSpeed *= 0.8F;
                }
            } else {
                swimVelocityScale *= 0.9F;
                turningSpeed *= 0.99F;
            }

            if (!level().isClientSide) {
                setDeltaMovement(swimX * swimVelocityScale, swimY * swimVelocityScale, swimZ * swimVelocityScale);
            }

            Vec3 vec3 = getDeltaMovement();
            double d = vec3.horizontalDistance();
            setYRot(getYRot() + (-((float) Mth.atan2(vec3.x, vec3.z)) * (180.0F / (float)Math.PI) - getYRot()) * 0.1F);
            yBodyRot = getYRot();
            rollAngle += (float)Math.PI * turningSpeed * 1.5F;
            tiltAngle += (-((float) Mth.atan2(d, vec3.y)) * (180.0F / (float)Math.PI) - tiltAngle) * 0.1F;
        } else {
            if (!level().isClientSide) {
                double e = getDeltaMovement().y;
                if (hasEffect(MobEffects.LEVITATION)) {
                    e = 0.05 * (getEffect(MobEffects.LEVITATION).getAmplifier() + 1);
                } else {
                    e -= getGravity();
                }
                setDeltaMovement(0.0, e * 0.98F, 0.0);
            }
            tiltAngle += (-90.0F - tiltAngle) * 0.02F;
        }

        level().addParticle(ParticleTypes.GLOW, getRandomX(0.6), getRandomY(), getRandomZ(0.6), 0.0, 0.0, 0.0);
    }

    @Override
    public void travel(Vec3 movementInput) {
        move(MoverType.SELF, getDeltaMovement());
    }

    @Override
    public void handleEntityEvent(byte status) {
        if (status == 19) {
            thrustTimer = 0.0F;
        } else {
            super.handleEntityEvent(status);
        }
    }

    public void setSwimmingVector(float x, float y, float z) {
        swimX = x;
        swimY = y;
        swimZ = z;
    }

    public boolean hasSwimmingVector() {
        return swimX != 0.0F || swimY != 0.0F || swimZ != 0.0F;
    }

    @Override
    public boolean fromBucket() {
        return this.entityData.get(FROM_BUCKET);
    }

    @Override
    public void setFromBucket(boolean fromBucket) {
        this.entityData.set(FROM_BUCKET, fromBucket);
    }

    @Override
    public void saveToBucketTag(ItemStack stack) {
        Bucketable.saveDefaultDataToBucketTag(this, stack);
    }

    @Override
    public void loadFromBucketTag(CompoundTag tag) {
        Bucketable.loadDefaultDataFromBucketTag(this, tag);
    }

    @Override
    public ItemStack getBucketItemStack() {
        return new ItemStack(FFItems.NOVAJELLY_BUCKET.get());
    }

    @Override
    public SoundEvent getPickupSound() {
        return SoundEvents.BUCKET_FILL_FISH;
    }
}