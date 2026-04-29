package org.joda.time.field;

import org.joda.time.DurationField;
import org.joda.time.DurationFieldType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class DecoratedDurationField extends BaseDurationField {
    private static final long serialVersionUID = 8019982251647420015L;
    private final DurationField iField;

    @Override // org.joda.time.DurationField
    public long add(long j11, int i11) {
        return this.iField.add(j11, i11);
    }

    @Override // org.joda.time.DurationField
    public long getMillis(int i11, long j11) {
        return this.iField.getMillis(i11, j11);
    }

    @Override // org.joda.time.DurationField
    public long add(long j11, long j12) {
        return this.iField.add(j11, j12);
    }

    @Override // org.joda.time.DurationField
    public long getDifferenceAsLong(long j11, long j12) {
        return this.iField.getDifferenceAsLong(j11, j12);
    }

    @Override // org.joda.time.DurationField
    public long getMillis(long j11, long j12) {
        return this.iField.getMillis(j11, j12);
    }

    @Override // org.joda.time.DurationField
    public long getUnitMillis() {
        return this.iField.getUnitMillis();
    }

    @Override // org.joda.time.DurationField
    public long getValueAsLong(long j11, long j12) {
        return this.iField.getValueAsLong(j11, j12);
    }

    public final DurationField getWrappedField() {
        return this.iField;
    }

    @Override // org.joda.time.DurationField
    public boolean isPrecise() {
        return this.iField.isPrecise();
    }

    public DecoratedDurationField(DurationField durationField, DurationFieldType durationFieldType) {
        super(durationFieldType);
        if (durationField != null) {
            if (durationField.isSupported()) {
                this.iField = durationField;
                return;
            }
            throw new IllegalArgumentException("The field must be supported");
        }
        throw new IllegalArgumentException("The field must not be null");
    }
}
