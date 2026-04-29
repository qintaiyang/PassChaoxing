package com.alibaba.sdk.android.httpdns.p070l;

import com.alibaba.sdk.android.httpdns.p064f.C3800b;
import com.alibaba.sdk.android.httpdns.p069k.C3827d;
import com.alibaba.sdk.android.httpdns.p069k.C3828e;
import com.alibaba.sdk.android.httpdns.p069k.C3829f;
import com.alibaba.sdk.android.httpdns.p069k.C3830g;
import com.alibaba.sdk.android.httpdns.p069k.C3834k;
import com.alibaba.sdk.android.httpdns.p069k.C3835l;
import com.alibaba.sdk.android.httpdns.p069k.InterfaceC3832i;
import com.alibaba.sdk.android.httpdns.p071m.C3859d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3842f implements InterfaceC3845i {

    /* renamed from: a */
    private final C3800b f7555a;

    /* renamed from: a */
    private final InterfaceC3855s f7556a;

    /* renamed from: a */
    private final C3859d f7557a;

    @Override // com.alibaba.sdk.android.httpdns.p070l.InterfaceC3845i
    /* renamed from: a */
    public void mo8309a(C3800b c3800b, C3828e c3828e, InterfaceC3832i<C3848l> interfaceC3832i) {
        try {
            c3800b.m8150b().execute(new C3829f(new C3834k(new C3830g(new C3830g(new C3827d(c3828e, new C3851o()), new C3835l(this.f7555a.m8136a())), new C3852p(c3800b, this.f7557a, this.f7556a)), 1), interfaceC3832i));
        } catch (Throwable th) {
            interfaceC3832i.mo8220a(th);
        }
    }

    public C3842f(C3800b c3800b, C3859d c3859d, InterfaceC3855s interfaceC3855s) {
        this.f7557a = c3859d;
        this.f7556a = interfaceC3855s;
        this.f7555a = c3800b;
    }
}
