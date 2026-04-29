package cn.fly.mgs.p051a;

import cn.fly.tools.FlyLog;

/* renamed from: cn.fly.mgs.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2907e {

    /* renamed from: a */
    private static C2907e f3743a = new C2907e();

    /* renamed from: a */
    public static C2907e m3950a() {
        return f3743a;
    }

    /* renamed from: b */
    public void m3954b(String str) {
        FlyLog.getInstance().m4628d("[IDS][MGS]" + str, new Object[0]);
    }

    /* renamed from: a */
    public void m3951a(String str) {
        FlyLog.getInstance().m4628d("[IDS][MGS]" + str, new Object[0]);
    }

    /* renamed from: b */
    public void m3955b(Throwable th) {
        FlyLog.getInstance().m4635e(th, "[IDS][MGS]", new Object[0]);
    }

    private C2907e() {
    }

    /* renamed from: a */
    public void m3953a(Throwable th) {
        FlyLog.getInstance().m4630d(th, "[IDS][MGS]", new Object[0]);
    }

    /* renamed from: a */
    public void m3952a(String str, Throwable th) {
        FlyLog.getInstance().m4630d(th, "[IDS][MGS] " + str, new Object[0]);
    }
}
