package com.alipay.apmobilesecuritysdk.p082e;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;
import p319q2.C6671a;
import p329r2.C6743b;
import p350t2.C7235a;
import p350t2.C7239e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.e.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3955h {

    /* renamed from: a */
    public static String f7888a = "";

    /* renamed from: a */
    public static long m8644a(Context context) {
        String strM24217a = C7235a.m24217a(context, "vkeyid_settings", "update_time_interval");
        if (C6671a.m22036g(strM24217a)) {
            try {
                return Long.parseLong(strM24217a);
            } catch (Exception unused) {
            }
        }
        return 86400000L;
    }

    /* renamed from: b */
    public static String m8649b(Context context) {
        return C7235a.m24217a(context, "vkeyid_settings", "last_apdid_env");
    }

    /* renamed from: c */
    public static void m8651c(Context context, String str) {
        m8647a(context, "last_apdid_env", str);
    }

    /* renamed from: d */
    public static String m8653d(Context context) {
        return C7235a.m24217a(context, "vkeyid_settings", "dynamic_key");
    }

    /* renamed from: e */
    public static String m8655e(Context context) {
        return C7235a.m24217a(context, "vkeyid_settings", "apse_degrade");
    }

    /* renamed from: f */
    public static String m8657f(Context context) {
        String str;
        SharedPreferences.Editor editorEdit;
        synchronized (C3955h.class) {
            try {
                if (C6671a.m22033d(f7888a)) {
                    String strM24223a = C7239e.m24223a(context, "alipay_vkey_random", "random", "");
                    f7888a = strM24223a;
                    if (C6671a.m22033d(strM24223a)) {
                        String strM22172a = C6743b.m22172a(UUID.randomUUID().toString());
                        f7888a = strM22172a;
                        if (strM22172a != null && (editorEdit = context.getSharedPreferences("alipay_vkey_random", 0).edit()) != null) {
                            editorEdit.putString("random", strM22172a);
                            editorEdit.commit();
                        }
                    }
                }
                str = f7888a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* renamed from: a */
    public static void m8645a(Context context, String str) {
        m8647a(context, "update_time_interval", str);
    }

    /* renamed from: b */
    public static void m8650b(Context context, String str) {
        m8647a(context, "last_machine_boot_time", str);
    }

    /* renamed from: c */
    public static boolean m8652c(Context context) {
        String strM24217a = C7235a.m24217a(context, "vkeyid_settings", "log_switch");
        return strM24217a != null && "1".equals(strM24217a);
    }

    /* renamed from: d */
    public static void m8654d(Context context, String str) {
        m8647a(context, "agent_switch", str);
    }

    /* renamed from: e */
    public static void m8656e(Context context, String str) {
        m8647a(context, "dynamic_key", str);
    }

    /* renamed from: f */
    public static void m8658f(Context context, String str) {
        m8647a(context, "webrtc_url", str);
    }

    /* renamed from: g */
    public static void m8659g(Context context, String str) {
        m8647a(context, "apse_degrade", str);
    }

    /* renamed from: h */
    public static long m8660h(Context context, String str) {
        try {
            String strM24217a = C7235a.m24217a(context, "vkeyid_settings", "vkey_valid" + str);
            if (C6671a.m22033d(strM24217a)) {
                return 0L;
            }
            return Long.parseLong(strM24217a);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: a */
    public static void m8646a(Context context, String str, long j9) {
        C7235a.m24218b(context, "vkeyid_settings", "vkey_valid" + str, String.valueOf(j9));
    }

    /* renamed from: a */
    public static void m8647a(Context context, String str, String str2) {
        C7235a.m24218b(context, "vkeyid_settings", str, str2);
    }

    /* renamed from: a */
    public static void m8648a(Context context, boolean z9) {
        m8647a(context, "log_switch", z9 ? "1" : "0");
    }
}
