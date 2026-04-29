package cn.fly.mgs.p051a;

import cn.fly.FlySDK;
import cn.fly.commons.CSCenter;
import cn.fly.mcl.p049b.C2889a;
import cn.fly.tools.utils.C2963DH;

/* renamed from: cn.fly.mgs.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2904b {
    /* renamed from: a */
    public static void m3903a() {
        if (CSCenter.getInstance().isAppListDataEnable()) {
            new AbstractC2910h() { // from class: cn.fly.mgs.a.b.1
                @Override // cn.fly.tools.utils.AbstractC3009j
                /* renamed from: a */
                public void mo3099a() throws Throwable {
                    boolean zIsInMainProcess = C2963DH.SyncMtd.isInMainProcess();
                    C2907e.m3950a().m3951a("mgs init, main p: " + zIsInMainProcess);
                    if (zIsInMainProcess && !FlySDK.isForb()) {
                        C2908f.m3956a().m3958b();
                        C2905c.m3909a().m3939b();
                    }
                }
            }.start();
        }
    }

    /* renamed from: b */
    public static boolean m3906b() {
        Boolean boolM3907c = m3907c();
        if (boolM3907c == null) {
            boolM3907c = Boolean.TRUE;
        }
        return boolM3907c.booleanValue();
    }

    /* renamed from: c */
    private static Boolean m3907c() {
        Boolean boolM3971a = C2911i.m3971a();
        Boolean boolM3974b = C2911i.m3974b();
        if (boolM3971a != null && (boolM3974b == null || boolM3971a != boolM3974b)) {
            m3905a(boolM3971a.booleanValue(), false);
        }
        return boolM3971a;
    }

    /* renamed from: a */
    public static void m3905a(final boolean z9, final boolean z10) {
        new AbstractC2910h() { // from class: cn.fly.mgs.a.b.2
            @Override // cn.fly.tools.utils.AbstractC3009j
            /* renamed from: a */
            public void mo3099a() throws Throwable {
                C2906d.m3947a(z9, z10);
                C2911i.m3976b(z9);
                String strM3962f = C2908f.m3956a().m3962f();
                String strM3742a = C2889a.m3742a();
                C2907e.m3950a().m3951a("[setDS] save buff DId: " + strM3962f + ", GId: " + strM3742a);
                C2911i.m3972a(strM3962f);
                C2911i.m3975b(strM3742a);
            }
        }.start();
    }

    /* renamed from: a */
    public static void m3904a(final boolean z9) {
        new AbstractC2910h() { // from class: cn.fly.mgs.a.b.3
            @Override // cn.fly.tools.utils.AbstractC3009j
            /* renamed from: a */
            public void mo3099a() throws Throwable {
                Boolean boolM3974b = C2911i.m3974b();
                if (boolM3974b == null) {
                    C2904b.m3905a(z9, false);
                    return;
                }
                String strM3962f = C2908f.m3956a().m3962f();
                String strM3977c = C2911i.m3977c();
                String strM3742a = C2889a.m3742a();
                String strM3978d = C2911i.m3978d();
                C2907e.m3950a().m3951a("[setDS] currDId: " + strM3962f + ", buffDId: " + strM3977c);
                C2907e.m3950a().m3951a("[setDS] currGId: " + strM3742a + ", buffGId: " + strM3978d);
                if (!strM3977c.equals(strM3962f) || !strM3978d.equals(strM3742a)) {
                    C2904b.m3905a(z9, true);
                }
                if (z9 != boolM3974b.booleanValue()) {
                    C2904b.m3905a(z9, false);
                }
            }
        }.start();
        C2911i.m3973a(z9);
    }
}
