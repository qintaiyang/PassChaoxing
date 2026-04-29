package org.joda.time.chrono;

import org.joda.time.Chronology;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
abstract class BasicGJChronology extends BasicChronology {
    private static final long FEB_29 = 5097600000L;
    private static final long serialVersionUID = 538276888268L;
    private static final int[] MIN_DAYS_PER_MONTH_ARRAY = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    private static final int[] MAX_DAYS_PER_MONTH_ARRAY = {31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    private static final long[] MIN_TOTAL_MILLIS_BY_MONTH_ARRAY = new long[12];
    private static final long[] MAX_TOTAL_MILLIS_BY_MONTH_ARRAY = new long[12];

    static {
        long j11 = 0;
        long j12 = 0;
        int i11 = 0;
        while (i11 < 11) {
            j11 += MIN_DAYS_PER_MONTH_ARRAY[i11] * 86400000;
            int i12 = i11 + 1;
            MIN_TOTAL_MILLIS_BY_MONTH_ARRAY[i12] = j11;
            j12 += MAX_DAYS_PER_MONTH_ARRAY[i11] * 86400000;
            MAX_TOTAL_MILLIS_BY_MONTH_ARRAY[i12] = j12;
            i11 = i12;
        }
    }

    @Override // org.joda.time.chrono.BasicChronology
    public int getDaysInMonthMax(int i11) {
        return MAX_DAYS_PER_MONTH_ARRAY[i11 - 1];
    }

    @Override // org.joda.time.chrono.BasicChronology
    public int getDaysInMonthMaxForSet(long j11, int i11) {
        if (i11 > 28 || i11 < 1) {
            return getDaysInMonthMax(j11);
        }
        return 28;
    }

    public BasicGJChronology(Chronology chronology, Object obj, int i11) {
        super(chronology, obj, i11);
    }

    @Override // org.joda.time.chrono.BasicChronology
    public int getDaysInYearMonth(int i11, int i12) {
        if (isLeapYear(i11)) {
            return MAX_DAYS_PER_MONTH_ARRAY[i12 - 1];
        }
        return MIN_DAYS_PER_MONTH_ARRAY[i12 - 1];
    }

    @Override // org.joda.time.chrono.BasicChronology
    public int getMonthOfYear(long j11, int i11) {
        int yearMillis = (int) ((j11 - getYearMillis(i11)) >> 10);
        if (isLeapYear(i11)) {
            if (yearMillis < 15356250) {
                if (yearMillis < 7678125) {
                    if (yearMillis < 2615625) {
                        return 1;
                    }
                    if (yearMillis >= 5062500) {
                        return 3;
                    }
                    return 2;
                }
                if (yearMillis < 10209375) {
                    return 4;
                }
                if (yearMillis >= 12825000) {
                    return 6;
                }
                return 5;
            }
            if (yearMillis < 23118750) {
                if (yearMillis < 17971875) {
                    return 7;
                }
                if (yearMillis >= 20587500) {
                    return 9;
                }
                return 8;
            }
            if (yearMillis < 25734375) {
                return 10;
            }
            if (yearMillis >= 28265625) {
                return 12;
            }
            return 11;
        }
        if (yearMillis < 15271875) {
            if (yearMillis < 7593750) {
                if (yearMillis < 2615625) {
                    return 1;
                }
                if (yearMillis >= 4978125) {
                    return 3;
                }
                return 2;
            }
            if (yearMillis < 10125000) {
                return 4;
            }
            if (yearMillis >= 12740625) {
                return 6;
            }
            return 5;
        }
        if (yearMillis < 23034375) {
            if (yearMillis < 17887500) {
                return 7;
            }
            if (yearMillis >= 20503125) {
                return 9;
            }
            return 8;
        }
        if (yearMillis < 25650000) {
            return 10;
        }
        if (yearMillis >= 28181250) {
            return 12;
        }
        return 11;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public long getTotalMillisByYearMonth(int i11, int i12) {
        if (isLeapYear(i11)) {
            return MAX_TOTAL_MILLIS_BY_MONTH_ARRAY[i12 - 1];
        }
        return MIN_TOTAL_MILLIS_BY_MONTH_ARRAY[i12 - 1];
    }

    @Override // org.joda.time.chrono.BasicChronology
    public long getYearDifference(long j11, long j12) {
        int year = getYear(j11);
        int year2 = getYear(j12);
        long yearMillis = j11 - getYearMillis(year);
        long yearMillis2 = j12 - getYearMillis(year2);
        if (yearMillis2 >= FEB_29) {
            if (isLeapYear(year2)) {
                if (!isLeapYear(year)) {
                    yearMillis2 -= 86400000;
                }
            } else if (yearMillis >= FEB_29 && isLeapYear(year)) {
                yearMillis -= 86400000;
            }
        }
        int i11 = year - year2;
        if (yearMillis < yearMillis2) {
            i11--;
        }
        return i11;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public boolean isLeapDay(long j11) {
        if (dayOfMonth().get(j11) == 29 && monthOfYear().isLeap(j11)) {
            return true;
        }
        return false;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public long setYear(long j11, int i11) {
        int year = getYear(j11);
        int dayOfYear = getDayOfYear(j11, year);
        int millisOfDay = getMillisOfDay(j11);
        if (dayOfYear > 59) {
            if (isLeapYear(year)) {
                if (!isLeapYear(i11)) {
                    dayOfYear--;
                }
            } else if (isLeapYear(i11)) {
                dayOfYear++;
            }
        }
        return getYearMonthDayMillis(i11, 1, dayOfYear) + millisOfDay;
    }
}
