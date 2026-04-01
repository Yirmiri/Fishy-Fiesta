package net.yirmiri.fishy_fiesta.common.util;

import java.time.LocalDate;
import java.time.Month;

public class FFSeasonalEvents {
    public static boolean isAprilFools() {
        LocalDate localDate = LocalDate.now();
        return localDate.getMonth() == Month.APRIL && localDate.getDayOfMonth() == 1;
    }
}