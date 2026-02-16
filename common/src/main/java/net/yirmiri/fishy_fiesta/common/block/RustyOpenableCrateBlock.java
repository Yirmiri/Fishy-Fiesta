package net.yirmiri.fishy_fiesta.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.phys.BlockHitResult;
import net.yirmiri.fishy_fiesta.common.advancement.OpenRustyCrateAdvancement;
import net.yirmiri.fishy_fiesta.core.registry.FFAdvancements;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

public class RustyOpenableCrateBlock extends OpenableCrateBlock {
    private final TagKey<Item> itemTag;

    public RustyOpenableCrateBlock(TagKey<Item> itemTag, BlockState baseState, ResourceKey<LootTable> lootTable, Properties properties) {
        super(itemTag, baseState, lootTable, properties);
        this.itemTag = itemTag;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult result) {
        if (player.getItemInHand(hand).is(itemTag)) {
            if (player instanceof ServerPlayer serverPlayer) {
                ((OpenRustyCrateAdvancement) FFAdvancements.OPEN_RUSTY_CRATE.get()).trigger(serverPlayer);
            }
        }
        return super.useItemOn(stack, state, level, pos, player, hand, result);
    }

}
