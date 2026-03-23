package net.yirmiri.fishy_fiesta.common.entity.misc.pineapple;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.core.particles.BlockParticleOption;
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
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.yirmiri.fishy_fiesta.common.networking.PineapplePayload;
import net.yirmiri.fishy_fiesta.core.init.FFDamageTypes;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;
import net.yirmiri.fishy_fiesta.core.registry.FFEntities;

import java.util.List;
import java.util.function.Predicate;

public class PineappleEntity extends Entity
{
    public static final BlockParticleOption PINEAPPLE_POP = new BlockParticleOption(ParticleTypes.BLOCK, FFBlocks.PINEAPPLE.get().defaultBlockState());
    private static final Predicate<Entity> LIVING_OR_NONSPEC = (entity) -> ((entity instanceof Player) ? EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(entity) : entity instanceof LivingEntity);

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

        boolean hitEntity = false;

        this.life++;
        Vec3 lastDelta = this.getDeltaMovement();
        this.move(MoverType.SELF, this.getDeltaMovement());

        AABB aabb = this.getBoundingBox();
        List<Entity> list = this.level().getEntities(this, aabb);
        if (!list.isEmpty()) {
            for (Entity entity : list) {
                if (LIVING_OR_NONSPEC.test(entity)) {
                    hitEntity = true;
                    entity.hurt(FFDamageTypes.getDamageSource(this.level(), FFDamageTypes.PINEAPPLE, this.position()), 2.0F);
                }
            }
        }

        if (!this.level().isClientSide) {
            if (hitEntity) {
                LootParams lootparams = (new LootParams.Builder((ServerLevel)this.level()))
                        .withParameter(LootContextParams.ORIGIN, this.position())
                        .withParameter(LootContextParams.TOOL, Items.DIAMOND_AXE.getDefaultInstance())
                        .withParameter(LootContextParams.BLOCK_STATE, FFBlocks.PINEAPPLE.get().defaultBlockState())
                        .create(LootContextParamSets.BLOCK);
                LootTable loottable = this.level().getServer().reloadableRegistries().getLootTable(FFBlocks.PINEAPPLE.get().getLootTable());
                List<ItemStack> stacks = loottable.getRandomItems(lootparams);
                for (ItemStack stack : stacks) {
                    this.spawnAtLocation(stack, 0.0F);
                }
                if (this.level() instanceof ServerLevel serverLevel) {
                    Vec3i i3 = new Vec3i((int)Math.round(lastDelta.x * 4.0), (int)Math.round(lastDelta.y * 4.0), (int)Math.round(lastDelta.z * 4.0));
                    for (ServerPlayer player : serverLevel.getChunkSource().chunkMap.getPlayers(new ChunkPos(this.blockPosition()), false)) {
                        RLServices.NETWORK.sendToPlayer(player, new PineapplePayload(this.position().x, this.position().y, this.position().z, this.blockPosition().offset(i3), 1));
                    }
                }

                this.discard();
            } else if (this.life > 100 || this.getDeltaMovement().equals(Vec3.ZERO) || this.onGround()) {
                // Lazy reimpl of sendToChunk from VectorLib - artyrian
                if (this.level() instanceof ServerLevel serverLevel) {
                    Vec3i i3 = new Vec3i((int)Math.round(lastDelta.x * 4.0), (int)Math.round(lastDelta.y * 4.0), (int)Math.round(lastDelta.z * 4.0));
                    for (ServerPlayer player : serverLevel.getChunkSource().chunkMap.getPlayers(new ChunkPos(this.blockPosition()), false)) {
                        RLServices.NETWORK.sendToPlayer(player, new PineapplePayload(this.position().x, this.position().y, this.position().z, this.blockPosition().offset(i3), 0));
                    }
                }
                this.spawnAtLocation(new ItemStack(FFBlocks.PINEAPPLE.get()), 0.0F);
                this.discard();
            }
        }
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DATA_START_POS, BlockPos.ZERO);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag compoundTag) {
        if (compoundTag.contains("Life", ByteTag.TAG_INT)) this.life = compoundTag.getInt("Life");
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag compoundTag) {
        compoundTag.putInt("Life", this.life);
    }

    public boolean isAttackable() {
        return true;
    }
    public ItemStack getPickResult() { return new ItemStack(FFBlocks.PINEAPPLE.get()); }
}
