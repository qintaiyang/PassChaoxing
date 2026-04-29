package com.chaoxing.core.util;

import android.content.Context;
import p010a9.C0112b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.core.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6774c {

    /* renamed from: a */
    public static final String f20996a = "app_config_data";

    /* renamed from: b */
    public static final String f20997b = "screen_brightness";

    /* renamed from: c */
    public static String f20998c = C0112b.m560a() + ".startactivity";

    /* renamed from: d */
    public static String f20999d = C0112b.m560a() + ".stopactivity";

    /* renamed from: a */
    public static float m24673a(Context con) {
        return con.getSharedPreferences(f20996a, 0).getFloat(f20997b, -1.0f);
    }

    /* renamed from: b */
    public static void m24674b(Context con, float brightness) {
        con.getSharedPreferences(f20996a, 0).edit().putFloat(f20997b, brightness).commit();
    }
}
