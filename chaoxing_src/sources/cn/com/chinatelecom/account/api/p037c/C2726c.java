package cn.com.chinatelecom.account.api.p037c;

import android.content.Context;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.p035a.C2716d;
import cn.com.chinatelecom.account.api.p036b.AbstractRunnableC2722e;
import cn.com.chinatelecom.account.api.p036b.C2721d;
import cn.com.chinatelecom.account.api.p038d.C2734b;
import cn.com.chinatelecom.account.api.p038d.C2736d;
import cn.com.chinatelecom.account.api.p038d.C2737e;
import cn.com.chinatelecom.account.api.p038d.C2738f;
import cn.com.chinatelecom.account.api.p038d.C2739g;
import cn.com.chinatelecom.account.api.p038d.C2742j;
import java.net.InetAddress;

/* renamed from: cn.com.chinatelecom.account.api.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2726c {

    /* renamed from: a */
    private static final String f2396a = "c";

    /* renamed from: b */
    private static String f2397b = null;

    /* renamed from: c */
    private static long f2398c = 0;

    /* renamed from: d */
    private static long f2399d = 1800000;

    /* renamed from: a */
    public static synchronized String m2441a() {
        if (System.currentTimeMillis() >= f2398c || !C2736d.m2500a(f2397b)) {
            return null;
        }
        return f2397b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m2446b(String str, String str2, int i9) {
        StringBuilder sb;
        String str3;
        try {
            C2738f.m2530a(str2).m2519b(i9);
            return InetAddress.getByName(str).getHostAddress();
        } catch (Exception e10) {
            if (i9 == 0) {
                sb = new StringBuilder();
                str3 = "first exception: ";
            } else {
                sb = new StringBuilder();
                str3 = "retry exception: ";
            }
            sb.append(str3);
            sb.append(e10.getMessage());
            C2738f.m2530a(str2).m2529g(sb.toString());
            return null;
        }
    }

    /* renamed from: a */
    public static void m2444a(final Context context) {
        if (f2397b == null && C2739g.m2540a() == null) {
            new C2721d().m2434a(new AbstractRunnableC2722e() { // from class: cn.com.chinatelecom.account.api.c.c.1
                @Override // cn.com.chinatelecom.account.api.p036b.AbstractRunnableC2722e
                public void runTask() {
                    C2737e c2737eM2516a;
                    String strM2397a;
                    try {
                        String strM2496a = C2736d.m2496a();
                        C2738f.m2530a(strM2496a).m2517a(C2736d.m2497a(context)).m2523c("dns").m2521b(C2739g.m2550f(context));
                        String strM2397a2 = C2716d.m2397a(C2734b.f2442f);
                        String strM2446b = C2726c.m2446b(strM2397a2, strM2496a, 0);
                        if (TextUtils.isEmpty(strM2446b)) {
                            strM2446b = C2726c.m2446b(strM2397a2, strM2496a, 1);
                        }
                        synchronized (C2726c.class) {
                            try {
                                if (!TextUtils.isEmpty(strM2446b)) {
                                    String unused = C2726c.f2397b = strM2446b;
                                    long unused2 = C2726c.f2398c = System.currentTimeMillis() + C2726c.f2399d;
                                    c2737eM2516a = C2738f.m2530a(strM2496a).m2516a(0);
                                    strM2397a = "success";
                                } else {
                                    c2737eM2516a = C2738f.m2530a(strM2496a).m2516a(80011);
                                    strM2397a = C2716d.m2397a(C2742j.f2502q);
                                }
                                c2737eM2516a.m2527e(strM2397a);
                            } finally {
                            }
                        }
                        C2738f.m2535b(strM2496a);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        }
    }
}
