package net.yirmiri.fishy_fiesta.core.mixin;

import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.structures.OceanMonumentStructure;
import net.yirmiri.fishy_fiesta.core.init.FFTags;
import net.yirmiri.fishy_fiesta.core.registry.FFBiomes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(OceanMonumentStructure.class)
public class OceanMonumentStructureMixin {

    @Inject(method = "findGenerationPoint(Lnet/minecraft/world/level/levelgen/structure/Structure$GenerationContext;)Ljava/util/Optional;", at = @At(value = "HEAD"), cancellable = true)
    private void fishyFiesta$findGenerationPoint(Structure.GenerationContext ctx, CallbackInfoReturnable<Optional<Structure.GenerationStub>> cir) {
        int chunkX = ctx.chunkPos().getBlockX(9);
        int chunkZ = ctx.chunkPos().getBlockZ(9);

        for (Holder<Biome> biome : ctx.biomeSource().getBiomesWithin(chunkX, ctx.chunkGenerator().getSeaLevel(), chunkZ, 29, ctx.randomState().sampler())) {
            if (biome.is(FFTags.BiomeT.DISABLES_OCEAN_MONUMENTS)) {
                cir.setReturnValue(Optional.empty());
            }
        }
    }
}
