package org.apache.http.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class LangUtils {
    public static final int HASH_OFFSET = 37;
    public static final int HASH_SEED = 17;

    public static boolean equals(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static int hashCode(int i11, int i12) {
        return (i11 * 37) + i12;
    }

    public static boolean equals(Object[] objArr, Object[] objArr2) {
        if (objArr == null) {
            return objArr2 == null;
        }
        if (objArr2 == null || objArr.length != objArr2.length) {
            return false;
        }
        for (int i11 = 0; i11 < objArr.length; i11++) {
            if (!equals(objArr[i11], objArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    public static int hashCode(int i11, boolean z11) {
        return hashCode(i11, z11 ? 1 : 0);
    }

    private LangUtils() {
    }

    public static int hashCode(int i11, Object obj) {
        return hashCode(i11, obj != null ? obj.hashCode() : 0);
    }
}
