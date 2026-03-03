package net.yirmiri.fishy_fiesta.core.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.yirmiri.fishy_fiesta.common.advancement.DoubleFishAdvancement;
import net.yirmiri.fishy_fiesta.common.component.HookTypeComponent;
import net.yirmiri.fishy_fiesta.common.util.FFUtil;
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

        if (component != null && component.getMaterial() == HookTypeComponent.HookMaterial.CORRODED) {
            return original;
        }

        if (component != null) {
            if (component.getMaterial().canLavaFish()) {
                if (level.getBiome(pos).is(FFTags.BiomeT.HAS_LAVA_FISHING_TABLES)) {
                    ResourceKey<LootTable> key = FFUtil.getModdedFishingLoot(level, pos);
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
                    ResourceKey<LootTable> key = FFUtil.getModdedFishingLoot(level, pos);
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
    private void fishyFiesta$retrieve(Args args) {
        HookTypeComponent.HookMaterial material = getHookMaterial();
        if (material != HookTypeComponent.HookMaterial.AMETHYST) return;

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
            return (int) (time * 1.08);
        }

        if (material == HookTypeComponent.HookMaterial.IRON) {
            return (int) (time * 0.92);
        }
        return time;
    }

    @ModifyVariable(method = "catchingFish", at = @At("STORE"), ordinal = 0)
    private int fishyFiesta$catchingFish(int lure) {
        HookTypeComponent.HookMaterial material = getHookMaterial();
        if (material == HookTypeComponent.HookMaterial.DEBUG) {
            return lure + 5;
        }
        if (material == HookTypeComponent.HookMaterial.ILMENITE) {
            return lure + 1;
        }
        if (material == HookTypeComponent.HookMaterial.DIAMOND && hook.getY() <= FFUtil.CAVERN_START) {
            return lure + 1;
        }
        return lure;
    }

    @ModifyArg(method = "retrieve", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/storage/loot/LootParams$Builder;withLuck(F)Lnet/minecraft/world/level/storage/loot/LootParams$Builder;"), index = 0)
    private float fishyFiesta$retrieve(float luck) {
        HookTypeComponent.HookMaterial material = getHookMaterial();
        if (material == null) return luck;

        if (material == HookTypeComponent.HookMaterial.DEBUG) {
            return luck + 3;
        }

        if (material == HookTypeComponent.HookMaterial.DIAMOND) {
            return luck + 1;
        }

        if (material == HookTypeComponent.HookMaterial.EMERALD) {
            return luck + 2;
        }

        if (material == HookTypeComponent.HookMaterial.COPPER) {
            return luck - 3;
        }
        return luck;
    }

    @Inject(method = "retrieve", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;addFreshEntity(Lnet/minecraft/world/entity/Entity;)Z", ordinal = 0))
    private void fishyFiesta$retrieve(ItemStack stack, CallbackInfoReturnable<Integer> cir) {
        Player player = this.getPlayerOwner();

        if (hook.level().isClientSide()) return;

        if (getHookMaterial() == HookTypeComponent.HookMaterial.STEELTIDE && player.getRandom().nextFloat() < 0.22F + (player.getLuck() / 100F)) {
            ServerLevel serverLevel = (ServerLevel) hook.level();

            List<ItemStack> extraStack = serverLevel.getServer().reloadableRegistries().getLootTable(FFUtil.getModdedFishingLoot(serverLevel, hook.blockPosition())).getRandomItems(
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