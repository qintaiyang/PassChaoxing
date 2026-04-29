package com.efs.sdk.memleaksdk.monitor.internal;

import android.util.Log;
import com.efs.sdk.memleaksdk.MemLeakManager;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25661g {
    /* renamed from: a */
    public static void m104971a(String str, String str2) {
        if (MemLeakManager.isDebug) {
            Log.d(str, str2);
        }
    }

    /* renamed from: b */
    public static void m104973b(String str, String str2) {
        if (MemLeakManager.isDebug) {
            Log.i(str, str2);
        }
    }

    /* renamed from: c */
    public static void m104975c(String str, String str2) {
        if (MemLeakManager.isDebug) {
            Log.w(str, str2);
        }
    }

    /* renamed from: d */
    public static void m104976d(String str, String str2) {
        if (MemLeakManager.isDebug) {
            Log.e(str, str2);
        }
    }

    /* renamed from: a */
    public static void m104972a(String str, String str2, Throwable th2) {
        if (MemLeakManager.isDebug) {
            Log.w(str, str2, th2);
        }
    }

    /* renamed from: b */
    public static void m104974b(String str, String str2, Throwable th2) {
        if (MemLeakManager.isDebug) {
            Log.e(str, str2, th2);
        }
    }
}
