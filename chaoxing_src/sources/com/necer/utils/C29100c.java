package com.necer.utils;

import com.necer.entity.CalendarDate;
import com.necer.entity.Lunar;
import java.util.ArrayList;
import java.util.List;
import org.joda.time.LocalDate;
import org.joda.time.Months;
import org.joda.time.Weeks;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.necer.utils.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29100c {
    /* renamed from: c */
    public static int m116726c(LocalDate localDate, LocalDate localDate2) {
        return Months.monthsBetween(localDate.withDayOfMonth(1), localDate2.withDayOfMonth(1)).getMonths();
    }

    /* renamed from: k */
    public static boolean m116734k(LocalDate localDate, LocalDate localDate2) {
        return localDate.getMonthOfYear() == localDate2.plusMonths(-1).getMonthOfYear();
    }

    /* renamed from: l */
    public static boolean m116735l(LocalDate localDate, LocalDate localDate2) {
        return localDate.getMonthOfYear() == localDate2.plusMonths(1).getMonthOfYear();
    }

    /* renamed from: a */
    public static CalendarDate m116724a(LocalDate localDate) {
        StringBuilder sb2;
        CalendarDate calendarDate = new CalendarDate();
        int year = localDate.getYear();
        int monthOfYear = localDate.getMonthOfYear();
        int dayOfMonth = localDate.getDayOfMonth();
        Lunar lunarM116745f = C29103f.m116745f(year, monthOfYear, dayOfMonth);
        LocalDate localDatePlusDays = localDate.plusDays(1);
        Lunar lunarM116745f2 = C29103f.m116745f(localDatePlusDays.getYear(), localDatePlusDays.getMonthOfYear(), localDatePlusDays.getDayOfMonth());
        calendarDate.lunar = lunarM116745f;
        calendarDate.localDate = localDate;
        StringBuilder sb3 = new StringBuilder();
        if (monthOfYear < 10) {
            sb2 = new StringBuilder();
            sb2.append("0");
            sb2.append(monthOfYear);
        } else {
            sb2 = new StringBuilder();
            sb2.append(monthOfYear);
            sb2.append("");
        }
        sb3.append(sb2.toString());
        sb3.append(dayOfMonth);
        calendarDate.solarTerm = SolarTermUtil.m116717c(year, sb3.toString());
        calendarDate.solarHoliday = C29102e.m116739b(year, monthOfYear, dayOfMonth);
        calendarDate.lunarHoliday = C29102e.m116738a(lunarM116745f, lunarM116745f2);
        return calendarDate;
    }

    /* renamed from: b */
    public static List<String> m116725b() {
        return C29102e.f109719a;
    }

    /* renamed from: d */
    public static int m116727d(LocalDate localDate, LocalDate localDate2, int i11) {
        LocalDate localDateM116730g;
        LocalDate localDateM116730g2;
        if (i11 == 301) {
            localDateM116730g = m116728e(localDate);
            localDateM116730g2 = m116728e(localDate2);
        } else {
            localDateM116730g = m116730g(localDate);
            localDateM116730g2 = m116730g(localDate2);
        }
        return Weeks.weeksBetween(localDateM116730g, localDateM116730g2).getWeeks();
    }

    /* renamed from: f */
    public static List<LocalDate> m116729f(LocalDate localDate, int i11, boolean z11) {
        LocalDate localDatePlusMonths = localDate.plusMonths(-1);
        LocalDate localDatePlusMonths2 = localDate.plusMonths(1);
        int maximumValue = localDate.dayOfMonth().getMaximumValue();
        int maximumValue2 = localDatePlusMonths.dayOfMonth().getMaximumValue();
        int dayOfWeek = new LocalDate(localDate.getYear(), localDate.getMonthOfYear(), 1).getDayOfWeek();
        int dayOfWeek2 = new LocalDate(localDate.getYear(), localDate.getMonthOfYear(), maximumValue).getDayOfWeek();
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        if (i11 == 301) {
            for (int i13 = 0; i13 < dayOfWeek - 1; i13++) {
                arrayList.add(new LocalDate(localDatePlusMonths.getYear(), localDatePlusMonths.getMonthOfYear(), maximumValue2 - ((dayOfWeek - i13) - 2)));
            }
            int i14 = 0;
            while (i14 < maximumValue) {
                i14++;
                arrayList.add(new LocalDate(localDate.getYear(), localDate.getMonthOfYear(), i14));
            }
            int i15 = 0;
            while (i15 < 7 - dayOfWeek2) {
                i15++;
                arrayList.add(new LocalDate(localDatePlusMonths2.getYear(), localDatePlusMonths2.getMonthOfYear(), i15));
            }
        } else {
            if (dayOfWeek != 7) {
                for (int i16 = 0; i16 < dayOfWeek; i16++) {
                    arrayList.add(new LocalDate(localDatePlusMonths.getYear(), localDatePlusMonths.getMonthOfYear(), maximumValue2 - ((dayOfWeek - i16) - 1)));
                }
            }
            int i17 = 0;
            while (i17 < maximumValue) {
                i17++;
                arrayList.add(new LocalDate(localDate.getYear(), localDate.getMonthOfYear(), i17));
            }
            if (dayOfWeek2 == 7) {
                dayOfWeek2 = 0;
            }
            int i18 = 0;
            while (i18 < 6 - dayOfWeek2) {
                i18++;
                arrayList.add(new LocalDate(localDatePlusMonths2.getYear(), localDatePlusMonths2.getMonthOfYear(), i18));
            }
        }
        if (arrayList.size() == 28) {
            int i19 = 0;
            while (i19 < 7) {
                i19++;
                arrayList.add(new LocalDate(localDatePlusMonths2.getYear(), localDatePlusMonths2.getMonthOfYear(), i19));
            }
        }
        if (z11 && arrayList.size() == 35) {
            int dayOfMonth = ((LocalDate) arrayList.get(arrayList.size() - 1)).getDayOfMonth();
            if (dayOfMonth == maximumValue) {
                while (i12 < 7) {
                    i12++;
                    arrayList.add(new LocalDate(localDatePlusMonths2.getYear(), localDatePlusMonths2.getMonthOfYear(), i12));
                }
            } else {
                while (i12 < 7) {
                    arrayList.add(new LocalDate(localDatePlusMonths2.getYear(), localDatePlusMonths2.getMonthOfYear(), dayOfMonth + i12 + 1));
                    i12++;
                }
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public static List<LocalDate> m116731h(LocalDate localDate, int i11) {
        ArrayList arrayList = new ArrayList();
        LocalDate localDateM116728e = i11 == 301 ? m116728e(localDate) : m116730g(localDate);
        for (int i12 = 0; i12 < 7; i12++) {
            arrayList.add(localDateM116728e.plusDays(i12));
        }
        return arrayList;
    }

    /* renamed from: i */
    public static List<String> m116732i() {
        return C29102e.f109720b;
    }

    /* renamed from: m */
    public static boolean m116736m(LocalDate localDate) {
        return new LocalDate().equals(localDate);
    }

    /* renamed from: e */
    public static LocalDate m116728e(LocalDate localDate) {
        return localDate.dayOfWeek().withMinimumValue();
    }

    /* renamed from: g */
    public static LocalDate m116730g(LocalDate localDate) {
        if (localDate.dayOfWeek().get() == 7) {
            return localDate;
        }
        return localDate.minusWeeks(1).withDayOfWeek(7);
    }

    /* renamed from: j */
    public static boolean m116733j(LocalDate localDate, LocalDate localDate2) {
        if (localDate.getYear() == localDate2.getYear() && localDate.getMonthOfYear() == localDate2.getMonthOfYear()) {
            return true;
        }
        return false;
    }
}
