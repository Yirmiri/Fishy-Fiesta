package net.yirmiri.fishy_fiesta.common.item;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.item.BlockItem;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.yirmiri.fishy_fiesta.core.registry.FFComponents;
import net.yirmiri.fishy_fiesta.core.registry.FFItems;
import org.apache.commons.lang3.math.Fraction;

public class IlmeniteSolidBlockBucketItem extends BlockItem {
    private final int barColor;
    public static final int MAX_USES = 8;
    private final SoundEvent placeSound;

    public IlmeniteSolidBlockBucketItem(int barColor, Block content, SoundEvent placeSound, Item.Properties properties) {
        super(content, properties.component(FFComponents.USES_LEFT.get(), 0));
        this.barColor = barColor;
        this.placeSound = placeSound;
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        int usesLeft = stack.getOrDefault(FFComponents.USES_LEFT.get(), 0);
        return stack.getItem() != FFItems.ILMENITE_BUCKET.get() && usesLeft > 0 && usesLeft < MAX_USES;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return Math.min(1 + Mth.mulAndTruncate(Fraction.getFraction(stack.getOrDefault(FFComponents.USES_LEFT.get(), 0), MAX_USES), 12), 13);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return barColor;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        ItemStack stack = context.getItemInHand();
        int usesLeft = stack.getOrDefault(FFComponents.USES_LEFT.get(), 0);
        Level level = context.getLevel();
        BlockPos clickedPos = context.getClickedPos();
        BlockPos pos = clickedPos.relative(context.getClickedFace());
        Player player = context.getPlayer();

        if (player != null && player.isCrouching()) {
            BlockState state = level.getBlockState(clickedPos);
            if (state.is(this.getBlock()) && usesLeft < MAX_USES) {
                if (!level.isClientSide) {
                    level.removeBlock(clickedPos, false);
                    stack.set(FFComponents.USES_LEFT.get(), usesLeft + 1);
                }
                level.playSound(player, pos, this.placeSound, SoundSource.BLOCKS, 1.0F, 1.0F);
                return InteractionResult.sidedSuccess(level.isClientSide);
            }
            return InteractionResult.FAIL;
        }

        if (usesLeft <= 0) {
            return InteractionResult.FAIL;
        }

        if (level.isInWorldBounds(pos) && level.isEmptyBlock(pos)) {
            if (!level.isClientSide) {
                level.setBlock(pos, this.getBlock().defaultBlockState(), 3);
                if (!player.isCreative()) {
                    stack.set(FFComponents.USES_LEFT.get(), usesLeft - 1);
                }
            }

            level.gameEvent(player, GameEvent.FLUID_PLACE, pos);
            level.playSound(player, pos, this.placeSound, SoundSource.BLOCKS, 1.0F, 1.0F);

            if (usesLeft - 1 <= 0 && player != null) {
                player.setItemInHand(context.getHand(), new ItemStack(FFItems.ILMENITE_BUCKET.get()));
            }

            return InteractionResult.sidedSuccess(level.isClientSide);
        }

        return InteractionResult.FAIL;
    }

    @Override
    public String getDescriptionId() {
        return this.getOrCreateDescriptionId();
    }

    @Override
    protected SoundEvent getPlaceSound(BlockState state) {
        return this.placeSound;
    }
}