package net.yirmiri.fishy_fiesta.core.mixin;

import net.azurune.runiclib.core.register.RLMobEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.yirmiri.fishy_fiesta.common.advancement.DoubleFishAdvancement;
import net.yirmiri.fishy_fiesta.common.component.HookTypeComponent;
import net.yirmiri.fishy_fiesta.core.registry.FFAdvancements;
import net.yirmiri.fishy_fiesta.core.registry.FFComponents;
import net.yirmiri.fishy_fiesta.core.registry.FFEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

import java.util.List;

@Mixin(FishingHook.class)
public abstract class FishingHookMixin {
    @Shadow public abstract Player getPlayerOwner();

    @Inject(at = @At("TAIL"), method = "catchingFish")
    private void fishyFiesta$catchingFish(BlockPos pos, CallbackInfo ci) {
        Player player = this.getPlayerOwner();

        if (player == null) return;
        if (!player.getMainHandItem().has(FFComponents.HOOK_TYPE.get())) return;

        HookTypeComponent component = player.getMainHandItem().get(FFComponents.HOOK_TYPE.get());
        if (component == null) return;

        if (component.getMaterial() == HookTypeComponent.HookMaterial.AMETHYST) {
            player.addEffect(new MobEffectInstance(FFEffects.WARDING, 60, 0, true, false));
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 30, 0, true, false));
        }
    }

    @ModifyArgs(method = "retrieve", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/RandomSource;nextInt(I)I"))
    private void fishyFiesta$retrieve(Args args) {
        Player player = this.getPlayerOwner();

        if (player == null) return;
        if (!player.getMainHandItem().has(FFComponents.HOOK_TYPE.get())) return;

        HookTypeComponent component = player.getMainHandItem().get(FFComponents.HOOK_TYPE.get());
        if (component == null) return;

        if (component.getMaterial() == HookTypeComponent.HookMaterial.GOLDEN) {
            int bound = args.get(0);
            if (bound == 6) {
                args.set(0, 16);
            }
        }
    }

    @ModifyArgs(method = "catchingFish", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Mth;nextInt(Lnet/minecraft/util/RandomSource;II)I"))
    private void fishyFiesta$catchingFish(Args args) {
        Player player = this.getPlayerOwner();

        if (player == null) return;
        if (!player.getMainHandItem().has(FFComponents.HOOK_TYPE.get())) return;

        HookTypeComponent component = player.getMainHandItem().get(FFComponents.HOOK_TYPE.get());
        if (component == null) return;

        if (component.getMaterial() == HookTypeComponent.HookMaterial.COPPER) {
            int min = args.get(1);
            int max = args.get(2);

            if (min == 100 && max == 500) {
                args.set(1, 50);
            }
        }
    }

    @ModifyVariable(method = "catchingFish", at = @At("STORE"), ordinal = 0)
    private int fishyFiesta$catchingFish(int lure) {
        Player player = this.getPlayerOwner();

        if (player == null) return lure;
        if (!player.getMainHandItem().has(FFComponents.HOOK_TYPE.get())) return lure;

        HookTypeComponent component = player.getMainHandItem().get(FFComponents.HOOK_TYPE.get());

        if (component == null) return lure;

        if (component.getMaterial() == HookTypeComponent.HookMaterial.IRON) {
            return lure + 1;
        }

        if (component.getMaterial() == HookTypeComponent.HookMaterial.COPPER) {
            return lure + 2;
        }
        return lure;
    }

    @ModifyArg(method = "retrieve", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/storage/loot/LootParams$Builder;withLuck(F)Lnet/minecraft/world/level/storage/loot/LootParams$Builder;"), index = 0)
    private float fishyFiesta$retrieve(float luck) {
        Player player = this.getPlayerOwner();

        if (player == null) return luck;

        HookTypeComponent component = player.getMainHandItem().get(FFComponents.HOOK_TYPE.get());

        if (!player.getMainHandItem().has(FFComponents.HOOK_TYPE.get())) return luck;
        if (component == null) return luck;

        if (component.getMaterial() == HookTypeComponent.HookMaterial.ILMENITE) {
            return luck + 1;
        }

        if (component.getMaterial() == HookTypeComponent.HookMaterial.COPPER) {
            return luck - 2;
        }
        return luck;
    }

    @Inject(method = "retrieve", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;addFreshEntity(Lnet/minecraft/world/entity/Entity;)Z", ordinal = 0))
    private void fishyFiesta$retrieve(ItemStack stack, CallbackInfoReturnable<Integer> cir) {
        FishingHook fishingHook = (FishingHook) (Object) this;
        Player player = this.getPlayerOwner();

        if (fishingHook.level().isClientSide()) return;
        if (player == null) return;
        if (!player.getMainHandItem().has(FFComponents.HOOK_TYPE.get())) return;

        HookTypeComponent component = player.getMainHandItem().get(FFComponents.HOOK_TYPE.get());
        if (component == null) return;

        if (component.getMaterial() == HookTypeComponent.HookMaterial.PRISMATIC && player.getRandom().nextFloat() < 0.22F + (player.getLuck() / 100F)) {
            ServerLevel serverLevel = (ServerLevel) fishingHook.level();

            List<ItemStack> extraStack = serverLevel.getServer().reloadableRegistries().getLootTable(BuiltInLootTables.FISHING).getRandomItems(
                    new LootParams.Builder(serverLevel)
                            .withParameter(LootContextParams.ORIGIN, fishingHook.position())
                            .withParameter(LootContextParams.TOOL, player.getMainHandItem())
                            .withParameter(LootContextParams.THIS_ENTITY, fishingHook)
                            .withLuck(player.getLuck())
                            .create(LootContextParamSets.FISHING)
            );

            if (!extraStack.isEmpty()) {
                extraStack.getFirst().setCount(1);
                ItemEntity itementity = new ItemEntity(serverLevel, fishingHook.getX(), fishingHook.getY(), fishingHook.getZ(), extraStack.getFirst());

                double d0 = player.getX() - fishingHook.getX();
                double d1 = player.getY() - fishingHook.getY();
                double d2 = player.getZ() - fishingHook.getZ();

                itementity.setDeltaMovement(d0 * 0.1, d1 * 0.1 + Math.sqrt(Math.sqrt(d0 * d0 + d1 * d1 + d2 * d2)) * 0.08, d2 * 0.1);
                serverLevel.addFreshEntity(itementity);

                if (player instanceof ServerPlayer serverPlayer) {
                    ((DoubleFishAdvancement) FFAdvancements.DOUBLE_FISH.get()).trigger(serverPlayer);
                }
            }
        }
    }
}

