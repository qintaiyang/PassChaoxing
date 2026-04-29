package cn.fly.commons.p043a;

import cn.fly.commons.C2857d;
import cn.fly.commons.C2868k;
import cn.fly.commons.C2870m;
import cn.fly.commons.C2881x;
import cn.fly.commons.InterfaceC2869l;
import java.util.HashMap;

/* renamed from: cn.fly.commons.a.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2795j extends AbstractRunnableC2788c {

    /* renamed from: c */
    private static InterfaceC2869l f3024c;

    /* renamed from: n */
    private synchronized boolean m3030n() {
        if (f3024c != null) {
            return false;
        }
        f3024c = new InterfaceC2869l() { // from class: cn.fly.commons.a.j.1
            @Override // cn.fly.commons.InterfaceC2869l
            /* renamed from: a */
            public void mo3024a(boolean z9, boolean z10, long j9) {
                if (z9) {
                    C2795j.this.m2977a(Long.valueOf(System.currentTimeMillis()));
                    RunnableC2789d.m3002a().m3005a(C2795j.this, 0L, 0);
                }
            }
        };
        C2870m.m3588a().m3603a(f3024c);
        return true;
    }

    public C2795j() {
        super("p", 0L, null, 0L, 0L);
        m2981a(0);
    }

    @Override // cn.fly.commons.p043a.AbstractRunnableC2788c
    /* renamed from: a */
    public void mo2957a() {
        if (!m2995h()) {
            HashMap<String, Object> map = new HashMap<>();
            map.put(C2881x.m3681b("004h!db<ie"), "PVMT");
            map.put(C2881x.m3681b("008$cbLcheh+chce;e"), this.f2980b);
            if (!C2868k.m3568a().f3383a.get()) {
                map.putAll(C2868k.m3568a().m3586c());
                C2868k.m3568a().f3383a.compareAndSet(false, true);
            }
            C2857d.m3476a().m3486a(System.currentTimeMillis(), map);
        }
    }

    @Override // cn.fly.commons.p043a.AbstractRunnableC2788c
    /* renamed from: d */
    public void mo2991d() {
        m3030n();
    }
}
