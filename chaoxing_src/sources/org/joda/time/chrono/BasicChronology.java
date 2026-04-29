package org.joda.time.chrono;

import com.chaoxing.mobile.office.utils.C20074a;
import com.heytap.mcssdk.constant.C27107a;
import java.util.Locale;
import org.joda.time.Chronology;
import org.joda.time.DateTimeConstants;
import org.joda.time.DateTimeField;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.DurationField;
import org.joda.time.DurationFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.chrono.AssembledChronology;
import org.joda.time.field.DividedDateTimeField;
import org.joda.time.field.FieldUtils;
import org.joda.time.field.MillisDurationField;
import org.joda.time.field.OffsetDateTimeField;
import org.joda.time.field.PreciseDateTimeField;
import org.joda.time.field.PreciseDurationField;
import org.joda.time.field.RemainderDateTimeField;
import org.joda.time.field.ZeroIsMaxDateTimeField;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
abstract class BasicChronology extends AssembledChronology {
    private static final int CACHE_MASK = 1023;
    private static final int CACHE_SIZE = 1024;
    private static final DateTimeField cClockhourOfDayField;
    private static final DateTimeField cClockhourOfHalfdayField;
    private static final DurationField cDaysField;
    private static final DateTimeField cHalfdayOfDayField;
    private static final DurationField cHalfdaysField;
    private static final DateTimeField cHourOfDayField;
    private static final DateTimeField cHourOfHalfdayField;
    private static final DurationField cHoursField;
    private static final DurationField cMillisField;
    private static final DateTimeField cMillisOfDayField;
    private static final DateTimeField cMillisOfSecondField;
    private static final DateTimeField cMinuteOfDayField;
    private static final DateTimeField cMinuteOfHourField;
    private static final DurationField cMinutesField;
    private static final DateTimeField cSecondOfDayField;
    private static final DateTimeField cSecondOfMinuteField;
    private static final DurationField cSecondsField;
    private static final DurationField cWeeksField;
    private static final long serialVersionUID = 8283225332206808863L;
    private final int iMinDaysInFirstWeek;
    private final transient YearInfo[] iYearInfoCache;

    public abstract long calculateFirstDayOfYearMillis(int i11);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            BasicChronology basicChronology = (BasicChronology) obj;
            if (getMinimumDaysInFirstWeek() == basicChronology.getMinimumDaysInFirstWeek() && getZone().equals(basicChronology.getZone())) {
                return true;
            }
        }
        return false;
    }

    public abstract long getApproxMillisAtEpochDividedByTwo();

    public abstract long getAverageMillisPerMonth();

    public abstract long getAverageMillisPerYear();

    public abstract long getAverageMillisPerYearDividedByTwo();

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.Chronology
    public long getDateTimeMillis(int i11, int i12, int i13, int i14) throws IllegalArgumentException {
        Chronology base = getBase();
        if (base != null) {
            return base.getDateTimeMillis(i11, i12, i13, i14);
        }
        FieldUtils.verifyValueBounds(DateTimeFieldType.millisOfDay(), i14, 0, 86399999);
        return getDateTimeMillis0(i11, i12, i13, i14);
    }

    public int getDayOfMonth(long j11) {
        int year = getYear(j11);
        return getDayOfMonth(j11, year, getMonthOfYear(j11, year));
    }

    public int getDayOfYear(long j11) {
        return getDayOfYear(j11, getYear(j11));
    }

    public int getDaysInMonthMax() {
        return 31;
    }

    public abstract int getDaysInMonthMax(int i11);

    public abstract int getDaysInYearMonth(int i11, int i12);

    public int getMaxMonth() {
        return 12;
    }

    public abstract int getMaxYear();

    public abstract int getMinYear();

    public int getMonthOfYear(long j11) {
        return getMonthOfYear(j11, getYear(j11));
    }

    public abstract int getMonthOfYear(long j11, int i11);

    public abstract long getTotalMillisByYearMonth(int i11, int i12);

    public int getWeekOfWeekyear(long j11) {
        return getWeekOfWeekyear(j11, getYear(j11));
    }

    public abstract long getYearDifference(long j11, long j12);

    public boolean isLeapDay(long j11) {
        return false;
    }

    public abstract boolean isLeapYear(int i11);

    public abstract long setYear(long j11, int i11);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class HalfdayField extends PreciseDateTimeField {
        private static final long serialVersionUID = 581601443656929254L;

        public HalfdayField() {
            super(DateTimeFieldType.halfdayOfDay(), BasicChronology.cHalfdaysField, BasicChronology.cDaysField);
        }

        @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
        public String getAsText(int i11, Locale locale) {
            return GJLocaleSymbols.forLocale(locale).halfdayValueToText(i11);
        }

        @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
        public int getMaximumTextLength(Locale locale) {
            return GJLocaleSymbols.forLocale(locale).getHalfdayMaxTextLength();
        }

        @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
        public long set(long j11, String str, Locale locale) {
            return set(j11, GJLocaleSymbols.forLocale(locale).halfdayTextToValue(str));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class YearInfo {
        public final long iFirstDayMillis;
        public final int iYear;

        public YearInfo(int i11, long j11) {
            this.iYear = i11;
            this.iFirstDayMillis = j11;
        }
    }

    static {
        DurationField durationField = MillisDurationField.INSTANCE;
        cMillisField = durationField;
        PreciseDurationField preciseDurationField = new PreciseDurationField(DurationFieldType.seconds(), 1000L);
        cSecondsField = preciseDurationField;
        PreciseDurationField preciseDurationField2 = new PreciseDurationField(DurationFieldType.minutes(), 60000L);
        cMinutesField = preciseDurationField2;
        PreciseDurationField preciseDurationField3 = new PreciseDurationField(DurationFieldType.hours(), 3600000L);
        cHoursField = preciseDurationField3;
        PreciseDurationField preciseDurationField4 = new PreciseDurationField(DurationFieldType.halfdays(), C27107a.f102059g);
        cHalfdaysField = preciseDurationField4;
        PreciseDurationField preciseDurationField5 = new PreciseDurationField(DurationFieldType.days(), 86400000L);
        cDaysField = preciseDurationField5;
        cWeeksField = new PreciseDurationField(DurationFieldType.weeks(), C20074a.f73703d);
        cMillisOfSecondField = new PreciseDateTimeField(DateTimeFieldType.millisOfSecond(), durationField, preciseDurationField);
        cMillisOfDayField = new PreciseDateTimeField(DateTimeFieldType.millisOfDay(), durationField, preciseDurationField5);
        cSecondOfMinuteField = new PreciseDateTimeField(DateTimeFieldType.secondOfMinute(), preciseDurationField, preciseDurationField2);
        cSecondOfDayField = new PreciseDateTimeField(DateTimeFieldType.secondOfDay(), preciseDurationField, preciseDurationField5);
        cMinuteOfHourField = new PreciseDateTimeField(DateTimeFieldType.minuteOfHour(), preciseDurationField2, preciseDurationField3);
        cMinuteOfDayField = new PreciseDateTimeField(DateTimeFieldType.minuteOfDay(), preciseDurationField2, preciseDurationField5);
        PreciseDateTimeField preciseDateTimeField = new PreciseDateTimeField(DateTimeFieldType.hourOfDay(), preciseDurationField3, preciseDurationField5);
        cHourOfDayField = preciseDateTimeField;
        PreciseDateTimeField preciseDateTimeField2 = new PreciseDateTimeField(DateTimeFieldType.hourOfHalfday(), preciseDurationField3, preciseDurationField4);
        cHourOfHalfdayField = preciseDateTimeField2;
        cClockhourOfDayField = new ZeroIsMaxDateTimeField(preciseDateTimeField, DateTimeFieldType.clockhourOfDay());
        cClockhourOfHalfdayField = new ZeroIsMaxDateTimeField(preciseDateTimeField2, DateTimeFieldType.clockhourOfHalfday());
        cHalfdayOfDayField = new HalfdayField();
    }

    private YearInfo getYearInfo(int i11) {
        int i12 = i11 & 1023;
        YearInfo yearInfo = this.iYearInfoCache[i12];
        if (yearInfo != null && yearInfo.iYear == i11) {
            return yearInfo;
        }
        YearInfo yearInfo2 = new YearInfo(i11, calculateFirstDayOfYearMillis(i11));
        this.iYearInfoCache[i12] = yearInfo2;
        return yearInfo2;
    }

    @Override // org.joda.time.chrono.AssembledChronology
    public void assemble(AssembledChronology.Fields fields) {
        fields.millis = cMillisField;
        fields.seconds = cSecondsField;
        fields.minutes = cMinutesField;
        fields.hours = cHoursField;
        fields.halfdays = cHalfdaysField;
        fields.days = cDaysField;
        fields.weeks = cWeeksField;
        fields.millisOfSecond = cMillisOfSecondField;
        fields.millisOfDay = cMillisOfDayField;
        fields.secondOfMinute = cSecondOfMinuteField;
        fields.secondOfDay = cSecondOfDayField;
        fields.minuteOfHour = cMinuteOfHourField;
        fields.minuteOfDay = cMinuteOfDayField;
        fields.hourOfDay = cHourOfDayField;
        fields.hourOfHalfday = cHourOfHalfdayField;
        fields.clockhourOfDay = cClockhourOfDayField;
        fields.clockhourOfHalfday = cClockhourOfHalfdayField;
        fields.halfdayOfDay = cHalfdayOfDayField;
        BasicYearDateTimeField basicYearDateTimeField = new BasicYearDateTimeField(this);
        fields.year = basicYearDateTimeField;
        GJYearOfEraDateTimeField gJYearOfEraDateTimeField = new GJYearOfEraDateTimeField(basicYearDateTimeField, this);
        fields.yearOfEra = gJYearOfEraDateTimeField;
        DividedDateTimeField dividedDateTimeField = new DividedDateTimeField(new OffsetDateTimeField(gJYearOfEraDateTimeField, 99), DateTimeFieldType.centuryOfEra(), 100);
        fields.centuryOfEra = dividedDateTimeField;
        fields.centuries = dividedDateTimeField.getDurationField();
        fields.yearOfCentury = new OffsetDateTimeField(new RemainderDateTimeField((DividedDateTimeField) fields.centuryOfEra), DateTimeFieldType.yearOfCentury(), 1);
        fields.era = new GJEraDateTimeField(this);
        fields.dayOfWeek = new GJDayOfWeekDateTimeField(this, fields.days);
        fields.dayOfMonth = new BasicDayOfMonthDateTimeField(this, fields.days);
        fields.dayOfYear = new BasicDayOfYearDateTimeField(this, fields.days);
        fields.monthOfYear = new GJMonthOfYearDateTimeField(this);
        fields.weekyear = new BasicWeekyearDateTimeField(this);
        fields.weekOfWeekyear = new BasicWeekOfWeekyearDateTimeField(this, fields.weeks);
        fields.weekyearOfCentury = new OffsetDateTimeField(new RemainderDateTimeField(fields.weekyear, fields.centuries, DateTimeFieldType.weekyearOfCentury(), 100), DateTimeFieldType.weekyearOfCentury(), 1);
        fields.years = fields.year.getDurationField();
        fields.months = fields.monthOfYear.getDurationField();
        fields.weekyears = fields.weekyear.getDurationField();
    }

    public int getDayOfWeek(long j11) {
        long j12;
        if (j11 >= 0) {
            j12 = j11 / 86400000;
        } else {
            j12 = (j11 - 86399999) / 86400000;
            if (j12 < -3) {
                return ((int) ((j12 + 4) % 7)) + 7;
            }
        }
        return ((int) ((j12 + 3) % 7)) + 1;
    }

    public int getDayOfYear(long j11, int i11) {
        return ((int) ((j11 - getYearMillis(i11)) / 86400000)) + 1;
    }

    public int getDaysInMonthMax(long j11) {
        int year = getYear(j11);
        return getDaysInYearMonth(year, getMonthOfYear(j11, year));
    }

    public int getDaysInYearMax() {
        return 366;
    }

    public int getMaxMonth(int i11) {
        return getMaxMonth();
    }

    public int getMillisOfDay(long j11) {
        return j11 >= 0 ? (int) (j11 % 86400000) : ((int) ((j11 + 1) % 86400000)) + 86399999;
    }

    public int getMinimumDaysInFirstWeek() {
        return this.iMinDaysInFirstWeek;
    }

    public int getWeekOfWeekyear(long j11, int i11) {
        long firstWeekOfYearMillis = getFirstWeekOfYearMillis(i11);
        if (j11 < firstWeekOfYearMillis) {
            return getWeeksInYear(i11 - 1);
        }
        if (j11 >= getFirstWeekOfYearMillis(i11 + 1)) {
            return 1;
        }
        return ((int) ((j11 - firstWeekOfYearMillis) / C20074a.f73703d)) + 1;
    }

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.Chronology
    public String toString() {
        StringBuilder sb2 = new StringBuilder(60);
        String name = getClass().getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            name = name.substring(iLastIndexOf + 1);
        }
        sb2.append(name);
        sb2.append('[');
        DateTimeZone zone = getZone();
        if (zone != null) {
            sb2.append(zone.getID());
        }
        if (getMinimumDaysInFirstWeek() != 4) {
            sb2.append(",mdfw=");
            sb2.append(getMinimumDaysInFirstWeek());
        }
        sb2.append(']');
        return sb2.toString();
    }

    public BasicChronology(Chronology chronology, Object obj, int i11) {
        super(chronology, obj);
        this.iYearInfoCache = new YearInfo[1024];
        if (i11 >= 1 && i11 <= 7) {
            this.iMinDaysInFirstWeek = i11;
            return;
        }
        throw new IllegalArgumentException("Invalid min days in first week: " + i11);
    }

    private long getDateTimeMillis0(int i11, int i12, int i13, int i14) {
        long dateMidnightMillis = getDateMidnightMillis(i11, i12, i13);
        if (dateMidnightMillis == Long.MIN_VALUE) {
            dateMidnightMillis = getDateMidnightMillis(i11, i12, i13 + 1);
            i14 -= DateTimeConstants.MILLIS_PER_DAY;
        }
        long j11 = i14 + dateMidnightMillis;
        if (j11 < 0 && dateMidnightMillis > 0) {
            return Long.MAX_VALUE;
        }
        if (j11 > 0 && dateMidnightMillis < 0) {
            return Long.MIN_VALUE;
        }
        return j11;
    }

    public long getDateMidnightMillis(int i11, int i12, int i13) {
        FieldUtils.verifyValueBounds(DateTimeFieldType.year(), i11, getMinYear() - 1, getMaxYear() + 1);
        FieldUtils.verifyValueBounds(DateTimeFieldType.monthOfYear(), i12, 1, getMaxMonth(i11));
        int daysInYearMonth = getDaysInYearMonth(i11, i12);
        if (i13 >= 1 && i13 <= daysInYearMonth) {
            long yearMonthDayMillis = getYearMonthDayMillis(i11, i12, i13);
            if (yearMonthDayMillis < 0 && i11 == getMaxYear() + 1) {
                return Long.MAX_VALUE;
            }
            if (yearMonthDayMillis > 0 && i11 == getMinYear() - 1) {
                return Long.MIN_VALUE;
            }
            return yearMonthDayMillis;
        }
        throw new IllegalFieldValueException(DateTimeFieldType.dayOfMonth(), Integer.valueOf(i13), 1, Integer.valueOf(daysInYearMonth), "year: " + i11 + " month: " + i12);
    }

    public int getDaysInMonthMaxForSet(long j11, int i11) {
        return getDaysInMonthMax(j11);
    }

    public int getDaysInYear(int i11) {
        if (isLeapYear(i11)) {
            return 366;
        }
        return 365;
    }

    public long getFirstWeekOfYearMillis(int i11) {
        long yearMillis = getYearMillis(i11);
        if (getDayOfWeek(yearMillis) > 8 - this.iMinDaysInFirstWeek) {
            return yearMillis + ((8 - r8) * 86400000);
        }
        return yearMillis - ((r8 - 1) * 86400000);
    }

    public int getWeeksInYear(int i11) {
        return (int) ((getFirstWeekOfYearMillis(i11 + 1) - getFirstWeekOfYearMillis(i11)) / C20074a.f73703d);
    }

    public int getWeekyear(long j11) {
        int year = getYear(j11);
        int weekOfWeekyear = getWeekOfWeekyear(j11, year);
        if (weekOfWeekyear == 1) {
            return getYear(j11 + C20074a.f73703d);
        }
        if (weekOfWeekyear > 51) {
            return getYear(j11 - 1209600000);
        }
        return year;
    }

    public int getYear(long j11) {
        long averageMillisPerYearDividedByTwo = getAverageMillisPerYearDividedByTwo();
        long approxMillisAtEpochDividedByTwo = (j11 >> 1) + getApproxMillisAtEpochDividedByTwo();
        if (approxMillisAtEpochDividedByTwo < 0) {
            approxMillisAtEpochDividedByTwo = (approxMillisAtEpochDividedByTwo - averageMillisPerYearDividedByTwo) + 1;
        }
        int i11 = (int) (approxMillisAtEpochDividedByTwo / averageMillisPerYearDividedByTwo);
        long yearMillis = getYearMillis(i11);
        long j12 = j11 - yearMillis;
        if (j12 < 0) {
            return i11 - 1;
        }
        long j13 = 31536000000L;
        if (j12 >= 31536000000L) {
            if (isLeapYear(i11)) {
                j13 = 31622400000L;
            }
            if (yearMillis + j13 <= j11) {
                return i11 + 1;
            }
            return i11;
        }
        return i11;
    }

    public long getYearMillis(int i11) {
        return getYearInfo(i11).iFirstDayMillis;
    }

    public long getYearMonthDayMillis(int i11, int i12, int i13) {
        return getYearMillis(i11) + getTotalMillisByYearMonth(i11, i12) + ((i13 - 1) * 86400000);
    }

    public long getYearMonthMillis(int i11, int i12) {
        return getYearMillis(i11) + getTotalMillisByYearMonth(i11, i12);
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.Chronology
    public DateTimeZone getZone() {
        Chronology base = getBase();
        if (base != null) {
            return base.getZone();
        }
        return DateTimeZone.UTC;
    }

    public int hashCode() {
        return (getClass().getName().hashCode() * 11) + getZone().hashCode() + getMinimumDaysInFirstWeek();
    }

    public int getDayOfMonth(long j11, int i11) {
        return getDayOfMonth(j11, i11, getMonthOfYear(j11, i11));
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.Chronology
    public long getDateTimeMillis(int i11, int i12, int i13, int i14, int i15, int i16, int i17) throws IllegalArgumentException {
        Chronology base = getBase();
        if (base != null) {
            return base.getDateTimeMillis(i11, i12, i13, i14, i15, i16, i17);
        }
        FieldUtils.verifyValueBounds(DateTimeFieldType.hourOfDay(), i14, 0, 23);
        FieldUtils.verifyValueBounds(DateTimeFieldType.minuteOfHour(), i15, 0, 59);
        FieldUtils.verifyValueBounds(DateTimeFieldType.secondOfMinute(), i16, 0, 59);
        FieldUtils.verifyValueBounds(DateTimeFieldType.millisOfSecond(), i17, 0, 999);
        return getDateTimeMillis0(i11, i12, i13, (int) ((i14 * 3600000) + (i15 * 60000) + (i16 * 1000) + i17));
    }

    public int getDayOfMonth(long j11, int i11, int i12) {
        return ((int) ((j11 - (getYearMillis(i11) + getTotalMillisByYearMonth(i11, i12))) / 86400000)) + 1;
    }
}
