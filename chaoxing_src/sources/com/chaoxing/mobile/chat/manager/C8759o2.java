package com.chaoxing.mobile.chat.manager;

import com.hyphenate.chat.EMClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.o2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8759o2 {

    /* renamed from: a */
    public static C8759o2 f29085a;

    /* renamed from: a */
    public static C8759o2 m33714a() {
        if (f29085a == null) {
            new C8759o2();
        }
        return f29085a;
    }

    public C8759o2() {
        f29085a = this;
    }

    /* renamed from: b */
    public boolean m33715b() {
        return EMClient.getInstance().isLoggedInBefore();
    }
}
