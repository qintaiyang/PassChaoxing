package org.threeten.p305bp;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import org.threeten.p305bp.chrono.ChronoLocalDate;
import org.threeten.p305bp.chrono.Era;
import org.threeten.p305bp.chrono.IsoChronology;
import org.threeten.p305bp.format.DateTimeFormatter;
import org.threeten.p305bp.jdk8.Jdk8Methods;
import org.threeten.p305bp.temporal.ChronoField;
import org.threeten.p305bp.temporal.ChronoUnit;
import org.threeten.p305bp.temporal.Temporal;
import org.threeten.p305bp.temporal.TemporalAccessor;
import org.threeten.p305bp.temporal.TemporalAdjuster;
import org.threeten.p305bp.temporal.TemporalAmount;
import org.threeten.p305bp.temporal.TemporalField;
import org.threeten.p305bp.temporal.TemporalQueries;
import org.threeten.p305bp.temporal.TemporalQuery;
import org.threeten.p305bp.temporal.TemporalUnit;
import org.threeten.p305bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.p305bp.temporal.ValueRange;
import org.threeten.p305bp.zone.ZoneOffsetTransition;
import p179d1.InterfaceC5687r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class LocalDate extends ChronoLocalDate implements Temporal, TemporalAdjuster, Serializable {
    static final long DAYS_0000_TO_1970 = 719528;
    private static final int DAYS_PER_CYCLE = 146097;
    private static final long serialVersionUID = 2942565459149668126L;
    private final short day;
    private final short month;
    private final int year;
    public static final LocalDate MIN = m21334of(Year.MIN_VALUE, 1, 1);
    public static final LocalDate MAX = m21334of(Year.MAX_VALUE, 12, 31);
    public static final TemporalQuery<LocalDate> FROM = new TemporalQuery<LocalDate>() { // from class: org.threeten.bp.LocalDate.1
        @Override // org.threeten.p305bp.temporal.TemporalQuery
        public LocalDate queryFrom(TemporalAccessor temporalAccessor) {
            return LocalDate.from(temporalAccessor);
        }
    };

    public static LocalDate now() {
        return now(Clock.systemDefaultZone());
    }

    /* renamed from: of */
    public static LocalDate m21335of(int i9, Month month, int i10) {
        ChronoField.YEAR.checkValidValue(i9);
        Jdk8Methods.requireNonNull(month, "month");
        ChronoField.DAY_OF_MONTH.checkValidValue(i10);
        return create(i9, month, i10);
    }

    public static LocalDate parse(CharSequence charSequence) {
        return parse(charSequence, DateTimeFormatter.ISO_LOCAL_DATE);
    }

    private static LocalDate resolvePreviousValid(int i9, int i10, int i11) {
        if (i10 == 2) {
            i11 = Math.min(i11, IsoChronology.INSTANCE.isLeapYear((long) i9) ? 29 : 28);
        } else if (i10 == 4 || i10 == 6 || i10 == 9 || i10 == 11) {
            i11 = Math.min(i11, 30);
        }
        return m21334of(i9, i10, i11);
    }

    public LocalDateTime atStartOfDay() {
        return LocalDateTime.m21342of(this, LocalTime.MIDNIGHT);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LocalDate) && compareTo0((LocalDate) obj) == 0;
    }

    public LocalDate plusWeeks(long j9) {
        return plusDays(Jdk8Methods.safeMultiply(j9, 7));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.threeten.bp.LocalDate$2 */
    public static /* synthetic */ class C64092 {
        static final /* synthetic */ int[] $SwitchMap$org$threeten$bp$temporal$ChronoField;
        static final /* synthetic */ int[] $SwitchMap$org$threeten$bp$temporal$ChronoUnit;

        static {
            int[] iArr = new int[ChronoUnit.values().length];
            $SwitchMap$org$threeten$bp$temporal$ChronoUnit = iArr;
            try {
                iArr[ChronoUnit.DAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.WEEKS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.MONTHS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.YEARS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.DECADES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.CENTURIES.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.MILLENNIA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.ERAS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr2 = new int[ChronoField.values().length];
            $SwitchMap$org$threeten$bp$temporal$ChronoField = iArr2;
            try {
                iArr2[ChronoField.DAY_OF_MONTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.DAY_OF_YEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ALIGNED_WEEK_OF_MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.YEAR_OF_ERA.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.DAY_OF_WEEK.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR.ordinal()] = 7;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.EPOCH_DAY.ordinal()] = 8;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ALIGNED_WEEK_OF_YEAR.ordinal()] = 9;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.MONTH_OF_YEAR.ordinal()] = 10;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.PROLEPTIC_MONTH.ordinal()] = 11;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.YEAR.ordinal()] = 12;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ERA.ordinal()] = 13;
            } catch (NoSuchFieldError unused21) {
            }
        }
    }

    private static LocalDate create(int i9, Month month, int i10) {
        if (i10 <= 28 || i10 <= month.length(IsoChronology.INSTANCE.isLeapYear(i9))) {
            return new LocalDate(i9, month.getValue(), i10);
        }
        if (i10 == 29) {
            throw new DateTimeException("Invalid date 'February 29' as '" + i9 + "' is not a leap year");
        }
        throw new DateTimeException("Invalid date '" + month.name() + " " + i10 + "'");
    }

    private int get0(TemporalField temporalField) {
        switch (C64092.$SwitchMap$org$threeten$bp$temporal$ChronoField[((ChronoField) temporalField).ordinal()]) {
            case 1:
                return this.day;
            case 2:
                return getDayOfYear();
            case 3:
                return ((this.day - 1) / 7) + 1;
            case 4:
                int i9 = this.year;
                return i9 >= 1 ? i9 : 1 - i9;
            case 5:
                return getDayOfWeek().getValue();
            case 6:
                return ((this.day - 1) % 7) + 1;
            case 7:
                return ((getDayOfYear() - 1) % 7) + 1;
            case 8:
                throw new DateTimeException("Field too large for an int: " + temporalField);
            case 9:
                return ((getDayOfYear() - 1) / 7) + 1;
            case 10:
                return this.month;
            case 11:
                throw new DateTimeException("Field too large for an int: " + temporalField);
            case 12:
                return this.year;
            case 13:
                return this.year >= 1 ? 1 : 0;
            default:
                throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }
    }

    private long getProlepticMonth() {
        return (this.year * 12) + (this.month - 1);
    }

    public static LocalDate now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public static LocalDate ofEpochDay(long j9) {
        long j10;
        ChronoField.EPOCH_DAY.checkValidValue(j9);
        long j11 = 719468 + j9;
        if (j11 < 0) {
            long j12 = ((j9 + 719469) / 146097) - 1;
            j10 = j12 * 400;
            j11 += (-j12) * 146097;
        } else {
            j10 = 0;
        }
        long j13 = ((j11 * 400) + 591) / 146097;
        long j14 = j11 - ((((j13 * 365) + (j13 / 4)) - (j13 / 100)) + (j13 / 400));
        if (j14 < 0) {
            j13--;
            j14 = j11 - ((((365 * j13) + (j13 / 4)) - (j13 / 100)) + (j13 / 400));
        }
        int i9 = (int) j14;
        int i10 = ((i9 * 5) + 2) / InterfaceC5687r.f17488G0;
        return new LocalDate(ChronoField.YEAR.checkValidIntValue(j13 + j10 + (i10 / 10)), ((i10 + 2) % 12) + 1, (i9 - (((i10 * 306) + 5) / 10)) + 1);
    }

    public static LocalDate ofYearDay(int i9, int i10) {
        long j9 = i9;
        ChronoField.YEAR.checkValidValue(j9);
        ChronoField.DAY_OF_YEAR.checkValidValue(i10);
        boolean zIsLeapYear = IsoChronology.INSTANCE.isLeapYear(j9);
        if (i10 != 366 || zIsLeapYear) {
            Month monthM21346of = Month.m21346of(((i10 - 1) / 31) + 1);
            if (i10 > (monthM21346of.firstDayOfYear(zIsLeapYear) + monthM21346of.length(zIsLeapYear)) - 1) {
                monthM21346of = monthM21346of.plus(1L);
            }
            return create(i9, monthM21346of, (i10 - monthM21346of.firstDayOfYear(zIsLeapYear)) + 1);
        }
        throw new DateTimeException("Invalid date 'DayOfYear 366' as '" + i9 + "' is not a leap year");
    }

    public static LocalDate parse(CharSequence charSequence, DateTimeFormatter dateTimeFormatter) {
        Jdk8Methods.requireNonNull(dateTimeFormatter, "formatter");
        return (LocalDate) dateTimeFormatter.parse(charSequence, FROM);
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new Ser((byte) 3, this);
    }

    public ZonedDateTime atStartOfDay(ZoneId zoneId) {
        ZoneOffsetTransition transition;
        Jdk8Methods.requireNonNull(zoneId, "zone");
        LocalDateTime localDateTimeAtTime = atTime(LocalTime.MIDNIGHT);
        if (!(zoneId instanceof ZoneOffset) && (transition = zoneId.getRules().getTransition(localDateTimeAtTime)) != null && transition.isGap()) {
            localDateTimeAtTime = transition.getDateTimeAfter();
        }
        return ZonedDateTime.m21363of(localDateTimeAtTime, zoneId);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public LocalDateTime atTime(LocalTime localTime) {
        return LocalDateTime.m21342of(this, localTime);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, java.lang.Comparable
    public int compareTo(ChronoLocalDate chronoLocalDate) {
        return chronoLocalDate instanceof LocalDate ? compareTo0((LocalDate) chronoLocalDate) : super.compareTo(chronoLocalDate);
    }

    public int compareTo0(LocalDate localDate) {
        int i9 = this.year - localDate.year;
        if (i9 != 0) {
            return i9;
        }
        int i10 = this.month - localDate.month;
        return i10 == 0 ? this.day - localDate.day : i10;
    }

    @Override // org.threeten.p305bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p305bp.temporal.TemporalAccessor
    public int get(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? get0(temporalField) : super.get(temporalField);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public IsoChronology getChronology() {
        return IsoChronology.INSTANCE;
    }

    public int getDayOfMonth() {
        return this.day;
    }

    @Override // org.threeten.p305bp.temporal.TemporalAccessor
    public long getLong(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField == ChronoField.EPOCH_DAY ? toEpochDay() : temporalField == ChronoField.PROLEPTIC_MONTH ? getProlepticMonth() : get0(temporalField) : temporalField.getFrom(this);
    }

    public Month getMonth() {
        return Month.m21346of(this.month);
    }

    public int getMonthValue() {
        return this.month;
    }

    public int getYear() {
        return this.year;
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public int hashCode() {
        int i9 = this.year;
        return (((i9 << 11) + (this.month << 6)) + this.day) ^ (i9 & (-2048));
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public boolean isAfter(ChronoLocalDate chronoLocalDate) {
        return chronoLocalDate instanceof LocalDate ? compareTo0((LocalDate) chronoLocalDate) > 0 : super.isAfter(chronoLocalDate);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public boolean isBefore(ChronoLocalDate chronoLocalDate) {
        return chronoLocalDate instanceof LocalDate ? compareTo0((LocalDate) chronoLocalDate) < 0 : super.isBefore(chronoLocalDate);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public boolean isEqual(ChronoLocalDate chronoLocalDate) {
        return chronoLocalDate instanceof LocalDate ? compareTo0((LocalDate) chronoLocalDate) == 0 : super.isEqual(chronoLocalDate);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public boolean isLeapYear() {
        return IsoChronology.INSTANCE.isLeapYear(this.year);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public int lengthOfMonth() {
        short s9 = this.month;
        return s9 != 2 ? (s9 == 4 || s9 == 6 || s9 == 9 || s9 == 11) ? 30 : 31 : isLeapYear() ? 29 : 28;
    }

    public LocalDate minusDays(long j9) {
        return j9 == Long.MIN_VALUE ? plusDays(Long.MAX_VALUE).plusDays(1L) : plusDays(-j9);
    }

    public LocalDate minusMonths(long j9) {
        return j9 == Long.MIN_VALUE ? plusMonths(Long.MAX_VALUE).plusMonths(1L) : plusMonths(-j9);
    }

    public LocalDate minusWeeks(long j9) {
        return j9 == Long.MIN_VALUE ? plusWeeks(Long.MAX_VALUE).plusWeeks(1L) : plusWeeks(-j9);
    }

    public LocalDate minusYears(long j9) {
        return j9 == Long.MIN_VALUE ? plusYears(Long.MAX_VALUE).plusYears(1L) : plusYears(-j9);
    }

    public LocalDate plusDays(long j9) {
        return j9 == 0 ? this : ofEpochDay(Jdk8Methods.safeAdd(toEpochDay(), j9));
    }

    public LocalDate plusMonths(long j9) {
        if (j9 == 0) {
            return this;
        }
        long j10 = (this.year * 12) + (this.month - 1) + j9;
        return resolvePreviousValid(ChronoField.YEAR.checkValidIntValue(Jdk8Methods.floorDiv(j10, 12L)), Jdk8Methods.floorMod(j10, 12) + 1, this.day);
    }

    public LocalDate plusYears(long j9) {
        return j9 == 0 ? this : resolvePreviousValid(ChronoField.YEAR.checkValidIntValue(this.year + j9), this.month, this.day);
    }

    @Override // org.threeten.p305bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p305bp.temporal.TemporalAccessor
    public ValueRange range(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.rangeRefinedBy(this);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        if (!chronoField.isDateBased()) {
            throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }
        int i9 = C64092.$SwitchMap$org$threeten$bp$temporal$ChronoField[chronoField.ordinal()];
        if (i9 == 1) {
            return ValueRange.m21379of(1L, lengthOfMonth());
        }
        if (i9 == 2) {
            return ValueRange.m21379of(1L, lengthOfYear());
        }
        if (i9 != 3) {
            return i9 != 4 ? temporalField.range() : getYear() <= 0 ? ValueRange.m21379of(1L, 1000000000L) : ValueRange.m21379of(1L, 999999999L);
        }
        return ValueRange.m21379of(1L, (getMonth() != Month.FEBRUARY || isLeapYear()) ? 5L : 4L);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public long toEpochDay() {
        long j9 = this.year;
        long j10 = this.month;
        long j11 = 365 * j9;
        long j12 = (j9 >= 0 ? j11 + (((3 + j9) / 4) - ((99 + j9) / 100)) + ((j9 + 399) / 400) : j11 - (((j9 / (-4)) - (j9 / (-100))) + (j9 / (-400)))) + (((367 * j10) - 362) / 12) + (this.day - 1);
        if (j10 > 2) {
            j12 = !isLeapYear() ? j12 - 2 : j12 - 1;
        }
        return j12 - DAYS_0000_TO_1970;
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public String toString() {
        int i9 = this.year;
        short s9 = this.month;
        short s10 = this.day;
        int iAbs = Math.abs(i9);
        StringBuilder sb = new StringBuilder(10);
        if (iAbs >= 1000) {
            if (i9 > 9999) {
                sb.append('+');
            }
            sb.append(i9);
        } else if (i9 < 0) {
            sb.append(i9 - 10000);
            sb.deleteCharAt(1);
        } else {
            sb.append(i9 + 10000);
            sb.deleteCharAt(0);
        }
        sb.append(s9 < 10 ? "-0" : "-");
        sb.append((int) s9);
        sb.append(s10 < 10 ? "-0" : "-");
        sb.append((int) s10);
        return sb.toString();
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public long until(Temporal temporal, TemporalUnit temporalUnit) {
        LocalDate localDateFrom = from((TemporalAccessor) temporal);
        if (!(temporalUnit instanceof ChronoUnit)) {
            return temporalUnit.between(this, localDateFrom);
        }
        switch (C64092.$SwitchMap$org$threeten$bp$temporal$ChronoUnit[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return daysUntil(localDateFrom);
            case 2:
                return daysUntil(localDateFrom) / 7;
            case 3:
                return monthsUntil(localDateFrom);
            case 4:
                return monthsUntil(localDateFrom) / 12;
            case 5:
                return monthsUntil(localDateFrom) / 120;
            case 6:
                return monthsUntil(localDateFrom) / 1200;
            case 7:
                return monthsUntil(localDateFrom) / 12000;
            case 8:
                ChronoField chronoField = ChronoField.ERA;
                return localDateFrom.getLong(chronoField) - getLong(chronoField);
            default:
                throw new UnsupportedTemporalTypeException("Unsupported unit: " + temporalUnit);
        }
    }

    public LocalDate withDayOfMonth(int i9) {
        return this.day == i9 ? this : m21334of(this.year, this.month, i9);
    }

    public LocalDate withMonth(int i9) {
        if (this.month == i9) {
            return this;
        }
        ChronoField.MONTH_OF_YEAR.checkValidValue(i9);
        return resolvePreviousValid(this.year, i9, this.day);
    }

    public LocalDate withYear(int i9) {
        if (this.year == i9) {
            return this;
        }
        ChronoField.YEAR.checkValidValue(i9);
        return resolvePreviousValid(i9, this.month, this.day);
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeInt(this.year);
        dataOutput.writeByte(this.month);
        dataOutput.writeByte(this.day);
    }

    private LocalDate(int i9, int i10, int i11) {
        this.year = i9;
        this.month = (short) i10;
        this.day = (short) i11;
    }

    public static LocalDate from(TemporalAccessor temporalAccessor) {
        LocalDate localDate = (LocalDate) temporalAccessor.query(TemporalQueries.localDate());
        if (localDate != null) {
            return localDate;
        }
        throw new DateTimeException("Unable to obtain LocalDate from TemporalAccessor: " + temporalAccessor + ", type " + temporalAccessor.getClass().getName());
    }

    private long monthsUntil(LocalDate localDate) {
        return (((localDate.getProlepticMonth() * 32) + localDate.getDayOfMonth()) - ((getProlepticMonth() * 32) + getDayOfMonth())) / 32;
    }

    public static LocalDate now(Clock clock) {
        Jdk8Methods.requireNonNull(clock, "clock");
        return ofEpochDay(Jdk8Methods.floorDiv(clock.instant().getEpochSecond() + clock.getZone().getRules().getOffset(r0).getTotalSeconds(), 86400L));
    }

    public static LocalDate readExternal(DataInput dataInput) throws IOException {
        return m21334of(dataInput.readInt(), dataInput.readByte(), dataInput.readByte());
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.temporal.TemporalAdjuster
    public Temporal adjustInto(Temporal temporal) {
        return super.adjustInto(temporal);
    }

    public LocalDateTime atTime(int i9, int i10) {
        return atTime(LocalTime.m21343of(i9, i10));
    }

    public long daysUntil(LocalDate localDate) {
        return localDate.toEpochDay() - toEpochDay();
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public String format(DateTimeFormatter dateTimeFormatter) {
        return super.format(dateTimeFormatter);
    }

    public DayOfWeek getDayOfWeek() {
        return DayOfWeek.m21332of(Jdk8Methods.floorMod(toEpochDay() + 3, 7) + 1);
    }

    public int getDayOfYear() {
        return (getMonth().firstDayOfYear(isLeapYear()) + this.day) - 1;
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public Era getEra() {
        return super.getEra();
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.temporal.TemporalAccessor
    public boolean isSupported(TemporalField temporalField) {
        return super.isSupported(temporalField);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public int lengthOfYear() {
        if (isLeapYear()) {
            return 366;
        }
        return 365;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p305bp.temporal.TemporalAccessor
    public <R> R query(TemporalQuery<R> temporalQuery) {
        if (temporalQuery == TemporalQueries.localDate()) {
            return this;
        }
        return (R) super.query(temporalQuery);
    }

    public LocalDate withDayOfYear(int i9) {
        if (getDayOfYear() == i9) {
            return this;
        }
        return ofYearDay(this.year, i9);
    }

    public LocalDateTime atTime(int i9, int i10, int i11) {
        return atTime(LocalTime.m21344of(i9, i10, i11));
    }

    /* renamed from: of */
    public static LocalDate m21334of(int i9, int i10, int i11) {
        ChronoField.YEAR.checkValidValue(i9);
        ChronoField.MONTH_OF_YEAR.checkValidValue(i10);
        ChronoField.DAY_OF_MONTH.checkValidValue(i11);
        return create(i9, Month.m21346of(i10), i11);
    }

    public LocalDateTime atTime(int i9, int i10, int i11, int i12) {
        return atTime(LocalTime.m21345of(i9, i10, i11, i12));
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.jdk8.DefaultInterfaceTemporal, org.threeten.p305bp.temporal.Temporal
    public LocalDate minus(TemporalAmount temporalAmount) {
        return (LocalDate) temporalAmount.subtractFrom(this);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.jdk8.DefaultInterfaceTemporal, org.threeten.p305bp.temporal.Temporal
    public LocalDate plus(TemporalAmount temporalAmount) {
        return (LocalDate) temporalAmount.addTo(this);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.jdk8.DefaultInterfaceTemporal, org.threeten.p305bp.temporal.Temporal
    public LocalDate with(TemporalAdjuster temporalAdjuster) {
        if (temporalAdjuster instanceof LocalDate) {
            return (LocalDate) temporalAdjuster;
        }
        return (LocalDate) temporalAdjuster.adjustInto(this);
    }

    public OffsetDateTime atTime(OffsetTime offsetTime) {
        return OffsetDateTime.m21351of(LocalDateTime.m21342of(this, offsetTime.toLocalTime()), offsetTime.getOffset());
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.jdk8.DefaultInterfaceTemporal, org.threeten.p305bp.temporal.Temporal
    public LocalDate minus(long j9, TemporalUnit temporalUnit) {
        return j9 == Long.MIN_VALUE ? plus(Long.MAX_VALUE, temporalUnit).plus(1L, temporalUnit) : plus(-j9, temporalUnit);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.temporal.Temporal
    public LocalDate plus(long j9, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            switch (C64092.$SwitchMap$org$threeten$bp$temporal$ChronoUnit[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return plusDays(j9);
                case 2:
                    return plusWeeks(j9);
                case 3:
                    return plusMonths(j9);
                case 4:
                    return plusYears(j9);
                case 5:
                    return plusYears(Jdk8Methods.safeMultiply(j9, 10));
                case 6:
                    return plusYears(Jdk8Methods.safeMultiply(j9, 100));
                case 7:
                    return plusYears(Jdk8Methods.safeMultiply(j9, 1000));
                case 8:
                    ChronoField chronoField = ChronoField.ERA;
                    return with((TemporalField) chronoField, Jdk8Methods.safeAdd(getLong(chronoField), j9));
                default:
                    throw new UnsupportedTemporalTypeException("Unsupported unit: " + temporalUnit);
            }
        }
        return (LocalDate) temporalUnit.addTo(this, j9);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.temporal.Temporal
    public LocalDate with(TemporalField temporalField, long j9) {
        if (temporalField instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) temporalField;
            chronoField.checkValidValue(j9);
            switch (C64092.$SwitchMap$org$threeten$bp$temporal$ChronoField[chronoField.ordinal()]) {
                case 1:
                    return withDayOfMonth((int) j9);
                case 2:
                    return withDayOfYear((int) j9);
                case 3:
                    return plusWeeks(j9 - getLong(ChronoField.ALIGNED_WEEK_OF_MONTH));
                case 4:
                    if (this.year < 1) {
                        j9 = 1 - j9;
                    }
                    return withYear((int) j9);
                case 5:
                    return plusDays(j9 - getDayOfWeek().getValue());
                case 6:
                    return plusDays(j9 - getLong(ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH));
                case 7:
                    return plusDays(j9 - getLong(ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR));
                case 8:
                    return ofEpochDay(j9);
                case 9:
                    return plusWeeks(j9 - getLong(ChronoField.ALIGNED_WEEK_OF_YEAR));
                case 10:
                    return withMonth((int) j9);
                case 11:
                    return plusMonths(j9 - getLong(ChronoField.PROLEPTIC_MONTH));
                case 12:
                    return withYear((int) j9);
                case 13:
                    return getLong(ChronoField.ERA) == j9 ? this : withYear(1 - this.year);
                default:
                    throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
            }
        }
        return (LocalDate) temporalField.adjustInto(this, j9);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public Period until(ChronoLocalDate chronoLocalDate) {
        LocalDate localDateFrom = from((TemporalAccessor) chronoLocalDate);
        long prolepticMonth = localDateFrom.getProlepticMonth() - getProlepticMonth();
        int iLengthOfMonth = localDateFrom.day - this.day;
        if (prolepticMonth > 0 && iLengthOfMonth < 0) {
            prolepticMonth--;
            iLengthOfMonth = (int) (localDateFrom.toEpochDay() - plusMonths(prolepticMonth).toEpochDay());
        } else if (prolepticMonth < 0 && iLengthOfMonth > 0) {
            prolepticMonth++;
            iLengthOfMonth -= localDateFrom.lengthOfMonth();
        }
        return Period.m21354of(Jdk8Methods.safeToInt(prolepticMonth / 12), (int) (prolepticMonth % 12), iLengthOfMonth);
    }
}
