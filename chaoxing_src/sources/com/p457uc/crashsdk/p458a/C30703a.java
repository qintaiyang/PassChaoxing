package com.p457uc.crashsdk.p458a;

import android.util.Log;
import com.p457uc.crashsdk.C30711b;
import com.p457uc.crashsdk.C30716g;
import com.p457uc.crashsdk.JNIBridge;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.uc.crashsdk.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30703a {
    /* renamed from: a */
    public static void m124544a(String str) {
        if (C30716g.m124947P()) {
            Log.d("crashsdk", str);
        }
    }

    /* renamed from: b */
    public static void m124547b(String str) {
        if (C30716g.m124947P()) {
            Log.w("crashsdk", str);
        }
    }

    /* renamed from: a */
    public static void m124545a(String str, String str2) {
        if (C30716g.m124947P()) {
            Log.i(str, str2);
        }
    }

    /* renamed from: b */
    public static void m124548b(String str, String str2) {
        if (C30711b.f117506d) {
            JNIBridge.nativeLog(4, str, str2);
        } else {
            Log.i(str, str2);
        }
    }

    /* renamed from: c */
    public static void m124549c(String str, String str2) {
        if (C30711b.f117506d) {
            JNIBridge.nativeLog(5, str, str2);
        } else {
            Log.w(str, str2);
        }
    }

    /* renamed from: d */
    public static void m124550d(String str, String str2) {
        if (C30711b.f117506d) {
            JNIBridge.nativeLog(6, str, str2);
        } else {
            Log.e(str, str2);
        }
    }

    /* renamed from: a */
    public static void m124546a(String str, String str2, Throwable th2) {
        if (C30716g.m124947P()) {
            if (th2 == null) {
                Log.e(str, str2);
            } else {
                Log.e(str, str2, th2);
            }
        }
    }
}
