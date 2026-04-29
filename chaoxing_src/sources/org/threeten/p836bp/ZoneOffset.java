package org.threeten.p836bp;

import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.xiaomi.mipush.sdk.Constants;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.threeten.p836bp.jdk8.Jdk8Methods;
import org.threeten.p836bp.temporal.ChronoField;
import org.threeten.p836bp.temporal.Temporal;
import org.threeten.p836bp.temporal.TemporalAccessor;
import org.threeten.p836bp.temporal.TemporalAdjuster;
import org.threeten.p836bp.temporal.TemporalField;
import org.threeten.p836bp.temporal.TemporalQueries;
import org.threeten.p836bp.temporal.TemporalQuery;
import org.threeten.p836bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.p836bp.temporal.ValueRange;
import org.threeten.p836bp.zone.ZoneRules;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class ZoneOffset extends ZoneId implements TemporalAccessor, TemporalAdjuster, Comparable<ZoneOffset>, Serializable {
    private static final int MINUTES_PER_HOUR = 60;
    private static final int SECONDS_PER_HOUR = 3600;
    private static final int SECONDS_PER_MINUTE = 60;
    private static final long serialVersionUID = 2357656521762053153L;

    /* renamed from: id */
    private final transient String f141563id;
    private final int totalSeconds;
    public static final TemporalQuery<ZoneOffset> FROM = new TemporalQuery<ZoneOffset>() { // from class: org.threeten.bp.ZoneOffset.1
        @Override // org.threeten.p836bp.temporal.TemporalQuery
        public ZoneOffset queryFrom(TemporalAccessor temporalAccessor) {
            return ZoneOffset.from(temporalAccessor);
        }
    };
    private static final ConcurrentMap<Integer, ZoneOffset> SECONDS_CACHE = new ConcurrentHashMap(16, 0.75f, 4);
    private static final ConcurrentMap<String, ZoneOffset> ID_CACHE = new ConcurrentHashMap(16, 0.75f, 4);
    public static final ZoneOffset UTC = ofTotalSeconds(0);
    public static final ZoneOffset MIN = ofTotalSeconds(-64800);
    private static final int MAX_SECONDS = 64800;
    public static final ZoneOffset MAX = ofTotalSeconds(MAX_SECONDS);

    public static ZoneOffset ofHours(int i11) {
        return ofHoursMinutesSeconds(i11, 0, 0);
    }

    public static ZoneOffset ofHoursMinutes(int i11, int i12) {
        return ofHoursMinutesSeconds(i11, i12, 0);
    }

    @Override // org.threeten.p836bp.ZoneId
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZoneOffset) && this.totalSeconds == ((ZoneOffset) obj).totalSeconds;
    }

    private static String buildId(int i11) {
        if (i11 == 0) {
            return "Z";
        }
        int iAbs = Math.abs(i11);
        StringBuilder sb2 = new StringBuilder();
        int i12 = iAbs / 3600;
        int i13 = (iAbs / 60) % 60;
        sb2.append(i11 < 0 ? Constants.ACCEPT_TIME_SEPARATOR_SERVER : "+");
        sb2.append(i12 < 10 ? "0" : "");
        sb2.append(i12);
        String str = Constants.COLON_SEPARATOR;
        sb2.append(i13 < 10 ? ":0" : Constants.COLON_SEPARATOR);
        sb2.append(i13);
        int i14 = iAbs % 60;
        if (i14 != 0) {
            if (i14 < 10) {
                str = ":0";
            }
            sb2.append(str);
            sb2.append(i14);
        }
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c2  */
    /* renamed from: of */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ZoneOffset m158348of(String str) {
        int number;
        int number2;
        int number3;
        char cCharAt;
        Jdk8Methods.requireNonNull(str, "offsetId");
        ZoneOffset zoneOffset = ID_CACHE.get(str);
        if (zoneOffset != null) {
            return zoneOffset;
        }
        int length = str.length();
        if (length != 2) {
            if (length != 3) {
                if (length == 5) {
                    number = parseNumber(str, 1, false);
                    number2 = parseNumber(str, 3, false);
                } else {
                    if (length != 6) {
                        if (length == 7) {
                            number = parseNumber(str, 1, false);
                            number2 = parseNumber(str, 3, false);
                            number3 = parseNumber(str, 5, false);
                        } else {
                            if (length != 9) {
                                throw new DateTimeException("Invalid ID for ZoneOffset, invalid format: " + str);
                            }
                            number = parseNumber(str, 1, false);
                            number2 = parseNumber(str, 4, true);
                            number3 = parseNumber(str, 7, true);
                        }
                        cCharAt = str.charAt(0);
                        if (cCharAt != '+' || cCharAt == '-') {
                            return cCharAt == '-' ? ofHoursMinutesSeconds(-number, -number2, -number3) : ofHoursMinutesSeconds(number, number2, number3);
                        }
                        throw new DateTimeException("Invalid ID for ZoneOffset, plus/minus not found when expected: " + str);
                    }
                    number = parseNumber(str, 1, false);
                    number2 = parseNumber(str, 4, true);
                }
            }
            number3 = 0;
            cCharAt = str.charAt(0);
            if (cCharAt != '+') {
            }
            if (cCharAt == '-') {
            }
        } else {
            str = str.charAt(0) + "0" + str.charAt(1);
        }
        number = parseNumber(str, 1, false);
        number2 = 0;
        number3 = 0;
        cCharAt = str.charAt(0);
        if (cCharAt != '+') {
        }
        if (cCharAt == '-') {
        }
    }

    private static int parseNumber(CharSequence charSequence, int i11, boolean z11) {
        if (z11 && charSequence.charAt(i11 - 1) != ':') {
            throw new DateTimeException("Invalid ID for ZoneOffset, colon not found when expected: " + ((Object) charSequence));
        }
        char cCharAt = charSequence.charAt(i11);
        char cCharAt2 = charSequence.charAt(i11 + 1);
        if (cCharAt >= '0' && cCharAt <= '9' && cCharAt2 >= '0' && cCharAt2 <= '9') {
            return ((cCharAt - '0') * 10) + (cCharAt2 - '0');
        }
        throw new DateTimeException("Invalid ID for ZoneOffset, non numeric characters found: " + ((Object) charSequence));
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private static int totalSeconds(int i11, int i12, int i13) {
        return (i11 * 3600) + (i12 * 60) + i13;
    }

    private static void validate(int i11, int i12, int i13) {
        if (i11 < -18 || i11 > 18) {
            throw new DateTimeException("Zone offset hours not in valid range: value " + i11 + " is not in the range -18 to 18");
        }
        if (i11 > 0) {
            if (i12 < 0 || i13 < 0) {
                throw new DateTimeException("Zone offset minutes and seconds must be positive because hours is positive");
            }
        } else if (i11 < 0) {
            if (i12 > 0 || i13 > 0) {
                throw new DateTimeException("Zone offset minutes and seconds must be negative because hours is negative");
            }
        } else if ((i12 > 0 && i13 < 0) || (i12 < 0 && i13 > 0)) {
            throw new DateTimeException("Zone offset minutes and seconds must have the same sign");
        }
        if (Math.abs(i12) > 59) {
            throw new DateTimeException("Zone offset minutes not in valid range: abs(value) " + Math.abs(i12) + " is not in the range 0 to 59");
        }
        if (Math.abs(i13) > 59) {
            throw new DateTimeException("Zone offset seconds not in valid range: abs(value) " + Math.abs(i13) + " is not in the range 0 to 59");
        }
        if (Math.abs(i11) == 18) {
            if (Math.abs(i12) > 0 || Math.abs(i13) > 0) {
                throw new DateTimeException("Zone offset not in valid range: -18:00 to +18:00");
            }
        }
    }

    private Object writeReplace() {
        return new Ser((byte) 8, this);
    }

    @Override // org.threeten.p836bp.temporal.TemporalAdjuster
    public Temporal adjustInto(Temporal temporal) {
        return temporal.with(ChronoField.OFFSET_SECONDS, this.totalSeconds);
    }

    @Override // java.lang.Comparable
    public int compareTo(ZoneOffset zoneOffset) {
        return zoneOffset.totalSeconds - this.totalSeconds;
    }

    @Override // org.threeten.p836bp.temporal.TemporalAccessor
    public int get(TemporalField temporalField) {
        if (temporalField == ChronoField.OFFSET_SECONDS) {
            return this.totalSeconds;
        }
        if (!(temporalField instanceof ChronoField)) {
            return range(temporalField).checkValidIntValue(getLong(temporalField), temporalField);
        }
        throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
    }

    @Override // org.threeten.p836bp.ZoneId
    public String getId() {
        return this.f141563id;
    }

    @Override // org.threeten.p836bp.temporal.TemporalAccessor
    public long getLong(TemporalField temporalField) {
        if (temporalField == ChronoField.OFFSET_SECONDS) {
            return this.totalSeconds;
        }
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.getFrom(this);
        }
        throw new DateTimeException("Unsupported field: " + temporalField);
    }

    public int getTotalSeconds() {
        return this.totalSeconds;
    }

    @Override // org.threeten.p836bp.ZoneId
    public int hashCode() {
        return this.totalSeconds;
    }

    @Override // org.threeten.p836bp.temporal.TemporalAccessor
    public boolean isSupported(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField == ChronoField.OFFSET_SECONDS : temporalField != null && temporalField.isSupportedBy(this);
    }

    @Override // org.threeten.p836bp.temporal.TemporalAccessor
    public ValueRange range(TemporalField temporalField) {
        if (temporalField == ChronoField.OFFSET_SECONDS) {
            return temporalField.range();
        }
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.rangeRefinedBy(this);
        }
        throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
    }

    @Override // org.threeten.p836bp.ZoneId
    public String toString() {
        return this.f141563id;
    }

    @Override // org.threeten.p836bp.ZoneId
    public void write(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(8);
        writeExternal(dataOutput);
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        int i11 = this.totalSeconds;
        int i12 = i11 % 900 == 0 ? i11 / 900 : 127;
        dataOutput.writeByte(i12);
        if (i12 == 127) {
            dataOutput.writeInt(i11);
        }
    }

    private ZoneOffset(int i11) {
        this.totalSeconds = i11;
        this.f141563id = buildId(i11);
    }

    public static ZoneOffset from(TemporalAccessor temporalAccessor) {
        ZoneOffset zoneOffset = (ZoneOffset) temporalAccessor.query(TemporalQueries.offset());
        if (zoneOffset != null) {
            return zoneOffset;
        }
        throw new DateTimeException("Unable to obtain ZoneOffset from TemporalAccessor: " + temporalAccessor + ", type " + temporalAccessor.getClass().getName());
    }

    public static ZoneOffset ofHoursMinutesSeconds(int i11, int i12, int i13) {
        validate(i11, i12, i13);
        return ofTotalSeconds(totalSeconds(i11, i12, i13));
    }

    public static ZoneOffset ofTotalSeconds(int i11) {
        if (Math.abs(i11) <= MAX_SECONDS) {
            if (i11 % 900 == 0) {
                Integer numValueOf = Integer.valueOf(i11);
                ConcurrentMap<Integer, ZoneOffset> concurrentMap = SECONDS_CACHE;
                ZoneOffset zoneOffset = concurrentMap.get(numValueOf);
                if (zoneOffset == null) {
                    concurrentMap.putIfAbsent(numValueOf, new ZoneOffset(i11));
                    ZoneOffset zoneOffset2 = concurrentMap.get(numValueOf);
                    ID_CACHE.putIfAbsent(zoneOffset2.getId(), zoneOffset2);
                    return zoneOffset2;
                }
                return zoneOffset;
            }
            return new ZoneOffset(i11);
        }
        throw new DateTimeException("Zone offset not in valid range: -18:00 to +18:00");
    }

    public static ZoneOffset readExternal(DataInput dataInput) throws IOException {
        byte b11 = dataInput.readByte();
        if (b11 == Byte.MAX_VALUE) {
            return ofTotalSeconds(dataInput.readInt());
        }
        return ofTotalSeconds(b11 * ISO7816.INS_GET_CHALLENGE);
    }

    @Override // org.threeten.p836bp.ZoneId
    public ZoneRules getRules() {
        return ZoneRules.m158374of(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.threeten.p836bp.temporal.TemporalAccessor
    public <R> R query(TemporalQuery<R> temporalQuery) {
        if (temporalQuery != TemporalQueries.offset() && temporalQuery != TemporalQueries.zone()) {
            if (temporalQuery != TemporalQueries.localDate() && temporalQuery != TemporalQueries.localTime() && temporalQuery != TemporalQueries.precision() && temporalQuery != TemporalQueries.chronology() && temporalQuery != TemporalQueries.zoneId()) {
                return temporalQuery.queryFrom(this);
            }
            return null;
        }
        return this;
    }
}
