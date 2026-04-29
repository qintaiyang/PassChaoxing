package org.joda.time.chrono;

import org.joda.time.Chronology;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
abstract class BasicFixedMonthChronology extends BasicChronology {
    static final long MILLIS_PER_MONTH = 2592000000L;
    static final long MILLIS_PER_YEAR = 31557600000L;
    static final int MONTH_LENGTH = 30;
    private static final long serialVersionUID = 261387371998L;

    @Override // org.joda.time.chrono.BasicChronology
    public int getDaysInMonthMax() {
        return 30;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public int getMonthOfYear(long j11) {
        return ((getDayOfYear(j11) - 1) / 30) + 1;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public boolean isLeapYear(int i11) {
        return (i11 & 3) == 3;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public int getDaysInMonthMax(int i11) {
        return i11 != 13 ? 30 : 6;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public int getDaysInYearMonth(int i11, int i12) {
        if (i12 != 13) {
            return 30;
        }
        return isLeapYear(i11) ? 6 : 5;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public int getMaxMonth() {
        return 13;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public int getMonthOfYear(long j11, int i11) {
        return ((int) ((j11 - getYearMillis(i11)) / MILLIS_PER_MONTH)) + 1;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public long getTotalMillisByYearMonth(int i11, int i12) {
        return (i12 - 1) * MILLIS_PER_MONTH;
    }

    public BasicFixedMonthChronology(Chronology chronology, Object obj, int i11) {
        super(chronology, obj, i11);
    }

    @Override // org.joda.time.chrono.BasicChronology
    public int getDayOfMonth(long j11) {
        return ((getDayOfYear(j11) - 1) % 30) + 1;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public long getYearDifference(long j11, long j12) {
        int year = getYear(j11);
        int year2 = getYear(j12);
        long yearMillis = j11 - getYearMillis(year);
        int i11 = year - year2;
        if (yearMillis < j12 - getYearMillis(year2)) {
            i11--;
        }
        return i11;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public long setYear(long j11, int i11) {
        int dayOfYear = getDayOfYear(j11, getYear(j11));
        int millisOfDay = getMillisOfDay(j11);
        if (dayOfYear > 365 && !isLeapYear(i11)) {
            dayOfYear--;
        }
        return getYearMonthDayMillis(i11, 1, dayOfYear) + millisOfDay;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public long getAverageMillisPerMonth() {
        return MILLIS_PER_MONTH;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public long getAverageMillisPerYear() {
        return MILLIS_PER_YEAR;
    }

    @Override // org.joda.time.chrono.BasicChronology
    public long getAverageMillisPerYearDividedByTwo() {
        return 15778800000L;
    }
}
