package b40;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b40.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final class C2869b {
    /* renamed from: g */
    public static void m3199g(Object[] objArr, String str) {
        for (Object obj : objArr) {
            if (obj == null) {
                throw new IllegalArgumentException(str);
            }
        }
    }

    /* renamed from: a */
    public static void m3193a(String str) {
        throw new IllegalArgumentException(str);
    }

    /* renamed from: b */
    public static void m3194b(boolean z11) {
        if (z11) {
            throw new IllegalArgumentException("Must be false");
        }
    }

    /* renamed from: c */
    public static void m3195c(boolean z11, String str) {
        if (z11) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: d */
    public static void m3196d(boolean z11) {
        if (!z11) {
            throw new IllegalArgumentException("Must be true");
        }
    }

    /* renamed from: e */
    public static void m3197e(boolean z11, String str) {
        if (!z11) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: f */
    public static void m3198f(Object[] objArr) {
        m3199g(objArr, "Array must not contain any null objects");
    }

    /* renamed from: h */
    public static void m3200h(String str) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("String must not be empty");
        }
    }

    /* renamed from: i */
    public static void m3201i(String str, String str2) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException(str2);
        }
    }

    /* renamed from: j */
    public static void m3202j(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("Object must not be null");
        }
    }

    /* renamed from: k */
    public static void m3203k(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }
}
