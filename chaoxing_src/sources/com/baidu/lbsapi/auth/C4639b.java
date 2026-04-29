package com.baidu.lbsapi.auth;

import android.util.Log;

/* renamed from: com.baidu.lbsapi.auth.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4639b {

    /* renamed from: a */
    public static boolean f10314a = false;

    /* renamed from: b */
    private static String f10315b = "BaiduApiAuth";

    /* renamed from: a */
    public static String m12707a() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[2];
        return stackTraceElement.getFileName() + "[" + stackTraceElement.getLineNumber() + "]";
    }

    /* renamed from: a */
    public static void m12708a(String str) {
        if (!f10314a || Thread.currentThread().getStackTrace().length == 0) {
            return;
        }
        Log.d(f10315b, m12707a() + ";" + str);
    }

    /* renamed from: c */
    public static void m12710c(String str) {
        if (!f10314a || Thread.currentThread().getStackTrace().length == 0) {
            return;
        }
        Log.e(f10315b, m12707a() + ";" + str);
    }

    /* renamed from: b */
    public static void m12709b(String str) {
        if (Thread.currentThread().getStackTrace().length == 0) {
            return;
        }
        Log.i(f10315b, str);
    }
}
