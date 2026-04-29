package com.alibaba.android.arouter.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.alibaba.android.arouter.launcher.C3731a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.android.arouter.utils.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3737e {

    /* renamed from: a */
    public static String f7410a;

    /* renamed from: b */
    public static int f7411b;

    /* renamed from: c */
    public static void m9734c(Context context) {
        if (TextUtils.isEmpty(f7410a) || f7411b == 0) {
            return;
        }
        context.getSharedPreferences(C3734b.f7402j, 0).edit().putString(C3734b.f7404l, f7410a).putInt(C3734b.f7405m, f7411b).apply();
    }

    /* renamed from: a */
    public static PackageInfo m9732a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16384);
        } catch (Exception unused) {
            C3731a.f7370e.error("ARouter::", "Get package info error.");
            return null;
        }
    }

    /* renamed from: b */
    public static boolean m9733b(Context context) {
        PackageInfo packageInfoM9732a = m9732a(context);
        if (packageInfoM9732a != null) {
            String str = packageInfoM9732a.versionName;
            int i11 = packageInfoM9732a.versionCode;
            SharedPreferences sharedPreferences = context.getSharedPreferences(C3734b.f7402j, 0);
            if (str.equals(sharedPreferences.getString(C3734b.f7404l, null)) && i11 == sharedPreferences.getInt(C3734b.f7405m, -1)) {
                return false;
            }
            f7410a = str;
            f7411b = i11;
        }
        return true;
    }
}
