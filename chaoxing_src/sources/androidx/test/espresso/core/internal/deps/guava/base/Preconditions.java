package androidx.test.espresso.core.internal.deps.guava.base;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class Preconditions {
    private static String badElementIndex(int i11, int i12, String str) {
        if (i11 < 0) {
            return Strings.lenientFormat("%s (%s) must not be negative", str, Integer.valueOf(i11));
        }
        if (i12 >= 0) {
            return Strings.lenientFormat("%s (%s) must be less than size (%s)", str, Integer.valueOf(i11), Integer.valueOf(i12));
        }
        throw new IllegalArgumentException("negative size: " + i12);
    }

    private static String badPositionIndex(int i11, int i12, String str) {
        if (i11 < 0) {
            return Strings.lenientFormat("%s (%s) must not be negative", str, Integer.valueOf(i11));
        }
        if (i12 >= 0) {
            return Strings.lenientFormat("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i11), Integer.valueOf(i12));
        }
        throw new IllegalArgumentException("negative size: " + i12);
    }

    public static void checkArgument(boolean z11) {
        if (!z11) {
            throw new IllegalArgumentException();
        }
    }

    public static int checkElementIndex(int i11, int i12) {
        return checkElementIndex(i11, i12, "index");
    }

    public static Object checkNotNull(Object obj) {
        obj.getClass();
        return obj;
    }

    public static int checkPositionIndex(int i11, int i12) {
        return checkPositionIndex(i11, i12, "index");
    }

    public static void checkState(boolean z11) {
        if (!z11) {
            throw new IllegalStateException();
        }
    }

    private static String badPositionIndexes(int i11, int i12, int i13) {
        return (i11 < 0 || i11 > i13) ? badPositionIndex(i11, i13, "start index") : (i12 < 0 || i12 > i13) ? badPositionIndex(i12, i13, "end index") : Strings.lenientFormat("end index (%s) must not be less than start index (%s)", Integer.valueOf(i12), Integer.valueOf(i11));
    }

    public static void checkArgument(boolean z11, Object obj) {
        if (!z11) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static int checkElementIndex(int i11, int i12, String str) {
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException(badElementIndex(i11, i12, str));
        }
        return i11;
    }

    public static Object checkNotNull(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(obj2));
    }

    public static int checkPositionIndex(int i11, int i12, String str) {
        if (i11 < 0 || i11 > i12) {
            throw new IndexOutOfBoundsException(badPositionIndex(i11, i12, str));
        }
        return i11;
    }

    public static void checkPositionIndexes(int i11, int i12, int i13) {
        if (i11 < 0 || i12 < i11 || i12 > i13) {
            throw new IndexOutOfBoundsException(badPositionIndexes(i11, i12, i13));
        }
    }

    public static void checkState(boolean z11, Object obj) {
        if (!z11) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static void checkArgument(boolean z11, String str, int i11) {
        if (!z11) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Integer.valueOf(i11)));
        }
    }

    public static Object checkNotNull(Object obj, String str, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(Strings.lenientFormat(str, obj2));
    }

    public static void checkState(boolean z11, String str, int i11) {
        if (!z11) {
            throw new IllegalStateException(Strings.lenientFormat(str, Integer.valueOf(i11)));
        }
    }

    public static void checkArgument(boolean z11, String str, long j11, Object obj) {
        if (!z11) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Long.valueOf(j11), obj));
        }
    }

    public static void checkState(boolean z11, String str, long j11) {
        if (!z11) {
            throw new IllegalStateException(Strings.lenientFormat(str, Long.valueOf(j11)));
        }
    }

    public static void checkArgument(boolean z11, String str, Object obj) {
        if (!z11) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, obj));
        }
    }

    public static void checkState(boolean z11, String str, Object obj) {
        if (!z11) {
            throw new IllegalStateException(Strings.lenientFormat(str, obj));
        }
    }

    public static void checkState(boolean z11, String str, Object obj, Object obj2) {
        if (!z11) {
            throw new IllegalStateException(Strings.lenientFormat(str, obj, obj2));
        }
    }
}
