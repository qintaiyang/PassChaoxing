package cn.fly.commons.p076a;

import cn.fly.commons.C3373d;
import cn.fly.commons.C3384k;
import cn.fly.commons.C3386m;
import cn.fly.commons.C3397x;
import cn.fly.commons.InterfaceC3385l;
import java.util.HashMap;

/* renamed from: cn.fly.commons.a.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3311j extends AbstractRunnableC3304c {

    /* renamed from: c */
    private static InterfaceC3385l f4731c;

    /* renamed from: n */
    private synchronized boolean m6321n() {
        if (f4731c != null) {
            return false;
        }
        f4731c = new InterfaceC3385l() { // from class: cn.fly.commons.a.j.1
            @Override // cn.fly.commons.InterfaceC3385l
            /* renamed from: a */
            public void mo6315a(boolean z11, boolean z12, long j11) {
                if (z11) {
                    C3311j.this.m6268a(Long.valueOf(System.currentTimeMillis()));
                    RunnableC3305d.m6293a().m6296a(C3311j.this, 0L, 0);
                }
            }
        };
        C3386m.m6879a().m6894a(f4731c);
        return true;
    }

    public C3311j() {
        super("p", 0L, null, 0L, 0L);
        m6272a(0);
    }

    @Override // cn.fly.commons.p076a.AbstractRunnableC3304c
    /* renamed from: a */
    public void mo6248a() {
        if (!m6286h()) {
            HashMap<String, Object> map = new HashMap<>();
            map.put(C3397x.m6972b("004h!db<ie"), "PVMT");
            map.put(C3397x.m6972b("008$cbLcheh+chce;e"), this.f4687b);
            if (!C3384k.m6859a().f5090a.get()) {
                map.putAll(C3384k.m6859a().m6877c());
                C3384k.m6859a().f5090a.compareAndSet(false, true);
            }
            C3373d.m6767a().m6777a(System.currentTimeMillis(), map);
        }
    }

    @Override // cn.fly.commons.p076a.AbstractRunnableC3304c
    /* renamed from: d */
    public void mo6282d() {
        m6321n();
    }
}
