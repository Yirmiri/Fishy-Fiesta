package net.yirmiri.fishy_fiesta.common.entity.misc.pineapple;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFEntities;

public class PineappleEntity extends Entity
{
    public int life;
    protected static final EntityDataAccessor<BlockPos> DATA_START_POS = SynchedEntityData.defineId(PineappleEntity.class, EntityDataSerializers.BLOCK_POS);

    public PineappleEntity(EntityType<? extends PineappleEntity> entityType, Level level) {
        super(entityType, level);
        this.life = 0;
    }

    public PineappleEntity(Level level, double x, double y, double z) {
        this(FFEntities.PINEAPPLE.get(), level);
        this.setPos(x, y, z);
        this.setStartPos(this.blockPosition());
    }

    public void setStartPos(BlockPos startPos) {
        this.entityData.set(DATA_START_POS, startPos);
    }
    public BlockPos getStartPos() { return this.entityData.get(DATA_START_POS); }

    @Override
    public void tick() {
        super.tick();

        Vec3 delta = this.getDeltaMovement();
        double dx = this.getX() + delta.x;
        double dy = this.getY() + delta.y;
        double dz = this.getZ() + delta.z;

        this.life++;
        if (!this.level().isClientSide) {
            this.setPos(dx, dy, dz);
            if (this.life > 100) {
                this.playSound(SoundEvents.ENDER_EYE_DEATH, 1.0F, 1.0F);
                this.discard();
            }
        } else this.setPosRaw(dx, dy, dz);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DATA_START_POS, BlockPos.ZERO);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag compoundTag) {
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag compoundTag) {
    }

    public boolean isAttackable() {
        return false;
    }
    public ItemStack getPickResult() { return new ItemStack(FFBlocks.PINEAPPLE.get()); }
}
