package org.joda.time;

import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class DateTimeField {
    public abstract long add(long j11, int i11);

    public abstract long add(long j11, long j12);

    public abstract int[] add(ReadablePartial readablePartial, int i11, int[] iArr, int i12);

    public abstract long addWrapField(long j11, int i11);

    public abstract int[] addWrapField(ReadablePartial readablePartial, int i11, int[] iArr, int i12);

    public abstract int[] addWrapPartial(ReadablePartial readablePartial, int i11, int[] iArr, int i12);

    public abstract int get(long j11);

    public abstract String getAsShortText(int i11, Locale locale);

    public abstract String getAsShortText(long j11);

    public abstract String getAsShortText(long j11, Locale locale);

    public abstract String getAsShortText(ReadablePartial readablePartial, int i11, Locale locale);

    public abstract String getAsShortText(ReadablePartial readablePartial, Locale locale);

    public abstract String getAsText(int i11, Locale locale);

    public abstract String getAsText(long j11);

    public abstract String getAsText(long j11, Locale locale);

    public abstract String getAsText(ReadablePartial readablePartial, int i11, Locale locale);

    public abstract String getAsText(ReadablePartial readablePartial, Locale locale);

    public abstract int getDifference(long j11, long j12);

    public abstract long getDifferenceAsLong(long j11, long j12);

    public abstract DurationField getDurationField();

    public abstract int getLeapAmount(long j11);

    public abstract DurationField getLeapDurationField();

    public abstract int getMaximumShortTextLength(Locale locale);

    public abstract int getMaximumTextLength(Locale locale);

    public abstract int getMaximumValue();

    public abstract int getMaximumValue(long j11);

    public abstract int getMaximumValue(ReadablePartial readablePartial);

    public abstract int getMaximumValue(ReadablePartial readablePartial, int[] iArr);

    public abstract int getMinimumValue();

    public abstract int getMinimumValue(long j11);

    public abstract int getMinimumValue(ReadablePartial readablePartial);

    public abstract int getMinimumValue(ReadablePartial readablePartial, int[] iArr);

    public abstract String getName();

    public abstract DurationField getRangeDurationField();

    public abstract DateTimeFieldType getType();

    public abstract boolean isLeap(long j11);

    public abstract boolean isLenient();

    public abstract boolean isSupported();

    public abstract long remainder(long j11);

    public abstract long roundCeiling(long j11);

    public abstract long roundFloor(long j11);

    public abstract long roundHalfCeiling(long j11);

    public abstract long roundHalfEven(long j11);

    public abstract long roundHalfFloor(long j11);

    public abstract long set(long j11, int i11);

    public abstract long set(long j11, String str);

    public abstract long set(long j11, String str, Locale locale);

    public abstract int[] set(ReadablePartial readablePartial, int i11, int[] iArr, int i12);

    public abstract int[] set(ReadablePartial readablePartial, int i11, int[] iArr, String str, Locale locale);

    public abstract String toString();

    public long setExtended(long j11, int i11) {
        return set(j11, i11);
    }
}
