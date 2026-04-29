package cn.fly.mgs.p084a;

import cn.fly.tools.FlyLog;

/* renamed from: cn.fly.mgs.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3423e {

    /* renamed from: a */
    private static C3423e f5450a = new C3423e();

    /* renamed from: a */
    public static C3423e m7241a() {
        return f5450a;
    }

    /* renamed from: b */
    public void m7245b(String str) {
        FlyLog.getInstance().m7919d("[IDS][MGS]" + str, new Object[0]);
    }

    /* renamed from: a */
    public void m7242a(String str) {
        FlyLog.getInstance().m7919d("[IDS][MGS]" + str, new Object[0]);
    }

    /* renamed from: b */
    public void m7246b(Throwable th2) {
        FlyLog.getInstance().m7926e(th2, "[IDS][MGS]", new Object[0]);
    }

    private C3423e() {
    }

    /* renamed from: a */
    public void m7244a(Throwable th2) {
        FlyLog.getInstance().m7921d(th2, "[IDS][MGS]", new Object[0]);
    }

    /* renamed from: a */
    public void m7243a(String str, Throwable th2) {
        FlyLog.getInstance().m7921d(th2, "[IDS][MGS] " + str, new Object[0]);
    }
}
