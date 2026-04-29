package com.vivo.push.p481b;

import com.vivo.push.C31653d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.b.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31629j extends C31638s {

    /* renamed from: a */
    private int f121337a;

    /* renamed from: b */
    private int f121338b;

    /* renamed from: d */
    public final int m127689d() {
        return this.f121337a;
    }

    public C31629j() {
        super(12);
        this.f121337a = -1;
        this.f121338b = -1;
    }

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    /* renamed from: d */
    public final void mo127675d(C31653d c31653d) {
        super.mo127675d(c31653d);
        this.f121337a = c31653d.m127762b("OnChangePushStatus.EXTRA_REQ_SERVICE_STATUS", this.f121337a);
        this.f121338b = c31653d.m127762b("OnChangePushStatus.EXTRA_REQ_RECEIVER_STATUS", this.f121338b);
    }

    /* renamed from: e */
    public final int m127690e() {
        return this.f121338b;
    }

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    public final String toString() {
        return "OnChangePushStatusCommand";
    }

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    /* renamed from: c */
    public final void mo127674c(C31653d c31653d) {
        super.mo127674c(c31653d);
        c31653d.m127755a("OnChangePushStatus.EXTRA_REQ_SERVICE_STATUS", this.f121337a);
        c31653d.m127755a("OnChangePushStatus.EXTRA_REQ_RECEIVER_STATUS", this.f121338b);
    }
}
