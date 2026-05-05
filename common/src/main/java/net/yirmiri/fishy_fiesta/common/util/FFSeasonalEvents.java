package net.yirmiri.fishy_fiesta.common.util;

import java.util.Calendar;

public class FFSeasonalEvents {
    public static boolean isAprilFools() {
        return Calendar.getInstance().get(Calendar.MONTH) == Calendar.APRIL && Calendar.getInstance().get(Calendar.DAY_OF_MONTH) == 1;
    }
}