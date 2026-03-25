package net.yirmiri.fishy_fiesta.common.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.yirmiri.fishy_fiesta.common.entity.misc.ilmenite_arrow.IlmeniteArrowEntity;
import net.yirmiri.fishy_fiesta.common.entity.misc.novajelly_arrow.NovajellyArrowEntity;

public class IlmeniteArrowItem extends ArrowItem {
    public IlmeniteArrowItem(Properties properties) {
        super(properties);
    }

    public AbstractArrow createArrow(Level level, ItemStack ammo, LivingEntity shooter, ItemStack weapon) {
        return new IlmeniteArrowEntity(level, shooter, ammo.copyWithCount(1), weapon);
    }
}