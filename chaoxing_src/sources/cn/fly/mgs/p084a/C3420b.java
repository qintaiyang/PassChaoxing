package cn.fly.mgs.p084a;

import cn.fly.FlySDK;
import cn.fly.commons.CSCenter;
import cn.fly.mcl.p082b.C3405a;
import cn.fly.tools.utils.C3479DH;

/* renamed from: cn.fly.mgs.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3420b {
    /* renamed from: a */
    public static void m7194a() {
        if (CSCenter.getInstance().isAppListDataEnable()) {
            new AbstractC3426h() { // from class: cn.fly.mgs.a.b.1
                @Override // cn.fly.tools.utils.AbstractC3525j
                /* renamed from: a */
                public void mo6390a() throws Throwable {
                    boolean zIsInMainProcess = C3479DH.SyncMtd.isInMainProcess();
                    C3423e.m7241a().m7242a("mgs init, main p: " + zIsInMainProcess);
                    if (zIsInMainProcess && !FlySDK.isForb()) {
                        C3424f.m7247a().m7249b();
                        C3421c.m7200a().m7230b();
                    }
                }
            }.start();
        }
    }

    /* renamed from: b */
    public static boolean m7197b() {
        Boolean boolM7198c = m7198c();
        if (boolM7198c == null) {
            boolM7198c = Boolean.TRUE;
        }
        return boolM7198c.booleanValue();
    }

    /* renamed from: c */
    private static Boolean m7198c() {
        Boolean boolM7262a = C3427i.m7262a();
        Boolean boolM7265b = C3427i.m7265b();
        if (boolM7262a != null && (boolM7265b == null || boolM7262a != boolM7265b)) {
            m7196a(boolM7262a.booleanValue(), false);
        }
        return boolM7262a;
    }

    /* renamed from: a */
    public static void m7196a(final boolean z11, final boolean z12) {
        new AbstractC3426h() { // from class: cn.fly.mgs.a.b.2
            @Override // cn.fly.tools.utils.AbstractC3525j
            /* renamed from: a */
            public void mo6390a() throws Throwable {
                C3422d.m7238a(z11, z12);
                C3427i.m7267b(z11);
                String strM7253f = C3424f.m7247a().m7253f();
                String strM7033a = C3405a.m7033a();
                C3423e.m7241a().m7242a("[setDS] save buff DId: " + strM7253f + ", GId: " + strM7033a);
                C3427i.m7263a(strM7253f);
                C3427i.m7266b(strM7033a);
            }
        }.start();
    }

    /* renamed from: a */
    public static void m7195a(final boolean z11) {
        new AbstractC3426h() { // from class: cn.fly.mgs.a.b.3
            @Override // cn.fly.tools.utils.AbstractC3525j
            /* renamed from: a */
            public void mo6390a() throws Throwable {
                Boolean boolM7265b = C3427i.m7265b();
                if (boolM7265b == null) {
                    C3420b.m7196a(z11, false);
                    return;
                }
                String strM7253f = C3424f.m7247a().m7253f();
                String strM7268c = C3427i.m7268c();
                String strM7033a = C3405a.m7033a();
                String strM7269d = C3427i.m7269d();
                C3423e.m7241a().m7242a("[setDS] currDId: " + strM7253f + ", buffDId: " + strM7268c);
                C3423e.m7241a().m7242a("[setDS] currGId: " + strM7033a + ", buffGId: " + strM7269d);
                if (!strM7268c.equals(strM7253f) || !strM7269d.equals(strM7033a)) {
                    C3420b.m7196a(z11, true);
                }
                if (z11 != boolM7265b.booleanValue()) {
                    C3420b.m7196a(z11, false);
                }
            }
        }.start();
        C3427i.m7264a(z11);
    }
}
