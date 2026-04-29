package cn.com.chinatelecom.account.api.p071d;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* renamed from: cn.com.chinatelecom.account.api.d.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C3248c {
    /* renamed from: a */
    private static SharedPreferences m5779a(Context context) {
        return context.getSharedPreferences(m5785b(context), 0);
    }

    /* renamed from: b */
    public static int m5783b(Context context, String str, int i11) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                return m5779a(context).getInt(str, i11);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return i11;
    }

    /* renamed from: a */
    public static void m5780a(Context context, String str, int i11) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            m5779a(context).edit().putInt(str, i11).commit();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public static long m5784b(Context context, String str, long j11) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                return m5779a(context).getLong(str, j11);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return j11;
    }

    /* renamed from: a */
    public static void m5781a(Context context, String str, String str2) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            m5779a(context).edit().putString(str, str2).commit();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    private static String m5785b(Context context) {
        return "ct_account_api_sdk";
    }

    /* renamed from: a */
    public static boolean m5782a(Context context, String str, long j11) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return m5779a(context).edit().putLong(str, j11).commit();
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static String m5786b(Context context, String str, String str2) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                return m5779a(context).getString(str, str2);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return str2;
    }
}
