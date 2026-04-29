package com.vivo.push.p481b;

import com.vivo.push.AbstractC31808v;
import com.vivo.push.C31653d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.b.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31625f extends AbstractC31808v {

    /* renamed from: a */
    private int f121330a;

    public C31625f() {
        super(0);
    }

    /* renamed from: d */
    public final void m127686d() {
        this.f121330a = 3;
    }

    @Override // com.vivo.push.AbstractC31808v
    /* renamed from: c */
    public final void mo127674c(C31653d c31653d) {
        if (c31653d != null) {
            c31653d.m127755a("APP_CLIENT_SWITCH_FLAG", this.f121330a);
        }
    }

    @Override // com.vivo.push.AbstractC31808v
    /* renamed from: d */
    public final void mo127675d(C31653d c31653d) {
        if (c31653d != null) {
            this.f121330a = c31653d.m127762b("APP_CLIENT_SWITCH_FLAG", 0);
        }
    }

    @Override // com.vivo.push.AbstractC31808v
    public final String toString() {
        return "DefaultCommand";
    }
}
