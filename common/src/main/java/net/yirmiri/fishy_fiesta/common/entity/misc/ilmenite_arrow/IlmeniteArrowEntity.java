package net.yirmiri.fishy_fiesta.common.entity.misc.ilmenite_arrow;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.yirmiri.fishy_fiesta.core.registry.FFEntities;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

public class IlmeniteArrowEntity extends AbstractArrow {
    public IlmeniteArrowEntity(EntityType<IlmeniteArrowEntity> type, Level level) {
        super(type, level);
    }

    public IlmeniteArrowEntity(Level level, LivingEntity owner, ItemStack pickupItemStack, ItemStack firedFromWeapon) {
        super(FFEntities.ILMENITE_ARROW.get(), owner, level, pickupItemStack, firedFromWeapon);
    }

    @Override
    public boolean isCritArrow() {
        return super.isCritArrow();
    }

    @Override
    public ItemStack getPickupItem() {
        return new ItemStack(FFItems.ILMENITE_ARROW.get());
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(FFItems.ILMENITE_ARROW.get());
    }

    @Override
    public void shoot(double x, double y, double z, float velocity, float inaccuracy) {
        super.shoot(x, y, z, velocity, inaccuracy);
    }

    @Override
    public void tick() {
        super.tick();

        if (tickCount == 1) {
            setDeltaMovement(getDeltaMovement().scale(2.25));
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        double damage = getDeltaMovement().length() * 2.0;

        damage = Math.min(damage, 12.0);

        result.getEntity().hurt(damageSources().arrow(this, getOwner()), (float) damage);
        discard();
    }

    @Override
    protected double getDefaultGravity() {
        return 0.1;
    }
}