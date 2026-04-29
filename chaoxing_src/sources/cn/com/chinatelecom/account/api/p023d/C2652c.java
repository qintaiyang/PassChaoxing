package cn.com.chinatelecom.account.api.p023d;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* renamed from: cn.com.chinatelecom.account.api.d.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C2652c {
    /* renamed from: a */
    private static SharedPreferences m2183a(Context context) {
        return context.getSharedPreferences(m2189b(context), 0);
    }

    /* renamed from: b */
    public static int m2187b(Context context, String str, int i2) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                return m2183a(context).getInt(str, i2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return i2;
    }

    /* renamed from: a */
    public static void m2184a(Context context, String str, int i2) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            m2183a(context).edit().putInt(str, i2).commit();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    public static long m2188b(Context context, String str, long j2) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                return m2183a(context).getLong(str, j2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return j2;
    }

    /* renamed from: a */
    public static void m2185a(Context context, String str, String str2) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            m2183a(context).edit().putString(str, str2).commit();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    private static String m2189b(Context context) {
        return "ct_account_api_sdk";
    }

    /* renamed from: a */
    public static boolean m2186a(Context context, String str, long j2) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return m2183a(context).edit().putLong(str, j2).commit();
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static String m2190b(Context context, String str, String str2) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                return m2183a(context).getString(str, str2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return str2;
    }
}
