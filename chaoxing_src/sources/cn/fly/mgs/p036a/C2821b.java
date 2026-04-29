package cn.fly.mgs.p036a;

import cn.fly.FlySDK;
import cn.fly.commons.CSCenter;
import cn.fly.mcl.p034b.C2806a;
import cn.fly.tools.utils.DH;

/* renamed from: cn.fly.mgs.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2821b {
    /* renamed from: a */
    public static void m3682a() {
        if (CSCenter.getInstance().isAppListDataEnable()) {
            new AbstractC2827h() { // from class: cn.fly.mgs.a.b.1
                /* renamed from: a */
                public void m3687a() throws Throwable {
                    boolean zIsInMainProcess = DH.SyncMtd.isInMainProcess();
                    C2824e.m3761a().m3762a("mgs init, main p: " + zIsInMainProcess);
                    if (zIsInMainProcess && !FlySDK.isForb()) {
                        C2825f.m3767a().m3769b();
                        C2822c.m3691a().m3721b();
                    }
                }
            }.start();
        }
    }

    /* renamed from: b */
    public static boolean m3685b() {
        Boolean boolM3686c = m3686c();
        if (boolM3686c == null) {
            boolM3686c = Boolean.TRUE;
        }
        return boolM3686c.booleanValue();
    }

    /* renamed from: c */
    private static Boolean m3686c() {
        Boolean boolM3785a = C2828i.m3785a();
        Boolean boolM3788b = C2828i.m3788b();
        if (boolM3785a != null && (boolM3788b == null || boolM3785a != boolM3788b)) {
            m3684a(boolM3785a.booleanValue(), false);
        }
        return boolM3785a;
    }

    /* renamed from: a */
    public static void m3684a(final boolean z, final boolean z2) {
        new AbstractC2827h() { // from class: cn.fly.mgs.a.b.2
            /* renamed from: a */
            public void m3688a() throws Throwable {
                C2823d.m3758a(z, z2);
                C2828i.m3790b(z);
                String strM3773f = C2825f.m3767a().m3773f();
                String strM3479a = C2806a.m3479a();
                C2824e.m3761a().m3762a("[setDS] save buff DId: " + strM3773f + ", GId: " + strM3479a);
                C2828i.m3786a(strM3773f);
                C2828i.m3789b(strM3479a);
            }
        }.start();
    }

    /* renamed from: a */
    public static void m3683a(final boolean z) {
        new AbstractC2827h() { // from class: cn.fly.mgs.a.b.3
            /* renamed from: a */
            public void m3689a() throws Throwable {
                Boolean boolM3788b = C2828i.m3788b();
                if (boolM3788b == null) {
                    C2821b.m3684a(z, false);
                    return;
                }
                String strM3773f = C2825f.m3767a().m3773f();
                String strM3791c = C2828i.m3791c();
                String strM3479a = C2806a.m3479a();
                String strM3792d = C2828i.m3792d();
                C2824e.m3761a().m3762a("[setDS] currDId: " + strM3773f + ", buffDId: " + strM3791c);
                C2824e.m3761a().m3762a("[setDS] currGId: " + strM3479a + ", buffGId: " + strM3792d);
                if (!strM3791c.equals(strM3773f) || !strM3792d.equals(strM3479a)) {
                    C2821b.m3684a(z, true);
                }
                if (z != boolM3788b.booleanValue()) {
                    C2821b.m3684a(z, false);
                }
            }
        }.start();
        C2828i.m3787a(z);
    }
}
