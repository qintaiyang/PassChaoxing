package com.networkbench.agent.impl.fragmentadapt;

import android.text.TextUtils;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.fragmentadapt.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29376g {

    /* renamed from: a */
    private static String f110990a;

    /* renamed from: b */
    private static String f110991b;

    /* renamed from: c */
    private static String f110992c;

    /* renamed from: d */
    private static String f110993d;

    /* renamed from: e */
    private static JSONObject f110994e;

    /* renamed from: a */
    public static String m118272a() {
        return !TextUtils.isEmpty(f110990a) ? f110990a : "";
    }

    /* renamed from: b */
    public static String m118276b() {
        return f110992c;
    }

    /* renamed from: c */
    public static String m118278c() {
        return f110993d;
    }

    /* renamed from: b */
    public static void m118277b(String str) {
        f110992c = f110993d;
        f110993d = str;
    }

    /* renamed from: c */
    public static void m118279c(String str) {
        f110990a = f110991b;
        f110991b = str;
    }

    /* renamed from: d */
    public static String m118280d() {
        return f110991b;
    }

    /* renamed from: e */
    public static JSONObject m118281e() {
        return f110994e;
    }

    /* renamed from: a */
    public static void m118274a(String str) {
        f110990a = str;
    }

    /* renamed from: a */
    public static void m118275a(JSONObject jSONObject) {
        f110994e = jSONObject;
    }

    /* renamed from: a */
    public static String m118273a(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.getClass().getCanonicalName();
    }
}
