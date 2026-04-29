package org.threeten.p836bp.temporal;

import java.io.Serializable;
import org.threeten.p836bp.DateTimeException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class ValueRange implements Serializable {
    private static final long serialVersionUID = -7317881728594519368L;
    private final long maxLargest;
    private final long maxSmallest;
    private final long minLargest;
    private final long minSmallest;

    /* renamed from: of */
    public static ValueRange m158367of(long j11, long j12) {
        if (j11 <= j12) {
            return new ValueRange(j11, j11, j12, j12);
        }
        throw new IllegalArgumentException("Minimum value must be less than maximum value");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ValueRange) {
            ValueRange valueRange = (ValueRange) obj;
            if (this.minSmallest == valueRange.minSmallest && this.minLargest == valueRange.minLargest && this.maxSmallest == valueRange.maxSmallest && this.maxLargest == valueRange.maxLargest) {
                return true;
            }
        }
        return false;
    }

    public long getLargestMinimum() {
        return this.minLargest;
    }

    public long getMaximum() {
        return this.maxLargest;
    }

    public long getMinimum() {
        return this.minSmallest;
    }

    public long getSmallestMaximum() {
        return this.maxSmallest;
    }

    public int hashCode() {
        long j11 = this.minSmallest;
        long j12 = this.minLargest;
        long j13 = (j11 + j12) << ((int) (j12 + 16));
        long j14 = this.maxSmallest;
        long j15 = (j13 >> ((int) (j14 + 48))) << ((int) (j14 + 32));
        long j16 = this.maxLargest;
        long j17 = ((j15 >> ((int) (32 + j16))) << ((int) (j16 + 48))) >> 16;
        return (int) (j17 ^ (j17 >>> 32));
    }

    public boolean isFixed() {
        return this.minSmallest == this.minLargest && this.maxSmallest == this.maxLargest;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.minSmallest);
        if (this.minSmallest != this.minLargest) {
            sb2.append('/');
            sb2.append(this.minLargest);
        }
        sb2.append(" - ");
        sb2.append(this.maxSmallest);
        if (this.maxSmallest != this.maxLargest) {
            sb2.append('/');
            sb2.append(this.maxLargest);
        }
        return sb2.toString();
    }

    private ValueRange(long j11, long j12, long j13, long j14) {
        this.minSmallest = j11;
        this.minLargest = j12;
        this.maxSmallest = j13;
        this.maxLargest = j14;
    }

    /* renamed from: of */
    public static ValueRange m158368of(long j11, long j12, long j13) {
        return m158369of(j11, j11, j12, j13);
    }

    public int checkValidIntValue(long j11, TemporalField temporalField) {
        if (isValidIntValue(j11)) {
            return (int) j11;
        }
        throw new DateTimeException("Invalid int value for " + temporalField + ": " + j11);
    }

    public long checkValidValue(long j11, TemporalField temporalField) {
        if (!isValidValue(j11)) {
            if (temporalField != null) {
                throw new DateTimeException("Invalid value for " + temporalField + " (valid values " + this + "): " + j11);
            }
            throw new DateTimeException("Invalid value (valid values " + this + "): " + j11);
        }
        return j11;
    }

    public boolean isIntValue() {
        if (getMinimum() >= -2147483648L && getMaximum() <= 2147483647L) {
            return true;
        }
        return false;
    }

    public boolean isValidIntValue(long j11) {
        if (isIntValue() && isValidValue(j11)) {
            return true;
        }
        return false;
    }

    public boolean isValidValue(long j11) {
        if (j11 >= getMinimum() && j11 <= getMaximum()) {
            return true;
        }
        return false;
    }

    /* renamed from: of */
    public static ValueRange m158369of(long j11, long j12, long j13, long j14) {
        if (j11 > j12) {
            throw new IllegalArgumentException("Smallest minimum value must be less than largest minimum value");
        }
        if (j13 > j14) {
            throw new IllegalArgumentException("Smallest maximum value must be less than largest maximum value");
        }
        if (j12 <= j14) {
            return new ValueRange(j11, j12, j13, j14);
        }
        throw new IllegalArgumentException("Minimum value must be less than maximum value");
    }
}
