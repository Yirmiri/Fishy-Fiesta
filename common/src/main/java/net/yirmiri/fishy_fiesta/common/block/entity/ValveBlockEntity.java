package net.yirmiri.fishy_fiesta.common.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.block.ValveBlock;
import net.yirmiri.fishy_fiesta.core.registry.FFBlockEntities;
import net.yirmiri.fishy_fiesta.core.registry.FFSounds;
import org.jetbrains.annotations.Nullable;

public class ValveBlockEntity extends BlockEntity {
    private static final int MAX_TWIST = 300;
    private static final String TWIST_NBT = "Twist";
    private static final String MOVE_NBT = "MovementTime";
    private static final String COOL_NBT = "Cooldown";
    private static final String ANALOG_NBT = "AnalogPulse";

    private int twist = 0;
    private int oTwist = 0;
    private int movementTime = 0;
    private int cooldown = 0;
    private int analogPulse = 0;

    public ValveBlockEntity(BlockPos pos, BlockState state) {
        super(FFBlockEntities.VALVE.get(), pos, state);
    }

    @Nullable @Override public Packet<ClientGamePacketListener> getUpdatePacket() { return ClientboundBlockEntityDataPacket.create(this); }
    @Override public CompoundTag getUpdateTag(HolderLookup.Provider registryLookup) { return this.saveCustomOnly(registryLookup); }

    @Override
    protected void saveAdditional(CompoundTag nbt, HolderLookup.Provider registryLookup) {
        super.saveAdditional(nbt, registryLookup);
        nbt.putInt(TWIST_NBT, this.twist);
        nbt.putInt(MOVE_NBT, this.movementTime);
        nbt.putInt(COOL_NBT, this.cooldown);
        nbt.putInt(ANALOG_NBT, this.analogPulse);
    }

    @Override
    protected void loadAdditional(CompoundTag nbt, HolderLookup.Provider registryLookup) {
        super.loadAdditional(nbt, registryLookup);
        if (nbt.contains(TWIST_NBT, Tag.TAG_INT)) this.twist = nbt.getInt(TWIST_NBT);
        if (nbt.contains(MOVE_NBT, Tag.TAG_INT)) this.movementTime = nbt.getInt(MOVE_NBT);
        if (nbt.contains(COOL_NBT, Tag.TAG_INT)) this.cooldown = nbt.getInt(COOL_NBT);
        if (nbt.contains(ANALOG_NBT, Tag.TAG_INT)) this.analogPulse = nbt.getInt(ANALOG_NBT);
    }

    public static void serverTick(Level world, BlockPos pos, BlockState state, ValveBlockEntity blockEntity) {
        int result = commonTick(world, pos, state, blockEntity);
        boolean throwUpdate = false;

        if (blockEntity.analogPulse > 0) {
            blockEntity.analogPulse--;
            throwUpdate = true;
        }

        if (result != 0) {
            if (blockEntity.twist % 20 == 0 || blockEntity.twist == 0) {
                blockEntity.analogPulse = 4;
                world.playSound(null, pos, FFSounds.VALVE_TURN.value(), SoundSource.BLOCKS, 1.0F, (result == 1) ? 1.0F : 0.5F);
            }
            throwUpdate = true;
        }

        if (throwUpdate && state.getBlock() instanceof ValveBlock VALVe) {
            blockEntity.setChanged();
            VALVe.updateNeighbours(state, world, pos);
        }
    }

    public static void clientTick(Level world, BlockPos pos, BlockState state, ValveBlockEntity blockEntity) {
        blockEntity.oTwist = blockEntity.twist;
        commonTick(world, pos, state, blockEntity);
    }

    private static int commonTick(Level world, BlockPos pos, BlockState state, ValveBlockEntity blockEntity) {
        int twistMode = 0;

        if (blockEntity.movementTime > 0) {
            blockEntity.movementTime--;
            if (blockEntity.twist < MAX_TWIST) {
                blockEntity.twist++;
                twistMode = 1;
            }
        } else {
            if (blockEntity.cooldown > 0) blockEntity.cooldown--;
            else {
                if (blockEntity.twist > 0) {
                    blockEntity.twist--;
                    twistMode = 2;
                }
            }
        }

        return twistMode;
    }

    public void setTwisted() {
        this.movementTime = 10;
        this.cooldown = 40;
        this.setChanged();
    }

    public int getTwist() { return this.twist; }
    public int getDeltaTwist() { return this.oTwist; }
    public int getMovement() { return this.movementTime; }
    public int getCooldown() { return this.cooldown; }

    // DEV NOTE: If you want to reverse how comparator vs. no comparator works on the valve, simply swap the code in signal/analog.
    public int getSignal() { return (int)(((float)this.twist / (float)MAX_TWIST) * 15.0F); }
    public int getAnalog() { return (this.analogPulse > 0) ? 15 : 0; }
}
