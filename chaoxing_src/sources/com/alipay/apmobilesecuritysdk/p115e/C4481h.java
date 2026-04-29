package com.alipay.apmobilesecuritysdk.p115e;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;
import p871q2.C39171a;
import p907r2.C39381b;
import p954t2.C40124a;
import p954t2.C40128e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.e.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4481h {

    /* renamed from: a */
    public static String f9615a = "";

    /* renamed from: a */
    public static long m11926a(Context context) {
        String strM163114a = C40124a.m163114a(context, "vkeyid_settings", "update_time_interval");
        if (C39171a.m159574g(strM163114a)) {
            try {
                return Long.parseLong(strM163114a);
            } catch (Exception unused) {
            }
        }
        return 86400000L;
    }

    /* renamed from: b */
    public static String m11931b(Context context) {
        return C40124a.m163114a(context, "vkeyid_settings", "last_apdid_env");
    }

    /* renamed from: c */
    public static void m11933c(Context context, String str) {
        m11929a(context, "last_apdid_env", str);
    }

    /* renamed from: d */
    public static String m11935d(Context context) {
        return C40124a.m163114a(context, "vkeyid_settings", "dynamic_key");
    }

    /* renamed from: e */
    public static String m11937e(Context context) {
        return C40124a.m163114a(context, "vkeyid_settings", "apse_degrade");
    }

    /* renamed from: f */
    public static String m11939f(Context context) {
        String str;
        SharedPreferences.Editor editorEdit;
        synchronized (C4481h.class) {
            try {
                if (C39171a.m159571d(f9615a)) {
                    String strM163120a = C40128e.m163120a(context, "alipay_vkey_random", "random", "");
                    f9615a = strM163120a;
                    if (C39171a.m159571d(strM163120a)) {
                        String strM160167a = C39381b.m160167a(UUID.randomUUID().toString());
                        f9615a = strM160167a;
                        if (strM160167a != null && (editorEdit = context.getSharedPreferences("alipay_vkey_random", 0).edit()) != null) {
                            editorEdit.putString("random", strM160167a);
                            editorEdit.commit();
                        }
                    }
                }
                str = f9615a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }

    /* renamed from: a */
    public static void m11927a(Context context, String str) {
        m11929a(context, "update_time_interval", str);
    }

    /* renamed from: b */
    public static void m11932b(Context context, String str) {
        m11929a(context, "last_machine_boot_time", str);
    }

    /* renamed from: c */
    public static boolean m11934c(Context context) {
        String strM163114a = C40124a.m163114a(context, "vkeyid_settings", "log_switch");
        return strM163114a != null && "1".equals(strM163114a);
    }

    /* renamed from: d */
    public static void m11936d(Context context, String str) {
        m11929a(context, "agent_switch", str);
    }

    /* renamed from: e */
    public static void m11938e(Context context, String str) {
        m11929a(context, "dynamic_key", str);
    }

    /* renamed from: f */
    public static void m11940f(Context context, String str) {
        m11929a(context, "webrtc_url", str);
    }

    /* renamed from: g */
    public static void m11941g(Context context, String str) {
        m11929a(context, "apse_degrade", str);
    }

    /* renamed from: h */
    public static long m11942h(Context context, String str) {
        try {
            String strM163114a = C40124a.m163114a(context, "vkeyid_settings", "vkey_valid" + str);
            if (C39171a.m159571d(strM163114a)) {
                return 0L;
            }
            return Long.parseLong(strM163114a);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: a */
    public static void m11928a(Context context, String str, long j11) {
        C40124a.m163115b(context, "vkeyid_settings", "vkey_valid" + str, String.valueOf(j11));
    }

    /* renamed from: a */
    public static void m11929a(Context context, String str, String str2) {
        C40124a.m163115b(context, "vkeyid_settings", str, str2);
    }

    /* renamed from: a */
    public static void m11930a(Context context, boolean z11) {
        m11929a(context, "log_switch", z11 ? "1" : "0");
    }
}
