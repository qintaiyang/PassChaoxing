package com.chaoxing.mobile.activity;

import android.content.Context;
import java.util.HashMap;
import p011aa.C0117a;
import p540e9.SharedPreferencesC32779b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.activity.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8252c {

    /* renamed from: a */
    public static volatile C8252c f26962a = null;

    /* renamed from: b */
    public static final String f26963b = "app_icon";

    /* renamed from: c */
    public static final String f26964c = "key_fid";

    /* renamed from: d */
    public static final String f26965d = "com.chaoxing.mobile.SplashActivityAlias1";

    /* renamed from: e */
    public static HashMap<String, String> f26966e;

    static {
        HashMap<String, String> map = new HashMap<>();
        f26966e = map;
        map.put("-1", "com.chaoxing.mobile.activity.SplashActivity");
        f26966e.put("-2", "com.chaoxing.mobile.SplashActivityAlias2");
        f26966e.put("220328", "com.chaoxing.mobile.SplashActivityAlias3");
        f26966e.put("220326", "com.chaoxing.mobile.SplashActivityAlias4");
    }

    /* renamed from: b */
    public static C8252c m31639b() {
        if (f26962a == null) {
            synchronized (C8252c.class) {
                try {
                    if (f26962a == null) {
                        f26962a = new C8252c();
                    }
                } finally {
                }
            }
        }
        return f26962a;
    }

    /* renamed from: a */
    public String m31640a(String value) {
        String str = f26966e.get(value);
        return C0117a.m582d(str) ? f26965d : str;
    }

    /* renamed from: c */
    public String m31641c(Context context) {
        String str = f26966e.get(SharedPreferencesC32779b.m133260k(context, f26963b).getString(f26964c, ""));
        return C0117a.m582d(str) ? f26965d : str;
    }

    /* renamed from: d */
    public String m31642d(Context context) {
        return SharedPreferencesC32779b.m133260k(context, f26963b).getString(f26964c, "");
    }

    /* renamed from: e */
    public HashMap<String, String> m31643e() {
        return f26966e;
    }

    /* renamed from: f */
    public void m31644f(Context context, String key) {
        SharedPreferencesC32779b.m133260k(context, f26963b).edit().putString(f26964c, key).apply();
    }
}
