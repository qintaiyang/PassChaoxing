package androidx.collection.internal;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ContainerHelpersKt {

    @InterfaceC38922g
    @NotNull
    public static final int[] EMPTY_INTS = new int[0];

    @InterfaceC38922g
    @NotNull
    public static final long[] EMPTY_LONGS = new long[0];

    @InterfaceC38922g
    @NotNull
    public static final Object[] EMPTY_OBJECTS = new Object[0];

    public static final int binarySearch(@NotNull int[] array, int i11, int i12) {
        C35645f0.m144276p(array, "array");
        int i13 = i11 - 1;
        int i14 = 0;
        while (i14 <= i13) {
            int i15 = (i14 + i13) >>> 1;
            int i16 = array[i15];
            if (i16 < i12) {
                i14 = i15 + 1;
            } else {
                if (i16 <= i12) {
                    return i15;
                }
                i13 = i15 - 1;
            }
        }
        return ~i14;
    }

    public static final int idealByteArraySize(int i11) {
        for (int i12 = 4; i12 < 32; i12++) {
            int i13 = (1 << i12) - 12;
            if (i11 <= i13) {
                return i13;
            }
        }
        return i11;
    }

    public static final int binarySearch(@NotNull long[] array, int i11, long j11) {
        C35645f0.m144276p(array, "array");
        int i12 = i11 - 1;
        int i13 = 0;
        while (i13 <= i12) {
            int i14 = (i13 + i12) >>> 1;
            long j12 = array[i14];
            if (j12 < j11) {
                i13 = i14 + 1;
            } else {
                if (j12 <= j11) {
                    return i14;
                }
                i12 = i14 - 1;
            }
        }
        return ~i13;
    }

    public static final int idealIntArraySize(int i11) {
        return idealByteArraySize(i11 * 4) / 4;
    }

    public static final int idealLongArraySize(int i11) {
        return idealByteArraySize(i11 * 8) / 8;
    }

    public static final boolean equal(@Nullable Object obj, @Nullable Object obj2) {
        return C35645f0.m144267g(obj, obj2);
    }
}
