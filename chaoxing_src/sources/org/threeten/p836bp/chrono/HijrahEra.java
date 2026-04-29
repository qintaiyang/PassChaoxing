package org.threeten.p836bp.chrono;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Locale;
import org.threeten.p836bp.DateTimeException;
import org.threeten.p836bp.format.DateTimeFormatterBuilder;
import org.threeten.p836bp.format.TextStyle;
import org.threeten.p836bp.temporal.ChronoField;
import org.threeten.p836bp.temporal.ChronoUnit;
import org.threeten.p836bp.temporal.Temporal;
import org.threeten.p836bp.temporal.TemporalField;
import org.threeten.p836bp.temporal.TemporalQueries;
import org.threeten.p836bp.temporal.TemporalQuery;
import org.threeten.p836bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.p836bp.temporal.ValueRange;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public enum HijrahEra implements Era {
    BEFORE_AH,
    AH;

    /* renamed from: of */
    public static HijrahEra m158357of(int i11) {
        if (i11 == 0) {
            return BEFORE_AH;
        }
        if (i11 == 1) {
            return AH;
        }
        throw new DateTimeException("HijrahEra not valid");
    }

    private Object writeReplace() {
        return new Ser((byte) 4, this);
    }

    @Override // org.threeten.p836bp.temporal.TemporalAdjuster
    public Temporal adjustInto(Temporal temporal) {
        return temporal.with(ChronoField.ERA, getValue());
    }

    @Override // org.threeten.p836bp.temporal.TemporalAccessor
    public int get(TemporalField temporalField) {
        return temporalField == ChronoField.ERA ? getValue() : range(temporalField).checkValidIntValue(getLong(temporalField), temporalField);
    }

    @Override // org.threeten.p836bp.chrono.Era
    public String getDisplayName(TextStyle textStyle, Locale locale) {
        return new DateTimeFormatterBuilder().appendText(ChronoField.ERA, textStyle).toFormatter(locale).format(this);
    }

    @Override // org.threeten.p836bp.temporal.TemporalAccessor
    public long getLong(TemporalField temporalField) {
        if (temporalField == ChronoField.ERA) {
            return getValue();
        }
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.getFrom(this);
        }
        throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
    }

    @Override // org.threeten.p836bp.temporal.TemporalAccessor
    public boolean isSupported(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField == ChronoField.ERA : temporalField != null && temporalField.isSupportedBy(this);
    }

    public int prolepticYear(int i11) {
        return this == AH ? i11 : 1 - i11;
    }

    @Override // org.threeten.p836bp.temporal.TemporalAccessor
    public ValueRange range(TemporalField temporalField) {
        if (temporalField == ChronoField.ERA) {
            return ValueRange.m158367of(1L, 1L);
        }
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.rangeRefinedBy(this);
        }
        throw new UnsupportedTemporalTypeException("Unsupported field: " + temporalField);
    }

    public static HijrahEra readExternal(DataInput dataInput) throws IOException {
        return m158357of(dataInput.readByte());
    }

    @Override // org.threeten.p836bp.chrono.Era
    public int getValue() {
        return ordinal();
    }

    @Override // org.threeten.p836bp.temporal.TemporalAccessor
    public <R> R query(TemporalQuery<R> temporalQuery) {
        if (temporalQuery == TemporalQueries.precision()) {
            return (R) ChronoUnit.ERAS;
        }
        if (temporalQuery != TemporalQueries.chronology() && temporalQuery != TemporalQueries.zone() && temporalQuery != TemporalQueries.zoneId() && temporalQuery != TemporalQueries.offset() && temporalQuery != TemporalQueries.localDate() && temporalQuery != TemporalQueries.localTime()) {
            return temporalQuery.queryFrom(this);
        }
        return null;
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(getValue());
    }
}
