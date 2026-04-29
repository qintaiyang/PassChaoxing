package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.pro.C30761bd;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.internal.utils.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30917j {

    /* renamed from: a */
    private static final String f119113a = C30761bd.m125244b().m125247b(C30761bd.f117879r);

    /* renamed from: b */
    private static final String f119114b = "um_common_strength";

    /* renamed from: c */
    private static final String f119115c = "um_common_battery";

    /* renamed from: a */
    public static String m126061a(Context context) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(f119113a, 0)) == null) {
            return null;
        }
        return sharedPreferences.getString(f119115c, null);
    }

    /* renamed from: a */
    public static void m126062a(Context context, String str) {
        SharedPreferences sharedPreferences;
        if (context == null || TextUtils.isEmpty(str) || (sharedPreferences = context.getApplicationContext().getSharedPreferences(f119113a, 0)) == null) {
            return;
        }
        sharedPreferences.edit().putString(f119115c, str).commit();
    }
}
