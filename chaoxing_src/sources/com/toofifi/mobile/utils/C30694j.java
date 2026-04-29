package com.toofifi.mobile.utils;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.utils.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30694j {

    /* renamed from: a */
    public static Context f117362a;

    /* renamed from: b */
    public static Context m124497b() {
        if (f117362a == null) {
            synchronized (C30694j.class) {
                if (f117362a == null) {
                    try {
                        Class<?> cls = Class.forName("android.app.ActivityThread");
                        Object objInvoke = cls.getMethod("currentActivityThread", null).invoke(cls, null);
                        f117362a = (Context) objInvoke.getClass().getMethod("getApplication", null).invoke(objInvoke, null);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
        return f117362a;
    }

    /* renamed from: a */
    public static int m124496a(String str) {
        return m124497b().getResources().getIdentifier(str, "id", m124497b().getPackageName());
    }

    /* renamed from: c */
    public static int m124498c(String str) {
        return m124497b().getResources().getIdentifier(str, "mipmap", m124497b().getPackageName());
    }
}
