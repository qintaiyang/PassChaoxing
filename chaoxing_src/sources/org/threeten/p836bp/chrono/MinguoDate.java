package org.threeten.p836bp.chrono;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.Serializable;
import org.threeten.p836bp.Clock;
import org.threeten.p836bp.LocalDate;
import org.threeten.p836bp.LocalTime;
import org.threeten.p836bp.Period;
import org.threeten.p836bp.ZoneId;
import org.threeten.p836bp.jdk8.Jdk8Methods;
import org.threeten.p836bp.temporal.ChronoField;
import org.threeten.p836bp.temporal.Temporal;
import org.threeten.p836bp.temporal.TemporalAccessor;
import org.threeten.p836bp.temporal.TemporalAdjuster;
import org.threeten.p836bp.temporal.TemporalAmount;
import org.threeten.p836bp.temporal.TemporalField;
import org.threeten.p836bp.temporal.TemporalUnit;
import org.threeten.p836bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.p836bp.temporal.ValueRange;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class MinguoDate extends ChronoDateImpl<MinguoDate> implements Serializable {
    private static final long serialVersionUID = 1300372329181994526L;
    private final LocalDate isoDate;

    public static MinguoDate now() {
        return now(Clock.systemDefaultZone());
    }

    @Override // org.threeten.p836bp.chrono.ChronoDateImpl, org.threeten.p836bp.temporal.Temporal
    public /* bridge */ /* synthetic */ long until(Temporal temporal, TemporalUnit temporalUnit) {
        return super.until(temporal, temporalUnit);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.threeten.bp.chrono.MinguoDate$1 */
    public static /* synthetic */ class C386971 {
        static final /* synthetic */ int[] $SwitchMap$org$threeten$bp$temporal$ChronoField;

        static {
            int[] iArr = new int[ChronoField.values().length];
            $SwitchMap$org$threeten$bp$temporal$ChronoField = iArr;
            try {
                iArr[ChronoField.DAY_OF_MONTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.DAY_OF_YEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ALIGNED_WEEK_OF_MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.YEAR_OF_ERA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.PROLEPTIC_MONTH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.YEAR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.ERA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static MinguoDate from(TemporalAccessor temporalAccessor) {
        return MinguoChronology.INSTANCE.date(temporalAccessor);
    }

    private int getProlepticYear() {
        return this.isoDate.getYear() - 1911;
    }

    public static MinguoDate now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    /* renamed from: of */
    public static MinguoDate m158362of(int i11, int i12, int i13) {
        return MinguoChronology.INSTANCE.date(i11, i12, i13);
    }

    private Object writeReplace() {
        return new Ser((byte) 5, this);
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDate
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MinguoDate) {
            return this.isoDate.equals(((MinguoDate) obj).isoDate);
        }
        return false;
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDate
    public MinguoChronology getChronology() {
        return MinguoChronology.INSTANCE;
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDate
    public MinguoEra getEra() {
        return (MinguoEra) super.getEra();
    }

    @Override // org.threeten.p836bp.temporal.TemporalAccessor
    public long getLong(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.getFrom(this);
        }
        int i11 = C386971.$SwitchMap$org$threeten$bp$temporal$ChronoField[((ChronoField) temporalField).ordinal()];
        if (i11 == 4) {
            int prolepticYear = getProlepticYear();
            if (prolepticYear < 1) {
                prolepticYear = 1 - prolepticYear;
            }
            return prolepticYear;
        }
        if (i11 == 5) {
            return getProlepticMonth();
        }
        if (i11 == 6) {
            return getProlepticYear();
        }
        if (i11 != 7) {
            return this.isoDate.getLong(temporalField);
        }
        return getProlepticYear() < 1 ? 0 : 1;
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDate
    public int lengthOfMonth() {
        return this.isoDate.lengthOfMonth();
    }

    @Override // org.threeten.p836bp.chrono.ChronoDateImpl
    public MinguoDate plusDays(long j11) {
        return with(this.isoDate.plusDays(j11));
    }

    @Override // org.threeten.p836bp.chrono.ChronoDateImpl
    public MinguoDate plusMonths(long j11) {
        return with(this.isoDate.plusMonths(j11));
    }

    @Override // org.threeten.p836bp.chrono.ChronoDateImpl
    public MinguoDate plusYears(long j11) {
        return with(this.isoDate.plusYears(j11));
    }

    @Override // org.threeten.p836bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p836bp.temporal.TemporalAccessor
    public ValueRange range(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.rangeRefinedBy(this);
        }
        if (!isSupported(temporalField)) {
            throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        int i11 = C386971.$SwitchMap$org$threeten$bp$temporal$ChronoField[chronoField.ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            return this.isoDate.range(temporalField);
        }
        if (i11 != 4) {
            return getChronology().range(chronoField);
        }
        ValueRange valueRangeRange = ChronoField.YEAR.range();
        return ValueRange.m158367of(1L, getProlepticYear() <= 0 ? (-valueRangeRange.getMinimum()) + 1912 : valueRangeRange.getMaximum() - 1911);
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDate
    public long toEpochDay() {
        return this.isoDate.toEpochDay();
    }

    @Override // org.threeten.p836bp.chrono.ChronoDateImpl, org.threeten.p836bp.chrono.ChronoLocalDate
    public ChronoPeriod until(ChronoLocalDate chronoLocalDate) {
        Period periodUntil = this.isoDate.until(chronoLocalDate);
        return getChronology().period(periodUntil.getYears(), periodUntil.getMonths(), periodUntil.getDays());
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeInt(get(ChronoField.YEAR));
        dataOutput.writeByte(get(ChronoField.MONTH_OF_YEAR));
        dataOutput.writeByte(get(ChronoField.DAY_OF_MONTH));
    }

    public MinguoDate(LocalDate localDate) {
        Jdk8Methods.requireNonNull(localDate, "date");
        this.isoDate = localDate;
    }

    private long getProlepticMonth() {
        return ((getProlepticYear() * 12) + this.isoDate.getMonthValue()) - 1;
    }

    public static MinguoDate now(Clock clock) {
        return new MinguoDate(LocalDate.now(clock));
    }

    public static ChronoLocalDate readExternal(DataInput dataInput) throws IOException {
        return MinguoChronology.INSTANCE.date(dataInput.readInt(), (int) dataInput.readByte(), (int) dataInput.readByte());
    }

    @Override // org.threeten.p836bp.chrono.ChronoDateImpl, org.threeten.p836bp.chrono.ChronoLocalDate
    public final ChronoLocalDateTime<MinguoDate> atTime(LocalTime localTime) {
        return super.atTime(localTime);
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDate
    public int hashCode() {
        return getChronology().getId().hashCode() ^ this.isoDate.hashCode();
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDate, org.threeten.p836bp.jdk8.DefaultInterfaceTemporal, org.threeten.p836bp.temporal.Temporal
    public MinguoDate minus(TemporalAmount temporalAmount) {
        return (MinguoDate) super.minus(temporalAmount);
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDate, org.threeten.p836bp.jdk8.DefaultInterfaceTemporal, org.threeten.p836bp.temporal.Temporal
    public MinguoDate with(TemporalAdjuster temporalAdjuster) {
        return (MinguoDate) super.with(temporalAdjuster);
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDate, org.threeten.p836bp.jdk8.DefaultInterfaceTemporal, org.threeten.p836bp.temporal.Temporal
    public MinguoDate minus(long j11, TemporalUnit temporalUnit) {
        return (MinguoDate) super.minus(j11, temporalUnit);
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDate, org.threeten.p836bp.jdk8.DefaultInterfaceTemporal, org.threeten.p836bp.temporal.Temporal
    public MinguoDate plus(TemporalAmount temporalAmount) {
        return (MinguoDate) super.plus(temporalAmount);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    @Override // org.threeten.p836bp.chrono.ChronoLocalDate, org.threeten.p836bp.temporal.Temporal
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MinguoDate with(TemporalField temporalField, long j11) {
        if (temporalField instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) temporalField;
            if (getLong(chronoField) == j11) {
                return this;
            }
            int[] iArr = C386971.$SwitchMap$org$threeten$bp$temporal$ChronoField;
            int i11 = iArr[chronoField.ordinal()];
            if (i11 == 4) {
                int iCheckValidIntValue = getChronology().range(chronoField).checkValidIntValue(j11, chronoField);
                int i12 = iArr[chronoField.ordinal()];
                if (i12 == 4) {
                    return with(this.isoDate.withYear(getProlepticYear() >= 1 ? iCheckValidIntValue + 1911 : 1912 - iCheckValidIntValue));
                }
                if (i12 == 6) {
                    return with(this.isoDate.withYear(iCheckValidIntValue + 1911));
                }
                if (i12 == 7) {
                    return with(this.isoDate.withYear(1912 - getProlepticYear()));
                }
            } else {
                if (i11 == 5) {
                    getChronology().range(chronoField).checkValidValue(j11, chronoField);
                    return plusMonths(j11 - getProlepticMonth());
                }
                if (i11 == 6 || i11 == 7) {
                }
            }
            return with(this.isoDate.with(temporalField, j11));
        }
        return (MinguoDate) temporalField.adjustInto(this, j11);
    }

    @Override // org.threeten.p836bp.chrono.ChronoDateImpl, org.threeten.p836bp.chrono.ChronoLocalDate, org.threeten.p836bp.temporal.Temporal
    public MinguoDate plus(long j11, TemporalUnit temporalUnit) {
        return (MinguoDate) super.plus(j11, temporalUnit);
    }

    private MinguoDate with(LocalDate localDate) {
        return localDate.equals(this.isoDate) ? this : new MinguoDate(localDate);
    }
}
