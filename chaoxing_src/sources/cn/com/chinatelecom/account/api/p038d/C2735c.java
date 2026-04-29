package cn.com.chinatelecom.account.api.p038d;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* renamed from: cn.com.chinatelecom.account.api.d.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C2735c {
    /* renamed from: a */
    private static SharedPreferences m2488a(Context context) {
        return context.getSharedPreferences(m2494b(context), 0);
    }

    /* renamed from: b */
    public static int m2492b(Context context, String str, int i9) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                return m2488a(context).getInt(str, i9);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return i9;
    }

    /* renamed from: a */
    public static void m2489a(Context context, String str, int i9) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            m2488a(context).edit().putInt(str, i9).commit();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: b */
    public static long m2493b(Context context, String str, long j9) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                return m2488a(context).getLong(str, j9);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return j9;
    }

    /* renamed from: a */
    public static void m2490a(Context context, String str, String str2) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            m2488a(context).edit().putString(str, str2).commit();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: b */
    private static String m2494b(Context context) {
        return "ct_account_api_sdk";
    }

    /* renamed from: a */
    public static boolean m2491a(Context context, String str, long j9) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return m2488a(context).edit().putLong(str, j9).commit();
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static String m2495b(Context context, String str, String str2) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                return m2488a(context).getString(str, str2);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return str2;
    }
}
