package androidx.collection;

import java.lang.reflect.Array;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class ArraySetJvmUtil {
    public static <T> T[] resizeForToArray(T[] tArr, int i11) {
        if (tArr.length < i11) {
            return (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i11));
        }
        if (tArr.length > i11) {
            tArr[i11] = null;
        }
        return tArr;
    }

    private ArraySetJvmUtil() {
    }
}
