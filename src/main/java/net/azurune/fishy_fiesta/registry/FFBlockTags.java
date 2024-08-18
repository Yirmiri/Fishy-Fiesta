package net.azurune.fishy_fiesta.registry;

import net.azurune.fishy_fiesta.FishyFiesta;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class FFBlockTags {
    public static final TagKey<Block> CRATES = TagKey.of(RegistryKeys.BLOCK, Identifier.of(FishyFiesta.MOD_ID, "crates"));
}
