package cn.com.chinatelecom.account.api.p022c;

import android.content.Context;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.p020a.C2633d;
import cn.com.chinatelecom.account.api.p021b.AbstractRunnableC2639e;
import cn.com.chinatelecom.account.api.p021b.C2638d;
import cn.com.chinatelecom.account.api.p023d.C2651b;
import cn.com.chinatelecom.account.api.p023d.C2653d;
import cn.com.chinatelecom.account.api.p023d.C2654e;
import cn.com.chinatelecom.account.api.p023d.C2655f;
import cn.com.chinatelecom.account.api.p023d.C2656g;
import cn.com.chinatelecom.account.api.p023d.C2659j;
import java.net.InetAddress;

/* renamed from: cn.com.chinatelecom.account.api.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2643c {

    /* renamed from: a */
    private static final String f2154a = "c";

    /* renamed from: b */
    private static String f2155b = null;

    /* renamed from: c */
    private static long f2156c = 0;

    /* renamed from: d */
    private static long f2157d = 1800000;

    /* renamed from: a */
    public static synchronized String m2136a() {
        if (System.currentTimeMillis() >= f2156c || !C2653d.m2195a(f2155b)) {
            return null;
        }
        return f2155b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m2141b(String str, String str2, int i2) {
        StringBuilder sb;
        String str3;
        try {
            C2655f.m2225a(str2).m2214b(i2);
            return InetAddress.getByName(str).getHostAddress();
        } catch (Exception e2) {
            if (i2 == 0) {
                sb = new StringBuilder();
                str3 = "first exception: ";
            } else {
                sb = new StringBuilder();
                str3 = "retry exception: ";
            }
            sb.append(str3);
            sb.append(e2.getMessage());
            C2655f.m2225a(str2).m2224g(sb.toString());
            return null;
        }
    }

    /* renamed from: a */
    public static void m2139a(final Context context) {
        if (f2155b == null && C2656g.m2235a() == null) {
            new C2638d().m2129a(new AbstractRunnableC2639e() { // from class: cn.com.chinatelecom.account.api.c.c.1
                @Override // cn.com.chinatelecom.account.api.p021b.AbstractRunnableC2639e
                public void runTask() {
                    C2654e c2654eM2211a;
                    String strM2092a;
                    try {
                        String strM2191a = C2653d.m2191a();
                        C2655f.m2225a(strM2191a).m2212a(C2653d.m2192a(context)).m2218c("dns").m2216b(C2656g.m2245f(context));
                        String strM2092a2 = C2633d.m2092a(C2651b.f2200f);
                        String strM2141b = C2643c.m2141b(strM2092a2, strM2191a, 0);
                        if (TextUtils.isEmpty(strM2141b)) {
                            strM2141b = C2643c.m2141b(strM2092a2, strM2191a, 1);
                        }
                        synchronized (C2643c.class) {
                            try {
                                if (!TextUtils.isEmpty(strM2141b)) {
                                    String unused = C2643c.f2155b = strM2141b;
                                    long unused2 = C2643c.f2156c = System.currentTimeMillis() + C2643c.f2157d;
                                    c2654eM2211a = C2655f.m2225a(strM2191a).m2211a(0);
                                    strM2092a = "success";
                                } else {
                                    c2654eM2211a = C2655f.m2225a(strM2191a).m2211a(80011);
                                    strM2092a = C2633d.m2092a(C2659j.f2260q);
                                }
                                c2654eM2211a.m2222e(strM2092a);
                            } finally {
                            }
                        }
                        C2655f.m2230b(strM2191a);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        }
    }
}
