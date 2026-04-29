package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.secure.android.common.ssl.util.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27882g {

    /* renamed from: a */
    private static final String f105425a = "aegis";

    /* renamed from: b */
    private static SharedPreferences f105426b;

    /* renamed from: a */
    public static long m112812a(String str, long j11, Context context) {
        return m112816b(context).getLong(str, j11);
    }

    /* renamed from: b */
    public static synchronized SharedPreferences m112816b(Context context) {
        try {
            if (f105426b == null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    f105426b = context.createDeviceProtectedStorageContext().getSharedPreferences(f105425a, 0);
                } else {
                    f105426b = context.getApplicationContext().getSharedPreferences(f105425a, 0);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f105426b;
    }

    /* renamed from: a */
    public static int m112811a(String str, int i11, Context context) {
        return m112816b(context).getInt(str, i11);
    }

    /* renamed from: a */
    public static String m112813a(String str, String str2, Context context) {
        return m112816b(context).getString(str, str2);
    }

    /* renamed from: a */
    public static void m112815a(String str, Context context) {
        m112816b(context).edit().remove(str).apply();
    }

    /* renamed from: a */
    public static void m112814a(Context context) {
        m112816b(context).edit().clear().apply();
    }

    /* renamed from: b */
    public static void m112818b(String str, long j11, Context context) {
        m112816b(context).edit().putLong(str, j11).apply();
    }

    /* renamed from: b */
    public static void m112817b(String str, int i11, Context context) {
        m112816b(context).edit().putInt(str, i11).apply();
    }

    /* renamed from: b */
    public static void m112819b(String str, String str2, Context context) {
        m112816b(context).edit().putString(str, str2).apply();
    }
}
