package org.threeten.p305bp.jdk8;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class Jdk8Methods {
    public static boolean equals(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        if (obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    public static long floorDiv(long j9, long j10) {
        return j9 >= 0 ? j9 / j10 : ((j9 + 1) / j10) - 1;
    }

    public static long floorMod(long j9, long j10) {
        return ((j9 % j10) + j10) % j10;
    }

    public static <T> T requireNonNull(T t9) {
        if (t9 != null) {
            return t9;
        }
        throw new NullPointerException("Value must not be null");
    }

    public static int safeAdd(int i9, int i10) {
        int i11 = i9 + i10;
        if ((i9 ^ i11) >= 0 || (i9 ^ i10) < 0) {
            return i11;
        }
        throw new ArithmeticException("Addition overflows an int: " + i9 + " + " + i10);
    }

    public static int safeMultiply(int i9, int i10) {
        long j9 = i9 * i10;
        if (j9 >= -2147483648L && j9 <= 2147483647L) {
            return (int) j9;
        }
        throw new ArithmeticException("Multiplication overflows an int: " + i9 + " * " + i10);
    }

    public static int safeSubtract(int i9, int i10) {
        int i11 = i9 - i10;
        if ((i9 ^ i11) >= 0 || (i9 ^ i10) >= 0) {
            return i11;
        }
        throw new ArithmeticException("Subtraction overflows an int: " + i9 + " - " + i10);
    }

    public static int compareInts(int i9, int i10) {
        if (i9 < i10) {
            return -1;
        }
        return i9 > i10 ? 1 : 0;
    }

    public static int compareLongs(long j9, long j10) {
        if (j9 < j10) {
            return -1;
        }
        return j9 > j10 ? 1 : 0;
    }

    public static int floorDiv(int i9, int i10) {
        return i9 >= 0 ? i9 / i10 : ((i9 + 1) / i10) - 1;
    }

    public static int floorMod(long j9, int i9) {
        long j10 = i9;
        return (int) (((j9 % j10) + j10) % j10);
    }

    public static <T> T requireNonNull(T t9, String str) {
        if (t9 != null) {
            return t9;
        }
        throw new NullPointerException(str + " must not be null");
    }

    public static long safeAdd(long j9, long j10) {
        long j11 = j9 + j10;
        if ((j9 ^ j11) >= 0 || (j9 ^ j10) < 0) {
            return j11;
        }
        throw new ArithmeticException("Addition overflows a long: " + j9 + " + " + j10);
    }

    public static long safeMultiply(long j9, int i9) {
        if (i9 == -1) {
            if (j9 != Long.MIN_VALUE) {
                return -j9;
            }
            throw new ArithmeticException("Multiplication overflows a long: " + j9 + " * " + i9);
        }
        if (i9 == 0) {
            return 0L;
        }
        if (i9 == 1) {
            return j9;
        }
        long j10 = i9;
        long j11 = j9 * j10;
        if (j11 / j10 == j9) {
            return j11;
        }
        throw new ArithmeticException("Multiplication overflows a long: " + j9 + " * " + i9);
    }

    public static long safeSubtract(long j9, long j10) {
        long j11 = j9 - j10;
        if ((j9 ^ j11) >= 0 || (j9 ^ j10) >= 0) {
            return j11;
        }
        throw new ArithmeticException("Subtraction overflows a long: " + j9 + " - " + j10);
    }

    private Jdk8Methods() {
    }

    public static int floorMod(int i9, int i10) {
        return ((i9 % i10) + i10) % i10;
    }

    public static int safeToInt(long j9) {
        if (j9 <= 2147483647L && j9 >= -2147483648L) {
            return (int) j9;
        }
        throw new ArithmeticException("Calculation overflows an int: " + j9);
    }

    public static long safeMultiply(long j9, long j10) {
        if (j10 == 1) {
            return j9;
        }
        if (j9 == 1) {
            return j10;
        }
        if (j9 == 0 || j10 == 0) {
            return 0L;
        }
        long j11 = j9 * j10;
        if (j11 / j10 == j9 && ((j9 != Long.MIN_VALUE || j10 != -1) && (j10 != Long.MIN_VALUE || j9 != -1))) {
            return j11;
        }
        throw new ArithmeticException("Multiplication overflows a long: " + j9 + " * " + j10);
    }
}
