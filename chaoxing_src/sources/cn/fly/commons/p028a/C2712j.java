package cn.fly.commons.p028a;

import cn.fly.commons.C2774d;
import cn.fly.commons.C2785k;
import cn.fly.commons.C2787m;
import cn.fly.commons.C2798x;
import cn.fly.commons.InterfaceC2786l;
import java.util.HashMap;

/* renamed from: cn.fly.commons.a.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2712j extends AbstractRunnableC2705c {

    /* renamed from: c */
    private static InterfaceC2786l f2782c;

    /* renamed from: n */
    private synchronized boolean m2730n() {
        if (f2782c != null) {
            return false;
        }
        f2782c = new InterfaceC2786l() { // from class: cn.fly.commons.a.j.1
            @Override // cn.fly.commons.InterfaceC2786l
            /* renamed from: a */
            public void mo2724a(boolean z, boolean z2, long j2) {
                if (z) {
                    C2712j.this.m2672a(Long.valueOf(System.currentTimeMillis()));
                    RunnableC2706d.m2700a().m2703a(C2712j.this, 0L, 0);
                }
            }
        };
        C2787m.m3316a().m3331a(f2782c);
        return true;
    }

    public C2712j() {
        super("p", 0L, null, 0L, 0L);
        m2676a(0);
    }

    @Override // cn.fly.commons.p028a.AbstractRunnableC2705c
    /* renamed from: a */
    public void mo2652a() {
        if (!m2690h()) {
            HashMap<String, Object> map = new HashMap<>();
            map.put(C2798x.m3412b("004h!db<ie"), "PVMT");
            map.put(C2798x.m3412b("008$cbLcheh+chce;e"), this.f2738b);
            if (!C2785k.m3296a().f3141a.get()) {
                map.putAll(C2785k.m3296a().m3314c());
                C2785k.m3296a().f3141a.compareAndSet(false, true);
            }
            C2774d.m3197a().m3207a(System.currentTimeMillis(), map);
        }
    }

    @Override // cn.fly.commons.p028a.AbstractRunnableC2705c
    /* renamed from: d */
    public void mo2686d() {
        m2730n();
    }
}
