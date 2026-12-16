package net.yirmiri.fishy_fiesta.common.entity.misc.novajelly_arrow;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.yirmiri.fishy_fiesta.common.advancement.NovajellyArrowAdvancement;
import net.yirmiri.fishy_fiesta.common.advancement.OpenRustyCrateAdvancement;
import net.yirmiri.fishy_fiesta.core.registry.FFAdvancements;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFEntities;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

import java.util.Comparator;
import java.util.List;

public class NovajellyArrowEntity extends AbstractArrow {
    private static final double HOMING_RANGE = 6.0;
    private static final double HOMING_STRENGTH = 0.3;
    private static final double MAX_SPEED = 1.3;
    private LivingEntity target;

    public NovajellyArrowEntity(EntityType<NovajellyArrowEntity> type, Level level) {
        super(type, level);
    }

    public NovajellyArrowEntity(Level level, LivingEntity owner, ItemStack pickupItemStack, ItemStack firedFromWeapon) {
        super(FFEntities.NOVAJELLY_ARROW.get(), owner, level, pickupItemStack, firedFromWeapon);
    }

    @Override
    public void setBaseDamage(double baseDamage) {
        super.setBaseDamage(5);
    }

    @Override
    public boolean isCritArrow() {
        return true;
    }

    @Override
    public ItemStack getPickupItem() {
        return new ItemStack(FFItems.NOVAJELLY_ARROW.get());
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(FFItems.NOVAJELLY_ARROW.get());
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || inGround) return;

        if (target != null) {
            if (!target.isAlive()
                    || this.target.isSpectator()
                    || this.target instanceof Player
                    || this.target instanceof TamableAnimal tamedMob && tamedMob.isTame()
                    || this.target instanceof EnderMan) {
                target = null;
            }
        }

        if (this.tickCount % 3 == 0 && target == null) {
            List<LivingEntity> list = level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(HOMING_RANGE),
                    living -> living != getOwner() && living.isAlive()
                            && !(living instanceof Player)
                            && !(living instanceof TamableAnimal tamedMob && tamedMob.isTame())
                            && !(living instanceof EnderMan)
            );

            if (!list.isEmpty()) {
                this.target = list.stream().min(Comparator.comparingDouble(living -> living.distanceToSqr(this))).orElse(null);
            }
        }

        if (this.target != null) {
            Vec3 vec3 = new Vec3(
                    this.target.getX() - this.getX(),
                    this.target.getEyeY() - this.getY(),
                    this.target.getZ() - this.getZ()
            );

            double distance = vec3.length();
            if (distance > 0.001) {
                Vec3 velocity = this.getDeltaMovement();
                double speed = velocity.length();

                if (speed > 0.0001) {
                    Vec3 newVelocity = velocity.lerp(vec3.normalize().scale(speed), Mth.clamp(1.0 - (distance / 40.0), 0.0, 1.0) * HOMING_STRENGTH);
                    double newSpeed = newVelocity.length();
                    if (newSpeed > MAX_SPEED) {
                        newVelocity = newVelocity.normalize().scale(MAX_SPEED);
                    }
                    this.setDeltaMovement(newVelocity);
                    this.hasImpulse = true;
                }
            }
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        this.playSound(SoundEvents.FIRE_EXTINGUISH, 1.0F, 1.2F / (this.random.nextFloat() * 0.2F + 0.9F));

        if (getOwner() instanceof ServerPlayer serverPlayer) {
            //((NovajellyArrowAdvancement) FFAdvancements.NOVAJELLY_ARROW.get()).trigger(serverPlayer);
        }

        super.onHitEntity(hitResult);
    }
}