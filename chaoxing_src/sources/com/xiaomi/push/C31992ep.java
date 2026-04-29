package com.xiaomi.push;

import android.os.SystemClock;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31989em;
import com.xiaomi.push.service.C32159am;
import com.xiaomi.push.service.XMPushService;
import java.util.Hashtable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ep */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31992ep {

    /* renamed from: a */
    private static final int f122627a = EnumC31985ei.PING_RTT.m129481a();

    /* renamed from: a */
    private static long f122628a = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.ep$a */
    public static class a {

        /* renamed from: a */
        static Hashtable<Integer, Long> f122629a = new Hashtable<>();
    }

    /* renamed from: a */
    public static void m129555a(String str, Exception exc) {
        try {
            C31989em.a aVarM129528b = C31989em.m129528b(exc);
            C31986ej c31986ejM129540a = C31991eo.m129538a().m129540a();
            c31986ejM129540a.m129484a(aVarM129528b.f122606a.m129481a());
            c31986ejM129540a.m129497c(aVarM129528b.f122607a);
            c31986ejM129540a.m129492b(str);
            if (C31991eo.m129537a() != null && C31991eo.m129537a().f122611a != null) {
                c31986ejM129540a.m129496c(C31889au.m128682b(C31991eo.m129537a().f122611a) ? 1 : 0);
            }
            C31991eo.m129538a().m129543a(c31986ejM129540a);
        } catch (NullPointerException unused) {
        }
    }

    /* renamed from: b */
    public static void m129558b(String str, Exception exc) {
        try {
            C31989em.a aVarM129530d = C31989em.m129530d(exc);
            C31986ej c31986ejM129540a = C31991eo.m129538a().m129540a();
            c31986ejM129540a.m129484a(aVarM129530d.f122606a.m129481a());
            c31986ejM129540a.m129497c(aVarM129530d.f122607a);
            c31986ejM129540a.m129492b(str);
            if (C31991eo.m129537a() != null && C31991eo.m129537a().f122611a != null) {
                c31986ejM129540a.m129496c(C31889au.m128682b(C31991eo.m129537a().f122611a) ? 1 : 0);
            }
            C31991eo.m129538a().m129543a(c31986ejM129540a);
        } catch (NullPointerException unused) {
        }
    }

    /* renamed from: a */
    public static void m129554a(String str, int i11, Exception exc) {
        C31986ej c31986ejM129540a = C31991eo.m129538a().m129540a();
        if (C31991eo.m129537a() != null && C31991eo.m129537a().f122611a != null) {
            c31986ejM129540a.m129496c(C31889au.m128682b(C31991eo.m129537a().f122611a) ? 1 : 0);
        }
        if (i11 > 0) {
            c31986ejM129540a.m129484a(EnumC31985ei.GSLB_REQUEST_SUCCESS.m129481a());
            c31986ejM129540a.m129492b(str);
            c31986ejM129540a.m129491b(i11);
            C31991eo.m129538a().m129543a(c31986ejM129540a);
            return;
        }
        try {
            C31989em.a aVarM129526a = C31989em.m129526a(exc);
            c31986ejM129540a.m129484a(aVarM129526a.f122606a.m129481a());
            c31986ejM129540a.m129497c(aVarM129526a.f122607a);
            c31986ejM129540a.m129492b(str);
            C31991eo.m129538a().m129543a(c31986ejM129540a);
        } catch (NullPointerException unused) {
        }
    }

    /* renamed from: b */
    public static void m129557b() {
        m129552a(0, f122627a, null, -1);
    }

    /* renamed from: a */
    public static void m129553a(XMPushService xMPushService, C32159am.b bVar) {
        new C31988el(xMPushService, bVar).m129522a();
    }

    /* renamed from: a */
    public static synchronized void m129550a(int i11, int i12) {
        try {
            if (i12 < 16777215) {
                a.f122629a.put(Integer.valueOf((i11 << 24) | i12), Long.valueOf(System.currentTimeMillis()));
            } else {
                AbstractC31818b.m128241d("stats key should less than 16777215");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public static synchronized void m129552a(int i11, int i12, String str, int i13) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i14 = (i11 << 24) | i12;
            if (a.f122629a.containsKey(Integer.valueOf(i14))) {
                C31986ej c31986ejM129540a = C31991eo.m129538a().m129540a();
                c31986ejM129540a.m129484a(i12);
                c31986ejM129540a.m129491b((int) (jCurrentTimeMillis - a.f122629a.get(Integer.valueOf(i14)).longValue()));
                c31986ejM129540a.m129492b(str);
                if (i13 > -1) {
                    c31986ejM129540a.m129496c(i13);
                }
                C31991eo.m129538a().m129543a(c31986ejM129540a);
                a.f122629a.remove(Integer.valueOf(i12));
            } else {
                AbstractC31818b.m128241d("stats key not found");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public static void m129548a() {
        if (f122628a == 0 || SystemClock.elapsedRealtime() - f122628a > 7200000) {
            f122628a = SystemClock.elapsedRealtime();
            m129550a(0, f122627a);
        }
    }

    /* renamed from: a */
    public static void m129551a(int i11, int i12, int i13, String str, int i14) {
        C31986ej c31986ejM129540a = C31991eo.m129538a().m129540a();
        c31986ejM129540a.m129483a((byte) i11);
        c31986ejM129540a.m129484a(i12);
        c31986ejM129540a.m129491b(i13);
        c31986ejM129540a.m129492b(str);
        c31986ejM129540a.m129496c(i14);
        C31991eo.m129538a().m129543a(c31986ejM129540a);
    }

    /* renamed from: a */
    public static void m129549a(int i11) {
        C31986ej c31986ejM129540a = C31991eo.m129538a().m129540a();
        c31986ejM129540a.m129484a(EnumC31985ei.CHANNEL_STATS_COUNTER.m129481a());
        c31986ejM129540a.m129496c(i11);
        C31991eo.m129538a().m129543a(c31986ejM129540a);
    }

    /* renamed from: a */
    public static byte[] m129556a() {
        C31987ek c31987ekM129541a = C31991eo.m129538a().m129541a();
        if (c31987ekM129541a != null) {
            return C32073hp.m130448a(c31987ekM129541a);
        }
        return null;
    }
}
