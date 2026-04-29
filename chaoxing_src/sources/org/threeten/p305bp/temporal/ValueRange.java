package org.threeten.p305bp.temporal;

import java.io.Serializable;
import org.threeten.p305bp.DateTimeException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class ValueRange implements Serializable {
    private static final long serialVersionUID = -7317881728594519368L;
    private final long maxLargest;
    private final long maxSmallest;
    private final long minLargest;
    private final long minSmallest;

    /* renamed from: of */
    public static ValueRange m21379of(long j9, long j10) {
        if (j9 <= j10) {
            return new ValueRange(j9, j9, j10, j10);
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
        long j9 = this.minSmallest;
        long j10 = this.minLargest;
        long j11 = (j9 + j10) << ((int) (j10 + 16));
        long j12 = this.maxSmallest;
        long j13 = (j11 >> ((int) (j12 + 48))) << ((int) (j12 + 32));
        long j14 = this.maxLargest;
        long j15 = ((j13 >> ((int) (32 + j14))) << ((int) (j14 + 48))) >> 16;
        return (int) (j15 ^ (j15 >>> 32));
    }

    public boolean isFixed() {
        return this.minSmallest == this.minLargest && this.maxSmallest == this.maxLargest;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.minSmallest);
        if (this.minSmallest != this.minLargest) {
            sb.append('/');
            sb.append(this.minLargest);
        }
        sb.append(" - ");
        sb.append(this.maxSmallest);
        if (this.maxSmallest != this.maxLargest) {
            sb.append('/');
            sb.append(this.maxLargest);
        }
        return sb.toString();
    }

    private ValueRange(long j9, long j10, long j11, long j12) {
        this.minSmallest = j9;
        this.minLargest = j10;
        this.maxSmallest = j11;
        this.maxLargest = j12;
    }

    /* renamed from: of */
    public static ValueRange m21380of(long j9, long j10, long j11) {
        return m21381of(j9, j9, j10, j11);
    }

    public int checkValidIntValue(long j9, TemporalField temporalField) {
        if (isValidIntValue(j9)) {
            return (int) j9;
        }
        throw new DateTimeException("Invalid int value for " + temporalField + ": " + j9);
    }

    public long checkValidValue(long j9, TemporalField temporalField) {
        if (!isValidValue(j9)) {
            if (temporalField != null) {
                throw new DateTimeException("Invalid value for " + temporalField + " (valid values " + this + "): " + j9);
            }
            throw new DateTimeException("Invalid value (valid values " + this + "): " + j9);
        }
        return j9;
    }

    public boolean isIntValue() {
        if (getMinimum() >= -2147483648L && getMaximum() <= 2147483647L) {
            return true;
        }
        return false;
    }

    public boolean isValidIntValue(long j9) {
        if (isIntValue() && isValidValue(j9)) {
            return true;
        }
        return false;
    }

    public boolean isValidValue(long j9) {
        if (j9 >= getMinimum() && j9 <= getMaximum()) {
            return true;
        }
        return false;
    }

    /* renamed from: of */
    public static ValueRange m21381of(long j9, long j10, long j11, long j12) {
        if (j9 > j10) {
            throw new IllegalArgumentException("Smallest minimum value must be less than largest minimum value");
        }
        if (j11 > j12) {
            throw new IllegalArgumentException("Smallest maximum value must be less than largest maximum value");
        }
        if (j10 <= j12) {
            return new ValueRange(j9, j10, j11, j12);
        }
        throw new IllegalArgumentException("Minimum value must be less than maximum value");
    }
}
