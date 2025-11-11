package net.yirmiri.fishy_fiesta.core.init;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.yirmiri.fishy_fiesta.core.registry.FFBiomes;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

public class FFSurfaceRules {
    private static final SurfaceRules.RuleSource DUNE_SAND = makeStateRule(FFBlocks.DUNE_SAND.get());
    private static final SurfaceRules.RuleSource SAND = makeStateRule(Blocks.SAND);
    private static final SurfaceRules.RuleSource SANDSTONE = makeStateRule(Blocks.SANDSTONE);

    private static SurfaceRules.RuleSource makeStateRule(Block block) {
        return SurfaceRules.state(block.defaultBlockState());
    }

    public static SurfaceRules.RuleSource loadSurfaceRules() {
        return SurfaceRules.sequence(
                loadDunesRules(),
                loadKelpForestRules()
        );
    }

    public static SurfaceRules.RuleSource loadDunesRules() {
        SurfaceRules.RuleSource duneRules = SurfaceRules.ifTrue(SurfaceRules.isBiome(FFBiomes.DUNES), SurfaceRules.sequence(
                SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, DUNE_SAND),
                SurfaceRules.ifTrue(SurfaceRules.ON_CEILING, SANDSTONE),
                SurfaceRules.ifTrue(SurfaceRules.DEEP_UNDER_FLOOR, SANDSTONE),
                SurfaceRules.ifTrue(SurfaceRules.VERY_DEEP_UNDER_FLOOR, SANDSTONE)
        ));
        return SurfaceRules.ifTrue(SurfaceRules.abovePreliminarySurface(), duneRules);
    }

    public static SurfaceRules.RuleSource loadKelpForestRules() {
        SurfaceRules.RuleSource duneRules = SurfaceRules.ifTrue(SurfaceRules.isBiome(FFBiomes.SCARLET_SHALLOWS), SurfaceRules.sequence(
                SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, SAND),
                SurfaceRules.ifTrue(SurfaceRules.ON_CEILING, SANDSTONE),
                SurfaceRules.ifTrue(SurfaceRules.DEEP_UNDER_FLOOR, SANDSTONE),
                SurfaceRules.ifTrue(SurfaceRules.VERY_DEEP_UNDER_FLOOR, SANDSTONE)
        ));
        return SurfaceRules.ifTrue(SurfaceRules.abovePreliminarySurface(), duneRules);
    }
}
