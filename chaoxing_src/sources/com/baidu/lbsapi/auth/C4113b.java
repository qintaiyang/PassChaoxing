package com.baidu.lbsapi.auth;

import android.util.Log;
import p284n2.C6273f;

/* renamed from: com.baidu.lbsapi.auth.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4113b {

    /* renamed from: a */
    public static boolean f8587a = false;

    /* renamed from: b */
    private static String f8588b = "BaiduApiAuth";

    /* renamed from: a */
    public static String m9426a() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[2];
        return stackTraceElement.getFileName() + "[" + stackTraceElement.getLineNumber() + "]";
    }

    /* renamed from: a */
    public static void m9427a(String str) {
        if (!f8587a || Thread.currentThread().getStackTrace().length == 0) {
            return;
        }
        Log.d(f8588b, m9426a() + C6273f.f19308b + str);
    }

    /* renamed from: c */
    public static void m9429c(String str) {
        if (!f8587a || Thread.currentThread().getStackTrace().length == 0) {
            return;
        }
        Log.e(f8588b, m9426a() + C6273f.f19308b + str);
    }

    /* renamed from: b */
    public static void m9428b(String str) {
        if (Thread.currentThread().getStackTrace().length == 0) {
            return;
        }
        Log.i(f8588b, str);
    }
}
