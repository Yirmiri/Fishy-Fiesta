package net.yirmiri.fishy_fiesta.common.entity.misc.pineapple;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.ByteTag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.yirmiri.fishy_fiesta.FishyFiesta;
import net.yirmiri.fishy_fiesta.common.block.PineappleBlock;
import net.yirmiri.fishy_fiesta.common.networking.PineapplePayload;
import net.yirmiri.fishy_fiesta.core.init.FFDamageTypes;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFEntities;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;

import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

/** If you're wondering how the hell I (Artyrian) even came up with this, <a href="https://www.youtube.com/watch?v=_WABmx5VcyE"> allow me to enlighten you. </a>
 * <p>
 * Humor hasn't really changed in 100 years, has it?
 * <p>
 * (Really special thanks to Yirmiri for allowing me to implement this, it's perhaps the funniest thing I've ever added to a mod)
 */
public class PineappleEntity extends Entity
{
    public static final BlockParticleOption PINEAPPLE_POP = new BlockParticleOption(ParticleTypes.BLOCK, FFBlocks.PINEAPPLE.get().defaultBlockState());
    public static final ItemParticleOption PINEAPPLE_CHUNKS = new ItemParticleOption(ParticleTypes.ITEM, FFItems.PINEAPPLE_SLICE.get().getDefaultInstance());
    private static final double HEATSEEK_DIST = 64.0;
    private static final Predicate<Entity> LIVING_OR_NONSPEC = (entity) -> ((entity instanceof Player) ? EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(entity) : entity instanceof LivingEntity);

    protected static final EntityDataAccessor<BlockPos> DATA_START_POS = SynchedEntityData.defineId(PineappleEntity.class, EntityDataSerializers.BLOCK_POS);

    public int life;
    public int graceTime;
    private Vec3 defaultDelta;
    private LivingEntity luisBaleroCantino;

    public PineappleEntity(EntityType<? extends PineappleEntity> entityType, Level level) {
        super(entityType, level);
        this.life = 0;
        this.graceTime = 20;
        this.defaultDelta = Vec3.ZERO;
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

        boolean hitEntity = false;
        if (this.graceTime > 0) this.graceTime--;
        this.life++;

        if (this.luisBaleroCantino != null && (this.luisBaleroCantino.isSpectator() || this.luisBaleroCantino.isDeadOrDying() || this.luisBaleroCantino.isRemoved())) this.luisBaleroCantino = null;
        if (this.tickCount % 10 == 1 && this.graceTime <= 0) this.heatSeek();

        if (this.luisBaleroCantino != null) {
            Vec3 aim = new Vec3(
                    this.luisBaleroCantino.getX() - this.getX(),
                    this.luisBaleroCantino.getY() + (double)this.luisBaleroCantino.getEyeHeight() / 2.0 - this.getY(),
                    this.luisBaleroCantino.getZ() - this.getZ()
            );
            double sqrt = aim.lengthSqr();
            double deltaRecorrect = 1.0 - (Math.sqrt(sqrt) / 512.0F);
            Vec3 preN = this.getDeltaMovement().add(aim.normalize().scale(deltaRecorrect * deltaRecorrect * 0.2));
            Vec3 nPost = new Vec3(Math.clamp(preN.x, -0.4, 0.4), Math.clamp(preN.y, -0.4, 0.4), Math.clamp(preN.z, -0.4, 0.4));
            this.setDeltaMovement(nPost);
        }

        Vec3 lastDelta = this.getDeltaMovement();
        this.move(MoverType.SELF, this.getDeltaMovement());

        AABB aabb = this.getBoundingBox();
        List<Entity> list = this.level().getEntities(this, aabb);
        // Dev's note: It can even hit Endermen, I am not fixing this because no one should be safe from the heat seeking pineapple :3
        if (!list.isEmpty()) {
            for (Entity entity : list) {
                if (LIVING_OR_NONSPEC.test(entity)) {
                    hitEntity = true;
                    entity.hurt(FFDamageTypes.getDamageSource(this.level(), FFDamageTypes.PINEAPPLE, this.position()), 2.0F);
                    break;
                }
            }
        }

        if (!this.level().isClientSide) {
            if (hitEntity) {
                LootParams lootparams = (new LootParams.Builder((ServerLevel)this.level()))
                        .withParameter(LootContextParams.ORIGIN, this.position())
                        .withParameter(LootContextParams.TOOL, Items.DIAMOND_AXE.getDefaultInstance()) // Because diamond axes are f[[ishin]]g awesome
                        .withParameter(LootContextParams.BLOCK_STATE, FFBlocks.PINEAPPLE.get().defaultBlockState().setValue(PineappleBlock.CROWN, false))
                        .create(LootContextParamSets.BLOCK);
                LootTable loottable = this.level().getServer().reloadableRegistries().getLootTable(FFBlocks.PINEAPPLE.get().getLootTable());
                List<ItemStack> stacks = loottable.getRandomItems(lootparams);
                for (ItemStack stack : stacks) {
                    this.spawnAtLocation(stack, 0.0F);
                }
                if (this.level() instanceof ServerLevel serverLevel) {
                    Vec3i i3 = new Vec3i((int)Math.round(lastDelta.x * 4.0), (int)Math.round(lastDelta.y * 4.0), (int)Math.round(lastDelta.z * 4.0));
                    sendToAll(serverLevel, this, i3, 1);
                }

                this.discard();
            } else if (this.life > 120 || this.horizontalCollision || this.verticalCollision) {
                if (this.level() instanceof ServerLevel serverLevel) {
                    Vec3i i3 = new Vec3i((int)Math.round(lastDelta.x * 4.0), (int)Math.round(lastDelta.y * 4.0), (int)Math.round(lastDelta.z * 4.0));
                    sendToAll(serverLevel, this, i3, 0);
                }
                this.spawnAtLocation(new ItemStack(FFBlocks.PINEAPPLE.get()), 0.0F);
                this.discard();
            }
        }
    }

    private void heatSeek() {
        if (this.luisBaleroCantino == null) {
            List<Entity> list = this.level().getEntities(this, this.getBoundingBox().inflate(8.0F));
            if (!list.isEmpty()) {
                for (Entity entity : list) {
                    if (entity instanceof LivingEntity live && LIVING_OR_NONSPEC.test(live)) {
                        this.luisBaleroCantino = live;
                        break;
                    }
                }
            }
        }
    }

    public void setDefaultDelta(Vec3 delta) {
        this.defaultDelta = delta;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DATA_START_POS, BlockPos.ZERO);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag compoundTag) {
        if (compoundTag.contains("Life", ByteTag.TAG_INT)) this.life = compoundTag.getInt("Life");
        if (compoundTag.contains("GraceTime", ByteTag.TAG_INT)) this.graceTime = compoundTag.getInt("GraceTime");

        CompoundTag delta = compoundTag.getCompound("DefaultDelta");
        if (!delta.isEmpty()) {
            this.defaultDelta = new Vec3(delta.getDouble("x"), delta.getDouble("y"), delta.getDouble("z"));
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag compoundTag) {
        compoundTag.putInt("Life", this.life);
        compoundTag.putInt("GraceTime", this.graceTime);

        CompoundTag delta = new CompoundTag();
        delta.putDouble("x", this.defaultDelta.x);
        delta.putDouble("y", this.defaultDelta.y);
        delta.putDouble("z", this.defaultDelta.z);
        compoundTag.put("DefaultDelta", delta);
    }

    public boolean isAttackable() { return true; }
    public ItemStack getPickResult() { return new ItemStack(FFBlocks.PINEAPPLE.get()); }

    // Lazy reimpl of sendToChunk from VectorLib but since this is miris last mod i dont need to give it to runic
    // Its the least i can do since vector is super based on runic :3
    // - artyrian
    private static void sendToAll(ServerLevel level, PineappleEntity me, Vec3i hitPos, int data) {
        for (ServerPlayer player : level.getChunkSource().chunkMap.getPlayers(new ChunkPos(me.blockPosition()), false)) {
            RLServices.NETWORK.sendToPlayer(player, new PineapplePayload(me.position().x, me.position().y, me.position().z, me.blockPosition().offset(hitPos), data));
        }
    }
}
