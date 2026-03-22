package net.yirmiri.fishy_fiesta.common.entity.misc.pineapple;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.yirmiri.fishy_fiesta.core.registry.FFEntities;

public class PineappleEntity extends Entity
{
    public PineappleEntity(EntityType<? extends PineappleEntity> entityType, Level level) { super(entityType, level); }

    //public PineappleEntity(Level level, double x, double y, double z) {
    //    this(FFEntities.PINEAPPLE.get(), level);
    //}

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder)
    {

    }

    @Override
    protected void readAdditionalSaveData(CompoundTag compoundTag)
    {

    }

    @Override
    protected void addAdditionalSaveData(CompoundTag compoundTag)
    {

    }
}
