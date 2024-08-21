package net.azurune.fishy_fiesta.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextParameterSet;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.List;

public class OpenableCrateBlock extends Block {
    public final RegistryKey<LootTable> LOOT_TABLE;
    public OpenableCrateBlock(RegistryKey<LootTable> lootTable, Settings settings) {
        super(settings);
        this.LOOT_TABLE = lootTable;
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (player.getStackInHand(player.getActiveHand()).getItem() instanceof AxeItem) {
            CrateBlock.openCrate(world, pos, this.asBlock());
            if (world.getServer() != null) {
                LootTable lootTable = world.getServer().getReloadableRegistries().getLootTable(LOOT_TABLE);
                LootContextParameterSet lootParams = (new LootContextParameterSet.Builder(world.getServer().getOverworld())).add(LootContextParameters.ORIGIN, pos.toCenterPos()).add(LootContextParameters.TOOL, ItemStack.EMPTY).add(LootContextParameters.BLOCK_STATE, this.getDefaultState()).build(LootContextTypes.BLOCK);
                List<ItemStack> itemStackList = lootTable.generateLoot(lootParams);
                for (ItemStack itemStack : itemStackList) {
                    dropStack(world, pos, itemStack);
                }
            }
            return ActionResult.SUCCESS;
        }
        return super.onUse(state, world, pos, player, hit);
    }
}