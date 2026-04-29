package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.C25659e;
import java.io.File;
import java.util.Locale;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ah */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25579ah {

    /* renamed from: a */
    static Pattern f97396a = Pattern.compile("Threads:\\s*(\\d+)\\s*");

    /* renamed from: b */
    static Pattern f97397b = Pattern.compile("MemTotal:\\s*(\\d+)\\s*kB");

    /* renamed from: c */
    static Pattern f97398c = Pattern.compile("MemFree:\\s*(\\d+)\\s*kB");

    /* renamed from: d */
    static Pattern f97399d = Pattern.compile("MemAvailable:\\s*(\\d+)\\s*kB");

    /* renamed from: e */
    public static c f97400e = new c();

    /* renamed from: f */
    public static c f97401f = new c();

    /* renamed from: g */
    public static b f97402g = new b();

    /* renamed from: h */
    public static b f97403h = new b();

    /* renamed from: i */
    public static a f97404i = new a();

    /* renamed from: j */
    public static a f97405j = new a();

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ah$a */
    public static class a {

        /* renamed from: a */
        public long f97406a;

        /* renamed from: b */
        public long f97407b;

        /* renamed from: c */
        public long f97408c;

        /* renamed from: d */
        public long f97409d;

        /* renamed from: e */
        public float f97410e;
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ah$b */
    public static class b {

        /* renamed from: a */
        public int f97411a;

        /* renamed from: b */
        public int f97412b;

        /* renamed from: c */
        public int f97413c;

        /* renamed from: d */
        public float f97414d;
    }

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ah$c */
    public static class c {

        /* renamed from: a */
        public int f97415a;
    }

    /* renamed from: a */
    public static void m104460a() throws Throwable {
        f97405j = f97404i;
        f97403h = f97402g;
        f97401f = f97400e;
        f97404i = new a();
        f97400e = new c();
        f97402g = new b();
        f97404i.f97406a = Runtime.getRuntime().maxMemory();
        f97404i.f97407b = Runtime.getRuntime().totalMemory();
        f97404i.f97408c = Runtime.getRuntime().freeMemory();
        a aVar = f97404i;
        long j11 = aVar.f97407b - aVar.f97408c;
        aVar.f97409d = j11;
        aVar.f97410e = (j11 * 1.0f) / aVar.f97406a;
        C25659e.m104956a(new File("/proc/meminfo"), new C25659e.a() { // from class: com.efs.sdk.memleaksdk.monitor.internal.ah.1
            @Override // com.efs.sdk.memleaksdk.monitor.internal.C25659e.a
            /* renamed from: a */
            public boolean mo104442a(String str) {
                if (str.startsWith("MemTotal")) {
                    C25579ah.f97402g.f97411a = C25579ah.m104461b(str, C25579ah.f97397b);
                    return true;
                }
                if (str.startsWith("MemFree")) {
                    C25579ah.f97402g.f97412b = C25579ah.m104461b(str, C25579ah.f97398c);
                    return true;
                }
                if (!str.startsWith("MemAvailable")) {
                    return true;
                }
                C25579ah.f97402g.f97413c = C25579ah.m104461b(str, C25579ah.f97399d);
                return true;
            }
        });
        C25659e.m104956a(new File("/proc/self/status"), new C25659e.a() { // from class: com.efs.sdk.memleaksdk.monitor.internal.ah.2
            @Override // com.efs.sdk.memleaksdk.monitor.internal.C25659e.a
            /* renamed from: a */
            public boolean mo104442a(String str) {
                if (C25579ah.f97400e.f97415a != 0) {
                    return false;
                }
                if (!str.startsWith("Threads")) {
                    return true;
                }
                C25579ah.f97400e.f97415a = C25579ah.m104461b(str, C25579ah.f97396a);
                return true;
            }
        });
        f97402g.f97414d = (r0.f97413c * 1.0f) / r0.f97411a;
        C25661g.m104973b("UMonitor.Java", "---- Monitor Memory ----");
        Locale locale = Locale.US;
        C25661g.m104973b("UMonitor.Java", String.format(locale, "java heap max:%d used ratio:%f%%", Long.valueOf(f97404i.f97406a), Float.valueOf(f97404i.f97410e * 100.0f)));
        C25661g.m104973b("UMonitor.Java", String.format(locale, "process threads:%d", Integer.valueOf(f97400e.f97415a)));
        C25661g.m104973b("UMonitor.Java", String.format(locale, "mem info total:%dkB free:%dkB available:%dkB, ratio: %.1f%%", Integer.valueOf(f97402g.f97411a), Integer.valueOf(f97402g.f97412b), Integer.valueOf(f97402g.f97413c), Float.valueOf(f97402g.f97414d * 100.0f)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static int m104461b(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.matches()) {
            return 0;
        }
        MatchResult matchResult = matcher.toMatchResult();
        if (matchResult.groupCount() > 0) {
            try {
                return Integer.parseInt(matchResult.group(1));
            } catch (NumberFormatException e11) {
                C25661g.m104974b("UMonitor.Java", "match value parse failed", e11);
            }
        }
        return 0;
    }
}
