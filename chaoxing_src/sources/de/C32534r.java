package de;

import ee.C32807b;
import p1078x9.C41342b;
import sd.C40045b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: de.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C32534r {
    /* renamed from: a */
    public static C32807b m132426a() {
        return m132428c(false, false);
    }

    /* renamed from: b */
    public static C32807b m132427b(boolean addTokenInterceptor) {
        return m132428c(addTokenInterceptor, false);
    }

    /* renamed from: c */
    public static C32807b m132428c(boolean addTokenInterceptor, boolean addSign) {
        C32807b c32807b = new C32807b();
        c32807b.m133394j(C32522f.m132402i());
        c32807b.m133388d(15000L);
        c32807b.m133393i(30000L);
        c32807b.m133395k(30000L);
        c32807b.m133391g(C32522f.m132400g());
        c32807b.m133389e(C32522f.m132396c());
        if (addTokenInterceptor) {
            c32807b.m133392h(new C40045b().mo132436a());
        }
        if (addSign && C41342b.m167343c().f150237a != null) {
            c32807b.m133390f(C41342b.m167343c().f150237a);
        }
        return c32807b;
    }
}
