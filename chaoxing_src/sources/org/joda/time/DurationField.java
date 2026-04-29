package org.joda.time;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class DurationField implements Comparable<DurationField> {
    public abstract long add(long j11, int i11);

    public abstract long add(long j11, long j12);

    public abstract int getDifference(long j11, long j12);

    public abstract long getDifferenceAsLong(long j11, long j12);

    public abstract long getMillis(int i11);

    public abstract long getMillis(int i11, long j11);

    public abstract long getMillis(long j11);

    public abstract long getMillis(long j11, long j12);

    public abstract String getName();

    public abstract DurationFieldType getType();

    public abstract long getUnitMillis();

    public abstract int getValue(long j11);

    public abstract int getValue(long j11, long j12);

    public abstract long getValueAsLong(long j11);

    public abstract long getValueAsLong(long j11, long j12);

    public abstract boolean isPrecise();

    public abstract boolean isSupported();

    public long subtract(long j11, int i11) {
        return i11 == Integer.MIN_VALUE ? subtract(j11, i11) : add(j11, -i11);
    }

    public abstract String toString();

    public long subtract(long j11, long j12) {
        if (j12 != Long.MIN_VALUE) {
            return add(j11, -j12);
        }
        throw new ArithmeticException("Long.MIN_VALUE cannot be negated");
    }
}
