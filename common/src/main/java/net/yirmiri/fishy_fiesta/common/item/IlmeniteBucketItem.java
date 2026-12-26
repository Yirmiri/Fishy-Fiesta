package net.yirmiri.fishy_fiesta.common.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.animal.goat.Goat;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BucketPickup;
import net.minecraft.world.level.block.LiquidBlockContainer;
import net.minecraft.world.level.block.PowderSnowBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.yirmiri.fishy_fiesta.common.advancement.FillIlmeniteBucketAdvancement;
import net.yirmiri.fishy_fiesta.core.registry.FFAdvancements;
import net.yirmiri.fishy_fiesta.core.registry.FFComponents;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;
import org.apache.commons.lang3.math.Fraction;

public class IlmeniteBucketItem extends Item {
    private final int barColor;
    public static final int MAX_USES = 8;
    private final Fluid content;

    public IlmeniteBucketItem(int barColor, Fluid content, Properties properties) {
        super(properties.component(FFComponents.USES_LEFT.get(), 0));
        this.barColor = barColor;
        this.content = content;
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        int usesLeft = stack.getOrDefault(FFComponents.USES_LEFT.get(), 0);
        return stack.getItem() != FFItems.ILMENITE_BUCKET.get() && usesLeft > 0 && usesLeft < MAX_USES;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return Math.min(1 + Mth.mulAndTruncate(Fraction.getFraction(stack.getOrDefault(FFComponents.USES_LEFT.get(), 0), MAX_USES), 12), 13);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return barColor;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        int usesLeft = stack.getOrDefault(FFComponents.USES_LEFT.get(), 0);
        BlockHitResult hitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);

        if (hitResult.getType() != HitResult.Type.BLOCK) {
            return InteractionResultHolder.pass(stack);
        }

        BlockPos pos = hitResult.getBlockPos();

        if (!level.mayInteract(player, pos) || !player.mayUseItemAt(pos.relative(hitResult.getDirection()), hitResult.getDirection(), stack)) {
            return InteractionResultHolder.fail(stack);
        }

        if ((player.isCrouching() || this.content == Fluids.EMPTY) && usesLeft < MAX_USES) {
            BlockState state = level.getBlockState(pos);

            if (state.getBlock() instanceof PowderSnowBlock) {
                level.setBlock(pos, net.minecraft.world.level.block.Blocks.AIR.defaultBlockState(), 11);

                if (this.content == Fluids.EMPTY) {
                    for (ItemStack invStack : player.getInventory().items) {
                        if (invStack.getItem() == FFItems.ILMENITE_POWDER_SNOW_BUCKET.get()) {
                            int invUses = invStack.getOrDefault(FFComponents.USES_LEFT.get(), 0);
                            if (invUses < MAX_USES) {
                                invStack.set(FFComponents.USES_LEFT.get(), invUses + 1);
                                player.playSound(SoundEvents.BUCKET_FILL_POWDER_SNOW, 1.0F, 1.0F);
                                level.gameEvent(player, GameEvent.FLUID_PICKUP, pos);
                                return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
                            }
                        }
                    }

                    ItemStack newStack = new ItemStack(FFItems.ILMENITE_POWDER_SNOW_BUCKET.get());
                    newStack.set(FFComponents.USES_LEFT.get(), 1);

                    player.playSound(SoundEvents.BUCKET_FILL_POWDER_SNOW, 1.0F, 1.0F);
                    level.gameEvent(player, GameEvent.FLUID_PICKUP, pos);

                    if (stack.getCount() > 1) {
                        stack.shrink(1);
                        if (!player.getInventory().add(newStack)) {
                            player.drop(newStack, false);
                        }
                        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
                    }

                    return InteractionResultHolder.sidedSuccess(newStack, level.isClientSide());
                }
            }

            if (state.getBlock() instanceof BucketPickup pickup) {
                Fluid fluidType = level.getFluidState(pos).getType();

                if (!level.getFluidState(pos).isSource()) {
                    return InteractionResultHolder.fail(stack);
                }

                if (this.content == Fluids.EMPTY || fluidType == this.content) {
                    if (!pickup.pickupBlock(player, level, pos, state).isEmpty()) {

                        Fluid resultFluid = fluidType;

                        if (this.content == Fluids.EMPTY) {
                            for (ItemStack invStack : player.getInventory().items) {
                                if ((resultFluid == Fluids.WATER && invStack.getItem() == FFItems.ILMENITE_WATER_BUCKET.get()) ||
                                        (resultFluid == Fluids.LAVA && invStack.getItem() == FFItems.ILMENITE_LAVA_BUCKET.get())) {
                                    int invUses = invStack.getOrDefault(FFComponents.USES_LEFT.get(), 0);
                                    if (invUses < MAX_USES) {
                                        invStack.set(FFComponents.USES_LEFT.get(), invUses + 1);
                                        player.playSound(resultFluid == Fluids.LAVA ? SoundEvents.BUCKET_FILL_LAVA : SoundEvents.BUCKET_FILL, 1.0F, 1.0F);
                                        level.gameEvent(player, GameEvent.FLUID_PICKUP, pos);
                                        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
                                    }
                                }
                            }

                            ItemStack newStack;
                            if (resultFluid == Fluids.WATER) {
                                newStack = new ItemStack(FFItems.ILMENITE_WATER_BUCKET.get());
                            } else if (resultFluid == Fluids.LAVA) {
                                newStack = new ItemStack(FFItems.ILMENITE_LAVA_BUCKET.get());
                            } else {
                                return InteractionResultHolder.fail(stack);
                            }
                            newStack.set(FFComponents.USES_LEFT.get(), 1);

                            player.playSound(resultFluid == Fluids.LAVA ? SoundEvents.BUCKET_FILL_LAVA : SoundEvents.BUCKET_FILL, 1.0F, 1.0F);
                            level.gameEvent(player, GameEvent.FLUID_PICKUP, pos);

                            if (stack.getCount() > 1) {
                                stack.shrink(1);
                                if (!player.getInventory().add(newStack)) {
                                    player.drop(newStack, false);
                                }
                                return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
                            }

                            return InteractionResultHolder.sidedSuccess(newStack, level.isClientSide());
                        }

                        stack.set(FFComponents.USES_LEFT.get(), usesLeft + 1);

                        if (usesLeft + 1 >= MAX_USES && player instanceof ServerPlayer serverPlayer) {
                            ((FillIlmeniteBucketAdvancement) FFAdvancements.FILL_ILMENITE_BUCKET.get()).trigger(serverPlayer);
                        }

                        player.awardStat(Stats.ITEM_USED.get(this));
                        player.playSound(resultFluid == Fluids.LAVA ? SoundEvents.BUCKET_FILL_LAVA : SoundEvents.BUCKET_FILL, 1.0F, 1.0F);
                        level.gameEvent(player, GameEvent.FLUID_PICKUP, pos);

                        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
                    }
                }
            }
        }

        if (!player.isCrouching() && this.content != Fluids.EMPTY && usesLeft > 0) {
            BlockState state = level.getBlockState(pos);
            BlockPos placePos = state.canBeReplaced(this.content) ? pos : pos.relative(hitResult.getDirection());

            if (this.content == Fluids.WATER && state.getBlock() instanceof LiquidBlockContainer container) {
                if (container.canPlaceLiquid(player, level, pos, state, Fluids.WATER)) {
                    container.placeLiquid(level, pos, state, Fluids.WATER.defaultFluidState());
                    level.playSound(player, pos, SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);
                }

                int newUses = usesLeft - 1;
                if (newUses <= 0) {
                    ItemStack newStack = new ItemStack(FFItems.ILMENITE_BUCKET.get());
                    return InteractionResultHolder.sidedSuccess(newStack, level.isClientSide());
                }

                stack.set(FFComponents.USES_LEFT.get(), newUses);
                return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
            }

            if (this.emptyContents(player, level, placePos)) {
                int newUses = usesLeft - 1;

                if (newUses <= 0) {
                    ItemStack newStack = new ItemStack(FFItems.ILMENITE_BUCKET.get());
                    return InteractionResultHolder.sidedSuccess(newStack, level.isClientSide());
                }

                stack.set(FFComponents.USES_LEFT.get(), newUses);

                player.awardStat(Stats.ITEM_USED.get(this));
                level.gameEvent(player, GameEvent.FLUID_PLACE, placePos);

                return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
            }
        }

        if (this.content == Fluids.EMPTY && !player.isCrouching()) {
            for (LivingEntity entity : level.getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(2.0D))) {
                if (entity instanceof Cow || entity instanceof Goat) {

                    for (ItemStack invStack : player.getInventory().items) {
                        if (invStack.getItem() == FFItems.ILMENITE_MILK_BUCKET.get()) {
                            int invUses = invStack.getOrDefault(FFComponents.USES_LEFT.get(), 0);
                            if (invUses < MAX_USES) {
                                invStack.set(FFComponents.USES_LEFT.get(), invUses + 1);
                                player.playSound(SoundEvents.COW_MILK, 1.0F, 1.0F);
                                return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
                            }
                        }
                    }

                    ItemStack newStack = new ItemStack(FFItems.ILMENITE_MILK_BUCKET.get());
                    newStack.set(FFComponents.USES_LEFT.get(), 1);

                    player.playSound(SoundEvents.COW_MILK, 1.0F, 1.0F);

                    if (stack.getCount() > 1) {
                        stack.shrink(1);
                        if (!player.getInventory().add(newStack)) {
                            player.drop(newStack, false);
                        }
                        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
                    }

                    return InteractionResultHolder.sidedSuccess(newStack, level.isClientSide());
                }
            }
        }
        return InteractionResultHolder.fail(stack);
    }

    public boolean emptyContents(Player player, Level level, BlockPos pos) {
        if (!(content instanceof FlowingFluid flowing)) return false;

        BlockState state = level.getBlockState(pos);

        if (state.getBlock() instanceof LiquidBlockContainer container) {
            if (container.canPlaceLiquid(player, level, pos, state, content)) {
                container.placeLiquid(level, pos, state, flowing.defaultFluidState());
                level.playSound(player, pos, content == Fluids.LAVA ? SoundEvents.BUCKET_EMPTY_LAVA : SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);
                return true;
            }
        }

        if (level.dimensionType().ultraWarm() && content == Fluids.WATER) {
            int i = pos.getX();
            int j = pos.getY();
            int k = pos.getZ();
            level.playSound(player, pos, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 0.5F, 2.6F + (level.random.nextFloat() - level.random.nextFloat()) * 0.8F);

            for (int l = 0; l < 8; ++l) {
                level.addParticle(ParticleTypes.LARGE_SMOKE, (double) i + Math.random(), (double) j + Math.random(), (double) k + Math.random(), 0.0F, 0.0F, 0.0F);
            }
            return true;
        }

        if (state.getFluidState().getType() == this.content) {
            level.playSound(player, pos, content == Fluids.LAVA ? SoundEvents.BUCKET_EMPTY_LAVA : SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);
            return true;
        }

        if (!state.canBeReplaced(content) && !state.isAir()) {
            return false;
        }

        if (!level.isClientSide && state.canBeReplaced(content) && !state.liquid()) {
            level.destroyBlock(pos, true);
        }

        if (!level.setBlock(pos, content.defaultFluidState().createLegacyBlock(), 11)) {
            return false;
        }

        level.playSound(player, pos, content == Fluids.LAVA ? SoundEvents.BUCKET_EMPTY_LAVA : SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);
        return true;
    }
}