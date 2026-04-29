package org.threeten.p305bp;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import org.threeten.p305bp.chrono.ChronoLocalDateTime;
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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class LocalDateTime extends ChronoLocalDateTime<LocalDate> implements Temporal, TemporalAdjuster, Serializable {
    private static final long serialVersionUID = 6207766400415563566L;
    private final LocalDate date;
    private final LocalTime time;
    public static final LocalDateTime MIN = m21342of(LocalDate.MIN, LocalTime.MIN);
    public static final LocalDateTime MAX = m21342of(LocalDate.MAX, LocalTime.MAX);
    public static final TemporalQuery<LocalDateTime> FROM = new TemporalQuery<LocalDateTime>() { // from class: org.threeten.bp.LocalDateTime.1
        @Override // org.threeten.p305bp.temporal.TemporalQuery
        public LocalDateTime queryFrom(TemporalAccessor temporalAccessor) {
            return LocalDateTime.from(temporalAccessor);
        }
    };

    public static LocalDateTime now() {
        return now(Clock.systemDefaultZone());
    }

    /* renamed from: of */
    public static LocalDateTime m21339of(int i9, Month month, int i10, int i11, int i12) {
        return new LocalDateTime(LocalDate.m21335of(i9, month, i10), LocalTime.m21343of(i11, i12));
    }

    public static LocalDateTime parse(CharSequence charSequence) {
        return parse(charSequence, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDateTime
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalDateTime) {
            LocalDateTime localDateTime = (LocalDateTime) obj;
            if (this.date.equals(localDateTime.date) && this.time.equals(localDateTime.time)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.threeten.p305bp.temporal.TemporalAccessor
    public boolean isSupported(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField.isDateBased() || temporalField.isTimeBased() : temporalField != null && temporalField.isSupportedBy(this);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.threeten.bp.LocalDateTime$2 */
    public static /* synthetic */ class C64112 {
        static final /* synthetic */ int[] $SwitchMap$org$threeten$bp$temporal$ChronoUnit;

        static {
            int[] iArr = new int[ChronoUnit.values().length];
            $SwitchMap$org$threeten$bp$temporal$ChronoUnit = iArr;
            try {
                iArr[ChronoUnit.NANOS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.MICROS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.MILLIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.HALF_DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private int compareTo0(LocalDateTime localDateTime) {
        int iCompareTo0 = this.date.compareTo0(localDateTime.toLocalDate());
        return iCompareTo0 == 0 ? this.time.compareTo(localDateTime.toLocalTime()) : iCompareTo0;
    }

    public static LocalDateTime from(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof LocalDateTime) {
            return (LocalDateTime) temporalAccessor;
        }
        if (temporalAccessor instanceof ZonedDateTime) {
            return ((ZonedDateTime) temporalAccessor).toLocalDateTime();
        }
        try {
            return new LocalDateTime(LocalDate.from(temporalAccessor), LocalTime.from(temporalAccessor));
        } catch (DateTimeException unused) {
            throw new DateTimeException("Unable to obtain LocalDateTime from TemporalAccessor: " + temporalAccessor + ", type " + temporalAccessor.getClass().getName());
        }
    }

    public static LocalDateTime now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public static LocalDateTime ofEpochSecond(long j9, int i9, ZoneOffset zoneOffset) {
        Jdk8Methods.requireNonNull(zoneOffset, "offset");
        return new LocalDateTime(LocalDate.ofEpochDay(Jdk8Methods.floorDiv(j9 + zoneOffset.getTotalSeconds(), 86400L)), LocalTime.ofSecondOfDay(Jdk8Methods.floorMod(r2, 86400), i9));
    }

    public static LocalDateTime ofInstant(Instant instant, ZoneId zoneId) {
        Jdk8Methods.requireNonNull(instant, "instant");
        Jdk8Methods.requireNonNull(zoneId, "zone");
        return ofEpochSecond(instant.getEpochSecond(), instant.getNano(), zoneId.getRules().getOffset(instant));
    }

    public static LocalDateTime parse(CharSequence charSequence, DateTimeFormatter dateTimeFormatter) {
        Jdk8Methods.requireNonNull(dateTimeFormatter, "formatter");
        return (LocalDateTime) dateTimeFormatter.parse(charSequence, FROM);
    }

    private LocalDateTime plusWithOverflow(LocalDate localDate, long j9, long j10, long j11, long j12, int i9) {
        if ((j9 | j10 | j11 | j12) == 0) {
            return with(localDate, this.time);
        }
        long j13 = i9;
        long nanoOfDay = this.time.toNanoOfDay();
        long j14 = (((j12 % 86400000000000L) + ((j11 % 86400) * 1000000000) + ((j10 % 1440) * 60000000000L) + ((j9 % 24) * 3600000000000L)) * j13) + nanoOfDay;
        long jFloorDiv = (((j12 / 86400000000000L) + (j11 / 86400) + (j10 / 1440) + (j9 / 24)) * j13) + Jdk8Methods.floorDiv(j14, 86400000000000L);
        long jFloorMod = Jdk8Methods.floorMod(j14, 86400000000000L);
        return with(localDate.plusDays(jFloorDiv), jFloorMod == nanoOfDay ? this.time : LocalTime.ofNanoOfDay(jFloorMod));
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new Ser((byte) 4, this);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDateTime
    public ZonedDateTime atZone(ZoneId zoneId) {
        return ZonedDateTime.m21363of(this, zoneId);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDateTime, java.lang.Comparable
    public int compareTo(ChronoLocalDateTime<?> chronoLocalDateTime) {
        return chronoLocalDateTime instanceof LocalDateTime ? compareTo0((LocalDateTime) chronoLocalDateTime) : super.compareTo(chronoLocalDateTime);
    }

    @Override // org.threeten.p305bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p305bp.temporal.TemporalAccessor
    public int get(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField.isTimeBased() ? this.time.get(temporalField) : this.date.get(temporalField) : super.get(temporalField);
    }

    public int getDayOfMonth() {
        return this.date.getDayOfMonth();
    }

    public DayOfWeek getDayOfWeek() {
        return this.date.getDayOfWeek();
    }

    public int getDayOfYear() {
        return this.date.getDayOfYear();
    }

    public int getHour() {
        return this.time.getHour();
    }

    @Override // org.threeten.p305bp.temporal.TemporalAccessor
    public long getLong(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField.isTimeBased() ? this.time.getLong(temporalField) : this.date.getLong(temporalField) : temporalField.getFrom(this);
    }

    public int getMinute() {
        return this.time.getMinute();
    }

    public Month getMonth() {
        return this.date.getMonth();
    }

    public int getMonthValue() {
        return this.date.getMonthValue();
    }

    public int getNano() {
        return this.time.getNano();
    }

    public int getSecond() {
        return this.time.getSecond();
    }

    public int getYear() {
        return this.date.getYear();
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDateTime
    public int hashCode() {
        return this.date.hashCode() ^ this.time.hashCode();
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDateTime
    public boolean isAfter(ChronoLocalDateTime<?> chronoLocalDateTime) {
        return chronoLocalDateTime instanceof LocalDateTime ? compareTo0((LocalDateTime) chronoLocalDateTime) > 0 : super.isAfter(chronoLocalDateTime);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDateTime
    public boolean isBefore(ChronoLocalDateTime<?> chronoLocalDateTime) {
        return chronoLocalDateTime instanceof LocalDateTime ? compareTo0((LocalDateTime) chronoLocalDateTime) < 0 : super.isBefore(chronoLocalDateTime);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDateTime
    public boolean isEqual(ChronoLocalDateTime<?> chronoLocalDateTime) {
        return chronoLocalDateTime instanceof LocalDateTime ? compareTo0((LocalDateTime) chronoLocalDateTime) == 0 : super.isEqual(chronoLocalDateTime);
    }

    public LocalDateTime minusDays(long j9) {
        return j9 == Long.MIN_VALUE ? plusDays(Long.MAX_VALUE).plusDays(1L) : plusDays(-j9);
    }

    public LocalDateTime minusHours(long j9) {
        return plusWithOverflow(this.date, j9, 0L, 0L, 0L, -1);
    }

    public LocalDateTime minusMinutes(long j9) {
        return plusWithOverflow(this.date, 0L, j9, 0L, 0L, -1);
    }

    public LocalDateTime minusMonths(long j9) {
        return j9 == Long.MIN_VALUE ? plusMonths(Long.MAX_VALUE).plusMonths(1L) : plusMonths(-j9);
    }

    public LocalDateTime minusNanos(long j9) {
        return plusWithOverflow(this.date, 0L, 0L, 0L, j9, -1);
    }

    public LocalDateTime minusSeconds(long j9) {
        return plusWithOverflow(this.date, 0L, 0L, j9, 0L, -1);
    }

    public LocalDateTime minusWeeks(long j9) {
        return j9 == Long.MIN_VALUE ? plusWeeks(Long.MAX_VALUE).plusWeeks(1L) : plusWeeks(-j9);
    }

    public LocalDateTime minusYears(long j9) {
        return j9 == Long.MIN_VALUE ? plusYears(Long.MAX_VALUE).plusYears(1L) : plusYears(-j9);
    }

    public LocalDateTime plusDays(long j9) {
        return with(this.date.plusDays(j9), this.time);
    }

    public LocalDateTime plusHours(long j9) {
        return plusWithOverflow(this.date, j9, 0L, 0L, 0L, 1);
    }

    public LocalDateTime plusMinutes(long j9) {
        return plusWithOverflow(this.date, 0L, j9, 0L, 0L, 1);
    }

    public LocalDateTime plusMonths(long j9) {
        return with(this.date.plusMonths(j9), this.time);
    }

    public LocalDateTime plusNanos(long j9) {
        return plusWithOverflow(this.date, 0L, 0L, 0L, j9, 1);
    }

    public LocalDateTime plusSeconds(long j9) {
        return plusWithOverflow(this.date, 0L, 0L, j9, 0L, 1);
    }

    public LocalDateTime plusWeeks(long j9) {
        return with(this.date.plusWeeks(j9), this.time);
    }

    public LocalDateTime plusYears(long j9) {
        return with(this.date.plusYears(j9), this.time);
    }

    @Override // org.threeten.p305bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p305bp.temporal.TemporalAccessor
    public ValueRange range(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField.isTimeBased() ? this.time.range(temporalField) : this.date.range(temporalField) : temporalField.rangeRefinedBy(this);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDateTime
    public LocalDate toLocalDate() {
        return this.date;
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDateTime
    public LocalTime toLocalTime() {
        return this.time;
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDateTime
    public String toString() {
        return this.date.toString() + 'T' + this.time.toString();
    }

    public LocalDateTime truncatedTo(TemporalUnit temporalUnit) {
        return with(this.date, this.time.truncatedTo(temporalUnit));
    }

    public LocalDateTime withDayOfMonth(int i9) {
        return with(this.date.withDayOfMonth(i9), this.time);
    }

    public LocalDateTime withDayOfYear(int i9) {
        return with(this.date.withDayOfYear(i9), this.time);
    }

    public LocalDateTime withHour(int i9) {
        return with(this.date, this.time.withHour(i9));
    }

    public LocalDateTime withMinute(int i9) {
        return with(this.date, this.time.withMinute(i9));
    }

    public LocalDateTime withMonth(int i9) {
        return with(this.date.withMonth(i9), this.time);
    }

    public LocalDateTime withNano(int i9) {
        return with(this.date, this.time.withNano(i9));
    }

    public LocalDateTime withSecond(int i9) {
        return with(this.date, this.time.withSecond(i9));
    }

    public LocalDateTime withYear(int i9) {
        return with(this.date.withYear(i9), this.time);
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        this.date.writeExternal(dataOutput);
        this.time.writeExternal(dataOutput);
    }

    private LocalDateTime(LocalDate localDate, LocalTime localTime) {
        this.date = localDate;
        this.time = localTime;
    }

    public static LocalDateTime now(Clock clock) {
        Jdk8Methods.requireNonNull(clock, "clock");
        Instant instant = clock.instant();
        return ofEpochSecond(instant.getEpochSecond(), instant.getNano(), clock.getZone().getRules().getOffset(instant));
    }

    public static LocalDateTime readExternal(DataInput dataInput) throws IOException {
        return m21342of(LocalDate.readExternal(dataInput), LocalTime.readExternal(dataInput));
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDateTime, org.threeten.p305bp.temporal.TemporalAdjuster
    public Temporal adjustInto(Temporal temporal) {
        return super.adjustInto(temporal);
    }

    public OffsetDateTime atOffset(ZoneOffset zoneOffset) {
        return OffsetDateTime.m21351of(this, zoneOffset);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDateTime
    public String format(DateTimeFormatter dateTimeFormatter) {
        return super.format(dateTimeFormatter);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDateTime, org.threeten.p305bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p305bp.temporal.TemporalAccessor
    public <R> R query(TemporalQuery<R> temporalQuery) {
        if (temporalQuery == TemporalQueries.localDate()) {
            return (R) toLocalDate();
        }
        return (R) super.query(temporalQuery);
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public long until(Temporal temporal, TemporalUnit temporalUnit) {
        LocalDateTime localDateTimeFrom = from((TemporalAccessor) temporal);
        if (temporalUnit instanceof ChronoUnit) {
            ChronoUnit chronoUnit = (ChronoUnit) temporalUnit;
            if (chronoUnit.isTimeBased()) {
                long jDaysUntil = this.date.daysUntil(localDateTimeFrom.date);
                long nanoOfDay = localDateTimeFrom.time.toNanoOfDay() - this.time.toNanoOfDay();
                if (jDaysUntil > 0 && nanoOfDay < 0) {
                    jDaysUntil--;
                    nanoOfDay += 86400000000000L;
                } else if (jDaysUntil < 0 && nanoOfDay > 0) {
                    jDaysUntil++;
                    nanoOfDay -= 86400000000000L;
                }
                switch (C64112.$SwitchMap$org$threeten$bp$temporal$ChronoUnit[chronoUnit.ordinal()]) {
                    case 1:
                        return Jdk8Methods.safeAdd(Jdk8Methods.safeMultiply(jDaysUntil, 86400000000000L), nanoOfDay);
                    case 2:
                        return Jdk8Methods.safeAdd(Jdk8Methods.safeMultiply(jDaysUntil, 86400000000L), nanoOfDay / 1000);
                    case 3:
                        return Jdk8Methods.safeAdd(Jdk8Methods.safeMultiply(jDaysUntil, 86400000L), nanoOfDay / 1000000);
                    case 4:
                        return Jdk8Methods.safeAdd(Jdk8Methods.safeMultiply(jDaysUntil, 86400), nanoOfDay / 1000000000);
                    case 5:
                        return Jdk8Methods.safeAdd(Jdk8Methods.safeMultiply(jDaysUntil, 1440), nanoOfDay / 60000000000L);
                    case 6:
                        return Jdk8Methods.safeAdd(Jdk8Methods.safeMultiply(jDaysUntil, 24), nanoOfDay / 3600000000000L);
                    case 7:
                        return Jdk8Methods.safeAdd(Jdk8Methods.safeMultiply(jDaysUntil, 2), nanoOfDay / 43200000000000L);
                    default:
                        throw new UnsupportedTemporalTypeException("Unsupported unit: " + temporalUnit);
                }
            }
            LocalDate localDatePlusDays = localDateTimeFrom.date;
            if (localDatePlusDays.isAfter(this.date) && localDateTimeFrom.time.isBefore(this.time)) {
                localDatePlusDays = localDatePlusDays.minusDays(1L);
            } else if (localDatePlusDays.isBefore(this.date) && localDateTimeFrom.time.isAfter(this.time)) {
                localDatePlusDays = localDatePlusDays.plusDays(1L);
            }
            return this.date.until(localDatePlusDays, temporalUnit);
        }
        return temporalUnit.between(this, localDateTimeFrom);
    }

    /* renamed from: of */
    public static LocalDateTime m21340of(int i9, Month month, int i10, int i11, int i12, int i13) {
        return new LocalDateTime(LocalDate.m21335of(i9, month, i10), LocalTime.m21344of(i11, i12, i13));
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public boolean isSupported(TemporalUnit temporalUnit) {
        return temporalUnit instanceof ChronoUnit ? temporalUnit.isDateBased() || temporalUnit.isTimeBased() : temporalUnit != null && temporalUnit.isSupportedBy(this);
    }

    private LocalDateTime with(LocalDate localDate, LocalTime localTime) {
        return (this.date == localDate && this.time == localTime) ? this : new LocalDateTime(localDate, localTime);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDateTime, org.threeten.p305bp.jdk8.DefaultInterfaceTemporal, org.threeten.p305bp.temporal.Temporal
    public LocalDateTime minus(TemporalAmount temporalAmount) {
        return (LocalDateTime) temporalAmount.subtractFrom(this);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDateTime, org.threeten.p305bp.jdk8.DefaultInterfaceTemporal, org.threeten.p305bp.temporal.Temporal
    public LocalDateTime plus(TemporalAmount temporalAmount) {
        return (LocalDateTime) temporalAmount.addTo(this);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDateTime, org.threeten.p305bp.jdk8.DefaultInterfaceTemporal, org.threeten.p305bp.temporal.Temporal
    public LocalDateTime minus(long j9, TemporalUnit temporalUnit) {
        return j9 == Long.MIN_VALUE ? plus(Long.MAX_VALUE, temporalUnit).plus(1L, temporalUnit) : plus(-j9, temporalUnit);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDateTime, org.threeten.p305bp.temporal.Temporal
    public LocalDateTime plus(long j9, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            switch (C64112.$SwitchMap$org$threeten$bp$temporal$ChronoUnit[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return plusNanos(j9);
                case 2:
                    return plusDays(j9 / 86400000000L).plusNanos((j9 % 86400000000L) * 1000);
                case 3:
                    return plusDays(j9 / 86400000).plusNanos((j9 % 86400000) * 1000000);
                case 4:
                    return plusSeconds(j9);
                case 5:
                    return plusMinutes(j9);
                case 6:
                    return plusHours(j9);
                case 7:
                    return plusDays(j9 / 256).plusHours((j9 % 256) * 12);
                default:
                    return with(this.date.plus(j9, temporalUnit), this.time);
            }
        }
        return (LocalDateTime) temporalUnit.addTo(this, j9);
    }

    /* renamed from: of */
    public static LocalDateTime m21341of(int i9, Month month, int i10, int i11, int i12, int i13, int i14) {
        return new LocalDateTime(LocalDate.m21335of(i9, month, i10), LocalTime.m21345of(i11, i12, i13, i14));
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDateTime, org.threeten.p305bp.jdk8.DefaultInterfaceTemporal, org.threeten.p305bp.temporal.Temporal
    public LocalDateTime with(TemporalAdjuster temporalAdjuster) {
        if (temporalAdjuster instanceof LocalDate) {
            return with((LocalDate) temporalAdjuster, this.time);
        }
        if (temporalAdjuster instanceof LocalTime) {
            return with(this.date, (LocalTime) temporalAdjuster);
        }
        if (temporalAdjuster instanceof LocalDateTime) {
            return (LocalDateTime) temporalAdjuster;
        }
        return (LocalDateTime) temporalAdjuster.adjustInto(this);
    }

    /* renamed from: of */
    public static LocalDateTime m21336of(int i9, int i10, int i11, int i12, int i13) {
        return new LocalDateTime(LocalDate.m21334of(i9, i10, i11), LocalTime.m21343of(i12, i13));
    }

    /* renamed from: of */
    public static LocalDateTime m21337of(int i9, int i10, int i11, int i12, int i13, int i14) {
        return new LocalDateTime(LocalDate.m21334of(i9, i10, i11), LocalTime.m21344of(i12, i13, i14));
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDateTime, org.threeten.p305bp.temporal.Temporal
    public LocalDateTime with(TemporalField temporalField, long j9) {
        if (temporalField instanceof ChronoField) {
            if (temporalField.isTimeBased()) {
                return with(this.date, this.time.with(temporalField, j9));
            }
            return with(this.date.with(temporalField, j9), this.time);
        }
        return (LocalDateTime) temporalField.adjustInto(this, j9);
    }

    /* renamed from: of */
    public static LocalDateTime m21338of(int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        return new LocalDateTime(LocalDate.m21334of(i9, i10, i11), LocalTime.m21345of(i12, i13, i14, i15));
    }

    /* renamed from: of */
    public static LocalDateTime m21342of(LocalDate localDate, LocalTime localTime) {
        Jdk8Methods.requireNonNull(localDate, "date");
        Jdk8Methods.requireNonNull(localTime, "time");
        return new LocalDateTime(localDate, localTime);
    }
}
