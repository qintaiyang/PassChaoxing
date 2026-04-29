package com.vivo.push.p481b;

import com.vivo.push.C31653d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31621b extends C31622c {

    /* renamed from: a */
    private String f121317a;

    /* renamed from: b */
    private String f121318b;

    /* renamed from: c */
    private int f121319c;

    /* renamed from: d */
    private boolean f121320d;

    public C31621b(boolean z11, String str) {
        super(z11 ? 2006 : 2007, str);
        this.f121319c = 1;
        this.f121320d = false;
    }

    /* renamed from: a */
    public final void m127676a(int i11) {
        this.f121319c = i11;
    }

    @Override // com.vivo.push.p481b.C31622c, com.vivo.push.AbstractC31808v
    public final String toString() {
        return "AppCommand:" + m128167b();
    }

    @Override // com.vivo.push.p481b.C31622c, com.vivo.push.AbstractC31808v
    /* renamed from: c */
    public final void mo127674c(C31653d c31653d) {
        super.mo127674c(c31653d);
        c31653d.m127758a("sdk_clients", this.f121317a);
        c31653d.m127756a("sdk_version", 341L);
        c31653d.m127758a("PUSH_REGID", this.f121318b);
        if (m128167b() == 2007) {
            c31653d.m127755a("PUSH_UNBIND_SOURCE_CODE", this.f121319c);
        }
    }

    @Override // com.vivo.push.p481b.C31622c, com.vivo.push.AbstractC31808v
    /* renamed from: d */
    public final void mo127675d(C31653d c31653d) {
        super.mo127675d(c31653d);
        this.f121317a = c31653d.m127754a("sdk_clients");
        this.f121318b = c31653d.m127754a("PUSH_REGID");
        if (m128167b() == 2007) {
            this.f121319c = c31653d.m127762b("PUSH_UNBIND_SOURCE_CODE", 1);
        }
    }
}
