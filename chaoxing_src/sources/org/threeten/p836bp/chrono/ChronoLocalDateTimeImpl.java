package org.threeten.p836bp.chrono;

import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;
import org.threeten.p836bp.LocalTime;
import org.threeten.p836bp.ZoneId;
import org.threeten.p836bp.chrono.ChronoLocalDate;
import org.threeten.p836bp.jdk8.Jdk8Methods;
import org.threeten.p836bp.temporal.ChronoField;
import org.threeten.p836bp.temporal.ChronoUnit;
import org.threeten.p836bp.temporal.Temporal;
import org.threeten.p836bp.temporal.TemporalAdjuster;
import org.threeten.p836bp.temporal.TemporalField;
import org.threeten.p836bp.temporal.TemporalUnit;
import org.threeten.p836bp.temporal.ValueRange;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
final class ChronoLocalDateTimeImpl<D extends ChronoLocalDate> extends ChronoLocalDateTime<D> implements Temporal, TemporalAdjuster, Serializable {
    private static final int HOURS_PER_DAY = 24;
    private static final long MICROS_PER_DAY = 86400000000L;
    private static final long MILLIS_PER_DAY = 86400000;
    private static final int MINUTES_PER_DAY = 1440;
    private static final int MINUTES_PER_HOUR = 60;
    private static final long NANOS_PER_DAY = 86400000000000L;
    private static final long NANOS_PER_HOUR = 3600000000000L;
    private static final long NANOS_PER_MINUTE = 60000000000L;
    private static final long NANOS_PER_SECOND = 1000000000;
    private static final int SECONDS_PER_DAY = 86400;
    private static final int SECONDS_PER_HOUR = 3600;
    private static final int SECONDS_PER_MINUTE = 60;
    private static final long serialVersionUID = 4556003607393004514L;
    private final D date;
    private final LocalTime time;

    @Override // org.threeten.p836bp.chrono.ChronoLocalDateTime
    public ChronoZonedDateTime<D> atZone(ZoneId zoneId) {
        return ChronoZonedDateTimeImpl.ofBest(this, zoneId, null);
    }

    @Override // org.threeten.p836bp.temporal.TemporalAccessor
    public boolean isSupported(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField.isDateBased() || temporalField.isTimeBased() : temporalField != null && temporalField.isSupportedBy(this);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.threeten.bp.chrono.ChronoLocalDateTimeImpl$1 */
    public static /* synthetic */ class C386871 {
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

    /* renamed from: of */
    public static <R extends ChronoLocalDate> ChronoLocalDateTimeImpl<R> m158352of(R r11, LocalTime localTime) {
        return new ChronoLocalDateTimeImpl<>(r11, localTime);
    }

    private ChronoLocalDateTimeImpl<D> plusDays(long j11) {
        return with(this.date.plus(j11, ChronoUnit.DAYS), this.time);
    }

    private ChronoLocalDateTimeImpl<D> plusHours(long j11) {
        return plusWithOverflow(this.date, j11, 0L, 0L, 0L);
    }

    private ChronoLocalDateTimeImpl<D> plusMinutes(long j11) {
        return plusWithOverflow(this.date, 0L, j11, 0L, 0L);
    }

    private ChronoLocalDateTimeImpl<D> plusNanos(long j11) {
        return plusWithOverflow(this.date, 0L, 0L, 0L, j11);
    }

    private ChronoLocalDateTimeImpl<D> plusWithOverflow(D d11, long j11, long j12, long j13, long j14) {
        if ((j11 | j12 | j13 | j14) == 0) {
            return with(d11, this.time);
        }
        long j15 = (j14 / NANOS_PER_DAY) + (j13 / 86400) + (j12 / 1440) + (j11 / 24);
        long j16 = (j14 % NANOS_PER_DAY) + ((j13 % 86400) * 1000000000) + ((j12 % 1440) * NANOS_PER_MINUTE) + ((j11 % 24) * NANOS_PER_HOUR);
        long nanoOfDay = this.time.toNanoOfDay();
        long j17 = j16 + nanoOfDay;
        long jFloorDiv = j15 + Jdk8Methods.floorDiv(j17, NANOS_PER_DAY);
        long jFloorMod = Jdk8Methods.floorMod(j17, NANOS_PER_DAY);
        return with(d11.plus(jFloorDiv, ChronoUnit.DAYS), jFloorMod == nanoOfDay ? this.time : LocalTime.ofNanoOfDay(jFloorMod));
    }

    private Object writeReplace() {
        return new Ser((byte) 12, this);
    }

    @Override // org.threeten.p836bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p836bp.temporal.TemporalAccessor
    public int get(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField.isTimeBased() ? this.time.get(temporalField) : this.date.get(temporalField) : range(temporalField).checkValidIntValue(getLong(temporalField), temporalField);
    }

    @Override // org.threeten.p836bp.temporal.TemporalAccessor
    public long getLong(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField.isTimeBased() ? this.time.getLong(temporalField) : this.date.getLong(temporalField) : temporalField.getFrom(this);
    }

    public ChronoLocalDateTimeImpl<D> plusSeconds(long j11) {
        return plusWithOverflow(this.date, 0L, 0L, j11, 0L);
    }

    @Override // org.threeten.p836bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p836bp.temporal.TemporalAccessor
    public ValueRange range(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField.isTimeBased() ? this.time.range(temporalField) : this.date.range(temporalField) : temporalField.rangeRefinedBy(this);
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDateTime
    public D toLocalDate() {
        return this.date;
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDateTime
    public LocalTime toLocalTime() {
        return this.time;
    }

    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(this.date);
        objectOutput.writeObject(this.time);
    }

    private ChronoLocalDateTimeImpl(D d11, LocalTime localTime) {
        Jdk8Methods.requireNonNull(d11, "date");
        Jdk8Methods.requireNonNull(localTime, "time");
        this.date = d11;
        this.time = localTime;
    }

    public static ChronoLocalDateTime<?> readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        return ((ChronoLocalDate) objectInput.readObject()).atTime((LocalTime) objectInput.readObject());
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDateTime, org.threeten.p836bp.temporal.Temporal
    public ChronoLocalDateTimeImpl<D> plus(long j11, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            switch (C386871.$SwitchMap$org$threeten$bp$temporal$ChronoUnit[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return plusNanos(j11);
                case 2:
                    return plusDays(j11 / MICROS_PER_DAY).plusNanos((j11 % MICROS_PER_DAY) * 1000);
                case 3:
                    return plusDays(j11 / 86400000).plusNanos((j11 % 86400000) * 1000000);
                case 4:
                    return plusSeconds(j11);
                case 5:
                    return plusMinutes(j11);
                case 6:
                    return plusHours(j11);
                case 7:
                    return plusDays(j11 / 256).plusHours((j11 % 256) * 12);
                default:
                    return with(this.date.plus(j11, temporalUnit), this.time);
            }
        }
        return this.date.getChronology().ensureChronoLocalDateTime(temporalUnit.addTo(this, j11));
    }

    @Override // org.threeten.p836bp.temporal.Temporal
    public long until(Temporal temporal, TemporalUnit temporalUnit) {
        ChronoLocalDateTime<?> chronoLocalDateTimeLocalDateTime = toLocalDate().getChronology().localDateTime(temporal);
        if (temporalUnit instanceof ChronoUnit) {
            ChronoUnit chronoUnit = (ChronoUnit) temporalUnit;
            if (chronoUnit.isTimeBased()) {
                ChronoField chronoField = ChronoField.EPOCH_DAY;
                long jSafeMultiply = chronoLocalDateTimeLocalDateTime.getLong(chronoField) - this.date.getLong(chronoField);
                switch (C386871.$SwitchMap$org$threeten$bp$temporal$ChronoUnit[chronoUnit.ordinal()]) {
                    case 1:
                        jSafeMultiply = Jdk8Methods.safeMultiply(jSafeMultiply, NANOS_PER_DAY);
                        break;
                    case 2:
                        jSafeMultiply = Jdk8Methods.safeMultiply(jSafeMultiply, MICROS_PER_DAY);
                        break;
                    case 3:
                        jSafeMultiply = Jdk8Methods.safeMultiply(jSafeMultiply, 86400000L);
                        break;
                    case 4:
                        jSafeMultiply = Jdk8Methods.safeMultiply(jSafeMultiply, 86400);
                        break;
                    case 5:
                        jSafeMultiply = Jdk8Methods.safeMultiply(jSafeMultiply, 1440);
                        break;
                    case 6:
                        jSafeMultiply = Jdk8Methods.safeMultiply(jSafeMultiply, 24);
                        break;
                    case 7:
                        jSafeMultiply = Jdk8Methods.safeMultiply(jSafeMultiply, 2);
                        break;
                }
                return Jdk8Methods.safeAdd(jSafeMultiply, this.time.until(chronoLocalDateTimeLocalDateTime.toLocalTime(), temporalUnit));
            }
            ChronoLocalDate localDate = chronoLocalDateTimeLocalDateTime.toLocalDate();
            if (chronoLocalDateTimeLocalDateTime.toLocalTime().isBefore(this.time)) {
                localDate = localDate.minus(1L, (TemporalUnit) ChronoUnit.DAYS);
            }
            return this.date.until(localDate, temporalUnit);
        }
        return temporalUnit.between(this, chronoLocalDateTimeLocalDateTime);
    }

    @Override // org.threeten.p836bp.temporal.Temporal
    public boolean isSupported(TemporalUnit temporalUnit) {
        return temporalUnit instanceof ChronoUnit ? temporalUnit.isDateBased() || temporalUnit.isTimeBased() : temporalUnit != null && temporalUnit.isSupportedBy(this);
    }

    private ChronoLocalDateTimeImpl<D> with(Temporal temporal, LocalTime localTime) {
        D d11 = this.date;
        return (d11 == temporal && this.time == localTime) ? this : new ChronoLocalDateTimeImpl<>(d11.getChronology().ensureChronoLocalDate(temporal), localTime);
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDateTime, org.threeten.p836bp.jdk8.DefaultInterfaceTemporal, org.threeten.p836bp.temporal.Temporal
    public ChronoLocalDateTimeImpl<D> with(TemporalAdjuster temporalAdjuster) {
        if (temporalAdjuster instanceof ChronoLocalDate) {
            return with((ChronoLocalDate) temporalAdjuster, this.time);
        }
        if (temporalAdjuster instanceof LocalTime) {
            return with(this.date, (LocalTime) temporalAdjuster);
        }
        if (temporalAdjuster instanceof ChronoLocalDateTimeImpl) {
            return this.date.getChronology().ensureChronoLocalDateTime((ChronoLocalDateTimeImpl) temporalAdjuster);
        }
        return this.date.getChronology().ensureChronoLocalDateTime((ChronoLocalDateTimeImpl) temporalAdjuster.adjustInto(this));
    }

    @Override // org.threeten.p836bp.chrono.ChronoLocalDateTime, org.threeten.p836bp.temporal.Temporal
    public ChronoLocalDateTimeImpl<D> with(TemporalField temporalField, long j11) {
        if (temporalField instanceof ChronoField) {
            if (temporalField.isTimeBased()) {
                return with(this.date, this.time.with(temporalField, j11));
            }
            return with(this.date.with(temporalField, j11), this.time);
        }
        return this.date.getChronology().ensureChronoLocalDateTime(temporalField.adjustInto(this, j11));
    }
}
