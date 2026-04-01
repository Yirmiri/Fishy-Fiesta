package net.yirmiri.fishy_fiesta.common.util;

import java.time.LocalDate;
import java.time.Month;
import java.util.Calendar;

public class FFSeasonalEvents {
    public static boolean isAprilFools() {
        LocalDate localDate = LocalDate.now();
        //return localDate.getMonth() == Month.APRIL && localDate.getDayOfMonth() == 1;
        return Calendar.getInstance().get(Calendar.MONTH) == Calendar.APRIL && Calendar.getInstance().get(Calendar.DAY_OF_MONTH) == 1;
    }
}