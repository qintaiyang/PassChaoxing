package org.threeten.p305bp;

import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONReader;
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
import p232i0.C6006j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class LocalTime extends DefaultInterfaceTemporalAccessor implements Temporal, TemporalAdjuster, Comparable<LocalTime>, Serializable {
    public static final TemporalQuery<LocalTime> FROM = new TemporalQuery<LocalTime>() { // from class: org.threeten.bp.LocalTime.1
        @Override // org.threeten.p305bp.temporal.TemporalQuery
        public LocalTime queryFrom(TemporalAccessor temporalAccessor) {
            return LocalTime.from(temporalAccessor);
        }
    };
    private static final LocalTime[] HOURS = new LocalTime[24];
    static final int HOURS_PER_DAY = 24;
    public static final LocalTime MAX;
    static final long MICROS_PER_DAY = 86400000000L;
    public static final LocalTime MIDNIGHT;
    static final long MILLIS_PER_DAY = 86400000;
    public static final LocalTime MIN;
    static final int MINUTES_PER_DAY = 1440;
    static final int MINUTES_PER_HOUR = 60;
    static final long NANOS_PER_DAY = 86400000000000L;
    static final long NANOS_PER_HOUR = 3600000000000L;
    static final long NANOS_PER_MINUTE = 60000000000L;
    static final long NANOS_PER_SECOND = 1000000000;
    public static final LocalTime NOON;
    static final int SECONDS_PER_DAY = 86400;
    static final int SECONDS_PER_HOUR = 3600;
    static final int SECONDS_PER_MINUTE = 60;
    private static final long serialVersionUID = 6414437269572265201L;
    private final byte hour;
    private final byte minute;
    private final int nano;
    private final byte second;

    public static LocalTime now() {
        return now(Clock.systemDefaultZone());
    }

    /* renamed from: of */
    public static LocalTime m21343of(int i9, int i10) {
        ChronoField.HOUR_OF_DAY.checkValidValue(i9);
        if (i10 == 0) {
            return HOURS[i9];
        }
        ChronoField.MINUTE_OF_HOUR.checkValidValue(i10);
        return new LocalTime(i9, i10, 0, 0);
    }

    public static LocalTime ofSecondOfDay(long j9) {
        ChronoField.SECOND_OF_DAY.checkValidValue(j9);
        int i9 = (int) (j9 / 3600);
        long j10 = j9 - (i9 * SECONDS_PER_HOUR);
        return create(i9, (int) (j10 / 60), (int) (j10 - (r0 * 60)), 0);
    }

    public static LocalTime parse(CharSequence charSequence) {
        return parse(charSequence, DateTimeFormatter.ISO_LOCAL_TIME);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalTime) {
            LocalTime localTime = (LocalTime) obj;
            if (this.hour == localTime.hour && this.minute == localTime.minute && this.second == localTime.second && this.nano == localTime.nano) {
                return true;
            }
        }
        return false;
    }

    @Override // org.threeten.p305bp.temporal.TemporalAccessor
    public boolean isSupported(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField.isTimeBased() : temporalField != null && temporalField.isSupportedBy(this);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.threeten.bp.LocalTime$2 */
    public static /* synthetic */ class C64132 {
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
            int[] iArr2 = new int[ChronoField.values().length];
            $SwitchMap$org$threeten$bp$temporal$ChronoField = iArr2;
            try {
                iArr2[ChronoField.NANO_OF_SECOND.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.NANO_OF_DAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.MICRO_OF_SECOND.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.MICRO_OF_DAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.MILLI_OF_SECOND.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.MILLI_OF_DAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.SECOND_OF_MINUTE.ordinal()] = 7;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.SECOND_OF_DAY.ordinal()] = 8;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.MINUTE_OF_HOUR.ordinal()] = 9;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.MINUTE_OF_DAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.HOUR_OF_AMPM.ordinal()] = 11;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.CLOCK_HOUR_OF_AMPM.ordinal()] = 12;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.HOUR_OF_DAY.ordinal()] = 13;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.CLOCK_HOUR_OF_DAY.ordinal()] = 14;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$org$threeten$bp$temporal$ChronoField[ChronoField.AMPM_OF_DAY.ordinal()] = 15;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    static {
        int i9 = 0;
        while (true) {
            LocalTime[] localTimeArr = HOURS;
            if (i9 >= localTimeArr.length) {
                LocalTime localTime = localTimeArr[0];
                MIDNIGHT = localTime;
                NOON = localTimeArr[12];
                MIN = localTime;
                MAX = new LocalTime(23, 59, 59, Year.MAX_VALUE);
                return;
            }
            localTimeArr[i9] = new LocalTime(i9, 0, 0, 0);
            i9++;
        }
    }

    private static LocalTime create(int i9, int i10, int i11, int i12) {
        return ((i10 | i11) | i12) == 0 ? HOURS[i9] : new LocalTime(i9, i10, i11, i12);
    }

    private int get0(TemporalField temporalField) {
        switch (C64132.$SwitchMap$org$threeten$bp$temporal$ChronoField[((ChronoField) temporalField).ordinal()]) {
            case 1:
                return this.nano;
            case 2:
                throw new DateTimeException("Field too large for an int: " + temporalField);
            case 3:
                return this.nano / 1000;
            case 4:
                throw new DateTimeException("Field too large for an int: " + temporalField);
            case 5:
                return this.nano / 1000000;
            case 6:
                return (int) (toNanoOfDay() / 1000000);
            case 7:
                return this.second;
            case 8:
                return toSecondOfDay();
            case 9:
                return this.minute;
            case 10:
                return (this.hour * 60) + this.minute;
            case 11:
                return this.hour % JSONReader.f5907J;
            case 12:
                int i9 = this.hour % JSONReader.f5907J;
                if (i9 % 12 == 0) {
                    return 12;
                }
                return i9;
            case 13:
                return this.hour;
            case 14:
                byte b2 = this.hour;
                if (b2 == 0) {
                    return 24;
                }
                return b2;
            case 15:
                return this.hour / JSONReader.f5907J;
            default:
                throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
        }
    }

    public static LocalTime now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public static LocalTime ofNanoOfDay(long j9) {
        ChronoField.NANO_OF_DAY.checkValidValue(j9);
        int i9 = (int) (j9 / NANOS_PER_HOUR);
        long j10 = j9 - (i9 * NANOS_PER_HOUR);
        int i10 = (int) (j10 / NANOS_PER_MINUTE);
        long j11 = j10 - (i10 * NANOS_PER_MINUTE);
        int i11 = (int) (j11 / NANOS_PER_SECOND);
        return create(i9, i10, i11, (int) (j11 - (i11 * NANOS_PER_SECOND)));
    }

    public static LocalTime parse(CharSequence charSequence, DateTimeFormatter dateTimeFormatter) {
        Jdk8Methods.requireNonNull(dateTimeFormatter, "formatter");
        return (LocalTime) dateTimeFormatter.parse(charSequence, FROM);
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new Ser((byte) 5, this);
    }

    @Override // org.threeten.p305bp.temporal.TemporalAdjuster
    public Temporal adjustInto(Temporal temporal) {
        return temporal.with(ChronoField.NANO_OF_DAY, toNanoOfDay());
    }

    @Override // java.lang.Comparable
    public int compareTo(LocalTime localTime) {
        int iCompareInts = Jdk8Methods.compareInts(this.hour, localTime.hour);
        return (iCompareInts == 0 && (iCompareInts = Jdk8Methods.compareInts(this.minute, localTime.minute)) == 0 && (iCompareInts = Jdk8Methods.compareInts(this.second, localTime.second)) == 0) ? Jdk8Methods.compareInts(this.nano, localTime.nano) : iCompareInts;
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Jdk8Methods.requireNonNull(dateTimeFormatter, "formatter");
        return dateTimeFormatter.format(this);
    }

    @Override // org.threeten.p305bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p305bp.temporal.TemporalAccessor
    public int get(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? get0(temporalField) : super.get(temporalField);
    }

    public int getHour() {
        return this.hour;
    }

    @Override // org.threeten.p305bp.temporal.TemporalAccessor
    public long getLong(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField == ChronoField.NANO_OF_DAY ? toNanoOfDay() : temporalField == ChronoField.MICRO_OF_DAY ? toNanoOfDay() / 1000 : get0(temporalField) : temporalField.getFrom(this);
    }

    public int getMinute() {
        return this.minute;
    }

    public int getNano() {
        return this.nano;
    }

    public int getSecond() {
        return this.second;
    }

    public LocalTime minusHours(long j9) {
        return plusHours(-(j9 % 24));
    }

    public LocalTime minusMinutes(long j9) {
        return plusMinutes(-(j9 % 1440));
    }

    public LocalTime plusHours(long j9) {
        return j9 == 0 ? this : create(((((int) (j9 % 24)) + this.hour) + 24) % 24, this.minute, this.second, this.nano);
    }

    public LocalTime plusMinutes(long j9) {
        if (j9 != 0) {
            int i9 = (this.hour * 60) + this.minute;
            int i10 = ((((int) (j9 % 1440)) + i9) + MINUTES_PER_DAY) % MINUTES_PER_DAY;
            if (i9 != i10) {
                return create(i10 / 60, i10 % 60, this.second, this.nano);
            }
        }
        return this;
    }

    public LocalTime plusNanos(long j9) {
        if (j9 != 0) {
            long nanoOfDay = toNanoOfDay();
            long j10 = (((j9 % NANOS_PER_DAY) + nanoOfDay) + NANOS_PER_DAY) % NANOS_PER_DAY;
            if (nanoOfDay != j10) {
                return create((int) (j10 / NANOS_PER_HOUR), (int) ((j10 / NANOS_PER_MINUTE) % 60), (int) ((j10 / NANOS_PER_SECOND) % 60), (int) (j10 % NANOS_PER_SECOND));
            }
        }
        return this;
    }

    public LocalTime plusSeconds(long j9) {
        if (j9 != 0) {
            int i9 = (this.hour * InterfaceC3351j.a.f6093a0) + (this.minute * 60) + this.second;
            int i10 = ((((int) (j9 % 86400)) + i9) + SECONDS_PER_DAY) % SECONDS_PER_DAY;
            if (i9 != i10) {
                return create(i10 / SECONDS_PER_HOUR, (i10 / 60) % 60, i10 % 60, this.nano);
            }
        }
        return this;
    }

    public long toNanoOfDay() {
        return (this.hour * NANOS_PER_HOUR) + (this.minute * NANOS_PER_MINUTE) + (this.second * NANOS_PER_SECOND) + this.nano;
    }

    public int toSecondOfDay() {
        return (this.hour * InterfaceC3351j.a.f6093a0) + (this.minute * 60) + this.second;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(18);
        byte b2 = this.hour;
        byte b10 = this.minute;
        byte b11 = this.second;
        int i9 = this.nano;
        sb.append(b2 < 10 ? "0" : "");
        sb.append((int) b2);
        sb.append(b10 < 10 ? ":0" : ":");
        sb.append((int) b10);
        if (b11 > 0 || i9 > 0) {
            sb.append(b11 < 10 ? ":0" : ":");
            sb.append((int) b11);
            if (i9 > 0) {
                sb.append('.');
                if (i9 % 1000000 == 0) {
                    sb.append(Integer.toString((i9 / 1000000) + 1000).substring(1));
                } else if (i9 % 1000 == 0) {
                    sb.append(Integer.toString((i9 / 1000) + 1000000).substring(1));
                } else {
                    sb.append(Integer.toString(i9 + C6006j.f18715a).substring(1));
                }
            }
        }
        return sb.toString();
    }

    public LocalTime truncatedTo(TemporalUnit temporalUnit) {
        if (temporalUnit == ChronoUnit.NANOS) {
            return this;
        }
        Duration duration = temporalUnit.getDuration();
        if (duration.getSeconds() > 86400) {
            throw new DateTimeException("Unit is too large to be used for truncation");
        }
        long nanos = duration.toNanos();
        if (NANOS_PER_DAY % nanos == 0) {
            return ofNanoOfDay((toNanoOfDay() / nanos) * nanos);
        }
        throw new DateTimeException("Unit must divide into a standard day without remainder");
    }

    public LocalTime withHour(int i9) {
        if (this.hour == i9) {
            return this;
        }
        ChronoField.HOUR_OF_DAY.checkValidValue(i9);
        return create(i9, this.minute, this.second, this.nano);
    }

    public LocalTime withMinute(int i9) {
        if (this.minute == i9) {
            return this;
        }
        ChronoField.MINUTE_OF_HOUR.checkValidValue(i9);
        return create(this.hour, i9, this.second, this.nano);
    }

    public LocalTime withNano(int i9) {
        if (this.nano == i9) {
            return this;
        }
        ChronoField.NANO_OF_SECOND.checkValidValue(i9);
        return create(this.hour, this.minute, this.second, i9);
    }

    public LocalTime withSecond(int i9) {
        if (this.second == i9) {
            return this;
        }
        ChronoField.SECOND_OF_MINUTE.checkValidValue(i9);
        return create(this.hour, this.minute, i9, this.nano);
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        if (this.nano != 0) {
            dataOutput.writeByte(this.hour);
            dataOutput.writeByte(this.minute);
            dataOutput.writeByte(this.second);
            dataOutput.writeInt(this.nano);
            return;
        }
        if (this.second != 0) {
            dataOutput.writeByte(this.hour);
            dataOutput.writeByte(this.minute);
            dataOutput.writeByte(~this.second);
        } else if (this.minute == 0) {
            dataOutput.writeByte(~this.hour);
        } else {
            dataOutput.writeByte(this.hour);
            dataOutput.writeByte(~this.minute);
        }
    }

    private LocalTime(int i9, int i10, int i11, int i12) {
        this.hour = (byte) i9;
        this.minute = (byte) i10;
        this.second = (byte) i11;
        this.nano = i12;
    }

    public static LocalTime from(TemporalAccessor temporalAccessor) {
        LocalTime localTime = (LocalTime) temporalAccessor.query(TemporalQueries.localTime());
        if (localTime != null) {
            return localTime;
        }
        throw new DateTimeException("Unable to obtain LocalTime from TemporalAccessor: " + temporalAccessor + ", type " + temporalAccessor.getClass().getName());
    }

    public static LocalTime now(Clock clock) {
        Jdk8Methods.requireNonNull(clock, "clock");
        Instant instant = clock.instant();
        long epochSecond = ((instant.getEpochSecond() % 86400) + clock.getZone().getRules().getOffset(instant).getTotalSeconds()) % 86400;
        if (epochSecond < 0) {
            epochSecond += 86400;
        }
        return ofSecondOfDay(epochSecond, instant.getNano());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [int] */
    public static LocalTime readExternal(DataInput dataInput) throws IOException {
        int i9;
        int i10;
        int i11 = dataInput.readByte();
        byte b2 = 0;
        if (i11 < 0) {
            i11 = ~i11;
            i10 = 0;
        } else {
            byte b10 = dataInput.readByte();
            if (b10 < 0) {
                ?? r42 = ~b10;
                i9 = 0;
                b2 = r42;
                i10 = 0;
            } else {
                byte b11 = dataInput.readByte();
                if (b11 < 0) {
                    i10 = ~b11;
                    b2 = b10;
                } else {
                    i9 = dataInput.readInt();
                    b2 = b10;
                    i10 = b11;
                }
            }
            return m21345of(i11, b2, i10, i9);
        }
        i9 = 0;
        return m21345of(i11, b2, i10, i9);
    }

    public LocalDateTime atDate(LocalDate localDate) {
        return LocalDateTime.m21342of(localDate, this);
    }

    public OffsetTime atOffset(ZoneOffset zoneOffset) {
        return OffsetTime.m21353of(this, zoneOffset);
    }

    public int hashCode() {
        long nanoOfDay = toNanoOfDay();
        return (int) (nanoOfDay ^ (nanoOfDay >>> 32));
    }

    public boolean isAfter(LocalTime localTime) {
        if (compareTo(localTime) > 0) {
            return true;
        }
        return false;
    }

    public boolean isBefore(LocalTime localTime) {
        if (compareTo(localTime) < 0) {
            return true;
        }
        return false;
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public LocalTime minus(TemporalAmount temporalAmount) {
        return (LocalTime) temporalAmount.subtractFrom(this);
    }

    public LocalTime minusSeconds(long j9) {
        return plusSeconds(-(j9 % 86400));
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public LocalTime plus(TemporalAmount temporalAmount) {
        return (LocalTime) temporalAmount.addTo(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.threeten.p305bp.jdk8.DefaultInterfaceTemporalAccessor, org.threeten.p305bp.temporal.TemporalAccessor
    public <R> R query(TemporalQuery<R> temporalQuery) {
        if (temporalQuery == TemporalQueries.precision()) {
            return (R) ChronoUnit.NANOS;
        }
        if (temporalQuery == TemporalQueries.localTime()) {
            return this;
        }
        if (temporalQuery != TemporalQueries.chronology() && temporalQuery != TemporalQueries.zoneId() && temporalQuery != TemporalQueries.zone() && temporalQuery != TemporalQueries.offset() && temporalQuery != TemporalQueries.localDate()) {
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
        LocalTime localTimeFrom = from(temporal);
        if (temporalUnit instanceof ChronoUnit) {
            long nanoOfDay = localTimeFrom.toNanoOfDay() - toNanoOfDay();
            switch (C64132.$SwitchMap$org$threeten$bp$temporal$ChronoUnit[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return nanoOfDay;
                case 2:
                    return nanoOfDay / 1000;
                case 3:
                    return nanoOfDay / 1000000;
                case 4:
                    return nanoOfDay / NANOS_PER_SECOND;
                case 5:
                    return nanoOfDay / NANOS_PER_MINUTE;
                case 6:
                    return nanoOfDay / NANOS_PER_HOUR;
                case 7:
                    return nanoOfDay / 43200000000000L;
                default:
                    throw new UnsupportedTemporalTypeException("Unsupported unit: " + temporalUnit);
            }
        }
        return temporalUnit.between(this, localTimeFrom);
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public LocalTime with(TemporalAdjuster temporalAdjuster) {
        if (temporalAdjuster instanceof LocalTime) {
            return (LocalTime) temporalAdjuster;
        }
        return (LocalTime) temporalAdjuster.adjustInto(this);
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public boolean isSupported(TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            return temporalUnit.isTimeBased();
        }
        return temporalUnit != null && temporalUnit.isSupportedBy(this);
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public LocalTime minus(long j9, TemporalUnit temporalUnit) {
        return j9 == Long.MIN_VALUE ? plus(Long.MAX_VALUE, temporalUnit).plus(1L, temporalUnit) : plus(-j9, temporalUnit);
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public LocalTime plus(long j9, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            switch (C64132.$SwitchMap$org$threeten$bp$temporal$ChronoUnit[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return plusNanos(j9);
                case 2:
                    return plusNanos((j9 % MICROS_PER_DAY) * 1000);
                case 3:
                    return plusNanos((j9 % MILLIS_PER_DAY) * 1000000);
                case 4:
                    return plusSeconds(j9);
                case 5:
                    return plusMinutes(j9);
                case 6:
                    return plusHours(j9);
                case 7:
                    return plusHours((j9 % 2) * 12);
                default:
                    throw new UnsupportedTemporalTypeException("Unsupported unit: " + temporalUnit);
            }
        }
        return (LocalTime) temporalUnit.addTo(this, j9);
    }

    /* renamed from: of */
    public static LocalTime m21344of(int i9, int i10, int i11) {
        ChronoField.HOUR_OF_DAY.checkValidValue(i9);
        if ((i10 | i11) == 0) {
            return HOURS[i9];
        }
        ChronoField.MINUTE_OF_HOUR.checkValidValue(i10);
        ChronoField.SECOND_OF_MINUTE.checkValidValue(i11);
        return new LocalTime(i9, i10, i11, 0);
    }

    public static LocalTime ofSecondOfDay(long j9, int i9) {
        ChronoField.SECOND_OF_DAY.checkValidValue(j9);
        ChronoField.NANO_OF_SECOND.checkValidValue(i9);
        int i10 = (int) (j9 / 3600);
        long j10 = j9 - (i10 * SECONDS_PER_HOUR);
        return create(i10, (int) (j10 / 60), (int) (j10 - (r0 * 60)), i9);
    }

    public LocalTime minusNanos(long j9) {
        return plusNanos(-(j9 % NANOS_PER_DAY));
    }

    @Override // org.threeten.p305bp.temporal.Temporal
    public LocalTime with(TemporalField temporalField, long j9) {
        if (temporalField instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) temporalField;
            chronoField.checkValidValue(j9);
            switch (C64132.$SwitchMap$org$threeten$bp$temporal$ChronoField[chronoField.ordinal()]) {
                case 1:
                    return withNano((int) j9);
                case 2:
                    return ofNanoOfDay(j9);
                case 3:
                    return withNano(((int) j9) * 1000);
                case 4:
                    return ofNanoOfDay(j9 * 1000);
                case 5:
                    return withNano(((int) j9) * 1000000);
                case 6:
                    return ofNanoOfDay(j9 * 1000000);
                case 7:
                    return withSecond((int) j9);
                case 8:
                    return plusSeconds(j9 - toSecondOfDay());
                case 9:
                    return withMinute((int) j9);
                case 10:
                    return plusMinutes(j9 - ((this.hour * 60) + this.minute));
                case 11:
                    return plusHours(j9 - (this.hour % JSONReader.f5907J));
                case 12:
                    if (j9 == 12) {
                        j9 = 0;
                    }
                    return plusHours(j9 - (this.hour % JSONReader.f5907J));
                case 13:
                    return withHour((int) j9);
                case 14:
                    if (j9 == 24) {
                        j9 = 0;
                    }
                    return withHour((int) j9);
                case 15:
                    return plusHours((j9 - (this.hour / JSONReader.f5907J)) * 12);
                default:
                    throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
            }
        }
        return (LocalTime) temporalField.adjustInto(this, j9);
    }

    /* renamed from: of */
    public static LocalTime m21345of(int i9, int i10, int i11, int i12) {
        ChronoField.HOUR_OF_DAY.checkValidValue(i9);
        ChronoField.MINUTE_OF_HOUR.checkValidValue(i10);
        ChronoField.SECOND_OF_MINUTE.checkValidValue(i11);
        ChronoField.NANO_OF_SECOND.checkValidValue(i12);
        return create(i9, i10, i11, i12);
    }
}
