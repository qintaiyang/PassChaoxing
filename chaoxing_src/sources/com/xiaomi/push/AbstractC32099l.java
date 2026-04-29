package com.xiaomi.push;

import android.content.Context;
import android.preference.PreferenceManager;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC32099l {
    /* renamed from: a */
    public static void m130576a(Context context) {
    }

    /* renamed from: a */
    public static boolean m130579a(Context context, String str, boolean z11) {
        m130576a(context);
        return PreferenceManager.getDefaultSharedPreferences(context).getBoolean(str, z11);
    }

    /* renamed from: a */
    public static void m130577a(Context context, String str, boolean z11) {
        m130576a(context);
        PreferenceManager.getDefaultSharedPreferences(context).edit().putBoolean(str, z11).commit();
    }

    /* renamed from: a */
    public static void m130578a(Map<String, String> map, String str, String str2) {
        if (map == null || str == null || str2 == null) {
            return;
        }
        map.put(str, str2);
    }
}
