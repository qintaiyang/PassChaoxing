package com.alibaba.sdk.android.httpdns.p070l;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.p064f.C3800b;
import com.alibaba.sdk.android.httpdns.p069k.C3826c;
import com.alibaba.sdk.android.httpdns.p069k.C3828e;
import com.alibaba.sdk.android.httpdns.p069k.C3830g;
import com.alibaba.sdk.android.httpdns.p071m.C3859d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3852p implements C3830g.a {

    /* renamed from: a */
    private long f7634a;

    /* renamed from: a */
    private final C3800b f7635a;

    /* renamed from: a */
    private final InterfaceC3855s f7636a;

    /* renamed from: a */
    private final C3859d f7637a;

    @Override // com.alibaba.sdk.android.httpdns.p069k.C3830g.a
    /* renamed from: a */
    public void mo8260a(C3828e c3828e) {
        this.f7634a = System.currentTimeMillis();
    }

    @Override // com.alibaba.sdk.android.httpdns.p069k.C3830g.a
    /* renamed from: a */
    public void mo8261a(C3828e c3828e, Object obj) {
        InterfaceC3855s interfaceC3855s;
        if (c3828e.m8272a() == RequestIpType.v6) {
            if (!this.f7635a.m8134a().m8097b(c3828e.m8273a(), c3828e.m8271a()) || (interfaceC3855s = this.f7636a) == null) {
                return;
            }
        } else if (!this.f7635a.m8134a().m8093a(c3828e.m8273a(), c3828e.m8271a()) || (interfaceC3855s = this.f7636a) == null) {
            return;
        }
        interfaceC3855s.mo8304b();
    }

    public C3852p(C3800b c3800b, C3859d c3859d, InterfaceC3855s interfaceC3855s) {
        this.f7635a = c3800b;
        this.f7637a = c3859d;
        this.f7636a = interfaceC3855s;
    }

    @Override // com.alibaba.sdk.android.httpdns.p069k.C3830g.a
    /* renamed from: a */
    public void mo8262a(C3828e c3828e, Throwable th) {
        boolean zM8100c;
        int iM8088a;
        C3859d c3859d;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f7634a;
        if (m8379a(th) || jCurrentTimeMillis > c3828e.m8279b()) {
            if (c3828e.m8272a() == RequestIpType.v6) {
                zM8100c = this.f7635a.m8134a().m8101e(c3828e.m8273a(), c3828e.m8271a());
                c3828e.m8277a(this.f7635a.m8134a().m8099c());
                iM8088a = this.f7635a.m8134a().m8094b();
            } else {
                zM8100c = this.f7635a.m8134a().m8100c(c3828e.m8273a(), c3828e.m8271a());
                c3828e.m8277a(this.f7635a.m8134a().m8095b());
                iM8088a = this.f7635a.m8134a().m8088a();
            }
            c3828e.m8275a(iM8088a);
            if (zM8100c && (c3859d = this.f7637a) != null) {
                c3859d.m8406a(1);
            }
            InterfaceC3855s interfaceC3855s = this.f7636a;
            if (interfaceC3855s != null) {
                interfaceC3855s.mo8303a();
            }
        }
    }

    /* renamed from: a */
    private boolean m8379a(Throwable th) {
        if (th instanceof C3826c) {
            return ((C3826c) th).m8268c();
        }
        return true;
    }
}
