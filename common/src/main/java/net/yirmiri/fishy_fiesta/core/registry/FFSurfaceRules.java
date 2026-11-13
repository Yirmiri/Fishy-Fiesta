package net.yirmiri.fishy_fiesta.core.registry;

import net.minecraft.util.KeyDispatchDataCodec;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.SurfaceRules;

public class FFSurfaceRules {
    private static final SurfaceRules.RuleSource MUCKTUFF = makeStateRule(FFBlocks.MUCKTUFF.get());
    private static final SurfaceRules.RuleSource DUNE_SAND = makeStateRule(FFBlocks.DUNE_SAND.get());
    private static final SurfaceRules.RuleSource SAND = makeStateRule(Blocks.SAND);
    private static final SurfaceRules.RuleSource SANDSTONE = makeStateRule(Blocks.SANDSTONE);
    private static final SurfaceRules.RuleSource GHOSTWEAVE = makeStateRule(FFBlocks.GHOSTWEAVE.get());
    private static final SurfaceRules.RuleSource COLD_THERMOSLATE = makeStateRule(FFBlocks.COLD_THERMOSLATE.get());

    private static SurfaceRules.RuleSource makeStateRule(Block block) {
        return SurfaceRules.state(block.defaultBlockState());
    }

    public static SurfaceRules.RuleSource brineBands() {
        return new BrineBandsRuleSource();
    }

    public static SurfaceRules.RuleSource loadSurfaceRules() {
        return SurfaceRules.sequence(
                loadBrinelands(),
                loadDeepEnd()
        );
    }

    public static SurfaceRules.RuleSource loadBrinelands() {
        SurfaceRules.RuleSource brineRules = SurfaceRules.ifTrue(
                SurfaceRules.isBiome(FFBiomes.BRINELANDS),
                SurfaceRules.sequence(
                        SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, brineBands()),
                        SurfaceRules.ifTrue(SurfaceRules.UNDER_FLOOR, brineBands()),
                        SurfaceRules.ifTrue(SurfaceRules.DEEP_UNDER_FLOOR, brineBands()),
                        SurfaceRules.ifTrue(SurfaceRules.VERY_DEEP_UNDER_FLOOR, brineBands()),
                        SurfaceRules.ifTrue(SurfaceRules.ON_CEILING, brineBands()),
                        SurfaceRules.ifTrue(SurfaceRules.UNDER_CEILING, brineBands())
                )
        );
        return SurfaceRules.ifTrue(SurfaceRules.abovePreliminarySurface(), brineRules);
    }

    public static SurfaceRules.RuleSource loadDeepEnd() {
        SurfaceRules.RuleSource brineRules = SurfaceRules.ifTrue(
                SurfaceRules.isBiome(FFBiomes.DEEP_END),
                SurfaceRules.sequence(
                        SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, GHOSTWEAVE),
                        SurfaceRules.ifTrue(SurfaceRules.UNDER_FLOOR, COLD_THERMOSLATE),
                        SurfaceRules.ifTrue(SurfaceRules.DEEP_UNDER_FLOOR, COLD_THERMOSLATE),
                        SurfaceRules.ifTrue(SurfaceRules.VERY_DEEP_UNDER_FLOOR, COLD_THERMOSLATE),
                        SurfaceRules.ifTrue(SurfaceRules.ON_CEILING, COLD_THERMOSLATE),
                        SurfaceRules.ifTrue(SurfaceRules.UNDER_CEILING, COLD_THERMOSLATE)
                )
        );
        return SurfaceRules.ifTrue(SurfaceRules.abovePreliminarySurface(), brineRules);
    }

//    public static SurfaceRules.RuleSource loadDunesRules() {
//        SurfaceRules.RuleSource duneRules = SurfaceRules.ifTrue(SurfaceRules.isBiome(FFBiomes.DUNES), SurfaceRules.sequence(
//                SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, DUNE_SAND),
//                SurfaceRules.ifTrue(SurfaceRules.ON_CEILING, SANDSTONE),
//                SurfaceRules.ifTrue(SurfaceRules.DEEP_UNDER_FLOOR, SANDSTONE),
//                SurfaceRules.ifTrue(SurfaceRules.VERY_DEEP_UNDER_FLOOR, SANDSTONE)
//        ));
//        return SurfaceRules.ifTrue(SurfaceRules.abovePreliminarySurface(), duneRules);
//    }
//
//    public static SurfaceRules.RuleSource loadKelpForestRules() {
//        SurfaceRules.RuleSource duneRules = SurfaceRules.ifTrue(SurfaceRules.isBiome(FFBiomes.SCARLET_SHALLOWS), SurfaceRules.sequence(
//                SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, SAND),
//                SurfaceRules.ifTrue(SurfaceRules.ON_CEILING, SANDSTONE),
//                SurfaceRules.ifTrue(SurfaceRules.DEEP_UNDER_FLOOR, SANDSTONE),
//                SurfaceRules.ifTrue(SurfaceRules.VERY_DEEP_UNDER_FLOOR, SANDSTONE)
//        ));
//        return SurfaceRules.ifTrue(SurfaceRules.abovePreliminarySurface(), duneRules);
//    }

    public static class BrineBandsRuleSource implements SurfaceRules.RuleSource {
        private static final BlockState[] BRINE_BANDS = new BlockState[] {
                FFBlocks.MUCKTUFF.get().defaultBlockState(),
                FFBlocks.getDyedMucktuff(DyeColor.CYAN.getId()).get().defaultBlockState(),
                FFBlocks.getDyedMucktuff(DyeColor.WHITE.getId()).get().defaultBlockState(),
                FFBlocks.getDyedMucktuff(DyeColor.BLUE.getId()).get().defaultBlockState(),
                FFBlocks.getDyedMucktuff(DyeColor.PURPLE.getId()).get().defaultBlockState(),
                FFBlocks.getDyedMucktuff(DyeColor.MAGENTA.getId()).get().defaultBlockState(),
                FFBlocks.getDyedMucktuff(DyeColor.CYAN.getId()).get().defaultBlockState(),
                FFBlocks.getDyedMucktuff(DyeColor.WHITE.getId()).get().defaultBlockState()
        };

        @Override
        public SurfaceRules.SurfaceRule apply(SurfaceRules.Context ctx) {
            return (x, y, z) -> {
                int noiseOffset = 0;
                try {
                    noiseOffset = (int) (ctx.getSurfaceSecondary() * 10.0);
                } catch (Throwable ignored) {

                }
                int index = Math.floorMod(y + noiseOffset, BRINE_BANDS.length);
                return BRINE_BANDS[index];
            };
        }

        @Override
        public KeyDispatchDataCodec<? extends SurfaceRules.RuleSource> codec() {
            throw new UnsupportedOperationException("bruh");
        }
    }
}