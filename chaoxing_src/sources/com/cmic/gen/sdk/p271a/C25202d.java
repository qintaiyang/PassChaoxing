package com.cmic.gen.sdk.p271a;

import android.text.TextUtils;
import com.cmic.gen.sdk.p279e.C25253l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
class C25202d {
    /* renamed from: a */
    public static boolean m102977a() {
        return System.currentTimeMillis() >= C25253l.m103231a("sso_config_xf", "client_valid", 0L);
    }

    /* renamed from: b */
    public static boolean m102981b(boolean z11) {
        return "1".equals(C25253l.m103233a("sso_config_xf", "CLOSE_IPV6_LIST", !z11 ? "0" : "1"));
    }

    /* renamed from: c */
    public static boolean m102983c(boolean z11) {
        String str = !z11 ? "0" : "1";
        return "1".equals(C25253l.m103233a("sso_config_xf", "CLOSE_M008_APPID_LIST", str)) || "1".equals(C25253l.m103233a("sso_config_xf", "CLOSE_M008_SDKVERSION_LIST", str));
    }

    /* renamed from: a */
    public static boolean m102978a(boolean z11) {
        return "1".equals(C25253l.m103233a("sso_config_xf", "CLOSE_IPV4_LIST", !z11 ? "0" : "1"));
    }

    /* renamed from: d */
    public static boolean m102984d(boolean z11) {
        return C25253l.m103233a("sso_config_xf", "CLOSE_FRIEND_WAPKS", z11 ? "CU" : "").contains("CU");
    }

    /* renamed from: e */
    public static boolean m102985e(boolean z11) {
        return C25253l.m103233a("sso_config_xf", "CLOSE_FRIEND_WAPKS", z11 ? "CT" : "").contains("CT");
    }

    /* renamed from: f */
    public static boolean m102986f(boolean z11) {
        return "1".equals(C25253l.m103233a("sso_config_xf", "CLOSE_LOGS_VERSION", z11 ? "1" : "0"));
    }

    /* renamed from: b */
    public static String m102980b(String str) {
        String strM103233a = C25253l.m103233a("sso_config_xf", "https_get_phone_scrip_host", (String) null);
        return TextUtils.isEmpty(strM103233a) ? str : strM103233a;
    }

    /* renamed from: a */
    public static String m102976a(String str) {
        String strM103233a = C25253l.m103233a("sso_config_xf", "config_host", (String) null);
        return TextUtils.isEmpty(strM103233a) ? str : strM103233a;
    }

    /* renamed from: c */
    public static String m102982c(String str) {
        String strM103233a = C25253l.m103233a("sso_config_xf", "logHost", "");
        return TextUtils.isEmpty(strM103233a) ? str : strM103233a;
    }

    /* renamed from: b */
    public static int m102979b(int i11) {
        return C25253l.m103229a("sso_config_xf", "pauseTime", i11);
    }

    /* renamed from: a */
    public static int m102975a(int i11) {
        return C25253l.m103229a("sso_config_xf", "maxFailedLogTimes", i11);
    }
}
