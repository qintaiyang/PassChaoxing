package com.vivo.push.util;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.util.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31802u {

    /* renamed from: a */
    public static final InterfaceC31801t f121688a = new C31800s();

    /* renamed from: b */
    private static boolean f121689b;

    /* renamed from: c */
    private static boolean f121690c;

    /* renamed from: a */
    public static boolean m128142a() {
        return f121689b;
    }

    /* renamed from: b */
    public static boolean m128147b() {
        return f121689b && f121690c;
    }

    /* renamed from: c */
    private static void m128149c() {
        f121689b = C31782ag.m128060b("persist.sys.log.ctrl", "no").equals("yes");
    }

    static {
        m128149c();
    }

    /* renamed from: a */
    public static void m128141a(boolean z11) {
        m128149c();
        f121690c = z11;
    }

    /* renamed from: c */
    public static int m128148c(String str, String str2) {
        return f121688a.mo128130c(str, str2);
    }

    /* renamed from: d */
    public static int m128151d(String str, String str2) {
        return f121688a.mo128132d(str, str2);
    }

    /* renamed from: e */
    public static int m128152e(String str, String str2) {
        return f121688a.mo128133e(str, str2);
    }

    /* renamed from: b */
    public static int m128143b(String str, String str2) {
        return f121688a.mo128127b(str, str2);
    }

    /* renamed from: c */
    public static void m128150c(Context context, String str) {
        f121688a.mo128131c(context, str);
    }

    /* renamed from: a */
    public static int m128134a(String str, String str2) {
        return f121688a.mo128122a(str, str2);
    }

    /* renamed from: b */
    public static int m128144b(String str, String str2, Throwable th2) {
        return f121688a.mo128128b(str, str2, th2);
    }

    /* renamed from: a */
    public static int m128136a(String str, Throwable th2) {
        return f121688a.mo128124a(str, th2);
    }

    /* renamed from: b */
    public static void m128145b(Context context, String str) {
        f121688a.mo128129b(context, str);
    }

    /* renamed from: a */
    public static int m128135a(String str, String str2, Throwable th2) {
        return f121688a.mo128123a(str, str2, th2);
    }

    /* renamed from: b */
    public static void m128146b(String str) {
        if (f121689b) {
            f121688a.mo128130c("VIVO.PUSH.PROFILE.SYNC", str);
        }
    }

    /* renamed from: a */
    public static String m128137a(Throwable th2) {
        return f121688a.mo128125a(th2);
    }

    /* renamed from: a */
    public static void m128139a(Context context, String str) {
        f121688a.mo128126a(context, str);
    }

    /* renamed from: a */
    public static void m128140a(String str) {
        if (f121689b) {
            f121688a.mo128130c("VIVO.PUSH.MSG_NODE", str);
        }
    }

    /* renamed from: a */
    public static void m128138a(int i11, String str) {
        m128134a("RunTimeException", "code: " + i11 + ", exceptionMsg: " + str);
    }
}
