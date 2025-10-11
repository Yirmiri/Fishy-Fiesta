package net.yirmiri.fishy_fiesta.core.init;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.yirmiri.fishy_fiesta.core.registry.FFBiomes;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

public class FFSurfaceRules {
    private static final SurfaceRules.RuleSource DUNE_SAND = makeStateRule(FFBlocks.DUNE_SAND.get());
    private static final SurfaceRules.RuleSource SANDSTONE = makeStateRule(Blocks.SANDSTONE);

    private static SurfaceRules.RuleSource makeStateRule(Block block) {
        return SurfaceRules.state(block.defaultBlockState());
    }

    public static SurfaceRules.RuleSource loadSurfaceRules() {
        SurfaceRules.RuleSource dunesRule = SurfaceRules.ifTrue(
                SurfaceRules.isBiome(FFBiomes.DUNES),
                SurfaceRules.sequence(SurfaceRules.ifTrue(SurfaceRules.ON_CEILING, SANDSTONE), DUNE_SAND)
        );
        return SurfaceRules.ifTrue(SurfaceRules.abovePreliminarySurface(), SurfaceRules.sequence(dunesRule));
    }
}
