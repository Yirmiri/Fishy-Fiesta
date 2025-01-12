package net.azurune.fishy_fiesta.entities.clam;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.world.World;

public class ClamEntity extends MobEntity {
    private static final TrackedData<Boolean> OPEN = DataTracker.registerData(ClamEntity.class, TrackedDataHandlerRegistry.BOOLEAN);

    public ClamEntity(EntityType<? extends ClamEntity> entityType, World world) {
        super(entityType, world);
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        builder.add(OPEN, false);
        super.initDataTracker(builder);
    }

    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        nbt.putBoolean("Open", dataTracker.get(OPEN));
    }

    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        this.setOpen(nbt.getBoolean("Open"));
    }

    public void setOpen(boolean state) {
        this.dataTracker.set(OPEN, state);
    }

    public static DefaultAttributeContainer.Builder createClamAttributes() {
        return MobEntity.createMobAttributes().add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.0F)
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 12.0F)
                .add(EntityAttributes.GENERIC_ARMOR, 10.0F)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 100.0F);
    }
}
