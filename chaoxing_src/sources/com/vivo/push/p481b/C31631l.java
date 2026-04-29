package com.vivo.push.p481b;

import com.vivo.push.C31653d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.b.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31631l extends C31638s {

    /* renamed from: a */
    private int f121339a;

    /* renamed from: b */
    private int f121340b;

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    /* renamed from: d */
    public final void mo127675d(C31653d c31653d) {
        super.mo127675d(c31653d);
        this.f121339a = c31653d.m127762b("key_dispatch_environment", 1);
        this.f121340b = c31653d.m127762b("key_dispatch_area", 1);
    }

    public C31631l() {
        super(2016);
        this.f121339a = -1;
        this.f121340b = -1;
    }

    /* renamed from: e */
    public final int m127692e() {
        return this.f121340b;
    }

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    /* renamed from: c */
    public final void mo127674c(C31653d c31653d) {
        super.mo127674c(c31653d);
        c31653d.m127755a("key_dispatch_environment", this.f121339a);
        c31653d.m127755a("key_dispatch_area", this.f121340b);
    }

    /* renamed from: d */
    public final int m127691d() {
        return this.f121339a;
    }
}
