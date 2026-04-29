package com.huawei.hms.hatool;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27460v {

    /* renamed from: a */
    private static C27439m0 f103357a = new C27439m0();

    /* renamed from: a */
    public static void m110467a(int i11) {
        f103357a.m110320a(i11);
    }

    /* renamed from: b */
    public static void m110471b(String str, String str2) {
        if (!m110473b() || str == null || str2 == null) {
            return;
        }
        f103357a.m110322b(6, str, str2);
    }

    /* renamed from: c */
    public static void m110474c(String str, String str2) {
        if (!m110475c() || str == null || str2 == null) {
            return;
        }
        f103357a.m110322b(4, str, str2);
    }

    /* renamed from: d */
    public static void m110476d(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        f103357a.m110322b(4, str, str2);
    }

    /* renamed from: a */
    public static void m110468a(String str, String str2) {
        if (!m110470a() || str == null || str2 == null) {
            return;
        }
        f103357a.m110322b(3, str, str2);
    }

    /* renamed from: b */
    public static void m110472b(String str, String str2, Object... objArr) {
        m110476d(str, String.format(str2, objArr));
    }

    /* renamed from: c */
    private static boolean m110475c() {
        return f103357a.m110323b(4);
    }

    /* renamed from: d */
    private static boolean m110477d() {
        return f103357a.m110323b(5);
    }

    /* renamed from: e */
    public static void m110478e(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        f103357a.m110322b(5, str, str2);
    }

    /* renamed from: a */
    public static void m110469a(String str, String str2, Object... objArr) {
        if (!m110475c() || str == null || str2 == null) {
            return;
        }
        f103357a.m110322b(4, str, String.format(str2, objArr));
    }

    /* renamed from: b */
    private static boolean m110473b() {
        return f103357a.m110323b(6);
    }

    /* renamed from: f */
    public static void m110479f(String str, String str2) {
        if (m110477d() && str != null && str2 != null) {
            f103357a.m110322b(5, str, str2);
        }
    }

    /* renamed from: a */
    private static boolean m110470a() {
        return f103357a.m110323b(3);
    }
}
