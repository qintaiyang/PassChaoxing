package com.umeng.commonsdk.statistics.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.pro.C30761bd;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.statistics.common.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30932d {

    /* renamed from: a */
    private static C30932d f119196a;

    /* renamed from: b */
    private static Context f119197b;

    /* renamed from: c */
    private static String f119198c;

    /* renamed from: d */
    private static final String f119199d = C30761bd.m125244b().m125247b("user");

    /* renamed from: a */
    public static synchronized C30932d m126211a(Context context) {
        try {
            f119197b = context.getApplicationContext();
            f119198c = context.getPackageName();
            if (f119196a == null) {
                f119196a = new C30932d(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f119196a;
    }

    /* renamed from: d */
    public String[] m126219d() {
        try {
            SharedPreferences sharedPreferencesM126212f = m126212f();
            String string = sharedPreferencesM126212f.getString("au_p", null);
            String string2 = sharedPreferencesM126212f.getString("au_u", null);
            if (string == null || string2 == null) {
                return null;
            }
            return new String[]{string, string2};
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: f */
    private SharedPreferences m126212f() {
        return f119197b.getSharedPreferences(f119199d + f119198c, 0);
    }

    /* renamed from: b */
    public String m126217b() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f119197b);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("st", null);
        }
        return null;
    }

    /* renamed from: c */
    public boolean m126218c() {
        return UMFrUtils.envelopeFileNumber(f119197b) > 0;
    }

    public C30932d(Context context) {
    }

    /* renamed from: e */
    public void m126220e() {
        m126212f().edit().remove("au_p").remove("au_u").commit();
    }

    /* renamed from: a */
    public void m126214a(int i11) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f119197b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt("vt", i11).commit();
        }
    }

    /* renamed from: a */
    public int m126213a() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f119197b);
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("vt", 0);
        }
        return 0;
    }

    /* renamed from: a */
    public void m126215a(String str) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f119197b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("st", str).commit();
        }
    }

    /* renamed from: a */
    public void m126216a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        SharedPreferences.Editor editorEdit = m126212f().edit();
        editorEdit.putString("au_p", str);
        editorEdit.putString("au_u", str2);
        editorEdit.commit();
    }
}
