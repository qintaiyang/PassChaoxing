package com.alibaba.sdk.android.httpdns.p070l;

import com.alibaba.sdk.android.httpdns.p064f.C3800b;
import com.alibaba.sdk.android.httpdns.p069k.C3827d;
import com.alibaba.sdk.android.httpdns.p069k.C3828e;
import com.alibaba.sdk.android.httpdns.p069k.C3829f;
import com.alibaba.sdk.android.httpdns.p069k.C3830g;
import com.alibaba.sdk.android.httpdns.p069k.C3835l;
import com.alibaba.sdk.android.httpdns.p069k.InterfaceC3832i;
import com.alibaba.sdk.android.httpdns.p071m.C3859d;
import com.alibaba.sdk.android.httpdns.p074p.C3870a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3854r implements InterfaceC3845i {

    /* renamed from: a */
    private int f7638a = 30000;

    /* renamed from: a */
    private long f7639a = 0;

    /* renamed from: a */
    private final C3800b f7640a;

    /* renamed from: a */
    private final InterfaceC3855s f7641a;

    /* renamed from: a */
    private final C3859d f7642a;

    /* renamed from: a */
    public void m8380a() {
        this.f7639a = 0L;
    }

    @Override // com.alibaba.sdk.android.httpdns.p070l.InterfaceC3845i
    /* renamed from: a */
    public void mo8309a(C3800b c3800b, C3828e c3828e, InterfaceC3832i<C3848l> interfaceC3832i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f7639a < this.f7638a) {
            interfaceC3832i.mo8220a(C3870a.f7691a);
            return;
        }
        this.f7639a = jCurrentTimeMillis;
        try {
            c3800b.m8150b().execute(new C3829f(new C3830g(new C3830g(new C3827d(c3828e, new C3851o()), new C3835l(this.f7640a.m8136a())), new C3852p(c3800b, this.f7642a, this.f7641a)), interfaceC3832i));
        } catch (Throwable th) {
            interfaceC3832i.mo8220a(th);
        }
    }

    public C3854r(C3800b c3800b, C3859d c3859d, InterfaceC3855s interfaceC3855s) {
        this.f7642a = c3859d;
        this.f7641a = interfaceC3855s;
        this.f7640a = c3800b;
    }
}
