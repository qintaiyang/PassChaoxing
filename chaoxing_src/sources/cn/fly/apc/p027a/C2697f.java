package cn.fly.apc.p027a;

import cn.fly.tools.FlyLog;

/* renamed from: cn.fly.apc.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2697f {

    /* renamed from: a */
    private static C2697f f2704a = new C2697f();

    /* renamed from: a */
    public static C2697f m2597a() {
        return f2704a;
    }

    /* renamed from: a */
    public void m2599a(Throwable th) {
        FlyLog.getInstance().d(th, "%s", new Object[]{"[IDS][APC]"});
    }

    private C2697f() {
    }

    /* renamed from: a */
    public void m2598a(String str, Object... objArr) {
        FlyLog.getInstance().d("[IDS][APC]" + String.format(str, objArr), new Object[0]);
    }

    /* renamed from: b */
    public void m2600b(String str, Object... objArr) {
        FlyLog.getInstance().i("[IDS][APC]" + String.format(str, objArr));
    }
}
