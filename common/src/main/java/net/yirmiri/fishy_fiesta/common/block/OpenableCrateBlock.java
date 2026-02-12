package net.yirmiri.fishy_fiesta.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.yirmiri.fishy_fiesta.common.advancement.OpenCrateAdvancement;
import net.yirmiri.fishy_fiesta.core.init.FFLootTables;
import net.yirmiri.fishy_fiesta.core.registry.FFAdvancements;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

import java.util.List;

public class OpenableCrateBlock extends Block {
    public OpenableCrateBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult result) {
        if (player.getItemInHand(hand).getItem() instanceof AxeItem) {
            ResourceKey<LootTable> lootTableId;

            if (this.defaultBlockState().is(FFBlocks.CHAINED_CRATE.get())) {
                lootTableId = FFLootTables.RARE_CRATE;
            } else {
                lootTableId = FFLootTables.COMMON_CRATE;
            }

            if (!level.isClientSide && level.getServer() != null) {
                LootParams lootParams = new LootParams.Builder((ServerLevel) level)
                        .withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(pos))
                        .withParameter(LootContextParams.TOOL, ItemStack.EMPTY)
                        .withParameter(LootContextParams.BLOCK_STATE, state)
                        .create(LootContextParamSets.BLOCK);

                List<ItemStack> drops = level.getServer().reloadableRegistries().getLootTable(lootTableId).getRandomItems(lootParams);

                for (ItemStack stackDropped : drops) {
                    popResource(level, pos, stackDropped);
                }
            }

            CrateBlock.openCrate(level, pos);
            if (player instanceof ServerPlayer serverPlayer) {
                ((OpenCrateAdvancement) FFAdvancements.OPEN_CRATE.get()).trigger(serverPlayer);
            }

            if (!player.isCreative()) {
                stack.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
            }

            return ItemInteractionResult.SUCCESS;
        }
        return super.useItemOn(stack, state, level, pos, player, hand, result);
    }
}