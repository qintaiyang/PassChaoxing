package com.umeng.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.pro.C30761bd;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.common.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30874b {

    /* renamed from: a */
    private static C30874b f118839a;

    /* renamed from: b */
    private static Context f118840b;

    /* renamed from: c */
    private static String f118841c;

    /* renamed from: d */
    private static final String f118842d = C30761bd.m125244b().m125247b("user");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.common.b$a */
    public static final class a {

        /* renamed from: a */
        private static final C30874b f118843a = new C30874b();

        private a() {
        }
    }

    /* renamed from: a */
    public static synchronized C30874b m125900a(Context context) {
        try {
            if (f118840b == null && context != null) {
                f118840b = context.getApplicationContext();
            }
            if (f118840b != null) {
                f118841c = context.getPackageName();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return a.f118843a;
    }

    /* renamed from: e */
    private SharedPreferences m125904e() {
        Context context = f118840b;
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(f118842d + f118841c, 0);
    }

    /* renamed from: c */
    public String m125910c() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f118840b);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("st", null);
        }
        return null;
    }

    /* renamed from: d */
    public int m125911d() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f118840b);
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("vt", 0);
        }
        return 0;
    }

    /* renamed from: b */
    public void m125909b() {
        SharedPreferences sharedPreferencesM125904e = m125904e();
        if (sharedPreferencesM125904e != null) {
            sharedPreferencesM125904e.edit().remove("au_p").remove("au_u").commit();
        }
    }

    /* renamed from: a */
    public void m125907a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        SharedPreferences.Editor editorEdit = m125904e().edit();
        editorEdit.putString("au_p", str);
        editorEdit.putString("au_u", str2);
        editorEdit.commit();
    }

    /* renamed from: a */
    public String[] m125908a() {
        SharedPreferences sharedPreferencesM125904e = m125904e();
        if (sharedPreferencesM125904e != null) {
            String string = sharedPreferencesM125904e.getString("au_p", null);
            String string2 = sharedPreferencesM125904e.getString("au_u", null);
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                return new String[]{string, string2};
            }
        }
        return null;
    }

    /* renamed from: a */
    public void m125906a(String str) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f118840b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("st", str).commit();
        }
    }

    /* renamed from: a */
    public void m125905a(int i11) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f118840b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt("vt", i11).commit();
        }
    }

    /* renamed from: a */
    public static String m125901a(Context context, String str, String str2) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(str, 0)) == null) {
            return "";
        }
        return sharedPreferences.getString(str2, "");
    }

    /* renamed from: a */
    public static void m125903a(Context context, String str, String str2, String str3) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        if (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(str, 0)) == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.putString(str2, str3);
        editorEdit.commit();
    }

    /* renamed from: a */
    public static void m125902a(Context context, String str) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(str, 0).edit();
        editorEdit.remove("debugkey");
        editorEdit.remove("period");
        editorEdit.remove(AnalyticsConfig.RTD_START_TIME);
        editorEdit.clear();
        editorEdit.commit();
    }
}
