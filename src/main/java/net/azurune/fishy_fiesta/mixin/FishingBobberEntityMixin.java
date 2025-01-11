package net.azurune.fishy_fiesta.mixin;

import net.azurune.fishy_fiesta.util.FishyFiestaUtil;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.FishingBobberEntity;
import net.minecraft.loot.LootTable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(FishingBobberEntity.class)
public abstract class FishingBobberEntityMixin {

    @Shadow public abstract @Nullable PlayerEntity getPlayerOwner();

    @ModifyArg(at = @At(value = "INVOKE", target = "Lnet/minecraft/registry/ReloadableRegistries$Lookup;getLootTable(Lnet/minecraft/registry/RegistryKey;)Lnet/minecraft/loot/LootTable;"), method = "use")
    private RegistryKey<LootTable> fishyFiesta$use(RegistryKey<LootTable> key) {
        PlayerEntity player = getPlayerOwner();
        if (player != null) {
            BlockPos pos = player.getBlockPos();
            World world = player.getWorld();
            if (FishyFiestaUtil.canGetModdedFishingLoot(world, pos)) {
                return FishyFiestaUtil.getModdedFishingLoot(world, pos);
            } else return key;
        }
        else return key;
    }
}