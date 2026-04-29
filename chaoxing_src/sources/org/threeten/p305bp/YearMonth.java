package org.threeten.p305bp;

import com.alibaba.fastjson2.InterfaceC3351j;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import org.threeten.p305bp.chrono.Chronology;
import org.threeten.p305bp.chrono.IsoChronology;
import org.threeten.p305bp.format.DateTimeFormatter;
import org.threeten.p305bp.format.DateTimeFormatterBuilder;
import org.threeten.p305bp.format.SignStyle;
import org.threeten.p305bp.jdk8.DefaultInterfaceTemporalAccessor;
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
public final class YearMonth extends DefaultInterfaceTemporalAccessor implements Temporal, TemporalAdjuster, Comparable<YearMonth>, Serializable {
    public static final TemporalQuery<YearMonth> FROM = new TemporalQuery<YearMonth>() { // from class: org.threeten.bp.YearMonth.1
        @Override // org.threeten.p305bp.temporal.TemporalQuery
        public YearMonth queryFrom(TemporalAccessor temporalAccessor) {
            return YearMonth.from(temporalAccessor);
        }
    };
    private static final DateTimeFormatter PARSER = new DateTimeFormatterBuilder().appendValue(ChronoField.YEAR, 4, 10, SignStyle.EXCEEDS_PAD).appendLiteral('-').appendValue(ChronoField.MONTH_OF_YEAR, 2).toFormatter();
    private static final long serialVersionUID = 4183400860270640070L;
    private final int month;
    private final int year;

    public static YearMonth now() {
        return now(Clock.systemDefaultZone());
    }

    /* renamed from: of */
    public static YearMonth m21357of(int i9, Month month) {
        Jdk8Methods.requireNonNull(month, "month");
        return m21356of(i9, month.getValue());
    }

    public static YearMonth parse(CharSequence charSequence) {
        return parse(charSequence, PARSER);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof YearMonth) {
            YearMonth yearMonth = (YearMonth) obj;
            if (this.year == yearMonth.year && this.month == yearMonth.month) {
                return true;
            }
        }
        return false;
    }

    @Override // org.threeten.p305bp.temporal.TemporalAccessor
    public boolean isSupported(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField == ChronoField.YEAR || temporalField == ChronoField.MONTH_OF_YEAR || temporalField == ChronoField.PROLEPTIC_MONTH || temporalField == ChronoField.YEAR_OF_ERA || temporalField == ChronoField.ERA : temporalField != null && temporalField.isSupportedBy(this);
    }

    public boolean isValidDay(int i9) {
        return i9 >= 1 && i9 <= lengthOfMonth();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.threeten.bp.YearMonth$2 */
    public static /* synthetic */ class C64262 {
        static final /* synthetic */ int[] $SwitchMap$org$threeten$bp$temporal$ChronoField;
        static final /* synthetic */ int[] $SwitchMap$org$threeten$bp$temporal$ChronoUnit;

        static {
            int[] iArr = new int[ChronoUnit.values().length];
            $SwitchMap$org$threeten$bp$temporal$ChronoUnit = iArr;
            try {
                iArr[ChronoUnit.MONTHS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.YEARS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.DECADES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.CENTURIES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.MILLENNIA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.ERAS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[ChronoField.values().length];
            $SwitchMap$org$threeten$bp$temporal$ChronoField = iArr2;
            try {
                iArr2[ChronoField.MONTH_OF_YEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.PROLEPTIC_MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.YEAR_OF_ERA.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.YEAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ERA.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public static YearMonth from(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof YearMonth) {
            return (YearMonth) temporalAccessor;
        }
        try {
            if (!IsoChronology.INSTANCE.equals(Chronology.from(temporalAccessor))) {
                temporalAccessor = LocalDate.from(temporalAccessor);
            }
            return m21356of(temporalAccessor.get(ChronoField.YEAR), temporalAccessor.get(ChronoField.MONTH_OF_YEAR));
        } catch (DateTimeException unused) {
            throw new DateTimeException("Unable to obtain YearMonth from TemporalAccessor: " + temporalAccessor + ", type " + temporalAccessor.getClass().getName());
        }
    }

    private long getProlepticMonth() {
        return (this.year * 12) + (this.month - 1);
    }

    public static YearMonth now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public static YearMonth parse(CharSequence charSequence, DateTimeFormatter dateTimeFormatter) {
        Jdk8Methods.requireNonNull(dateTimeFormatter, "formatter");
        return (YearMonth) dateTimeFormatter.parse(charSequence, FROM);
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new Ser(InterfaceC3351j.a.f6107h0, this);
    }

    public LocalDate atDay(int i9) {
        return LocalDate.m21334of(this.year, this.month, i9);
    }

    public LocalDate atEndOfMonth() {
        return LocalDate.m21334of(this.year, this.month, lengthOfMonth());
    }

    @Override // java.lang.Comparable
    public int compareTo(YearMonth yearMonth) {
        int i9 = this.year - yearMonth.year;
        return i9 == 0 ? this.month - yearMonth.month : i9;
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Jdk8Methods.requireNonNull(dateTimeFormatter, "formatter");
        return dateTimeFormatter.format(this);
    }

    @Override // org.threeten.p305bp.temporal.TemporalAccessor
    public long getLong(TemporalField temporalField) {
        int i9;
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.getFrom(this);
        }
        int i10 = C64262.$SwitchMap$org$threeten$bp$temporal$ChronoField[((ChronoField) temporalField).ordinal()];
        if (i10 == 1) {
            i9 = this.month;
        } else {
            if (i10 == 2) {
                return getProlepticMonth();
            }
            if (i10 == 3) {
                int i11 = this.year;
                if (i11 < 1) {
                    i11 = 1 - i11;
                }
                return i11;
            }
            if (i10 != 4) {
                if (i10 == 5) {
                    return this.year < 1 ? 0 : 1;
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
            }
            i9 = this.year;
        }
        return i9;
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

    public int hashCode() {
        return this.year ^ (this.month << 27);
    }

    public boolean isLeapYear() {
        return IsoChronology.INSTANCE.isLeapYear(this.year);
    }

    public YearMonth minusMonths(long j9) {
        return j9 == Long.MIN_VALUE ? plusMonths(Long.MAX_VALUE).plusMonths(1L) : plusMonths(-j9);
    }

    public YearMonth minusYears(long j9) {
        return j9 == Long.MIN_VALUE ? plusYears(Long.MAX_VALUE).plusYears(1L) : plusYears(-j9);
    }

    public YearMonth plusMonths(long j9) {
        if (j9 == 0) {
            return this;
        }
        long j10 = (this.year * 12) + (this.month - 1) + j9;
        return with(ChronoField.YEAR.checkValidIntValue(Jdk8Methods.floorDiv(j10, 12L)), Jdk8Methods.floorMod(j10, 12) + 1);
    }

    public YearMonth plusYears(long j9) {
        return j9 == 0 ? this : with(ChronoField.YEAR.checkValidIntValue(this.year + j9), this.month);
    }

    @Override // org.threeten.p305bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p305bp.temporal.TemporalAccessor
    public ValueRange range(TemporalField temporalField) {
        if (temporalField == ChronoField.YEAR_OF_ERA) {
            return ValueRange.m21379of(1L, getYear() <= 0 ? 1000000000L : 999999999L);
        }
        return super.range(temporalField);
    }

    public String toString() {
        int iAbs = Math.abs(this.year);
        StringBuilder sb = new StringBuilder(9);
        if (iAbs < 1000) {
            int i9 = this.year;
            if (i9 < 0) {
                sb.append(i9 - 10000);
                sb.deleteCharAt(1);
            } else {
                sb.append(i9 + 10000);
                sb.deleteCharAt(0);
            }
        } else {
            sb.append(this.year);
        }
        sb.append(this.month < 10 ? "-0" : "-");
        sb.append(this.month);
        return sb.toString();
    }

    public YearMonth withMonth(int i9) {
        ChronoField.MONTH_OF_YEAR.checkValidValue(i9);
        return with(this.year, i9);
    }

    public YearMonth withYear(int i9) {
        ChronoField.YEAR.checkValidValue(i9);
        return with(i9, this.month);
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeInt(this.year);
        dataOutput.writeByte(this.month);
    }

    private YearMonth(int i9, int i10) {
        this.year = i9;
        this.month = i10;
    }

    public static YearMonth now(Clock clock) {
        LocalDate localDateNow = LocalDate.now(clock);
        return m21357of(localDateNow.getYear(), localDateNow.getMonth());
    }

    /* renamed from: of */
    public static YearMonth m21356of(int i9, int i10) {
        ChronoField.YEAR.checkValidValue(i9);
        ChronoField.MONTH_OF_YEAR.checkValidValue(i10);
        return new YearMonth(i9, i10);
    }

    public static YearMonth readExternal(DataInput dataInput) throws IOException {
        return m21356of(dataInput.readInt(), dataInput.readByte());
    }

    private YearMonth with(int i9, int i10) {
        return (this.year == i9 && this.month == i10) ? this : new YearMonth(i9, i10);
    }

    @Override // org.threeten.p305bp.temporal.TemporalAdjuster
    public Temporal adjustInto(Temporal temporal) {
        if (Chronology.from(temporal).equals(IsoChronology.INSTANCE)) {
            return temporal.with(ChronoField.PROLEPTIC_MONTH, getProlepticMonth());
        }
        throw new DateTimeException("Adjustment only supported on ISO date-time");
    }

    @Override // org.threeten.p305bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p305bp.temporal.TemporalAccessor
    public int get(TemporalField temporalField) {
        return range(temporalField).checkValidIntValue(getLong(temporalField), temporalField);
    }

    public boolean isAfter(YearMonth yearMonth) {
        if (compareTo(yearMonth) > 0) {
            return true;
        }
        return false;
    }

    public boolean isBefore(YearMonth yearMonth) {
        if (compareTo(yearMonth) < 0) {
            return true;
        }
        return false;
    }

    public int lengthOfMonth() {
        return getMonth().length(isLeapYear());
    }

    public int lengthOfYear() {
        if (isLeapYear()) {
            return 366;
        }
        return 365;
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public YearMonth minus(TemporalAmount temporalAmount) {
        return (YearMonth) temporalAmount.subtractFrom(this);
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public YearMonth plus(TemporalAmount temporalAmount) {
        return (YearMonth) temporalAmount.addTo(this);
    }

    @Override // org.threeten.p305bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p305bp.temporal.TemporalAccessor
    public <R> R query(TemporalQuery<R> temporalQuery) {
        if (temporalQuery == TemporalQueries.chronology()) {
            return (R) IsoChronology.INSTANCE;
        }
        if (temporalQuery == TemporalQueries.precision()) {
            return (R) ChronoUnit.MONTHS;
        }
        if (temporalQuery != TemporalQueries.localDate() && temporalQuery != TemporalQueries.localTime() && temporalQuery != TemporalQueries.zone() && temporalQuery != TemporalQueries.zoneId() && temporalQuery != TemporalQueries.offset()) {
            return (R) super.query(temporalQuery);
        }
        return null;
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public long until(Temporal temporal, TemporalUnit temporalUnit) {
        YearMonth yearMonthFrom = from(temporal);
        if (temporalUnit instanceof ChronoUnit) {
            long prolepticMonth = yearMonthFrom.getProlepticMonth() - getProlepticMonth();
            switch (C64262.$SwitchMap$org$threeten$bp$temporal$ChronoUnit[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return prolepticMonth;
                case 2:
                    return prolepticMonth / 12;
                case 3:
                    return prolepticMonth / 120;
                case 4:
                    return prolepticMonth / 1200;
                case 5:
                    return prolepticMonth / 12000;
                case 6:
                    ChronoField chronoField = ChronoField.ERA;
                    return yearMonthFrom.getLong(chronoField) - getLong(chronoField);
                default:
                    throw new UnsupportedTemporalTypeException("Unsupported unit: " + temporalUnit);
            }
        }
        return temporalUnit.between(this, yearMonthFrom);
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public boolean isSupported(TemporalUnit temporalUnit) {
        return temporalUnit instanceof ChronoUnit ? temporalUnit == ChronoUnit.MONTHS || temporalUnit == ChronoUnit.YEARS || temporalUnit == ChronoUnit.DECADES || temporalUnit == ChronoUnit.CENTURIES || temporalUnit == ChronoUnit.MILLENNIA || temporalUnit == ChronoUnit.ERAS : temporalUnit != null && temporalUnit.isSupportedBy(this);
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public YearMonth minus(long j9, TemporalUnit temporalUnit) {
        return j9 == Long.MIN_VALUE ? plus(Long.MAX_VALUE, temporalUnit).plus(1L, temporalUnit) : plus(-j9, temporalUnit);
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public YearMonth plus(long j9, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            switch (C64262.$SwitchMap$org$threeten$bp$temporal$ChronoUnit[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return plusMonths(j9);
                case 2:
                    return plusYears(j9);
                case 3:
                    return plusYears(Jdk8Methods.safeMultiply(j9, 10));
                case 4:
                    return plusYears(Jdk8Methods.safeMultiply(j9, 100));
                case 5:
                    return plusYears(Jdk8Methods.safeMultiply(j9, 1000));
                case 6:
                    ChronoField chronoField = ChronoField.ERA;
                    return with((TemporalField) chronoField, Jdk8Methods.safeAdd(getLong(chronoField), j9));
                default:
                    throw new UnsupportedTemporalTypeException("Unsupported unit: " + temporalUnit);
            }
        }
        return (YearMonth) temporalUnit.addTo(this, j9);
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public YearMonth with(TemporalAdjuster temporalAdjuster) {
        return (YearMonth) temporalAdjuster.adjustInto(this);
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public YearMonth with(TemporalField temporalField, long j9) {
        if (temporalField instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) temporalField;
            chronoField.checkValidValue(j9);
            int i9 = C64262.$SwitchMap$org$threeten$bp$temporal$ChronoField[chronoField.ordinal()];
            if (i9 == 1) {
                return withMonth((int) j9);
            }
            if (i9 == 2) {
                return plusMonths(j9 - getLong(ChronoField.PROLEPTIC_MONTH));
            }
            if (i9 == 3) {
                if (this.year < 1) {
                    j9 = 1 - j9;
                }
                return withYear((int) j9);
            }
            if (i9 == 4) {
                return withYear((int) j9);
            }
            if (i9 == 5) {
                return getLong(ChronoField.ERA) == j9 ? this : withYear(1 - this.year);
            }
            throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }
        return (YearMonth) temporalField.adjustInto(this, j9);
    }
}
