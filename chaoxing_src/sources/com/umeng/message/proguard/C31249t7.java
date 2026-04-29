package com.umeng.message.proguard;

import java.io.File;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.t7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31249t7 {

    /* renamed from: b */
    public static final C31249t7 f120250b = new C31249t7();

    /* renamed from: a */
    public final HashMap f120251a = new HashMap();

    /* renamed from: a */
    public static void m126827a(boolean z11, String str, InterfaceC31247t5 interfaceC31247t5) {
        C31249t7 c31249t7 = f120250b;
        c31249t7.getClass();
        if (str == null || str.length() == 0) {
            new IllegalArgumentException("url empty");
            interfaceC31247t5.mo126744a();
            return;
        }
        File fileM126787a = AbstractC31176n0.m126787a(str);
        if (!fileM126787a.exists() || fileM126787a.length() <= 512) {
            AbstractC31172m7.m126776b(new RunnableC31246t4(c31249t7, str, interfaceC31247t5, z11));
        } else {
            interfaceC31247t5.onSuccess(fileM126787a.getPath());
            AbstractC31172m7.m126776b(new RunnableC31251t9(fileM126787a));
        }
    }
}
