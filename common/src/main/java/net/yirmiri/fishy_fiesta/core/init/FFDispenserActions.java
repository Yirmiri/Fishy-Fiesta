package net.yirmiri.fishy_fiesta.core.init;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import net.yirmiri.fishy_fiesta.common.entity.misc.pineapple.PineappleEntity;
import net.yirmiri.fishy_fiesta.core.registry.FFBlocks;

public class FFDispenserActions {
    private static final DefaultDispenseItemBehavior MORE_PIGS = new DefaultDispenseItemBehavior() {
        @Override
        public ItemStack execute(BlockSource blockSource, ItemStack stack) {
            Direction direction = blockSource.state().getValue(DispenserBlock.FACING);
            BlockPos start = blockSource.pos().relative(direction);
            Vec3 startCenter = Vec3.atCenterOf(start);
            BlockPos delta = start.relative(direction);

            PineappleEntity grah = new PineappleEntity(blockSource.level(), startCenter.x, startCenter.y, startCenter.z);
            grah.setStartPos(start);
            Vec3 defDet = new Vec3(direction.getStepX() * 0.25, direction.getStepY() * 0.25, direction.getStepZ() * 0.25);
            grah.setDeltaMovement(defDet);
            grah.setDefaultDelta(defDet);
            blockSource.level().gameEvent(null, GameEvent.PROJECTILE_SHOOT, blockSource.pos());
            blockSource.level().addFreshEntity(grah);

            stack.shrink(1);

            return stack;
        }
    };

    public static void register() {
        DispenserBlock.registerBehavior(FFBlocks.PINEAPPLE.get(), MORE_PIGS);
    }
}
