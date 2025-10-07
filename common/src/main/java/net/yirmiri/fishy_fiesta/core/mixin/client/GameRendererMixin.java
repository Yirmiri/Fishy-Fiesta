package net.yirmiri.fishy_fiesta.core.mixin.client;

import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
    @Shadow private void loadEffect(ResourceLocation resourceLocation) {}
    @Shadow PostChain postEffect;

//    @Inject(method = "checkEntityPostEffect", at = @At("TAIL"))
//    private void fishyFiesta$checkEntityPostEffect(Entity entity, CallbackInfo ci) {
//        if (this.postEffect == null) {
//            if (entity instanceof Player player && player.hasEffect(FFEffects.ALLUREMENT)) {
//                loadEffect(RunicLib.customid(FishyFiesta.MOD_ID, "shaders/post/allurement.json"));
//            }
//        }
//    }
}