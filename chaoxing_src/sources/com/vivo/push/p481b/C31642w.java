package com.vivo.push.p481b;

import com.vivo.push.AbstractC31808v;
import com.vivo.push.C31653d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.b.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31642w extends AbstractC31808v {

    /* renamed from: a */
    private int f121366a;

    @Override // com.vivo.push.AbstractC31808v
    /* renamed from: c */
    public final boolean mo127725c() {
        return true;
    }

    /* renamed from: d */
    public final int m127726d() {
        return this.f121366a;
    }

    public C31642w() {
        super(2011);
        this.f121366a = 0;
    }

    @Override // com.vivo.push.AbstractC31808v
    /* renamed from: c */
    public final void mo127674c(C31653d c31653d) {
        c31653d.m127755a("com.bbk.push.ikey.MODE_TYPE", this.f121366a);
    }

    @Override // com.vivo.push.AbstractC31808v
    /* renamed from: d */
    public final void mo127675d(C31653d c31653d) {
        this.f121366a = c31653d.m127762b("com.bbk.push.ikey.MODE_TYPE", 0);
    }

    @Override // com.vivo.push.AbstractC31808v
    public final String toString() {
        return "PushModeCommand";
    }
}
