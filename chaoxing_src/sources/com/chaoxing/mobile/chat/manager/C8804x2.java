package com.chaoxing.mobile.chat.manager;

import p740le.AbstractC37441f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.x2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8804x2 extends AbstractC37441f<String, a> {

    /* renamed from: d */
    public static C8804x2 f29504d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.x2$a */
    public static class a {

        /* renamed from: a */
        public int f29505a;

        /* renamed from: b */
        public long f29506b;
    }

    /* renamed from: h */
    public static C8804x2 m34256h() {
        if (f29504d == null) {
            f29504d = new C8804x2(5000, 3000);
        }
        return f29504d;
    }

    /* renamed from: g */
    public void m34257g(String key, int msgStatus) {
        a aVar = new a();
        aVar.f29505a = msgStatus;
        aVar.f29506b = System.currentTimeMillis();
        super.mo38185a(key, aVar);
    }

    public C8804x2(int maxCacheSize, int keepCacheSize) {
        super(maxCacheSize, keepCacheSize);
    }
}
