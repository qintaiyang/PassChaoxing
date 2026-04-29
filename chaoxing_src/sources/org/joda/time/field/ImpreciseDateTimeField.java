package org.joda.time.field;

import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationField;
import org.joda.time.DurationFieldType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class ImpreciseDateTimeField extends BaseDateTimeField {
    private static final long serialVersionUID = 7190739608550251860L;
    private final DurationField iDurationField;
    final long iUnitMillis;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class LinkedDurationField extends BaseDurationField {
        private static final long serialVersionUID = -203813474600094134L;

        @Override // org.joda.time.DurationField
        public long add(long j11, int i11) {
            return ImpreciseDateTimeField.this.add(j11, i11);
        }

        @Override // org.joda.time.DurationField
        public long getMillis(int i11, long j11) {
            return ImpreciseDateTimeField.this.add(j11, i11) - j11;
        }

        @Override // org.joda.time.DurationField
        public boolean isPrecise() {
            return false;
        }

        public LinkedDurationField(DurationFieldType durationFieldType) {
            super(durationFieldType);
        }

        @Override // org.joda.time.DurationField
        public long add(long j11, long j12) {
            return ImpreciseDateTimeField.this.add(j11, j12);
        }

        @Override // org.joda.time.field.BaseDurationField, org.joda.time.DurationField
        public int getDifference(long j11, long j12) {
            return ImpreciseDateTimeField.this.getDifference(j11, j12);
        }

        @Override // org.joda.time.DurationField
        public long getDifferenceAsLong(long j11, long j12) {
            return ImpreciseDateTimeField.this.getDifferenceAsLong(j11, j12);
        }

        @Override // org.joda.time.DurationField
        public long getMillis(long j11, long j12) {
            return ImpreciseDateTimeField.this.add(j12, j11) - j12;
        }

        @Override // org.joda.time.DurationField
        public long getUnitMillis() {
            return ImpreciseDateTimeField.this.iUnitMillis;
        }

        @Override // org.joda.time.field.BaseDurationField, org.joda.time.DurationField
        public int getValue(long j11, long j12) {
            return ImpreciseDateTimeField.this.getDifference(j11 + j12, j12);
        }

        @Override // org.joda.time.DurationField
        public long getValueAsLong(long j11, long j12) {
            return ImpreciseDateTimeField.this.getDifferenceAsLong(j11 + j12, j12);
        }
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public abstract long add(long j11, int i11);

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public abstract long add(long j11, long j12);

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public abstract int get(long j11);

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public abstract DurationField getRangeDurationField();

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public abstract long roundFloor(long j11);

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public abstract long set(long j11, int i11);

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public long getDifferenceAsLong(long j11, long j12) {
        if (j11 < j12) {
            return -getDifferenceAsLong(j12, j11);
        }
        long j13 = (j11 - j12) / this.iUnitMillis;
        if (add(j12, j13) >= j11) {
            if (add(j12, j13) > j11) {
                do {
                    j13--;
                } while (add(j12, j13) > j11);
            }
            return j13;
        }
        while (true) {
            long j14 = j13 + 1;
            if (add(j12, j14) > j11) {
                return j13;
            }
            j13 = j14;
        }
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public final DurationField getDurationField() {
        return this.iDurationField;
    }

    public final long getDurationUnitMillis() {
        return this.iUnitMillis;
    }

    public ImpreciseDateTimeField(DateTimeFieldType dateTimeFieldType, long j11) {
        super(dateTimeFieldType);
        this.iUnitMillis = j11;
        this.iDurationField = new LinkedDurationField(dateTimeFieldType.getDurationType());
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public int getDifference(long j11, long j12) {
        return FieldUtils.safeToInt(getDifferenceAsLong(j11, j12));
    }
}
