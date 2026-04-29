package com.alibaba.sdk.android.httpdns.p103l;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.p097f.C4326b;
import com.alibaba.sdk.android.httpdns.p102k.C4352c;
import com.alibaba.sdk.android.httpdns.p102k.C4354e;
import com.alibaba.sdk.android.httpdns.p102k.C4356g;
import com.alibaba.sdk.android.httpdns.p104m.C4385d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4378p implements C4356g.a {

    /* renamed from: a */
    private long f9361a;

    /* renamed from: a */
    private final C4326b f9362a;

    /* renamed from: a */
    private final InterfaceC4381s f9363a;

    /* renamed from: a */
    private final C4385d f9364a;

    @Override // com.alibaba.sdk.android.httpdns.p102k.C4356g.a
    /* renamed from: a */
    public void mo11542a(C4354e c4354e) {
        this.f9361a = System.currentTimeMillis();
    }

    @Override // com.alibaba.sdk.android.httpdns.p102k.C4356g.a
    /* renamed from: a */
    public void mo11543a(C4354e c4354e, Object obj) {
        InterfaceC4381s interfaceC4381s;
        if (c4354e.m11554a() == RequestIpType.v6) {
            if (!this.f9362a.m11416a().m11379b(c4354e.m11555a(), c4354e.m11553a()) || (interfaceC4381s = this.f9363a) == null) {
                return;
            }
        } else if (!this.f9362a.m11416a().m11375a(c4354e.m11555a(), c4354e.m11553a()) || (interfaceC4381s = this.f9363a) == null) {
            return;
        }
        interfaceC4381s.mo11586b();
    }

    public C4378p(C4326b c4326b, C4385d c4385d, InterfaceC4381s interfaceC4381s) {
        this.f9362a = c4326b;
        this.f9364a = c4385d;
        this.f9363a = interfaceC4381s;
    }

    @Override // com.alibaba.sdk.android.httpdns.p102k.C4356g.a
    /* renamed from: a */
    public void mo11544a(C4354e c4354e, Throwable th2) {
        boolean zM11382c;
        int iM11370a;
        C4385d c4385d;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f9361a;
        if (m11661a(th2) || jCurrentTimeMillis > c4354e.m11561b()) {
            if (c4354e.m11554a() == RequestIpType.v6) {
                zM11382c = this.f9362a.m11416a().m11383e(c4354e.m11555a(), c4354e.m11553a());
                c4354e.m11559a(this.f9362a.m11416a().m11381c());
                iM11370a = this.f9362a.m11416a().m11376b();
            } else {
                zM11382c = this.f9362a.m11416a().m11382c(c4354e.m11555a(), c4354e.m11553a());
                c4354e.m11559a(this.f9362a.m11416a().m11377b());
                iM11370a = this.f9362a.m11416a().m11370a();
            }
            c4354e.m11557a(iM11370a);
            if (zM11382c && (c4385d = this.f9364a) != null) {
                c4385d.m11688a(1);
            }
            InterfaceC4381s interfaceC4381s = this.f9363a;
            if (interfaceC4381s != null) {
                interfaceC4381s.mo11585a();
            }
        }
    }

    /* renamed from: a */
    private boolean m11661a(Throwable th2) {
        if (th2 instanceof C4352c) {
            return ((C4352c) th2).m11550c();
        }
        return true;
    }
}
