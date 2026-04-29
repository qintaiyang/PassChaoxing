package com.danikula.videocache;

import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.danikula.videocache.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25466h {

    /* renamed from: a */
    public static final String f97026a = "HttpProxyCacheDebuger";

    /* renamed from: b */
    public static boolean f97027b = true;

    /* renamed from: a */
    public static void m104138a() {
        f97027b = false;
    }

    /* renamed from: b */
    public static void m104139b() {
        f97027b = true;
    }

    /* renamed from: c */
    public static boolean m104140c() {
        return f97027b;
    }

    /* renamed from: d */
    public static void m104141d(String str) {
        if (!f97027b || TextUtils.isEmpty(str)) {
            return;
        }
        Log.e(f97026a, str);
    }

    /* renamed from: e */
    public static void m104142e(String str, Exception exc) {
        if (f97027b) {
            if (!TextUtils.isEmpty(str)) {
                Log.e(f97026a, str);
            }
            exc.printStackTrace();
        }
    }

    /* renamed from: f */
    public static void m104143f(String str, String str2) {
        if (!f97027b || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.e(str, str2);
    }

    /* renamed from: g */
    public static void m104144g(String str) {
        m104145h(f97026a, str);
    }

    /* renamed from: h */
    public static void m104145h(String str, String str2) {
        if (!f97027b || str2 == null || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(str, str2);
    }

    /* renamed from: i */
    public static void m104146i(String str) {
        m104147j(f97026a, str);
    }

    /* renamed from: j */
    public static void m104147j(String str, String str2) {
        if (!f97027b || str2 == null || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(str, str2);
    }
}
