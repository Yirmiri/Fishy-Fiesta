package net.azurune.fishy_fiesta.util;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.minecraft.block.Block;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class FFTags {
    public static class BlockT {
        public static final TagKey<Block> CRATES = TagKey.of(RegistryKeys.BLOCK, Identifier.of(FishyFiesta.MOD_ID, "crates"));
        public static final TagKey<Block> PEARL_BLOCKS = TagKey.of(RegistryKeys.BLOCK, Identifier.of(FishyFiesta.MOD_ID, "pearl_blocks"));
    }

    public static class ItemT {

    }
}
