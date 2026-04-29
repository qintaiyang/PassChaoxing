package org.joda.time.field;

import java.io.Serializable;
import org.joda.time.DurationField;
import org.joda.time.DurationFieldType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class DelegatedDurationField extends DurationField implements Serializable {
    private static final long serialVersionUID = -5576443481242007829L;
    private final DurationField iField;
    private final DurationFieldType iType;

    public DelegatedDurationField(DurationField durationField) {
        this(durationField, null);
    }

    @Override // org.joda.time.DurationField
    public long add(long j11, int i11) {
        return this.iField.add(j11, i11);
    }

    @Override // org.joda.time.DurationField
    public long getMillis(int i11) {
        return this.iField.getMillis(i11);
    }

    @Override // org.joda.time.DurationField
    public int getValue(long j11) {
        return this.iField.getValue(j11);
    }

    @Override // org.joda.time.DurationField
    public long getValueAsLong(long j11) {
        return this.iField.getValueAsLong(j11);
    }

    public DelegatedDurationField(DurationField durationField, DurationFieldType durationFieldType) {
        if (durationField == null) {
            throw new IllegalArgumentException("The field must not be null");
        }
        this.iField = durationField;
        this.iType = durationFieldType == null ? durationField.getType() : durationFieldType;
    }

    @Override // org.joda.time.DurationField
    public long add(long j11, long j12) {
        return this.iField.add(j11, j12);
    }

    @Override // java.lang.Comparable
    public int compareTo(DurationField durationField) {
        return this.iField.compareTo(durationField);
    }

    public boolean equals(Object obj) {
        if (obj instanceof DelegatedDurationField) {
            return this.iField.equals(((DelegatedDurationField) obj).iField);
        }
        return false;
    }

    @Override // org.joda.time.DurationField
    public int getDifference(long j11, long j12) {
        return this.iField.getDifference(j11, j12);
    }

    @Override // org.joda.time.DurationField
    public long getDifferenceAsLong(long j11, long j12) {
        return this.iField.getDifferenceAsLong(j11, j12);
    }

    @Override // org.joda.time.DurationField
    public long getMillis(long j11) {
        return this.iField.getMillis(j11);
    }

    @Override // org.joda.time.DurationField
    public String getName() {
        return this.iType.getName();
    }

    @Override // org.joda.time.DurationField
    public DurationFieldType getType() {
        return this.iType;
    }

    @Override // org.joda.time.DurationField
    public long getUnitMillis() {
        return this.iField.getUnitMillis();
    }

    @Override // org.joda.time.DurationField
    public int getValue(long j11, long j12) {
        return this.iField.getValue(j11, j12);
    }

    @Override // org.joda.time.DurationField
    public long getValueAsLong(long j11, long j12) {
        return this.iField.getValueAsLong(j11, j12);
    }

    public final DurationField getWrappedField() {
        return this.iField;
    }

    public int hashCode() {
        return this.iField.hashCode() ^ this.iType.hashCode();
    }

    @Override // org.joda.time.DurationField
    public boolean isPrecise() {
        return this.iField.isPrecise();
    }

    @Override // org.joda.time.DurationField
    public boolean isSupported() {
        return this.iField.isSupported();
    }

    @Override // org.joda.time.DurationField
    public String toString() {
        if (this.iType == null) {
            return this.iField.toString();
        }
        return "DurationField[" + this.iType + ']';
    }

    @Override // org.joda.time.DurationField
    public long getMillis(int i11, long j11) {
        return this.iField.getMillis(i11, j11);
    }

    @Override // org.joda.time.DurationField
    public long getMillis(long j11, long j12) {
        return this.iField.getMillis(j11, j12);
    }
}
