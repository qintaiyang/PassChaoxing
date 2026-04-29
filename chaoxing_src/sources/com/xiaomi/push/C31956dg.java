package com.xiaomi.push;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.dg */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31956dg {

    /* renamed from: a */
    private static volatile C31956dg f122308a;

    /* renamed from: a */
    private InterfaceC31955df f122309a;

    /* renamed from: a */
    public static C31956dg m129162a() {
        if (f122308a == null) {
            synchronized (C31956dg.class) {
                try {
                    if (f122308a == null) {
                        f122308a = new C31956dg();
                    }
                } finally {
                }
            }
        }
        return f122308a;
    }

    /* renamed from: a */
    public InterfaceC31955df m129163a() {
        return this.f122309a;
    }

    /* renamed from: a */
    public void m129164a(InterfaceC31955df interfaceC31955df) {
        this.f122309a = interfaceC31955df;
    }
}
