package org.joda.time.field;

import org.joda.time.DurationField;
import org.joda.time.DurationFieldType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ScaledDurationField extends DecoratedDurationField {
    private static final long serialVersionUID = -3205227092378684157L;
    private final int iScalar;

    @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.DurationField
    public long add(long j11, int i11) {
        return getWrappedField().add(j11, i11 * this.iScalar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ScaledDurationField) {
            ScaledDurationField scaledDurationField = (ScaledDurationField) obj;
            if (getWrappedField().equals(scaledDurationField.getWrappedField()) && getType() == scaledDurationField.getType() && this.iScalar == scaledDurationField.iScalar) {
                return true;
            }
        }
        return false;
    }

    @Override // org.joda.time.field.BaseDurationField, org.joda.time.DurationField
    public long getMillis(int i11) {
        return getWrappedField().getMillis(i11 * this.iScalar);
    }

    @Override // org.joda.time.field.BaseDurationField, org.joda.time.DurationField
    public int getValue(long j11) {
        return getWrappedField().getValue(j11) / this.iScalar;
    }

    @Override // org.joda.time.field.BaseDurationField, org.joda.time.DurationField
    public long getValueAsLong(long j11) {
        return getWrappedField().getValueAsLong(j11) / this.iScalar;
    }

    public int getScalar() {
        return this.iScalar;
    }

    @Override // org.joda.time.field.BaseDurationField, org.joda.time.DurationField
    public int getValue(long j11, long j12) {
        return getWrappedField().getValue(j11, j12) / this.iScalar;
    }

    @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.DurationField
    public long getValueAsLong(long j11, long j12) {
        return getWrappedField().getValueAsLong(j11, j12) / this.iScalar;
    }

    public int hashCode() {
        long j11 = this.iScalar;
        return ((int) (j11 ^ (j11 >>> 32))) + getType().hashCode() + getWrappedField().hashCode();
    }

    public ScaledDurationField(DurationField durationField, DurationFieldType durationFieldType, int i11) {
        super(durationField, durationFieldType);
        if (i11 != 0 && i11 != 1) {
            this.iScalar = i11;
            return;
        }
        throw new IllegalArgumentException("The scalar must not be 0 or 1");
    }

    @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.DurationField
    public long add(long j11, long j12) {
        return getWrappedField().add(j11, FieldUtils.safeMultiply(j12, this.iScalar));
    }

    @Override // org.joda.time.field.BaseDurationField, org.joda.time.DurationField
    public int getDifference(long j11, long j12) {
        return getWrappedField().getDifference(j11, j12) / this.iScalar;
    }

    @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.DurationField
    public long getDifferenceAsLong(long j11, long j12) {
        return getWrappedField().getDifferenceAsLong(j11, j12) / this.iScalar;
    }

    @Override // org.joda.time.field.BaseDurationField, org.joda.time.DurationField
    public long getMillis(long j11) {
        return getWrappedField().getMillis(FieldUtils.safeMultiply(j11, this.iScalar));
    }

    @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.DurationField
    public long getUnitMillis() {
        return getWrappedField().getUnitMillis() * this.iScalar;
    }

    @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.DurationField
    public long getMillis(int i11, long j11) {
        return getWrappedField().getMillis(i11 * this.iScalar, j11);
    }

    @Override // org.joda.time.field.DecoratedDurationField, org.joda.time.DurationField
    public long getMillis(long j11, long j12) {
        return getWrappedField().getMillis(FieldUtils.safeMultiply(j11, this.iScalar), j12);
    }
}
