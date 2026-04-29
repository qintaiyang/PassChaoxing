package com.vivo.push.p481b;

import com.vivo.push.AbstractC31808v;
import com.vivo.push.C31653d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.b.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31644y extends AbstractC31808v {

    /* renamed from: a */
    private String f121369a;

    public C31644y(String str) {
        super(2008);
        this.f121369a = str;
    }

    @Override // com.vivo.push.AbstractC31808v
    /* renamed from: c */
    public final void mo127674c(C31653d c31653d) {
        c31653d.m127758a("package_name", this.f121369a);
    }

    @Override // com.vivo.push.AbstractC31808v
    /* renamed from: d */
    public final void mo127675d(C31653d c31653d) {
        this.f121369a = c31653d.m127754a("package_name");
    }

    @Override // com.vivo.push.AbstractC31808v
    public final String toString() {
        return "StopServiceCommand";
    }

    public C31644y() {
        super(2008);
    }
}
