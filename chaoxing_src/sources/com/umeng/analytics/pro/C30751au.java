package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.au */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30751au {

    /* renamed from: a */
    public static final String f117796a = "cl_count";

    /* renamed from: b */
    public static final String f117797b = "interval_";

    /* renamed from: c */
    public static final String f117798c = "config_ts";

    /* renamed from: d */
    public static final String f117799d = "iucc_s1";

    /* renamed from: e */
    public static final String f117800e = "iucc_s2";

    /* renamed from: f */
    public static final String f117801f = "sdk_type_ver";

    /* renamed from: g */
    public static final String f117802g = "should_fetch";

    /* renamed from: h */
    public static final String f117803h = "last_type_index";

    /* renamed from: i */
    private static final String f117804i = "ccg_sp_config_file";

    /* renamed from: a */
    public static SharedPreferences m125189a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences(f117804i, 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    private C30751au() {
    }
}
