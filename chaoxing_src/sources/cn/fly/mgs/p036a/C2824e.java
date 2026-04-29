package cn.fly.mgs.p036a;

import cn.fly.tools.FlyLog;

/* renamed from: cn.fly.mgs.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2824e {

    /* renamed from: a */
    private static C2824e f3501a = new C2824e();

    /* renamed from: a */
    public static C2824e m3761a() {
        return f3501a;
    }

    /* renamed from: b */
    public void m3765b(String str) {
        FlyLog.getInstance().d("[IDS][MGS]" + str, new Object[0]);
    }

    /* renamed from: a */
    public void m3762a(String str) {
        FlyLog.getInstance().d("[IDS][MGS]" + str, new Object[0]);
    }

    /* renamed from: b */
    public void m3766b(Throwable th) {
        FlyLog.getInstance().e(th, "[IDS][MGS]", new Object[0]);
    }

    private C2824e() {
    }

    /* renamed from: a */
    public void m3764a(Throwable th) {
        FlyLog.getInstance().d(th, "[IDS][MGS]", new Object[0]);
    }

    /* renamed from: a */
    public void m3763a(String str, Throwable th) {
        FlyLog.getInstance().d(th, "[IDS][MGS] " + str, new Object[0]);
    }
}
