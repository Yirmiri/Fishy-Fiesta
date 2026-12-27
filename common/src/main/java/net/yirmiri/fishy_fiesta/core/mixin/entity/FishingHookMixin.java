package net.yirmiri.fishy_fiesta.core.mixin.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.yirmiri.fishy_fiesta.common.advancement.DoubleFishAdvancement;
import net.yirmiri.fishy_fiesta.common.component.HookTypeComponent;
import net.yirmiri.fishy_fiesta.common.util.BiomeFishing;
import net.yirmiri.fishy_fiesta.common.util.FFSavedData;
import net.yirmiri.fishy_fiesta.core.init.FFLootTables;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFAdvancements;
import net.yirmiri.fishy_fiesta.core.registry.FFComponents;
import net.yirmiri.fishy_fiesta.core.registry.FFEffects;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

import java.util.List;

@Mixin(FishingHook.class)
public abstract class FishingHookMixin {
    @Final FishingHook hook = (FishingHook) (Object) this;
    @Shadow public abstract Player getPlayerOwner();

    @Shadow
    @Final
    private int luck;
    private boolean fishyFiesta$bonusWindowActive = false;
    private boolean fishyFiesta$bonusTriggeredThisCast = false;
    private long fishyFiesta$bonusWindowEnd = 0;
    private long fishyFiesta$bonusLastCheck = 0;
    private long fishyFiesta$bonusCastTime = 0;

    private HookTypeComponent getHookComponent() {
        Player player = this.getPlayerOwner();
        if (player == null) return null;

        ItemStack main = player.getMainHandItem();
        if (main.is(FFTags.ItemT.HOOKABLE)) {
            return main.get(FFComponents.HOOK_TYPE.get());
        }

        ItemStack off = player.getOffhandItem();
        if (off.is(FFTags.ItemT.HOOKABLE)) {
            return off.get(FFComponents.HOOK_TYPE.get());
        }
        return null;
    }

    private HookTypeComponent.HookMaterial getHookMaterial() {
        return getHookComponent() != null ? getHookComponent().getMaterial() : null;
    }

    private boolean isLavaFishing() {
        return getHookMaterial() != null && getHookMaterial().canLavaFish();
    }

    @ModifyVariable(method = "retrieve(Lnet/minecraft/world/item/ItemStack;)I", at = @At(value = "STORE", ordinal = 0))
    private LootTable fishyFiesta$biomeLoot(LootTable original) {
        Player player = hook.getPlayerOwner();
        Level level = hook.level();
        BlockPos pos = hook.blockPosition();

        if (player == null) return original;
        if (!(level instanceof ServerLevel server)) return original;

        ItemStack mainHand = player.getMainHandItem();
        ItemStack offHand = player.getOffhandItem();

        ItemStack rodHand = ItemStack.EMPTY;

        if (mainHand.is(FFTags.ItemT.HOOKABLE)) {
            rodHand = mainHand;
        } else if (offHand.is(FFTags.ItemT.HOOKABLE)) {
            rodHand = offHand;
        }

        if (rodHand.isEmpty()) return original;

        HookTypeComponent component = rodHand.get(FFComponents.HOOK_TYPE.get());

        if (component != null && component.getMaterial() == HookTypeComponent.HookMaterial.ANTIQUE) {
            return original;
        }

        if (component != null) {
            if (component.getMaterial().canLavaFish()) {
                if (level.getBiome(pos).is(FFTags.BiomeT.HAS_LAVA_FISHING_TABLES)) {
                    ResourceKey<LootTable> key = BiomeFishing.getModdedFishingLoot(level, pos);
                    if (key != null) {
                        return server.getServer().reloadableRegistries().getLootTable(key);
                    }
                } else {
                    if (level.dimension() == Level.NETHER) {
                        return server.getServer().reloadableRegistries().getLootTable(FFLootTables.GENERIC_NETHER_FISHING);
                    } else {
                        return server.getServer().reloadableRegistries().getLootTable(FFLootTables.GENERIC_LAVA_FISHING);
                    }
                }
                return original;
            } else {
                if (level.getBiome(pos).is(FFTags.BiomeT.HAS_MODDED_FISHING_TABLES)) {
                    ResourceKey<LootTable> key = BiomeFishing.getModdedFishingLoot(level, pos);
                    if (key != null) {
                        return server.getServer().reloadableRegistries().getLootTable(key);
                    }
                }
            }
        }
        return original;
    }

    @Inject(at = @At("TAIL"), method = "catchingFish")
    private void fishyFiesta$catchingFish(BlockPos pos, CallbackInfo ci) {
        Player player = this.getPlayerOwner();

        if (player == null) return;

        ItemStack mainHand = player.getMainHandItem();
        ItemStack offHand = player.getOffhandItem();

        ItemStack rodHand = ItemStack.EMPTY;

        if (mainHand.is(FFTags.ItemT.HOOKABLE)) {
            rodHand = mainHand;
        } else if (offHand.is(FFTags.ItemT.HOOKABLE)) {
            rodHand = offHand;
        }

        if (rodHand.isEmpty()) return;

        HookTypeComponent component = rodHand.get(FFComponents.HOOK_TYPE.get());
        if (component == null) return;

        if (component.getMaterial() == HookTypeComponent.HookMaterial.GOLDEN) {
            player.addEffect(new MobEffectInstance(FFEffects.WARDING, 50, 0, true, false));
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 30, 0, true, false));
        }
    }

    @ModifyArgs(method = "retrieve", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/RandomSource;nextInt(I)I"))
    private void fishyFiesta$retrieveRandomness(Args args) {
        HookTypeComponent.HookMaterial material = getHookMaterial();
        if (material != HookTypeComponent.HookMaterial.COPPER) return;

        int bound = args.get(0);
        if (bound == 6) {
            args.set(0, 16);
        }
    }

    @ModifyVariable(method = "catchingFish", at = @At(value = "INVOKE_ASSIGN", target = "Lnet/minecraft/util/Mth;nextInt(Lnet/minecraft/util/RandomSource;II)I", ordinal = 0))
    private int fishyFiesta$catchingFishTime(int time) {
        HookTypeComponent.HookMaterial material = getHookMaterial();

        if (material == HookTypeComponent.HookMaterial.DEBUG) {
            return (int) (time * 0.05);
        }

        if (material == HookTypeComponent.HookMaterial.COPPER) {
            return (int) (time * 0.50);
        }

        if (material == HookTypeComponent.HookMaterial.EMERALD) {
            return (int) (time * 1.06);
        }

        if (material == HookTypeComponent.HookMaterial.IRON) {
            return (int) (time * 0.93);
        }
        return time;
    }

    @ModifyVariable(method = "catchingFish", at = @At("STORE"), ordinal = 0)
    private int fishyFiesta$catchingFish(int lure) {
        HookTypeComponent.HookMaterial material = getHookMaterial();
        if (material == HookTypeComponent.HookMaterial.DEBUG) {
            return lure + 5;
        }

        Player player = this.getPlayerOwner();

        if (player != null) {
            if (player.hasEffect(FFEffects.CATCH_BOOST)) {
                return lure + player.getEffect(FFEffects.CATCH_BOOST).getAmplifier() + 1;
            }
        }
        return lure;
    }

    @ModifyArg(method = "retrieve", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/storage/loot/LootParams$Builder;withLuck(F)Lnet/minecraft/world/level/storage/loot/LootParams$Builder;"), index = 0)
    private float fishyFiesta$retrieveLuck(float luck) {
        HookTypeComponent.HookMaterial material = getHookMaterial();
        if (material == null) return luck;

        if (material == HookTypeComponent.HookMaterial.DEBUG) {
            return luck + 3;
        }

        if (material == HookTypeComponent.HookMaterial.EMERALD) {
            return luck + 2;
        }

        if (material == HookTypeComponent.HookMaterial.COPPER) {
            return luck - 4;
        }

        Player player = this.getPlayerOwner();

        if (player != null) {
            if (player.hasEffect(FFEffects.CATCH_BOOST)) {
                return luck + player.getEffect(FFEffects.CATCH_BOOST).getAmplifier() + 1;
            }
        }
        return luck;
    }

    @Inject(method = "retrieve", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;addFreshEntity(Lnet/minecraft/world/entity/Entity;)Z", ordinal = 0))
    private void fishyFiesta$retrieveMoreLoot(ItemStack stack, CallbackInfoReturnable<Integer> cir) {
        Player player = this.getPlayerOwner();

        if (hook.level().isClientSide()) return;

        if (getHookMaterial() == HookTypeComponent.HookMaterial.STEELTIDE && player.getRandom().nextFloat() < 0.22F + (player.getLuck() / 100F)) {
            ServerLevel serverLevel = (ServerLevel) hook.level();

            List<ItemStack> extraStack = serverLevel.getServer().reloadableRegistries().getLootTable(BiomeFishing.getModdedFishingLoot(serverLevel, hook.blockPosition())).getRandomItems(
                    new LootParams.Builder(serverLevel)
                            .withParameter(LootContextParams.ORIGIN, hook.position())
                            .withParameter(LootContextParams.TOOL, player.getMainHandItem())
                            .withParameter(LootContextParams.THIS_ENTITY, hook)
                            .withLuck(player.getLuck())
                            .create(LootContextParamSets.FISHING)
            );

            if (!extraStack.isEmpty()) {
                extraStack.getFirst().setCount(1);
                ItemEntity itementity = new ItemEntity(serverLevel, hook.getX(), hook.getY(), hook.getZ(), extraStack.getFirst());

                double d0 = player.getX() - hook.getX();
                double d1 = player.getY() - hook.getY();
                double d2 = player.getZ() - hook.getZ();

                itementity.setDeltaMovement(d0 * 0.1, d1 * 0.1 + Math.sqrt(Math.sqrt(d0 * d0 + d1 * d1 + d2 * d2)) * 0.08, d2 * 0.1);
                serverLevel.addFreshEntity(itementity);

                if (player instanceof ServerPlayer serverPlayer) {
                    ((DoubleFishAdvancement) FFAdvancements.DOUBLE_FISH.get()).trigger(serverPlayer);
                }
            }
        }
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void fishyFiesta$init(CallbackInfo ci) {
        fishyFiesta$bonusCastTime = hook.level().getGameTime();
        fishyFiesta$bonusTriggeredThisCast = false;
        fishyFiesta$bonusWindowActive = false;
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void fishyFiesta$tickBonus(CallbackInfo ci) {
        if (hook.level().isClientSide()) return;

        if (getHookMaterial() != HookTypeComponent.HookMaterial.ILMENITE) return;

        Player player = this.getPlayerOwner();
        if (player == null) return;
        if (!hook.isInWater() || fishyFiesta$bonusWindowActive || fishyFiesta$bonusTriggeredThisCast) return;

        long time = hook.level().getGameTime();

        if (fishyFiesta$bonusWindowActive && time > fishyFiesta$bonusWindowEnd) {
            hook.level().playSound(null, hook.getX(), hook.getY(), hook.getZ(),
                    SoundEvents.AMETHYST_BLOCK_BREAK, SoundSource.PLAYERS, 1.0F, 1.0F); //todo fail sound

            fishyFiesta$bonusWindowActive = false;
        }

        if (time - fishyFiesta$bonusCastTime < 40) return;
        if (time - fishyFiesta$bonusLastCheck < 100) return;
        fishyFiesta$bonusLastCheck = time;

        if (player.getRandom().nextFloat() < 0.30F) {
            fishyFiesta$bonusWindowActive = true;
            fishyFiesta$bonusTriggeredThisCast = true;
            fishyFiesta$bonusWindowEnd = time + 20;

            hook.level().playSound(null, hook.getX(), hook.getY(), hook.getZ(),
                    SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 1.0F, 1.0F); //todo start sound
        }
    }

    @Inject(method = "retrieve", at = @At("HEAD"), cancellable = true)
    private void fishyFiesta$retrieveBonus(ItemStack stack, CallbackInfoReturnable<Integer> cir) {
        if (hook.level().isClientSide()) return;

        if (getHookMaterial() != HookTypeComponent.HookMaterial.ILMENITE) return;

        Player player = this.getPlayerOwner();
        if (player == null) return;

        long time = hook.level().getGameTime();

        if (fishyFiesta$bonusWindowActive) {
            if (time <= fishyFiesta$bonusWindowEnd) {
                player.addEffect(new MobEffectInstance(FFEffects.CATCH_BOOST, 600, 0, false, true));

                hook.level().playSound(null, hook.getX(), hook.getY(), hook.getZ(),
                        SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 1.0F, 1.0F); //todo win sound

                fishyFiesta$bonusWindowActive = false;
                cir.setReturnValue(0);
            } else {
                fishyFiesta$bonusWindowActive = false;
            }
        }
    }

    @Inject(method = "retrieve", at = @At("RETURN"))
    private void fishyFiesta$removeBonus(ItemStack stack, CallbackInfoReturnable<Integer> cir) {
        Player player = this.getPlayerOwner();

        if (player.hasEffect(FFEffects.CATCH_BOOST)) {
            player.removeEffect(FFEffects.CATCH_BOOST);
        }
    }

    // Ported directly from Frontiers with little changes - if there's issues contact Artyrian
    @ModifyVariable(method = "retrieve", at = @At("STORE"))
    private List<ItemStack> fishyFiesta$interceptForBottleMessage(List<ItemStack> list) {
        // Can only attempt to fish up a bottle if the list is 1 & in a valid biome
        Holder<Biome> biome = hook.level().getBiome(hook.blockPosition());
        boolean in_valid_area = (biome.is(FFTags.BiomeT.BOTTLED_MESSAGE_COMPATIBLE));
        if (list.size() == 1 && in_valid_area) {
            int max = 50;
            Player playerEntity = this.getPlayerOwner();
            float comboLuck = Math.clamp((float)this.luck + playerEntity.getLuck(), 0.0F, 3.0F);

            float arbit = (float)hook.level().getRandom().nextIntBetweenInclusive(0, max);

            if (arbit <= comboLuck) {
                MinecraftServer server = hook.level().getServer();
                if (server != null) {
                    FFSavedData serverState = FFSavedData.getServerState(server);

                    List<ItemStack> copy = List.copyOf(serverState.bottleItems);
                    if (!copy.isEmpty()) {
                        int listpos = hook.level().getRandom().nextIntBetweenInclusive(0, copy.size() - 1);

                        ItemStack returnable = copy.get(listpos);
                        serverState.bottleItems.remove(listpos);

                        return List.of(returnable);
                    }
                }
            }
        }
        return list;
    }

    @Redirect(method = { "tick", "catchingFish", "getOpenWaterTypeForBlock" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/material/FluidState;is(Lnet/minecraft/tags/TagKey;)Z"))
    private boolean fishyFiesta$maRodLikesDaLava(FluidState state, net.minecraft.tags.TagKey<?> tag) {
        if (!(getHookMaterial() == HookTypeComponent.HookMaterial.OBSIDIAN) && state.is(FluidTags.WATER)) return true;
        return (isLavaFishing() || getHookMaterial() == HookTypeComponent.HookMaterial.DEBUG) && state.is(FluidTags.LAVA);
    }

    @Redirect(method = "getOpenWaterTypeForBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;getFluidState()Lnet/minecraft/world/level/material/FluidState;"))
    private FluidState fishyFiesta$getOpenWaterTypeForBlock(BlockState state) {
        return state.getFluidState();
    }

    @Redirect(method = "catchingFish", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/projectile/FishingHook;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V"))
    private void fishyFiesta$lavaSound(FishingHook instance, SoundEvent sound, float volume, float pitch) {
        if ((isLavaFishing() || getHookMaterial() == HookTypeComponent.HookMaterial.DEBUG) && hook.isInLava() && sound == SoundEvents.FISHING_BOBBER_SPLASH) {
            instance.playSound(SoundEvents.LAVA_POP, volume + 0.5F, pitch + 0.2F); //todo sound design
            return;
        }
        instance.playSound(sound, volume, pitch);
    }

    @Redirect(method = "catchingFish", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;sendParticles(Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I"))
    private int fishyFiesta$lavaParticles(ServerLevel level, ParticleOptions particle, double x, double y, double z, int count, double dx, double dy, double dz, double speed) {
        //todo particle textures
        if ((isLavaFishing() || getHookMaterial() == HookTypeComponent.HookMaterial.DEBUG) && hook.isInLava()) {
            return level.sendParticles(ParticleTypes.FLAME, x, y, z, count, dx, dy, dz, speed);
        }
        return level.sendParticles(particle, x, y, z, count, dx, dy, dz, speed);
    }
}