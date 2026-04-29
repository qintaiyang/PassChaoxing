package com.huawei.hms.hatool;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.l1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27437l1 {

    /* renamed from: a */
    private C27455s0 f103289a;

    /* renamed from: b */
    private C27455s0 f103290b;

    /* renamed from: c */
    private C27455s0 f103291c;

    /* renamed from: d */
    private C27455s0 f103292d;

    /* renamed from: a */
    public C27455s0 m110308a() {
        return this.f103291c;
    }

    /* renamed from: b */
    public C27455s0 m110311b() {
        return this.f103289a;
    }

    /* renamed from: a */
    public C27455s0 m110309a(String str) {
        if (str.equals("oper")) {
            return m110313c();
        }
        if (str.equals("maint")) {
            return m110311b();
        }
        if (str.equals("diffprivacy")) {
            return m110308a();
        }
        if (str.equals("preins")) {
            return m110314d();
        }
        C27460v.m110479f("hmsSdk", "HiAnalyticsInstData.getConfig(type): wrong type: " + str);
        return null;
    }

    /* renamed from: b */
    public void m110312b(C27455s0 c27455s0) {
        this.f103290b = c27455s0;
    }

    /* renamed from: c */
    public C27455s0 m110313c() {
        return this.f103290b;
    }

    /* renamed from: d */
    public C27455s0 m110314d() {
        return this.f103292d;
    }

    public C27437l1(String str) {
    }

    /* renamed from: a */
    public void m110310a(C27455s0 c27455s0) {
        this.f103289a = c27455s0;
    }
}
