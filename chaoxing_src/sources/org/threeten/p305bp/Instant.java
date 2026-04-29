package org.threeten.p305bp;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import org.threeten.p305bp.format.DateTimeFormatter;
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
public final class Instant extends DefaultInterfaceTemporalAccessor implements Temporal, TemporalAdjuster, Comparable<Instant>, Serializable {
    private static final long MILLIS_PER_SEC = 1000;
    private static final int NANOS_PER_MILLI = 1000000;
    private static final int NANOS_PER_SECOND = 1000000000;
    private static final long serialVersionUID = -665713676816604388L;
    private final int nanos;
    private final long seconds;
    public static final Instant EPOCH = new Instant(0, 0);
    private static final long MIN_SECOND = -31557014167219200L;
    public static final Instant MIN = ofEpochSecond(MIN_SECOND, 0);
    private static final long MAX_SECOND = 31556889864403199L;
    public static final Instant MAX = ofEpochSecond(MAX_SECOND, 999999999);
    public static final TemporalQuery<Instant> FROM = new TemporalQuery<Instant>() { // from class: org.threeten.bp.Instant.1
        @Override // org.threeten.p305bp.temporal.TemporalQuery
        public Instant queryFrom(TemporalAccessor temporalAccessor) {
            return Instant.from(temporalAccessor);
        }
    };

    private static Instant create(long j9, int i9) {
        if ((i9 | j9) == 0) {
            return EPOCH;
        }
        if (j9 < MIN_SECOND || j9 > MAX_SECOND) {
            throw new DateTimeException("Instant exceeds minimum or maximum instant");
        }
        return new Instant(j9, i9);
    }

    public static Instant now() {
        return Clock.systemUTC().instant();
    }

    public static Instant ofEpochSecond(long j9) {
        return create(j9, 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Instant) {
            Instant instant = (Instant) obj;
            if (this.seconds == instant.seconds && this.nanos == instant.nanos) {
                return true;
            }
        }
        return false;
    }

    @Override // org.threeten.p305bp.temporal.TemporalAccessor
    public boolean isSupported(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField == ChronoField.INSTANT_SECONDS || temporalField == ChronoField.NANO_OF_SECOND || temporalField == ChronoField.MICRO_OF_SECOND || temporalField == ChronoField.MILLI_OF_SECOND : temporalField != null && temporalField.isSupportedBy(this);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.threeten.bp.Instant$2 */
    public static /* synthetic */ class C64072 {
        static final /* synthetic */ int[] $SwitchMap$org$threeten$bp$temporal$ChronoField;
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
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoUnit[ChronoUnit.DAYS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr2 = new int[ChronoField.values().length];
            $SwitchMap$org$threeten$bp$temporal$ChronoField = iArr2;
            try {
                iArr2[ChronoField.NANO_OF_SECOND.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.MICRO_OF_SECOND.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.MILLI_OF_SECOND.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.INSTANT_SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public static Instant from(TemporalAccessor temporalAccessor) {
        try {
            return ofEpochSecond(temporalAccessor.getLong(ChronoField.INSTANT_SECONDS), temporalAccessor.get(ChronoField.NANO_OF_SECOND));
        } catch (DateTimeException e10) {
            throw new DateTimeException("Unable to obtain Instant from TemporalAccessor: " + temporalAccessor + ", type " + temporalAccessor.getClass().getName(), e10);
        }
    }

    private long nanosUntil(Instant instant) {
        return Jdk8Methods.safeAdd(Jdk8Methods.safeMultiply(Jdk8Methods.safeSubtract(instant.seconds, this.seconds), 1000000000), instant.nanos - this.nanos);
    }

    public static Instant now(Clock clock) {
        Jdk8Methods.requireNonNull(clock, "clock");
        return clock.instant();
    }

    public static Instant ofEpochMilli(long j9) {
        return create(Jdk8Methods.floorDiv(j9, MILLIS_PER_SEC), Jdk8Methods.floorMod(j9, 1000) * NANOS_PER_MILLI);
    }

    public static Instant ofEpochSecond(long j9, long j10) {
        return create(Jdk8Methods.safeAdd(j9, Jdk8Methods.floorDiv(j10, 1000000000L)), Jdk8Methods.floorMod(j10, 1000000000));
    }

    public static Instant parse(CharSequence charSequence) {
        return (Instant) DateTimeFormatter.ISO_INSTANT.parse(charSequence, FROM);
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private long secondsUntil(Instant instant) {
        long jSafeSubtract = Jdk8Methods.safeSubtract(instant.seconds, this.seconds);
        long j9 = instant.nanos - this.nanos;
        return (jSafeSubtract <= 0 || j9 >= 0) ? (jSafeSubtract >= 0 || j9 <= 0) ? jSafeSubtract : jSafeSubtract + 1 : jSafeSubtract - 1;
    }

    private Object writeReplace() {
        return new Ser((byte) 2, this);
    }

    @Override // org.threeten.p305bp.temporal.TemporalAdjuster
    public Temporal adjustInto(Temporal temporal) {
        return temporal.with(ChronoField.INSTANT_SECONDS, this.seconds).with(ChronoField.NANO_OF_SECOND, this.nanos);
    }

    @Override // java.lang.Comparable
    public int compareTo(Instant instant) {
        int iCompareLongs = Jdk8Methods.compareLongs(this.seconds, instant.seconds);
        return iCompareLongs != 0 ? iCompareLongs : this.nanos - instant.nanos;
    }

    @Override // org.threeten.p305bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p305bp.temporal.TemporalAccessor
    public int get(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return range(temporalField).checkValidIntValue(temporalField.getFrom(this), temporalField);
        }
        int i9 = C64072.$SwitchMap$org$threeten$bp$temporal$ChronoField[((ChronoField) temporalField).ordinal()];
        if (i9 == 1) {
            return this.nanos;
        }
        if (i9 == 2) {
            return this.nanos / 1000;
        }
        if (i9 == 3) {
            return this.nanos / NANOS_PER_MILLI;
        }
        throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
    }

    public long getEpochSecond() {
        return this.seconds;
    }

    @Override // org.threeten.p305bp.temporal.TemporalAccessor
    public long getLong(TemporalField temporalField) {
        int i9;
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.getFrom(this);
        }
        int i10 = C64072.$SwitchMap$org$threeten$bp$temporal$ChronoField[((ChronoField) temporalField).ordinal()];
        if (i10 == 1) {
            i9 = this.nanos;
        } else if (i10 == 2) {
            i9 = this.nanos / 1000;
        } else {
            if (i10 != 3) {
                if (i10 == 4) {
                    return this.seconds;
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
            }
            i9 = this.nanos / NANOS_PER_MILLI;
        }
        return i9;
    }

    public int getNano() {
        return this.nanos;
    }

    public int hashCode() {
        long j9 = this.seconds;
        return ((int) (j9 ^ (j9 >>> 32))) + (this.nanos * 51);
    }

    public Instant minusMillis(long j9) {
        return j9 == Long.MIN_VALUE ? plusMillis(Long.MAX_VALUE).plusMillis(1L) : plusMillis(-j9);
    }

    public Instant minusNanos(long j9) {
        return j9 == Long.MIN_VALUE ? plusNanos(Long.MAX_VALUE).plusNanos(1L) : plusNanos(-j9);
    }

    public Instant minusSeconds(long j9) {
        return j9 == Long.MIN_VALUE ? plusSeconds(Long.MAX_VALUE).plusSeconds(1L) : plusSeconds(-j9);
    }

    public Instant plusMillis(long j9) {
        return plus(j9 / MILLIS_PER_SEC, (j9 % MILLIS_PER_SEC) * 1000000);
    }

    public Instant plusNanos(long j9) {
        return plus(0L, j9);
    }

    public Instant plusSeconds(long j9) {
        return plus(j9, 0L);
    }

    public long toEpochMilli() {
        long j9 = this.seconds;
        return j9 >= 0 ? Jdk8Methods.safeAdd(Jdk8Methods.safeMultiply(j9, MILLIS_PER_SEC), this.nanos / NANOS_PER_MILLI) : Jdk8Methods.safeSubtract(Jdk8Methods.safeMultiply(j9 + 1, MILLIS_PER_SEC), MILLIS_PER_SEC - (this.nanos / NANOS_PER_MILLI));
    }

    public String toString() {
        return DateTimeFormatter.ISO_INSTANT.format(this);
    }

    public Instant truncatedTo(TemporalUnit temporalUnit) {
        if (temporalUnit == ChronoUnit.NANOS) {
            return this;
        }
        Duration duration = temporalUnit.getDuration();
        if (duration.getSeconds() > 86400) {
            throw new DateTimeException("Unit is too large to be used for truncation");
        }
        long nanos = duration.toNanos();
        if (86400000000000L % nanos != 0) {
            throw new DateTimeException("Unit must divide into a standard day without remainder");
        }
        long j9 = ((this.seconds % 86400) * 1000000000) + this.nanos;
        return plusNanos((Jdk8Methods.floorDiv(j9, nanos) * nanos) - j9);
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeLong(this.seconds);
        dataOutput.writeInt(this.nanos);
    }

    private Instant(long j9, int i9) {
        this.seconds = j9;
        this.nanos = i9;
    }

    public static Instant readExternal(DataInput dataInput) throws IOException {
        return ofEpochSecond(dataInput.readLong(), dataInput.readInt());
    }

    public OffsetDateTime atOffset(ZoneOffset zoneOffset) {
        return OffsetDateTime.ofInstant(this, zoneOffset);
    }

    public ZonedDateTime atZone(ZoneId zoneId) {
        return ZonedDateTime.ofInstant(this, zoneId);
    }

    public boolean isAfter(Instant instant) {
        if (compareTo(instant) > 0) {
            return true;
        }
        return false;
    }

    public boolean isBefore(Instant instant) {
        if (compareTo(instant) < 0) {
            return true;
        }
        return false;
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public Instant minus(TemporalAmount temporalAmount) {
        return (Instant) temporalAmount.subtractFrom(this);
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public Instant plus(TemporalAmount temporalAmount) {
        return (Instant) temporalAmount.addTo(this);
    }

    @Override // org.threeten.p305bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p305bp.temporal.TemporalAccessor
    public <R> R query(TemporalQuery<R> temporalQuery) {
        if (temporalQuery == TemporalQueries.precision()) {
            return (R) ChronoUnit.NANOS;
        }
        if (temporalQuery != TemporalQueries.localDate() && temporalQuery != TemporalQueries.localTime() && temporalQuery != TemporalQueries.chronology() && temporalQuery != TemporalQueries.zoneId() && temporalQuery != TemporalQueries.zone() && temporalQuery != TemporalQueries.offset()) {
            return temporalQuery.queryFrom(this);
        }
        return null;
    }

    @Override // org.threeten.p305bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p305bp.temporal.TemporalAccessor
    public ValueRange range(TemporalField temporalField) {
        return super.range(temporalField);
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public long until(Temporal temporal, TemporalUnit temporalUnit) {
        Instant instantFrom = from(temporal);
        if (temporalUnit instanceof ChronoUnit) {
            switch (C64072.$SwitchMap$org$threeten$bp$temporal$ChronoUnit[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return nanosUntil(instantFrom);
                case 2:
                    return nanosUntil(instantFrom) / MILLIS_PER_SEC;
                case 3:
                    return Jdk8Methods.safeSubtract(instantFrom.toEpochMilli(), toEpochMilli());
                case 4:
                    return secondsUntil(instantFrom);
                case 5:
                    return secondsUntil(instantFrom) / 60;
                case 6:
                    return secondsUntil(instantFrom) / 3600;
                case 7:
                    return secondsUntil(instantFrom) / 43200;
                case 8:
                    return secondsUntil(instantFrom) / 86400;
                default:
                    throw new UnsupportedTemporalTypeException("Unsupported unit: " + temporalUnit);
            }
        }
        return temporalUnit.between(this, instantFrom);
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public Instant with(TemporalAdjuster temporalAdjuster) {
        return (Instant) temporalAdjuster.adjustInto(this);
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public boolean isSupported(TemporalUnit temporalUnit) {
        return temporalUnit instanceof ChronoUnit ? temporalUnit.isTimeBased() || temporalUnit == ChronoUnit.DAYS : temporalUnit != null && temporalUnit.isSupportedBy(this);
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public Instant minus(long j9, TemporalUnit temporalUnit) {
        return j9 == Long.MIN_VALUE ? plus(Long.MAX_VALUE, temporalUnit).plus(1L, temporalUnit) : plus(-j9, temporalUnit);
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public Instant plus(long j9, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            switch (C64072.$SwitchMap$org$threeten$bp$temporal$ChronoUnit[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return plusNanos(j9);
                case 2:
                    return plus(j9 / 1000000, (j9 % 1000000) * MILLIS_PER_SEC);
                case 3:
                    return plusMillis(j9);
                case 4:
                    return plusSeconds(j9);
                case 5:
                    return plusSeconds(Jdk8Methods.safeMultiply(j9, 60));
                case 6:
                    return plusSeconds(Jdk8Methods.safeMultiply(j9, 3600));
                case 7:
                    return plusSeconds(Jdk8Methods.safeMultiply(j9, 43200));
                case 8:
                    return plusSeconds(Jdk8Methods.safeMultiply(j9, 86400));
                default:
                    throw new UnsupportedTemporalTypeException("Unsupported unit: " + temporalUnit);
            }
        }
        return (Instant) temporalUnit.addTo(this, j9);
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public Instant with(TemporalField temporalField, long j9) {
        if (temporalField instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) temporalField;
            chronoField.checkValidValue(j9);
            int i9 = C64072.$SwitchMap$org$threeten$bp$temporal$ChronoField[chronoField.ordinal()];
            if (i9 != 1) {
                if (i9 == 2) {
                    int i10 = ((int) j9) * 1000;
                    if (i10 != this.nanos) {
                        return create(this.seconds, i10);
                    }
                } else if (i9 == 3) {
                    int i11 = ((int) j9) * NANOS_PER_MILLI;
                    if (i11 != this.nanos) {
                        return create(this.seconds, i11);
                    }
                } else {
                    if (i9 != 4) {
                        throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
                    }
                    if (j9 != this.seconds) {
                        return create(j9, this.nanos);
                    }
                }
            } else if (j9 != this.nanos) {
                return create(this.seconds, (int) j9);
            }
            return this;
        }
        return (Instant) temporalField.adjustInto(this, j9);
    }

    private Instant plus(long j9, long j10) {
        if ((j9 | j10) == 0) {
            return this;
        }
        return ofEpochSecond(Jdk8Methods.safeAdd(Jdk8Methods.safeAdd(this.seconds, j9), j10 / 1000000000), this.nanos + (j10 % 1000000000));
    }
}
