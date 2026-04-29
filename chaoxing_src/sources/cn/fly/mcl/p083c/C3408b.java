package cn.fly.mcl.p083c;

import cn.fly.tools.FlyLog;

/* renamed from: cn.fly.mcl.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3408b {

    /* renamed from: a */
    private static C3408b f5254a = new C3408b();

    /* renamed from: a */
    public static C3408b m7063a() {
        return f5254a;
    }

    /* renamed from: a */
    public void m7064a(String str) {
        FlyLog.getInstance().m7919d("[IDS][MCL]" + str, new Object[0]);
    }

    private C3408b() {
    }

    /* renamed from: a */
    public void m7066a(Throwable th2) {
        FlyLog.getInstance().m7921d(th2, "%s", "[IDS][MCL]");
    }

    /* renamed from: b */
    public void m7067b(String str) {
        FlyLog.getInstance().m7919d("[IDS][MCL]" + str, new Object[0]);
    }

    /* renamed from: a */
    public void m7065a(String str, Throwable th2) {
        FlyLog.getInstance().m7921d(th2, "%s", "[IDS][MCL] " + str);
    }
}
