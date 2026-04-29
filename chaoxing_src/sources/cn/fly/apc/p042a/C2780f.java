package cn.fly.apc.p042a;

import cn.fly.tools.FlyLog;

/* renamed from: cn.fly.apc.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2780f {

    /* renamed from: a */
    private static C2780f f2946a = new C2780f();

    /* renamed from: a */
    public static C2780f m2902a() {
        return f2946a;
    }

    /* renamed from: a */
    public void m2904a(Throwable th) {
        FlyLog.getInstance().m4630d(th, "%s", "[IDS][APC]");
    }

    private C2780f() {
    }

    /* renamed from: a */
    public void m2903a(String str, Object... objArr) {
        FlyLog.getInstance().m4628d("[IDS][APC]" + String.format(str, objArr), new Object[0]);
    }

    /* renamed from: b */
    public void m2905b(String str, Object... objArr) {
        FlyLog.getInstance().m4637i("[IDS][APC]" + String.format(str, objArr));
    }
}
