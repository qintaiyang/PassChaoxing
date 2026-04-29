package com.huawei.hms.hatool;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27466y {

    /* renamed from: b */
    private static C27466y f103363b;

    /* renamed from: a */
    private volatile Map<String, C27448p0> f103364a = new HashMap();

    /* renamed from: a */
    private C27448p0 m110503a(String str) {
        if (!this.f103364a.containsKey(str)) {
            this.f103364a.put(str, new C27448p0());
        }
        return this.f103364a.get(str);
    }

    /* renamed from: b */
    private static synchronized void m110505b() {
        if (f103363b == null) {
            f103363b = new C27466y();
        }
    }

    /* renamed from: a */
    public C27448p0 m110506a(String str, long j11) {
        C27448p0 c27448p0M110503a = m110503a(str);
        c27448p0M110503a.m110370a(j11);
        return c27448p0M110503a;
    }

    private C27466y() {
    }

    /* renamed from: a */
    public static C27466y m110504a() {
        if (f103363b == null) {
            m110505b();
        }
        return f103363b;
    }
}
