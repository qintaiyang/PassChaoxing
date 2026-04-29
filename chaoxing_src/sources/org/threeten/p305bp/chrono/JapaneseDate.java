package org.threeten.p305bp.chrono;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Calendar;
import org.threeten.p305bp.Clock;
import org.threeten.p305bp.DateTimeException;
import org.threeten.p305bp.LocalDate;
import org.threeten.p305bp.LocalTime;
import org.threeten.p305bp.Period;
import org.threeten.p305bp.ZoneId;
import org.threeten.p305bp.jdk8.Jdk8Methods;
import org.threeten.p305bp.temporal.ChronoField;
import org.threeten.p305bp.temporal.Temporal;
import org.threeten.p305bp.temporal.TemporalAccessor;
import org.threeten.p305bp.temporal.TemporalAdjuster;
import org.threeten.p305bp.temporal.TemporalAmount;
import org.threeten.p305bp.temporal.TemporalField;
import org.threeten.p305bp.temporal.TemporalUnit;
import org.threeten.p305bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.p305bp.temporal.ValueRange;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class JapaneseDate extends ChronoDateImpl<JapaneseDate> implements Serializable {
    static final LocalDate MIN_DATE = LocalDate.m21334of(1873, 1, 1);
    private static final long serialVersionUID = -305327627230580483L;
    private transient JapaneseEra era;
    private final LocalDate isoDate;
    private transient int yearOfEra;

    public JapaneseDate(LocalDate localDate) {
        if (localDate.isBefore(MIN_DATE)) {
            throw new DateTimeException("Minimum supported date is January 1st Meiji 6");
        }
        this.era = JapaneseEra.from(localDate);
        this.yearOfEra = localDate.getYear() - (r0.startDate().getYear() - 1);
        this.isoDate = localDate;
    }

    public static JapaneseDate now() {
        return now(Clock.systemDefaultZone());
    }

    /* renamed from: of */
    public static JapaneseDate m21372of(JapaneseEra japaneseEra, int i9, int i10, int i11) {
        Jdk8Methods.requireNonNull(japaneseEra, "era");
        if (i9 < 1) {
            throw new DateTimeException("Invalid YearOfEra: " + i9);
        }
        LocalDate localDateStartDate = japaneseEra.startDate();
        LocalDate localDateEndDate = japaneseEra.endDate();
        LocalDate localDateM21334of = LocalDate.m21334of((localDateStartDate.getYear() - 1) + i9, i10, i11);
        if (!localDateM21334of.isBefore(localDateStartDate) && !localDateM21334of.isAfter(localDateEndDate)) {
            return new JapaneseDate(japaneseEra, i9, localDateM21334of);
        }
        throw new DateTimeException("Requested date is outside bounds of era " + japaneseEra);
    }

    private JapaneseDate withYear(JapaneseEra japaneseEra, int i9) {
        return with(this.isoDate.withYear(JapaneseChronology.INSTANCE.prolepticYear(japaneseEra, i9)));
    }

    @Override // org.threeten.p305bp.chrono.ChronoDateImpl, org.threeten.p305bp.temporal.Temporal
    public /* bridge */ /* synthetic */ long until(Temporal temporal, TemporalUnit temporalUnit) {
        return super.until(temporal, temporalUnit);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.threeten.bp.chrono.JapaneseDate$1 */
    public static /* synthetic */ class C64431 {
        static final /* synthetic */ int[] $SwitchMap$org$threeten$bp$temporal$ChronoField;

        static {
            int[] iArr = new int[ChronoField.values().length];
            $SwitchMap$org$threeten$bp$temporal$ChronoField = iArr;
            try {
                iArr[ChronoField.DAY_OF_YEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.YEAR_OF_ERA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ALIGNED_WEEK_OF_MONTH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ALIGNED_WEEK_OF_YEAR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ERA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private ValueRange actualRange(int i9) {
        Calendar calendar = Calendar.getInstance(JapaneseChronology.LOCALE);
        calendar.set(0, this.era.getValue() + 2);
        calendar.set(this.yearOfEra, this.isoDate.getMonthValue() - 1, this.isoDate.getDayOfMonth());
        return ValueRange.m21379of(calendar.getActualMinimum(i9), calendar.getActualMaximum(i9));
    }

    public static JapaneseDate from(TemporalAccessor temporalAccessor) {
        return JapaneseChronology.INSTANCE.date(temporalAccessor);
    }

    private long getDayOfYear() {
        return this.yearOfEra == 1 ? (this.isoDate.getDayOfYear() - this.era.startDate().getDayOfYear()) + 1 : this.isoDate.getDayOfYear();
    }

    public static JapaneseDate now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public static JapaneseDate ofYearDay(JapaneseEra japaneseEra, int i9, int i10) {
        Jdk8Methods.requireNonNull(japaneseEra, "era");
        if (i9 < 1) {
            throw new DateTimeException("Invalid YearOfEra: " + i9);
        }
        LocalDate localDateStartDate = japaneseEra.startDate();
        LocalDate localDateEndDate = japaneseEra.endDate();
        if (i9 == 1 && (i10 = i10 + (localDateStartDate.getDayOfYear() - 1)) > localDateStartDate.lengthOfYear()) {
            throw new DateTimeException("DayOfYear exceeds maximum allowed in the first year of era " + japaneseEra);
        }
        LocalDate localDateOfYearDay = LocalDate.ofYearDay((localDateStartDate.getYear() - 1) + i9, i10);
        if (!localDateOfYearDay.isBefore(localDateStartDate) && !localDateOfYearDay.isAfter(localDateEndDate)) {
            return new JapaneseDate(japaneseEra, i9, localDateOfYearDay);
        }
        throw new DateTimeException("Requested date is outside bounds of era " + japaneseEra);
    }

    private Object writeReplace() {
        return new Ser((byte) 1, this);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JapaneseDate) {
            return this.isoDate.equals(((JapaneseDate) obj).isoDate);
        }
        return false;
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public JapaneseChronology getChronology() {
        return JapaneseChronology.INSTANCE;
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public JapaneseEra getEra() {
        return this.era;
    }

    @Override // org.threeten.p305bp.temporal.TemporalAccessor
    public long getLong(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.getFrom(this);
        }
        switch (C64431.$SwitchMap$org$threeten$bp$temporal$ChronoField[((ChronoField) temporalField).ordinal()]) {
            case 1:
                return getDayOfYear();
            case 2:
                return this.yearOfEra;
            case 3:
            case 4:
            case 5:
            case 6:
                throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
            case 7:
                return this.era.getValue();
            default:
                return this.isoDate.getLong(temporalField);
        }
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.temporal.TemporalAccessor
    public boolean isSupported(TemporalField temporalField) {
        if (temporalField == ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH || temporalField == ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR || temporalField == ChronoField.ALIGNED_WEEK_OF_MONTH || temporalField == ChronoField.ALIGNED_WEEK_OF_YEAR) {
            return false;
        }
        return super.isSupported(temporalField);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public int lengthOfMonth() {
        return this.isoDate.lengthOfMonth();
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public int lengthOfYear() {
        Calendar calendar = Calendar.getInstance(JapaneseChronology.LOCALE);
        calendar.set(0, this.era.getValue() + 2);
        calendar.set(this.yearOfEra, this.isoDate.getMonthValue() - 1, this.isoDate.getDayOfMonth());
        return calendar.getActualMaximum(6);
    }

    @Override // org.threeten.p305bp.chrono.ChronoDateImpl
    public JapaneseDate plusDays(long j9) {
        return with(this.isoDate.plusDays(j9));
    }

    @Override // org.threeten.p305bp.chrono.ChronoDateImpl
    public JapaneseDate plusMonths(long j9) {
        return with(this.isoDate.plusMonths(j9));
    }

    @Override // org.threeten.p305bp.chrono.ChronoDateImpl
    public JapaneseDate plusYears(long j9) {
        return with(this.isoDate.plusYears(j9));
    }

    @Override // org.threeten.p305bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p305bp.temporal.TemporalAccessor
    public ValueRange range(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.rangeRefinedBy(this);
        }
        if (isSupported(temporalField)) {
            ChronoField chronoField = (ChronoField) temporalField;
            int i9 = C64431.$SwitchMap$org$threeten$bp$temporal$ChronoField[chronoField.ordinal()];
            return i9 != 1 ? i9 != 2 ? getChronology().range(chronoField) : actualRange(1) : actualRange(6);
        }
        throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public long toEpochDay() {
        return this.isoDate.toEpochDay();
    }

    @Override // org.threeten.p305bp.chrono.ChronoDateImpl, org.threeten.p305bp.chrono.ChronoLocalDate
    public ChronoPeriod until(ChronoLocalDate chronoLocalDate) {
        Period periodUntil = this.isoDate.until(chronoLocalDate);
        return getChronology().period(periodUntil.getYears(), periodUntil.getMonths(), periodUntil.getDays());
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeInt(get(ChronoField.YEAR));
        dataOutput.writeByte(get(ChronoField.MONTH_OF_YEAR));
        dataOutput.writeByte(get(ChronoField.DAY_OF_MONTH));
    }

    public static JapaneseDate now(Clock clock) {
        return new JapaneseDate(LocalDate.now(clock));
    }

    public static ChronoLocalDate readExternal(DataInput dataInput) throws IOException {
        return JapaneseChronology.INSTANCE.date(dataInput.readInt(), (int) dataInput.readByte(), (int) dataInput.readByte());
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.era = JapaneseEra.from(this.isoDate);
        this.yearOfEra = this.isoDate.getYear() - (r2.startDate().getYear() - 1);
    }

    private JapaneseDate withYear(int i9) {
        return withYear(getEra(), i9);
    }

    @Override // org.threeten.p305bp.chrono.ChronoDateImpl, org.threeten.p305bp.chrono.ChronoLocalDate
    public final ChronoLocalDateTime<JapaneseDate> atTime(LocalTime localTime) {
        return super.atTime(localTime);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public int hashCode() {
        return getChronology().getId().hashCode() ^ this.isoDate.hashCode();
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.jdk8.DefaultInterfaceTemporal, org.threeten.p305bp.temporal.Temporal
    public JapaneseDate minus(TemporalAmount temporalAmount) {
        return (JapaneseDate) super.minus(temporalAmount);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.jdk8.DefaultInterfaceTemporal, org.threeten.p305bp.temporal.Temporal
    public JapaneseDate with(TemporalAdjuster temporalAdjuster) {
        return (JapaneseDate) super.with(temporalAdjuster);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.jdk8.DefaultInterfaceTemporal, org.threeten.p305bp.temporal.Temporal
    public JapaneseDate minus(long j9, TemporalUnit temporalUnit) {
        return (JapaneseDate) super.minus(j9, temporalUnit);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.jdk8.DefaultInterfaceTemporal, org.threeten.p305bp.temporal.Temporal
    public JapaneseDate plus(TemporalAmount temporalAmount) {
        return (JapaneseDate) super.plus(temporalAmount);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.temporal.Temporal
    public JapaneseDate with(TemporalField temporalField, long j9) {
        if (temporalField instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) temporalField;
            if (getLong(chronoField) == j9) {
                return this;
            }
            int[] iArr = C64431.$SwitchMap$org$threeten$bp$temporal$ChronoField;
            int i9 = iArr[chronoField.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 7) {
                int iCheckValidIntValue = getChronology().range(chronoField).checkValidIntValue(j9, chronoField);
                int i10 = iArr[chronoField.ordinal()];
                if (i10 == 1) {
                    return with(this.isoDate.plusDays(iCheckValidIntValue - getDayOfYear()));
                }
                if (i10 == 2) {
                    return withYear(iCheckValidIntValue);
                }
                if (i10 == 7) {
                    return withYear(JapaneseEra.m21373of(iCheckValidIntValue), this.yearOfEra);
                }
            }
            return with(this.isoDate.with(temporalField, j9));
        }
        return (JapaneseDate) temporalField.adjustInto(this, j9);
    }

    @Override // org.threeten.p305bp.chrono.ChronoDateImpl, org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.temporal.Temporal
    public JapaneseDate plus(long j9, TemporalUnit temporalUnit) {
        return (JapaneseDate) super.plus(j9, temporalUnit);
    }

    public JapaneseDate(JapaneseEra japaneseEra, int i9, LocalDate localDate) {
        if (!localDate.isBefore(MIN_DATE)) {
            this.era = japaneseEra;
            this.yearOfEra = i9;
            this.isoDate = localDate;
            return;
        }
        throw new DateTimeException("Minimum supported date is January 1st Meiji 6");
    }

    /* renamed from: of */
    public static JapaneseDate m21371of(int i9, int i10, int i11) {
        return new JapaneseDate(LocalDate.m21334of(i9, i10, i11));
    }

    private JapaneseDate with(LocalDate localDate) {
        return localDate.equals(this.isoDate) ? this : new JapaneseDate(localDate);
    }
}
