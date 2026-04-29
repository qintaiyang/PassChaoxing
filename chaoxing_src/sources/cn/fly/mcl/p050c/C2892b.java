package cn.fly.mcl.p050c;

import cn.fly.tools.FlyLog;

/* renamed from: cn.fly.mcl.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2892b {

    /* renamed from: a */
    private static C2892b f3547a = new C2892b();

    /* renamed from: a */
    public static C2892b m3772a() {
        return f3547a;
    }

    /* renamed from: a */
    public void m3773a(String str) {
        FlyLog.getInstance().m4628d("[IDS][MCL]" + str, new Object[0]);
    }

    private C2892b() {
    }

    /* renamed from: a */
    public void m3775a(Throwable th) {
        FlyLog.getInstance().m4630d(th, "%s", "[IDS][MCL]");
    }

    /* renamed from: b */
    public void m3776b(String str) {
        FlyLog.getInstance().m4628d("[IDS][MCL]" + str, new Object[0]);
    }

    /* renamed from: a */
    public void m3774a(String str, Throwable th) {
        FlyLog.getInstance().m4630d(th, "%s", "[IDS][MCL] " + str);
    }
}
