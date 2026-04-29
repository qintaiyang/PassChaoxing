package com.huawei.secure.android.common.ssl.util;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.secure.android.common.ssl.util.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27880e {

    /* renamed from: a */
    private static final String f105423a = "SecurityComp10200303: ";

    /* renamed from: a */
    public static void m112803a(String str, String str2) {
    }

    /* renamed from: a */
    public static void m112804a(String str, String str2, Throwable th2) {
        Log.e(m112802a(str), str2, th2);
    }

    /* renamed from: a */
    private static String m112802a(String str) {
        return f105423a + str;
    }

    /* renamed from: b */
    public static void m112805b(String str, String str2) {
        Log.e(m112802a(str), str2);
    }

    /* renamed from: c */
    public static void m112806c(String str, String str2) {
        Log.i(m112802a(str), str2);
    }

    /* renamed from: d */
    public static void m112807d(String str, String str2) {
        Log.v(m112802a(str), str2);
    }

    /* renamed from: e */
    public static void m112808e(String str, String str2) {
        Log.w(m112802a(str), str2);
    }
}
