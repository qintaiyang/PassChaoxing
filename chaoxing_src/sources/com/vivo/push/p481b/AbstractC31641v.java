package com.vivo.push.p481b;

import com.vivo.push.C31653d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.b.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31641v extends C31638s {

    /* renamed from: a */
    private String f121364a;

    /* renamed from: b */
    private long f121365b;

    /* renamed from: f */
    public final long m127723f() {
        return this.f121365b;
    }

    /* renamed from: g */
    public final String m127724g() {
        return this.f121364a;
    }

    public AbstractC31641v(int i11) {
        super(i11);
    }

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    /* renamed from: c */
    public void mo127674c(C31653d c31653d) {
        super.mo127674c(c31653d);
        c31653d.m127758a("OnVerifyCallBackCommand.EXTRA_SECURITY_CONTENT", this.f121364a);
        c31653d.m127756a("notify_id", this.f121365b);
    }

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    /* renamed from: d */
    public void mo127675d(C31653d c31653d) {
        super.mo127675d(c31653d);
        this.f121364a = c31653d.m127754a("OnVerifyCallBackCommand.EXTRA_SECURITY_CONTENT");
        this.f121365b = c31653d.m127763b("notify_id", -1L);
    }
}
