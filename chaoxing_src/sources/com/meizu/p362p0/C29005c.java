package com.meizu.p362p0;

import com.meizu.cloud.pushinternal.DebugLogger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.p0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29005c {

    /* renamed from: a */
    private static int f109135a;

    /* renamed from: a */
    private static String m116080a() {
        return Thread.currentThread().getName();
    }

    /* renamed from: a */
    private static String m116081a(String str) {
        return "PushTracker->" + str;
    }

    /* renamed from: b */
    public static void m116085b(String str, String str2, Object... objArr) {
        if (f109135a >= EnumC29004b.ERROR.m116079a()) {
            DebugLogger.m115483e(m116081a(str), m116082a(str2, objArr));
        }
    }

    /* renamed from: c */
    public static void m116086c(String str, String str2, Object... objArr) {
        if (f109135a >= EnumC29004b.VERBOSE.m116079a()) {
            DebugLogger.m115485i(m116081a(str), m116082a(str2, objArr));
        }
    }

    /* renamed from: a */
    private static String m116082a(String str, Object... objArr) {
        return m116080a() + "|" + String.format(str, objArr);
    }

    /* renamed from: a */
    public static void m116083a(EnumC29004b enumC29004b) {
        f109135a = enumC29004b.m116079a();
    }

    /* renamed from: a */
    public static void m116084a(String str, String str2, Object... objArr) {
        if (f109135a >= EnumC29004b.DEBUG.m116079a()) {
            DebugLogger.m115482d(m116081a(str), m116082a(str2, objArr));
        }
    }
}
