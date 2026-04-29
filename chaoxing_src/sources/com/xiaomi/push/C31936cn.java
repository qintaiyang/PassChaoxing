package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.service.C32199m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.cn */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31936cn {

    /* renamed from: a */
    private static int f122170a = -1;

    /* renamed from: a */
    private static C31940cr f122171a;

    /* renamed from: a */
    private static String f122172a;

    /* renamed from: a */
    public static void m129003a(Context context, AbstractC32004fa abstractC32004fa) {
        if (m129007a(context)) {
            if (f122171a == null) {
                f122171a = new C31940cr(context);
            }
            abstractC32004fa.m129646a(f122171a);
            m129006a("startStats");
        }
    }

    /* renamed from: b */
    public static void m129008b(Context context, AbstractC32004fa abstractC32004fa) {
        C31940cr c31940cr = f122171a;
        if (c31940cr != null) {
            abstractC32004fa.m129655b(c31940cr);
            f122171a = null;
            m129006a("stopStats");
        }
    }

    /* renamed from: b */
    private static synchronized void m129009b(String str) {
        try {
            if ("WIFI-ID-UNKNOWN".equals(str)) {
                String str2 = f122172a;
                if (str2 == null || !str2.startsWith("W-")) {
                    f122172a = null;
                }
            } else {
                f122172a = str;
            }
            m129006a("updateNetId new networkId = " + str + ", finally netId = " + f122172a);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    private static boolean m129007a(Context context) {
        return C31933ck.m128996a(context);
    }

    /* renamed from: a */
    public static void m129005a(Context context, String str, int i11) {
        if (!m129007a(context)) {
            m129006a("onDisconnection shouldSampling = false");
            return;
        }
        C31939cq.m129047a(context, str, C31889au.m128682b(context), System.currentTimeMillis(), i11, C32199m.m131014a(context).m131038b(), m129000a(context), m129001a(), f122170a);
        m129006a("onDisconnection");
    }

    /* renamed from: a */
    public static void m129002a(Context context) {
        if (!m129007a(context)) {
            m129006a("onReconnection shouldSampling = false");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        f122170a = m129000a(context);
        C31939cq.m129045a(context, jCurrentTimeMillis);
        m129006a("onReconnection connectedNetworkType = " + f122170a);
    }

    /* renamed from: a */
    public static void m129004a(Context context, String str) {
        if (!m129007a(context)) {
            m129006a("onWifiChanged shouldSampling = false");
            return;
        }
        m129006a("onWifiChanged wifiDigest = " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m129009b("W-" + str);
    }

    /* renamed from: a */
    private static int m129000a(Context context) {
        String str;
        try {
            C31890av c31890avM128665a = C31889au.m128665a();
            if (c31890avM128665a != null) {
                if (c31890avM128665a.m128692a() == 0) {
                    String strM128698b = c31890avM128665a.m128698b();
                    if (TextUtils.isEmpty(strM128698b) || "UNKNOWN".equalsIgnoreCase(strM128698b)) {
                        str = null;
                    } else {
                        str = "M-" + strM128698b;
                    }
                    m129009b(str);
                    return 0;
                }
                if (c31890avM128665a.m128692a() != 1 && c31890avM128665a.m128692a() != 6) {
                    m129009b(null);
                    return -1;
                }
                m129009b("WIFI-ID-UNKNOWN");
                return 1;
            }
            m129009b(null);
            return -1;
        } catch (Exception e11) {
            AbstractC31818b.m128241d("DisconnectStatsHelper getNetType occurred error: " + e11.getMessage());
            m129009b(null);
            return -1;
        }
    }

    /* renamed from: a */
    private static synchronized String m129001a() {
        return f122172a;
    }

    /* renamed from: a */
    public static void m129006a(String str) {
        C31933ck.m128995a("Push-DiscntStats", str);
    }
}
