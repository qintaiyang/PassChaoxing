package cn.fly.apc.p075a;

import cn.fly.tools.FlyLog;

/* renamed from: cn.fly.apc.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3296f {

    /* renamed from: a */
    private static C3296f f4653a = new C3296f();

    /* renamed from: a */
    public static C3296f m6193a() {
        return f4653a;
    }

    /* renamed from: a */
    public void m6195a(Throwable th2) {
        FlyLog.getInstance().m7921d(th2, "%s", "[IDS][APC]");
    }

    private C3296f() {
    }

    /* renamed from: a */
    public void m6194a(String str, Object... objArr) {
        FlyLog.getInstance().m7919d("[IDS][APC]" + String.format(str, objArr), new Object[0]);
    }

    /* renamed from: b */
    public void m6196b(String str, Object... objArr) {
        FlyLog.getInstance().m7928i("[IDS][APC]" + String.format(str, objArr));
    }
}
