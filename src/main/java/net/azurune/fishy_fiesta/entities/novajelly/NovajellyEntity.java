package net.azurune.fishy_fiesta.entities.novajelly;

import net.azurune.fishy_fiesta.entities.goals.NovaJellySwimGoal;
import net.azurune.fishy_fiesta.registry.FFDamageTypes;
import net.azurune.fishy_fiesta.registry.FFItems;
import net.minecraft.block.Blocks;
import net.minecraft.entity.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.WaterCreatureEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Difficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;

public class NovajellyEntity extends WaterCreatureEntity implements Bucketable {
    public static final TrackedData<Integer> DARK_TICKS_REMAINING = DataTracker.registerData(NovajellyEntity.class, TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Boolean> FROM_BUCKET;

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

    public NovajellyEntity(EntityType<? extends NovajellyEntity> entityType, World world) {
        super(entityType, world);
        random.setSeed(getId());
        thrustTimerSpeed = 1.0F / (random.nextFloat() + 1.0F) * 0.2F;
    }

    public static DefaultAttributeContainer.Builder createNovajellyAttributes() {
        return MobEntity.createMobAttributes().add(EntityAttributes.GENERIC_MAX_HEALTH, 20.0);
    }

    @Override
    public int getMaxAir() {
        return 800;
    }

    public static boolean canSpawn(EntityType<? extends NovajellyEntity> type, ServerWorldAccess world, SpawnReason reason, BlockPos pos, Random random) {
        int i = 24;
        int j = -64;
        return pos.getY() >= j && pos.getY() <= i && world.getFluidState(pos.down()).isIn(FluidTags.WATER) && world.getBlockState(pos.up()).isOf(Blocks.WATER);
    }

    @Override
    public boolean damage(DamageSource damageSource, float amount) {
        if (super.damage(damageSource, amount) && getAttacker() != null) {
            if (!getWorld().isClient && getWorld().getDifficulty() != Difficulty.PEACEFUL) {
                shockNearbyEntities(damageSource, amount);
                setDarkTicksRemaining(100);
            }
            return true;
        } else {
            return false;
        }
    }

    private void shockNearbyEntities(DamageSource damageSource, float amount) {
        Entity attacker = damageSource.getAttacker();
        DamageSource shockDamage = FFDamageTypes.of(getWorld(), FFDamageTypes.SHOCK);
        int darkTicksRemaining = getDarkTicksRemaining();

        if (attacker != null && darkTicksRemaining == 0 && attacker.isTouchingWaterOrRain() && amount > 2) {
            attacker.damage(shockDamage, 6);
            attacker.playSound(SoundEvents.BLOCK_FIRE_EXTINGUISH, 1.0F, 1.0F);
            if (attacker.isTouchingWaterOrRain()) {
                for (LivingEntity shockVictim : getWorld().getNonSpectatingEntities(LivingEntity.class, attacker.getBoundingBox().expand(6.0, 6.0, 6.0))) {
                    if (shockVictim != this && shockVictim != attacker && squaredDistanceTo(shockVictim) < 9.0) {
                        shockVictim.damage(shockDamage, 4);
                        shockVictim.playSound(SoundEvents.BLOCK_FIRE_EXTINGUISH, 1.0F, 1.0F);
                    }
                }
            }
        }
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(DARK_TICKS_REMAINING, 0);
        builder.add(FROM_BUCKET, false);
    }

    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        nbt.putInt("DarkTicksRemaining", getDarkTicksRemaining());
        nbt.putBoolean("FromBucket", this.isFromBucket());
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        setDarkTicksRemaining(nbt.getInt("DarkTicksRemaining"));
        this.setFromBucket(nbt.getBoolean("FromBucket"));
    }

    public void setDarkTicksRemaining(int ticks) {
        dataTracker.set(DARK_TICKS_REMAINING, ticks);
    }

    public int getDarkTicksRemaining() {
        return dataTracker.get(DARK_TICKS_REMAINING);
    }

    protected ActionResult interactMob(PlayerEntity player, Hand hand) {
        DamageSource damageSource = FFDamageTypes.of(getWorld(), FFDamageTypes.SHOCK);
        if (getDarkTicksRemaining() == 0) {
            super.interactMob(player, hand);
            for (LivingEntity shockVictim : getWorld().getNonSpectatingEntities(LivingEntity.class, this.getBoundingBox().expand(8.0, 4.0, 8.0))) {
                if (shockVictim != this && squaredDistanceTo(shockVictim) < 18.0) {
                    shockVictim.damage(damageSource, 4);
                    shockVictim.playSound(SoundEvents.BLOCK_FIRE_EXTINGUISH, 1.0F, 1.0F);
                    setDarkTicksRemaining(80);
                }
            }
        } else return Bucketable.tryBucket(player, hand, this).orElse(super.interactMob(player, hand));
        return super.interactMob(player, hand);
    }

    @Override
    protected void initGoals() {
        goalSelector.add(0, new NovaJellySwimGoal(this));
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ENTITY_GLOW_SQUID_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_GLOW_SQUID_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_GLOW_SQUID_DEATH;
    }

    @Override
    protected float getSoundVolume() {
        return 0.69F;
    }

    @Override
    protected MoveEffect getMoveEffect() {
        return MoveEffect.EVENTS;
    }

    @Override
    protected double getGravity() {
        return 0.08;
    }

    @Override
    public void tickMovement() {
        super.tickMovement();
        int i = getDarkTicksRemaining();
        if (i > 0) {
            setDarkTicksRemaining(i - 1);
        }
        prevTiltAngle = tiltAngle;
        prevRollAngle = rollAngle;
        thrustTimer = thrustTimer + thrustTimerSpeed;
        if ((double)thrustTimer > Math.PI * 2) {
            if (getWorld().isClient) {
                thrustTimer = (float) (Math.PI * 2);
            } else {
                thrustTimer -= (float) (Math.PI * 2);
                if (random.nextInt(10) == 0) {
                    thrustTimerSpeed = 1.0F / (random.nextFloat() + 1.0F) * 0.2F;
                }

                getWorld().sendEntityStatus(this, EntityStatuses.RESET_SQUID_THRUST_TIMER);
            }
        }

        if (isInsideWaterOrBubbleColumn()) {
            if (thrustTimer < (float) Math.PI) {
                float f = thrustTimer / (float) Math.PI;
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

            if (!getWorld().isClient) {
                setVelocity(
                        (swimX * swimVelocityScale), (swimY * swimVelocityScale), (swimZ * swimVelocityScale)
                );
            }

            Vec3d vec3d = getVelocity();
            double d = vec3d.horizontalLength();
            bodyYaw = bodyYaw + (-((float)MathHelper.atan2(vec3d.x, vec3d.z)) * (180.0F / (float)Math.PI) - bodyYaw) * 0.1F;
            setYaw(bodyYaw);
            rollAngle = rollAngle + (float) Math.PI * turningSpeed * 1.5F;
            tiltAngle = tiltAngle + (-((float)MathHelper.atan2(d, vec3d.y)) * (180.0F / (float)Math.PI) - tiltAngle) * 0.1F;
        } else {
            if (!getWorld().isClient) {
                double e = getVelocity().y;
                if (hasStatusEffect(StatusEffects.LEVITATION)) {
                    e = 0.05 * (double)(getStatusEffect(StatusEffects.LEVITATION).getAmplifier() + 1);
                } else {
                    e -= getFinalGravity();
                }

                setVelocity(0.0, e * 0.98F, 0.0);
            }

            tiltAngle = tiltAngle + (-90.0F - tiltAngle) * 0.02F;
        }
        getWorld().addParticle(ParticleTypes.GLOW, getParticleX(0.6), getRandomBodyY(), getParticleZ(0.6), 0.0, 0.0, 0.0);
    }

    @Override
    public void travel(Vec3d movementInput) {
        move(MovementType.SELF, getVelocity());
    }

    @Override
    public void handleStatus(byte status) {
        if (status == EntityStatuses.RESET_SQUID_THRUST_TIMER) {
            thrustTimer = 0.0F;
        } else {
            super.handleStatus(status);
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
    public boolean isFromBucket() {
        return this.dataTracker.get(FROM_BUCKET);
    }

    @Override
    public void setFromBucket(boolean fromBucket) {
        this.dataTracker.set(FROM_BUCKET, fromBucket);
    }

    @Override
    public void copyDataToStack(ItemStack stack) {
        Bucketable.copyDataToStack(this, stack);
    }

    @Override
    public void copyDataFromNbt(NbtCompound nbt) {
        Bucketable.copyDataFromNbt(this, nbt);
    }

    @Override
    public ItemStack getBucketItem() {
        return new ItemStack(FFItems.NOVAJELLY_BUCKET);
    }

    @Override
    public SoundEvent getBucketFillSound() {
        return SoundEvents.ITEM_BUCKET_FILL_FISH;
    }

    static {
        FROM_BUCKET = DataTracker.registerData(NovajellyEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
    }
}
