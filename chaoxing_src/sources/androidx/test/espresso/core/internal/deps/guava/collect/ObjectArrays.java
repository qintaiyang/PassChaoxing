package androidx.test.espresso.core.internal.deps.guava.collect;

import java.lang.reflect.Array;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ObjectArrays {
    public static Object[] checkElementsNotNull(Object... objArr) {
        checkElementsNotNull(objArr, objArr.length);
        return objArr;
    }

    public static Object[] newArray(Class cls, int i11) {
        return (Object[]) Array.newInstance((Class<?>) cls, i11);
    }

    public static Object checkElementNotNull(Object obj, int i11) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("at index " + i11);
    }

    public static Object[] checkElementsNotNull(Object[] objArr, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            checkElementNotNull(objArr[i12], i12);
        }
        return objArr;
    }

    public static Object[] newArray(Object[] objArr, int i11) {
        return Platform.newArray(objArr, i11);
    }
}
