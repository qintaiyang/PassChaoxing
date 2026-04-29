package com.efs.sdk.base.core.util;

import com.efs.sdk.base.core.controller.ControllerCenter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Log {
    /* renamed from: d */
    public static void m104350d(String str) {
        m104352d("efs.base", str, null);
    }

    /* renamed from: e */
    public static void m104354e(String str) {
        m104356e("efs.base", str, null);
    }

    /* renamed from: i */
    public static void m104358i(String str) {
        m104360i("efs.base", str, null);
    }

    /* renamed from: v */
    public static void m104362v(String str) {
        m104364v("efs.base", str, null);
    }

    /* renamed from: w */
    public static void m104366w(String str) {
        m104368w("efs.base", str, null);
    }

    /* renamed from: d */
    public static void m104351d(String str, String str2) {
        m104352d(str, str2, null);
    }

    /* renamed from: e */
    public static void m104355e(String str, String str2) {
        m104356e(str, str2, null);
    }

    /* renamed from: i */
    public static void m104359i(String str, String str2) {
        m104360i(str, str2, null);
    }

    /* renamed from: v */
    public static void m104363v(String str, String str2) {
        m104364v(str, str2, null);
    }

    /* renamed from: w */
    public static void m104367w(String str, String str2) {
        m104368w(str, str2, null);
    }

    /* renamed from: d */
    public static void m104353d(String str, Throwable th2) {
        m104352d("efs.base", str, th2);
    }

    /* renamed from: e */
    public static void m104357e(String str, Throwable th2) {
        m104356e("efs.base", str, th2);
    }

    /* renamed from: i */
    public static void m104361i(String str, Throwable th2) {
        m104360i("efs.base", str, th2);
    }

    /* renamed from: v */
    public static void m104365v(String str, Throwable th2) {
        m104364v("efs.base", str, th2);
    }

    /* renamed from: w */
    public static void m104369w(String str, Throwable th2) {
        m104368w("efs.base", str, th2);
    }

    /* renamed from: d */
    public static void m104352d(String str, String str2, Throwable th2) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th2 == null) {
                android.util.Log.d(str, str2);
            } else {
                android.util.Log.d(str, str2, th2);
            }
        }
    }

    /* renamed from: e */
    public static void m104356e(String str, String str2, Throwable th2) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th2 == null) {
                android.util.Log.e(str, str2);
            } else {
                android.util.Log.e(str, str2, th2);
            }
        }
    }

    /* renamed from: i */
    public static void m104360i(String str, String str2, Throwable th2) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th2 == null) {
                android.util.Log.i(str, str2);
            } else {
                android.util.Log.i(str, str2, th2);
            }
        }
    }

    /* renamed from: v */
    public static void m104364v(String str, String str2, Throwable th2) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th2 == null) {
                android.util.Log.v(str, str2);
            } else {
                android.util.Log.v(str, str2, th2);
            }
        }
    }

    /* renamed from: w */
    public static void m104368w(String str, String str2, Throwable th2) {
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (th2 == null) {
                android.util.Log.w(str, str2);
            } else {
                android.util.Log.w(str, str2, th2);
            }
        }
    }
}
