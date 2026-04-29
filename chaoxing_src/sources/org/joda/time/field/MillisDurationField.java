package org.joda.time.field;

import java.io.Serializable;
import org.joda.time.DurationField;
import org.joda.time.DurationFieldType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MillisDurationField extends DurationField implements Serializable {
    public static final DurationField INSTANCE = new MillisDurationField();
    private static final long serialVersionUID = 2656707858124633367L;

    @Override // org.joda.time.DurationField
    public long add(long j11, int i11) {
        return FieldUtils.safeAdd(j11, i11);
    }

    @Override // org.joda.time.DurationField
    public long getMillis(int i11) {
        return i11;
    }

    @Override // org.joda.time.DurationField
    public int getValue(long j11) {
        return FieldUtils.safeToInt(j11);
    }

    @Override // org.joda.time.DurationField
    public long getValueAsLong(long j11) {
        return j11;
    }

    @Override // org.joda.time.DurationField
    public final boolean isPrecise() {
        return true;
    }

    @Override // org.joda.time.DurationField
    public boolean isSupported() {
        return true;
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // org.joda.time.DurationField
    public long add(long j11, long j12) {
        return FieldUtils.safeAdd(j11, j12);
    }

    @Override // java.lang.Comparable
    public int compareTo(DurationField durationField) {
        long unitMillis = durationField.getUnitMillis();
        long unitMillis2 = getUnitMillis();
        if (unitMillis2 == unitMillis) {
            return 0;
        }
        return unitMillis2 < unitMillis ? -1 : 1;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MillisDurationField) && getUnitMillis() == ((MillisDurationField) obj).getUnitMillis();
    }

    @Override // org.joda.time.DurationField
    public long getMillis(int i11, long j11) {
        return i11;
    }

    @Override // org.joda.time.DurationField
    public String getName() {
        return "millis";
    }

    @Override // org.joda.time.DurationField
    public final long getUnitMillis() {
        return 1L;
    }

    @Override // org.joda.time.DurationField
    public int getValue(long j11, long j12) {
        return FieldUtils.safeToInt(j11);
    }

    @Override // org.joda.time.DurationField
    public long getValueAsLong(long j11, long j12) {
        return j11;
    }

    @Override // org.joda.time.DurationField
    public String toString() {
        return "DurationField[millis]";
    }

    private MillisDurationField() {
    }

    @Override // org.joda.time.DurationField
    public int getDifference(long j11, long j12) {
        return FieldUtils.safeToInt(FieldUtils.safeSubtract(j11, j12));
    }

    @Override // org.joda.time.DurationField
    public long getDifferenceAsLong(long j11, long j12) {
        return FieldUtils.safeSubtract(j11, j12);
    }

    @Override // org.joda.time.DurationField
    public long getMillis(long j11) {
        return j11;
    }

    @Override // org.joda.time.DurationField
    public DurationFieldType getType() {
        return DurationFieldType.millis();
    }

    public int hashCode() {
        return (int) getUnitMillis();
    }

    @Override // org.joda.time.DurationField
    public long getMillis(long j11, long j12) {
        return j11;
    }
}
