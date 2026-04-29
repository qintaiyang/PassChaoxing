package com.heytap.mcssdk.utils;

import android.util.Log;

/* renamed from: com.heytap.mcssdk.utils.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27124d {

    /* renamed from: a */
    public static final String f102158a = "mcssdk---";

    /* renamed from: b */
    private static String f102159b = "MCS";

    /* renamed from: c */
    private static boolean f102160c = false;

    /* renamed from: d */
    private static boolean f102161d = false;

    /* renamed from: e */
    private static boolean f102162e = true;

    /* renamed from: f */
    private static boolean f102163f = true;

    /* renamed from: g */
    private static boolean f102164g = true;

    /* renamed from: h */
    private static String f102165h = "-->";

    /* renamed from: i */
    private static boolean f102166i = true;

    /* renamed from: a */
    public static String m109173a() {
        return f102159b;
    }

    /* renamed from: b */
    public static void m109179b(String str) {
        if (f102162e && f102166i) {
            Log.d(f102158a, f102159b + f102165h + str);
        }
    }

    /* renamed from: c */
    public static void m109183c(String str) {
        if (f102161d && f102166i) {
            Log.i(f102158a, f102159b + f102165h + str);
        }
    }

    /* renamed from: d */
    public static void m109187d(String str) {
        if (f102163f && f102166i) {
            Log.w(f102158a, f102159b + f102165h + str);
        }
    }

    /* renamed from: e */
    public static void m109191e(String str) {
        if (f102164g && f102166i) {
            Log.e(f102158a, f102159b + f102165h + str);
        }
    }

    /* renamed from: f */
    public static void m109195f(String str) {
        f102159b = str;
    }

    /* renamed from: g */
    public static void m109198g(String str) {
        f102165h = str;
    }

    /* renamed from: a */
    public static void m109174a(Exception exc) {
        if (!f102164g || exc == null) {
            return;
        }
        Log.e(f102158a, exc.getMessage());
    }

    /* renamed from: b */
    public static void m109180b(String str, String str2) {
        if (f102162e && f102166i) {
            Log.d(str, f102159b + f102165h + str2);
        }
    }

    /* renamed from: c */
    public static void m109184c(String str, String str2) {
        if (f102161d && f102166i) {
            Log.i(str, f102159b + f102165h + str2);
        }
    }

    /* renamed from: d */
    public static void m109188d(String str, String str2) {
        if (f102163f && f102166i) {
            Log.w(str, f102159b + f102165h + str2);
        }
    }

    /* renamed from: e */
    public static void m109192e(String str, String str2) {
        if (f102164g && f102166i) {
            Log.e(str, f102159b + f102165h + str2);
        }
    }

    /* renamed from: f */
    public static void m109196f(boolean z11) {
        f102166i = z11;
        boolean z12 = z11;
        f102160c = z12;
        f102162e = z12;
        f102161d = z12;
        f102163f = z12;
        f102164g = z12;
    }

    /* renamed from: g */
    public static boolean m109199g() {
        return f102166i;
    }

    /* renamed from: h */
    public static String m109200h() {
        return f102165h;
    }

    /* renamed from: a */
    public static void m109175a(String str) {
        if (f102160c && f102166i) {
            Log.v(f102158a, f102159b + f102165h + str);
        }
    }

    /* renamed from: b */
    public static void m109181b(boolean z11) {
        f102162e = z11;
    }

    /* renamed from: c */
    public static void m109185c(boolean z11) {
        f102161d = z11;
    }

    /* renamed from: d */
    public static void m109189d(boolean z11) {
        f102163f = z11;
    }

    /* renamed from: e */
    public static void m109193e(boolean z11) {
        f102164g = z11;
    }

    /* renamed from: f */
    public static boolean m109197f() {
        return f102164g;
    }

    /* renamed from: a */
    public static void m109176a(String str, String str2) {
        if (f102160c && f102166i) {
            Log.v(str, f102159b + f102165h + str2);
        }
    }

    /* renamed from: b */
    public static boolean m109182b() {
        return f102160c;
    }

    /* renamed from: c */
    public static boolean m109186c() {
        return f102162e;
    }

    /* renamed from: d */
    public static boolean m109190d() {
        return f102161d;
    }

    /* renamed from: e */
    public static boolean m109194e() {
        return f102163f;
    }

    /* renamed from: a */
    public static void m109177a(String str, Throwable th2) {
        if (f102164g) {
            Log.e(str, th2.toString());
        }
    }

    /* renamed from: a */
    public static void m109178a(boolean z11) {
        f102160c = z11;
    }
}
