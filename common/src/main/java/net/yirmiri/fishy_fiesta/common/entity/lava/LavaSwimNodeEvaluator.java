package net.yirmiri.fishy_fiesta.common.entity.lava;

import com.google.common.collect.Maps;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Plane;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.PathNavigationRegion;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.pathfinder.*;

public class LavaSwimNodeEvaluator extends NodeEvaluator {
    private final boolean allowBreaching;
    private final Long2ObjectMap<PathType> pathTypesByPosCache = new Long2ObjectOpenHashMap<>();

    public LavaSwimNodeEvaluator(boolean allowBreaching) {
        this.allowBreaching = allowBreaching;
    }

    public void prepare(PathNavigationRegion level, Mob mob) {
        super.prepare(level, mob);
        this.pathTypesByPosCache.clear();
    }

    public void done() {
        super.done();
        this.pathTypesByPosCache.clear();
    }

    public Node getStart() {
        return super.getNode(Mth.floor(this.mob.getBoundingBox().minX), Mth.floor(this.mob.getBoundingBox().minY + 0.5D), Mth.floor(this.mob.getBoundingBox().minZ));
    }

    @Override
    public Target getTarget(double x, double y, double z) {
        return this.getTargetNodeAt(x, y, z);
    }

    protected Target getTargetNodeAt(double x, double y, double z) {
        return new Target(this.getNode(Mth.floor(x), Mth.floor(y), Mth.floor(z)));
    }

    public int getNeighbors(Node[] outputArray, Node node) {
        int i = 0;
        Map<Direction, Node> map = Maps.newEnumMap(Direction.class);

        for (Direction direction : Direction.values()) {
            Node neighbor = this.findAcceptedNode(node.x + direction.getStepX(), node.y + direction.getStepY(), node.z + direction.getStepZ());

            map.put(direction, neighbor);

            if (this.isNodeValid(neighbor)) {
                outputArray[i++] = neighbor;
            }
        }

        for (Direction dir1 : Direction.Plane.HORIZONTAL) {
            Direction dir2 = dir1.getClockWise();

            if (hasMalus(map.get(dir1)) && hasMalus(map.get(dir2))) {
                Node diagonal = this.findAcceptedNode(node.x + dir1.getStepX() + dir2.getStepX(), node.y, node.z + dir1.getStepZ() + dir2.getStepZ());

                if (this.isDiagonalNodeValid(diagonal, map.get(dir1), map.get(dir2))) {
                    outputArray[i++] = diagonal;
                }
            }
        }

        return i;
    }

    protected boolean isNodeValid(Node node) {
        return node != null && !node.closed;
    }

    private static boolean hasMalus(Node node) {
        return node != null && node.costMalus >= 0.0F;
    }

    protected boolean isDiagonalNodeValid(Node diagonal, Node node1, Node node2) {
        return this.isNodeValid(diagonal)
                && node1 != null && node1.costMalus >= 0.0F
                && node2 != null && node2.costMalus >= 0.0F;
    }

    protected Node findAcceptedNode(int x, int y, int z) {
        Node node = null;
        PathType pathType = this.getCachedBlockType(x, y, z);

        if ((this.allowBreaching && pathType == PathType.BREACH)
                || pathType == PathType.WATER
                || pathType == PathType.LAVA) {

            float malus = this.mob.getPathfindingMalus(pathType);

            if (malus >= 0.0F) {
                node = super.getNode(x, y, z);
                node.type = pathType;
                node.costMalus = Math.max(node.costMalus, malus);

                if (this.mob.level().getFluidState(new BlockPos(x, y, z)).isEmpty()) {
                    node.costMalus += 8.0F;
                }
            }
        }

        return node;
    }

    protected PathType getCachedBlockType(int x, int y, int z) {
        return this.pathTypesByPosCache.computeIfAbsent(
                BlockPos.asLong(x, y, z),
                key -> this.getPathType(this.currentContext, x, y, z)
        );
    }

    @Override
    public PathType getPathType(PathfindingContext context, int x, int y, int z) {
        return this.getPathTypeOfMob(context, x, y, z, this.mob);
    }

    @Override
    public PathType getPathTypeOfMob(PathfindingContext context, int x, int y, int z, Mob mob) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        for (int i = x; i < x + this.entityWidth; ++i) {
            for (int j = y; j < y + this.entityHeight; ++j) {
                for (int k = z; k < z + this.entityDepth; ++k) {

                    BlockState state = context.getBlockState(pos.set(i, j, k));
                    FluidState fluid = state.getFluidState();

                    if (fluid.isEmpty() && state.isPathfindable(PathComputationType.WATER) && state.isAir()) {
                        return PathType.BREACH;
                    } else {
                        return fluid.is(FluidTags.LAVA) ? PathType.WATER : PathType.BLOCKED;
                    }
                }
            }
        }

        BlockState state = context.getBlockState(pos);
        FluidState fluid = state.getFluidState();

        return fluid.is(FluidTags.LAVA) ? PathType.WATER : PathType.BLOCKED;
    }
}
