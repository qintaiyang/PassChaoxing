package org.joda.time.field;

import org.joda.time.DurationFieldType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class PreciseDurationField extends BaseDurationField {
    private static final long serialVersionUID = -8346152187724495365L;
    private final long iUnitMillis;

    @Override // org.joda.time.DurationField
    public long add(long j11, int i11) {
        return FieldUtils.safeAdd(j11, i11 * this.iUnitMillis);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreciseDurationField) {
            PreciseDurationField preciseDurationField = (PreciseDurationField) obj;
            if (getType() == preciseDurationField.getType() && this.iUnitMillis == preciseDurationField.iUnitMillis) {
                return true;
            }
        }
        return false;
    }

    @Override // org.joda.time.DurationField
    public long getMillis(int i11, long j11) {
        return i11 * this.iUnitMillis;
    }

    @Override // org.joda.time.DurationField
    public final boolean isPrecise() {
        return true;
    }

    @Override // org.joda.time.DurationField
    public long getMillis(long j11, long j12) {
        return FieldUtils.safeMultiply(j11, this.iUnitMillis);
    }

    @Override // org.joda.time.DurationField
    public final long getUnitMillis() {
        return this.iUnitMillis;
    }

    @Override // org.joda.time.DurationField
    public long getValueAsLong(long j11, long j12) {
        return j11 / this.iUnitMillis;
    }

    public int hashCode() {
        long j11 = this.iUnitMillis;
        return ((int) (j11 ^ (j11 >>> 32))) + getType().hashCode();
    }

    public PreciseDurationField(DurationFieldType durationFieldType, long j11) {
        super(durationFieldType);
        this.iUnitMillis = j11;
    }

    @Override // org.joda.time.DurationField
    public long add(long j11, long j12) {
        return FieldUtils.safeAdd(j11, FieldUtils.safeMultiply(j12, this.iUnitMillis));
    }

    @Override // org.joda.time.DurationField
    public long getDifferenceAsLong(long j11, long j12) {
        return FieldUtils.safeSubtract(j11, j12) / this.iUnitMillis;
    }
}
