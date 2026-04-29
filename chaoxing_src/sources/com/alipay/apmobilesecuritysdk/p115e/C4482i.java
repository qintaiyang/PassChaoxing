package com.alipay.apmobilesecuritysdk.p115e;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import p871q2.C39171a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.e.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4482i {

    /* renamed from: a */
    public static String f9616a = "";

    /* renamed from: b */
    public static String f9617b = "";

    /* renamed from: c */
    public static String f9618c = "";

    /* renamed from: d */
    public static String f9619d = "";

    /* renamed from: e */
    public static String f9620e = "";

    /* renamed from: f */
    public static Map<String, String> f9621f = new HashMap();

    /* renamed from: a */
    public static synchronized String m11943a(String str) {
        String str2 = "apdidTokenCache" + str;
        if (f9621f.containsKey(str2)) {
            String str3 = f9621f.get(str2);
            if (C39171a.m159574g(str3)) {
                return str3;
            }
        }
        return "";
    }

    /* renamed from: b */
    public static synchronized String m11949b() {
        return f9616a;
    }

    /* renamed from: c */
    public static synchronized String m11951c() {
        return f9617b;
    }

    /* renamed from: d */
    public static synchronized String m11953d() {
        return f9619d;
    }

    /* renamed from: e */
    public static synchronized String m11955e() {
        return f9620e;
    }

    /* renamed from: f */
    public static synchronized String m11957f() {
        return f9618c;
    }

    /* renamed from: a */
    public static synchronized void m11944a() {
    }

    /* renamed from: b */
    public static void m11950b(String str) {
        f9616a = str;
    }

    /* renamed from: c */
    public static void m11952c(String str) {
        f9617b = str;
    }

    /* renamed from: d */
    public static void m11954d(String str) {
        f9618c = str;
    }

    /* renamed from: e */
    public static void m11956e(String str) {
        f9619d = str;
    }

    /* renamed from: f */
    public static void m11958f(String str) {
        f9620e = str;
    }

    /* renamed from: g */
    public static synchronized C4476c m11959g() {
        return new C4476c(f9616a, f9617b, f9618c, f9619d, f9620e);
    }

    /* renamed from: h */
    public static void m11960h() {
        f9621f.clear();
        f9616a = "";
        f9617b = "";
        f9619d = "";
        f9620e = "";
        f9618c = "";
    }

    /* renamed from: a */
    public static synchronized void m11945a(C4475b c4475b) {
        if (c4475b != null) {
            f9616a = c4475b.f9602a;
            f9617b = c4475b.f9603b;
            f9618c = c4475b.f9604c;
        }
    }

    /* renamed from: a */
    public static synchronized void m11946a(C4476c c4476c) {
        if (c4476c != null) {
            f9616a = c4476c.f9605a;
            f9617b = c4476c.f9606b;
            f9619d = c4476c.f9608d;
            f9620e = c4476c.f9609e;
            f9618c = c4476c.f9607c;
        }
    }

    /* renamed from: a */
    public static synchronized void m11947a(String str, String str2) {
        try {
            String str3 = "apdidTokenCache" + str;
            if (f9621f.containsKey(str3)) {
                f9621f.remove(str3);
            }
            f9621f.put(str3, str2);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public static synchronized boolean m11948a(Context context, String str) {
        long jM11926a;
        try {
            jM11926a = C4481h.m11926a(context);
        } catch (Throwable unused) {
        }
        if (jM11926a < 0) {
            jM11926a = 86400000;
        }
        try {
            if (Math.abs(System.currentTimeMillis() - C4481h.m11942h(context, str)) < jM11926a) {
                return true;
            }
        } finally {
            return false;
        }
        return false;
    }
}
