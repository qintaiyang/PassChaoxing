package org.threeten.p305bp.chrono;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.Serializable;
import org.threeten.p305bp.Clock;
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
public final class ThaiBuddhistDate extends ChronoDateImpl<ThaiBuddhistDate> implements Serializable {
    private static final long serialVersionUID = -8722293800195731463L;
    private final LocalDate isoDate;

    public static ThaiBuddhistDate now() {
        return now(Clock.systemDefaultZone());
    }

    @Override // org.threeten.p305bp.chrono.ChronoDateImpl, org.threeten.p305bp.temporal.Temporal
    public /* bridge */ /* synthetic */ long until(Temporal temporal, TemporalUnit temporalUnit) {
        return super.until(temporal, temporalUnit);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.threeten.bp.chrono.ThaiBuddhistDate$1 */
    public static /* synthetic */ class C64471 {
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

    public static ThaiBuddhistDate from(TemporalAccessor temporalAccessor) {
        return ThaiBuddhistChronology.INSTANCE.date(temporalAccessor);
    }

    private int getProlepticYear() {
        return this.isoDate.getYear() + 543;
    }

    public static ThaiBuddhistDate now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    /* renamed from: of */
    public static ThaiBuddhistDate m21376of(int i9, int i10, int i11) {
        return ThaiBuddhistChronology.INSTANCE.date(i9, i10, i11);
    }

    private Object writeReplace() {
        return new Ser((byte) 7, this);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ThaiBuddhistDate) {
            return this.isoDate.equals(((ThaiBuddhistDate) obj).isoDate);
        }
        return false;
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public ThaiBuddhistChronology getChronology() {
        return ThaiBuddhistChronology.INSTANCE;
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public ThaiBuddhistEra getEra() {
        return (ThaiBuddhistEra) super.getEra();
    }

    @Override // org.threeten.p305bp.temporal.TemporalAccessor
    public long getLong(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.getFrom(this);
        }
        int i9 = C64471.$SwitchMap$org$threeten$bp$temporal$ChronoField[((ChronoField) temporalField).ordinal()];
        if (i9 == 4) {
            int prolepticYear = getProlepticYear();
            if (prolepticYear < 1) {
                prolepticYear = 1 - prolepticYear;
            }
            return prolepticYear;
        }
        if (i9 == 5) {
            return getProlepticMonth();
        }
        if (i9 == 6) {
            return getProlepticYear();
        }
        if (i9 != 7) {
            return this.isoDate.getLong(temporalField);
        }
        return getProlepticYear() < 1 ? 0 : 1;
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public int lengthOfMonth() {
        return this.isoDate.lengthOfMonth();
    }

    @Override // org.threeten.p305bp.chrono.ChronoDateImpl
    public ThaiBuddhistDate plusDays(long j9) {
        return with(this.isoDate.plusDays(j9));
    }

    @Override // org.threeten.p305bp.chrono.ChronoDateImpl
    public ThaiBuddhistDate plusMonths(long j9) {
        return with(this.isoDate.plusMonths(j9));
    }

    @Override // org.threeten.p305bp.chrono.ChronoDateImpl
    public ThaiBuddhistDate plusYears(long j9) {
        return with(this.isoDate.plusYears(j9));
    }

    @Override // org.threeten.p305bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p305bp.temporal.TemporalAccessor
    public ValueRange range(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.rangeRefinedBy(this);
        }
        if (!isSupported(temporalField)) {
            throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        int i9 = C64471.$SwitchMap$org$threeten$bp$temporal$ChronoField[chronoField.ordinal()];
        if (i9 == 1 || i9 == 2 || i9 == 3) {
            return this.isoDate.range(temporalField);
        }
        if (i9 != 4) {
            return getChronology().range(chronoField);
        }
        ValueRange valueRangeRange = ChronoField.YEAR.range();
        return ValueRange.m21379of(1L, getProlepticYear() <= 0 ? (-(valueRangeRange.getMinimum() + 543)) + 1 : 543 + valueRangeRange.getMaximum());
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

    public ThaiBuddhistDate(LocalDate localDate) {
        Jdk8Methods.requireNonNull(localDate, "date");
        this.isoDate = localDate;
    }

    private long getProlepticMonth() {
        return ((getProlepticYear() * 12) + this.isoDate.getMonthValue()) - 1;
    }

    public static ThaiBuddhistDate now(Clock clock) {
        return new ThaiBuddhistDate(LocalDate.now(clock));
    }

    public static ChronoLocalDate readExternal(DataInput dataInput) throws IOException {
        return ThaiBuddhistChronology.INSTANCE.date(dataInput.readInt(), (int) dataInput.readByte(), (int) dataInput.readByte());
    }

    @Override // org.threeten.p305bp.chrono.ChronoDateImpl, org.threeten.p305bp.chrono.ChronoLocalDate
    public final ChronoLocalDateTime<ThaiBuddhistDate> atTime(LocalTime localTime) {
        return super.atTime(localTime);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate
    public int hashCode() {
        return getChronology().getId().hashCode() ^ this.isoDate.hashCode();
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.jdk8.DefaultInterfaceTemporal, org.threeten.p305bp.temporal.Temporal
    public ThaiBuddhistDate minus(TemporalAmount temporalAmount) {
        return (ThaiBuddhistDate) super.minus(temporalAmount);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.jdk8.DefaultInterfaceTemporal, org.threeten.p305bp.temporal.Temporal
    public ThaiBuddhistDate with(TemporalAdjuster temporalAdjuster) {
        return (ThaiBuddhistDate) super.with(temporalAdjuster);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.jdk8.DefaultInterfaceTemporal, org.threeten.p305bp.temporal.Temporal
    public ThaiBuddhistDate minus(long j9, TemporalUnit temporalUnit) {
        return (ThaiBuddhistDate) super.minus(j9, temporalUnit);
    }

    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.jdk8.DefaultInterfaceTemporal, org.threeten.p305bp.temporal.Temporal
    public ThaiBuddhistDate plus(TemporalAmount temporalAmount) {
        return (ThaiBuddhistDate) super.plus(temporalAmount);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    @Override // org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.temporal.Temporal
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ThaiBuddhistDate with(TemporalField temporalField, long j9) {
        if (temporalField instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) temporalField;
            if (getLong(chronoField) == j9) {
                return this;
            }
            int[] iArr = C64471.$SwitchMap$org$threeten$bp$temporal$ChronoField;
            int i9 = iArr[chronoField.ordinal()];
            if (i9 == 4) {
                int iCheckValidIntValue = getChronology().range(chronoField).checkValidIntValue(j9, chronoField);
                int i10 = iArr[chronoField.ordinal()];
                if (i10 == 4) {
                    LocalDate localDate = this.isoDate;
                    if (getProlepticYear() < 1) {
                        iCheckValidIntValue = 1 - iCheckValidIntValue;
                    }
                    return with(localDate.withYear(iCheckValidIntValue - 543));
                }
                if (i10 == 6) {
                    return with(this.isoDate.withYear(iCheckValidIntValue - 543));
                }
                if (i10 == 7) {
                    return with(this.isoDate.withYear((-542) - getProlepticYear()));
                }
            } else {
                if (i9 == 5) {
                    getChronology().range(chronoField).checkValidValue(j9, chronoField);
                    return plusMonths(j9 - getProlepticMonth());
                }
                if (i9 == 6 || i9 == 7) {
                }
            }
            return with(this.isoDate.with(temporalField, j9));
        }
        return (ThaiBuddhistDate) temporalField.adjustInto(this, j9);
    }

    @Override // org.threeten.p305bp.chrono.ChronoDateImpl, org.threeten.p305bp.chrono.ChronoLocalDate, org.threeten.p305bp.temporal.Temporal
    public ThaiBuddhistDate plus(long j9, TemporalUnit temporalUnit) {
        return (ThaiBuddhistDate) super.plus(j9, temporalUnit);
    }

    private ThaiBuddhistDate with(LocalDate localDate) {
        return localDate.equals(this.isoDate) ? this : new ThaiBuddhistDate(localDate);
    }
}
