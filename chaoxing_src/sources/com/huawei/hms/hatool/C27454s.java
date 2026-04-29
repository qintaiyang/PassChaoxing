package com.huawei.hms.hatool;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27454s {

    /* renamed from: b */
    static Map<String, C27437l1> f103327b = new HashMap();

    /* renamed from: c */
    private static C27454s f103328c;

    /* renamed from: a */
    private C27422g1 f103329a = new C27422g1();

    /* renamed from: a */
    public C27437l1 m110417a(String str) {
        return f103327b.get(str);
    }

    /* renamed from: c */
    public static C27454s m110415c() {
        if (f103328c == null) {
            m110416d();
        }
        return f103328c;
    }

    /* renamed from: d */
    private static synchronized void m110416d() {
        if (f103328c == null) {
            f103328c = new C27454s();
        }
    }

    /* renamed from: a */
    public Set<String> m110418a() {
        return f103327b.keySet();
    }

    /* renamed from: b */
    public C27422g1 m110420b() {
        return this.f103329a;
    }

    private C27454s() {
    }

    /* renamed from: a */
    public void m110419a(String str, C27437l1 c27437l1) {
        f103327b.put(str, c27437l1);
    }
}
