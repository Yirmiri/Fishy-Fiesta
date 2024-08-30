package net.azurune.fishy_fiesta.entities.goals;

import net.azurune.fishy_fiesta.entities.novajelly.NovajellyEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.util.math.MathHelper;

public class NovaJellySwimGoal extends Goal {
    private final NovajellyEntity entity;

    public NovaJellySwimGoal(final NovajellyEntity entity) {
        this.entity = entity;
    }

    @Override
    public boolean canStart() {
        return true;
    }

    @Override
    public void tick() {
        float f = entity.getRandom().nextFloat() * (float) (Math.PI * 2);
        float h = -0.1F + entity.getRandom().nextFloat() * 0.2F;
        float g = MathHelper.cos(f) * 0.2F;
        float j = MathHelper.sin(f) * 0.2F;
        int i = entity.getDespawnCounter();
        if (i > 100) {
            entity.setSwimmingVector(0.0F, 0.0F, 0.0F);
        } else if (entity.getRandom().nextInt(toGoalTicks(50)) == 0 || !entity.isTouchingWater() || !entity.hasSwimmingVector()) {
            entity.setSwimmingVector(g, h, j);
        }
    }
}
