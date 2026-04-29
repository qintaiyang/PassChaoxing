package cn.fly.mcl.p035c;

import cn.fly.tools.FlyLog;

/* renamed from: cn.fly.mcl.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2809b {

    /* renamed from: a */
    private static C2809b f3305a = new C2809b();

    /* renamed from: a */
    public static C2809b m3533a() {
        return f3305a;
    }

    /* renamed from: a */
    public void m3534a(String str) {
        FlyLog.getInstance().d("[IDS][MCL]" + str, new Object[0]);
    }

    private C2809b() {
    }

    /* renamed from: a */
    public void m3536a(Throwable th) {
        FlyLog.getInstance().d(th, "%s", new Object[]{"[IDS][MCL]"});
    }

    /* renamed from: b */
    public void m3537b(String str) {
        FlyLog.getInstance().d("[IDS][MCL]" + str, new Object[0]);
    }

    /* renamed from: a */
    public void m3535a(String str, Throwable th) {
        FlyLog.getInstance().d(th, "%s", new Object[]{"[IDS][MCL] " + str});
    }
}
