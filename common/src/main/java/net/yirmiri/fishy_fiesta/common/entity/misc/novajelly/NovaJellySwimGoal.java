package net.yirmiri.fishy_fiesta.common.entity.misc.novajelly;

import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.util.Mth;

public class NovaJellySwimGoal extends Goal {
    private final NovajellyEntity entity;

    public NovaJellySwimGoal(final NovajellyEntity entity) {
        this.entity = entity;
    }

    @Override
    public boolean canUse() {
        return true;
    }

    @Override
    public void tick() {
        float f = entity.getRandom().nextFloat() * ((float)Math.PI * 2F);
        float h = -0.1F + entity.getRandom().nextFloat() * 0.2F;
        float g = Mth.cos(f) * 0.2F;
        float j = Mth.sin(f) * 0.2F;
        int i = entity.getNoActionTime();
        if (i > 100) {
            entity.setSwimmingVector(0.0F, 0.0F, 0.0F);
        } else if (entity.getRandom().nextInt(reducedTickDelay(50)) == 0 || !entity.isInWater() || !entity.hasSwimmingVector()) {
            entity.setSwimmingVector(g, h, j);
        }
    }
}