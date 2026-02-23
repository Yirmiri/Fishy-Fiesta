package net.yirmiri.fishy_fiesta.common.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

public class AirPlaceBlockItem extends BlockItem {
    public AirPlaceBlockItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        return new InteractionResultHolder<>(
                super.useOn(new UseOnContext(player, usedHand, level.clip(new ClipContext(player.getEyePosition(), player.getEyePosition()
                        .add(player.calculateViewVector(player.getXRot(), player.getYRot()).scale(player.isSecondaryUseActive() ? player.blockInteractionRange()
                                / 2 : player.blockInteractionRange())), ClipContext.Block.OUTLINE, ClipContext.Fluid.ANY, player)))),
                player.getItemInHand(usedHand)
        );
    }
}
