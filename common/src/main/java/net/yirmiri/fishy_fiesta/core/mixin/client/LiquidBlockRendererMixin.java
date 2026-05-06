package net.yirmiri.fishy_fiesta.core.mixin.client;

import net.minecraft.client.renderer.block.LiquidBlockRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LiquidBlockRenderer.class)
public abstract class LiquidBlockRendererMixin {

//    @Inject(method = "shouldRenderFace", at = @At("HEAD"), cancellable = true)
//    private static void fishyFiesta$shouldRenderFace(BlockAndTintGetter level, BlockPos pos, FluidState fluidState, BlockState blockState, Direction side, FluidState neighborFluid, CallbackInfoReturnable<Boolean> cir) {
//        if (side != Direction.UP && level.getBlockState(pos.relative(side)).is(FFTags.BlockT.WATER_OVERLAY_BLACKLISTED)) {
//            cir.setReturnValue(false);
//        }
//    }
}