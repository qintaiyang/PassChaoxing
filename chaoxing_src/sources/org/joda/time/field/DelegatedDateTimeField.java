package org.joda.time.field;

import java.io.Serializable;
import java.util.Locale;
import org.joda.time.DateTimeField;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationField;
import org.joda.time.ReadablePartial;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class DelegatedDateTimeField extends DateTimeField implements Serializable {
    private static final long serialVersionUID = -4730164440214502503L;
    private final DateTimeField iField;
    private final DurationField iRangeDurationField;
    private final DateTimeFieldType iType;

    public DelegatedDateTimeField(DateTimeField dateTimeField) {
        this(dateTimeField, null);
    }

    @Override // org.joda.time.DateTimeField
    public long add(long j11, int i11) {
        return this.iField.add(j11, i11);
    }

    @Override // org.joda.time.DateTimeField
    public long addWrapField(long j11, int i11) {
        return this.iField.addWrapField(j11, i11);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsShortText(long j11, Locale locale) {
        return this.iField.getAsShortText(j11, locale);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsText(long j11, Locale locale) {
        return this.iField.getAsText(j11, locale);
    }

    @Override // org.joda.time.DateTimeField
    public int getMaximumValue() {
        return this.iField.getMaximumValue();
    }

    @Override // org.joda.time.DateTimeField
    public int getMinimumValue() {
        return this.iField.getMinimumValue();
    }

    @Override // org.joda.time.DateTimeField
    public long set(long j11, int i11) {
        return this.iField.set(j11, i11);
    }

    public DelegatedDateTimeField(DateTimeField dateTimeField, DateTimeFieldType dateTimeFieldType) {
        this(dateTimeField, null, dateTimeFieldType);
    }

    @Override // org.joda.time.DateTimeField
    public long add(long j11, long j12) {
        return this.iField.add(j11, j12);
    }

    @Override // org.joda.time.DateTimeField
    public int[] addWrapField(ReadablePartial readablePartial, int i11, int[] iArr, int i12) {
        return this.iField.addWrapField(readablePartial, i11, iArr, i12);
    }

    @Override // org.joda.time.DateTimeField
    public int[] addWrapPartial(ReadablePartial readablePartial, int i11, int[] iArr, int i12) {
        return this.iField.addWrapPartial(readablePartial, i11, iArr, i12);
    }

    @Override // org.joda.time.DateTimeField
    public int get(long j11) {
        return this.iField.get(j11);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsShortText(long j11) {
        return this.iField.getAsShortText(j11);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsText(long j11) {
        return this.iField.getAsText(j11);
    }

    @Override // org.joda.time.DateTimeField
    public int getDifference(long j11, long j12) {
        return this.iField.getDifference(j11, j12);
    }

    @Override // org.joda.time.DateTimeField
    public long getDifferenceAsLong(long j11, long j12) {
        return this.iField.getDifferenceAsLong(j11, j12);
    }

    @Override // org.joda.time.DateTimeField
    public DurationField getDurationField() {
        return this.iField.getDurationField();
    }

    @Override // org.joda.time.DateTimeField
    public int getLeapAmount(long j11) {
        return this.iField.getLeapAmount(j11);
    }

    @Override // org.joda.time.DateTimeField
    public DurationField getLeapDurationField() {
        return this.iField.getLeapDurationField();
    }

    @Override // org.joda.time.DateTimeField
    public int getMaximumShortTextLength(Locale locale) {
        return this.iField.getMaximumShortTextLength(locale);
    }

    @Override // org.joda.time.DateTimeField
    public int getMaximumTextLength(Locale locale) {
        return this.iField.getMaximumTextLength(locale);
    }

    @Override // org.joda.time.DateTimeField
    public int getMaximumValue(long j11) {
        return this.iField.getMaximumValue(j11);
    }

    @Override // org.joda.time.DateTimeField
    public int getMinimumValue(long j11) {
        return this.iField.getMinimumValue(j11);
    }

    @Override // org.joda.time.DateTimeField
    public String getName() {
        return this.iType.getName();
    }

    @Override // org.joda.time.DateTimeField
    public DurationField getRangeDurationField() {
        DurationField durationField = this.iRangeDurationField;
        return durationField != null ? durationField : this.iField.getRangeDurationField();
    }

    @Override // org.joda.time.DateTimeField
    public DateTimeFieldType getType() {
        return this.iType;
    }

    public final DateTimeField getWrappedField() {
        return this.iField;
    }

    @Override // org.joda.time.DateTimeField
    public boolean isLeap(long j11) {
        return this.iField.isLeap(j11);
    }

    @Override // org.joda.time.DateTimeField
    public boolean isLenient() {
        return this.iField.isLenient();
    }

    @Override // org.joda.time.DateTimeField
    public boolean isSupported() {
        return this.iField.isSupported();
    }

    @Override // org.joda.time.DateTimeField
    public long remainder(long j11) {
        return this.iField.remainder(j11);
    }

    @Override // org.joda.time.DateTimeField
    public long roundCeiling(long j11) {
        return this.iField.roundCeiling(j11);
    }

    @Override // org.joda.time.DateTimeField
    public long roundFloor(long j11) {
        return this.iField.roundFloor(j11);
    }

    @Override // org.joda.time.DateTimeField
    public long roundHalfCeiling(long j11) {
        return this.iField.roundHalfCeiling(j11);
    }

    @Override // org.joda.time.DateTimeField
    public long roundHalfEven(long j11) {
        return this.iField.roundHalfEven(j11);
    }

    @Override // org.joda.time.DateTimeField
    public long roundHalfFloor(long j11) {
        return this.iField.roundHalfFloor(j11);
    }

    @Override // org.joda.time.DateTimeField
    public long set(long j11, String str, Locale locale) {
        return this.iField.set(j11, str, locale);
    }

    @Override // org.joda.time.DateTimeField
    public String toString() {
        return "DateTimeField[" + getName() + ']';
    }

    public DelegatedDateTimeField(DateTimeField dateTimeField, DurationField durationField, DateTimeFieldType dateTimeFieldType) {
        if (dateTimeField != null) {
            this.iField = dateTimeField;
            this.iRangeDurationField = durationField;
            this.iType = dateTimeFieldType == null ? dateTimeField.getType() : dateTimeFieldType;
            return;
        }
        throw new IllegalArgumentException("The field must not be null");
    }

    @Override // org.joda.time.DateTimeField
    public int[] add(ReadablePartial readablePartial, int i11, int[] iArr, int i12) {
        return this.iField.add(readablePartial, i11, iArr, i12);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsShortText(ReadablePartial readablePartial, int i11, Locale locale) {
        return this.iField.getAsShortText(readablePartial, i11, locale);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsText(ReadablePartial readablePartial, int i11, Locale locale) {
        return this.iField.getAsText(readablePartial, i11, locale);
    }

    @Override // org.joda.time.DateTimeField
    public int getMaximumValue(ReadablePartial readablePartial) {
        return this.iField.getMaximumValue(readablePartial);
    }

    @Override // org.joda.time.DateTimeField
    public int getMinimumValue(ReadablePartial readablePartial) {
        return this.iField.getMinimumValue(readablePartial);
    }

    @Override // org.joda.time.DateTimeField
    public long set(long j11, String str) {
        return this.iField.set(j11, str);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsShortText(ReadablePartial readablePartial, Locale locale) {
        return this.iField.getAsShortText(readablePartial, locale);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsText(ReadablePartial readablePartial, Locale locale) {
        return this.iField.getAsText(readablePartial, locale);
    }

    @Override // org.joda.time.DateTimeField
    public int getMaximumValue(ReadablePartial readablePartial, int[] iArr) {
        return this.iField.getMaximumValue(readablePartial, iArr);
    }

    @Override // org.joda.time.DateTimeField
    public int getMinimumValue(ReadablePartial readablePartial, int[] iArr) {
        return this.iField.getMinimumValue(readablePartial, iArr);
    }

    @Override // org.joda.time.DateTimeField
    public int[] set(ReadablePartial readablePartial, int i11, int[] iArr, int i12) {
        return this.iField.set(readablePartial, i11, iArr, i12);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsShortText(int i11, Locale locale) {
        return this.iField.getAsShortText(i11, locale);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsText(int i11, Locale locale) {
        return this.iField.getAsText(i11, locale);
    }

    @Override // org.joda.time.DateTimeField
    public int[] set(ReadablePartial readablePartial, int i11, int[] iArr, String str, Locale locale) {
        return this.iField.set(readablePartial, i11, iArr, str, locale);
    }
}
