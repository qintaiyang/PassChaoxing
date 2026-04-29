package com.alibaba.android.arouter.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.alibaba.android.arouter.launcher.C3206a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.android.arouter.utils.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3212e {

    /* renamed from: a */
    public static String f5683a;

    /* renamed from: b */
    public static int f5684b;

    /* renamed from: c */
    public static void m6446c(Context context) {
        if (TextUtils.isEmpty(f5683a) || f5684b == 0) {
            return;
        }
        context.getSharedPreferences(C3209b.f5675j, 0).edit().putString(C3209b.f5677l, f5683a).putInt(C3209b.f5678m, f5684b).apply();
    }

    /* renamed from: a */
    public static PackageInfo m6444a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16384);
        } catch (Exception unused) {
            C3206a.f5643e.error("ARouter::", "Get package info error.");
            return null;
        }
    }

    /* renamed from: b */
    public static boolean m6445b(Context context) {
        PackageInfo packageInfoM6444a = m6444a(context);
        if (packageInfoM6444a != null) {
            String str = packageInfoM6444a.versionName;
            int i9 = packageInfoM6444a.versionCode;
            SharedPreferences sharedPreferences = context.getSharedPreferences(C3209b.f5675j, 0);
            if (str.equals(sharedPreferences.getString(C3209b.f5677l, null)) && i9 == sharedPreferences.getInt(C3209b.f5678m, -1)) {
                return false;
            }
            f5683a = str;
            f5684b = i9;
        }
        return true;
    }
}
