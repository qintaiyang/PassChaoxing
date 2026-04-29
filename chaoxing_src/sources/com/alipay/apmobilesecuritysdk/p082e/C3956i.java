package com.alipay.apmobilesecuritysdk.p082e;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import p319q2.C6671a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.e.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3956i {

    /* renamed from: a */
    public static String f7889a = "";

    /* renamed from: b */
    public static String f7890b = "";

    /* renamed from: c */
    public static String f7891c = "";

    /* renamed from: d */
    public static String f7892d = "";

    /* renamed from: e */
    public static String f7893e = "";

    /* renamed from: f */
    public static Map<String, String> f7894f = new HashMap();

    /* renamed from: a */
    public static synchronized String m8661a(String str) {
        String str2 = "apdidTokenCache" + str;
        if (f7894f.containsKey(str2)) {
            String str3 = f7894f.get(str2);
            if (C6671a.m22036g(str3)) {
                return str3;
            }
        }
        return "";
    }

    /* renamed from: b */
    public static synchronized String m8667b() {
        return f7889a;
    }

    /* renamed from: c */
    public static synchronized String m8669c() {
        return f7890b;
    }

    /* renamed from: d */
    public static synchronized String m8671d() {
        return f7892d;
    }

    /* renamed from: e */
    public static synchronized String m8673e() {
        return f7893e;
    }

    /* renamed from: f */
    public static synchronized String m8675f() {
        return f7891c;
    }

    /* renamed from: a */
    public static synchronized void m8662a() {
    }

    /* renamed from: b */
    public static void m8668b(String str) {
        f7889a = str;
    }

    /* renamed from: c */
    public static void m8670c(String str) {
        f7890b = str;
    }

    /* renamed from: d */
    public static void m8672d(String str) {
        f7891c = str;
    }

    /* renamed from: e */
    public static void m8674e(String str) {
        f7892d = str;
    }

    /* renamed from: f */
    public static void m8676f(String str) {
        f7893e = str;
    }

    /* renamed from: g */
    public static synchronized C3950c m8677g() {
        return new C3950c(f7889a, f7890b, f7891c, f7892d, f7893e);
    }

    /* renamed from: h */
    public static void m8678h() {
        f7894f.clear();
        f7889a = "";
        f7890b = "";
        f7892d = "";
        f7893e = "";
        f7891c = "";
    }

    /* renamed from: a */
    public static synchronized void m8663a(C3949b c3949b) {
        if (c3949b != null) {
            f7889a = c3949b.f7875a;
            f7890b = c3949b.f7876b;
            f7891c = c3949b.f7877c;
        }
    }

    /* renamed from: a */
    public static synchronized void m8664a(C3950c c3950c) {
        if (c3950c != null) {
            f7889a = c3950c.f7878a;
            f7890b = c3950c.f7879b;
            f7892d = c3950c.f7881d;
            f7893e = c3950c.f7882e;
            f7891c = c3950c.f7880c;
        }
    }

    /* renamed from: a */
    public static synchronized void m8665a(String str, String str2) {
        try {
            String str3 = "apdidTokenCache" + str;
            if (f7894f.containsKey(str3)) {
                f7894f.remove(str3);
            }
            f7894f.put(str3, str2);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: a */
    public static synchronized boolean m8666a(Context context, String str) {
        long jM8644a;
        try {
            jM8644a = C3955h.m8644a(context);
        } catch (Throwable unused) {
        }
        if (jM8644a < 0) {
            jM8644a = 86400000;
        }
        try {
            if (Math.abs(System.currentTimeMillis() - C3955h.m8660h(context, str)) < jM8644a) {
                return true;
            }
        } finally {
            return false;
        }
        return false;
    }
}
