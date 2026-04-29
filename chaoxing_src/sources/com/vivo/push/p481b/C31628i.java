package com.vivo.push.p481b;

import com.tencent.connect.common.Constants;
import com.vivo.push.C31653d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.b.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31628i extends C31638s {

    /* renamed from: a */
    private String f121333a;

    /* renamed from: b */
    private String f121334b;

    /* renamed from: c */
    private String f121335c;

    /* renamed from: d */
    private String f121336d;

    /* renamed from: d */
    public final String m127687d() {
        return this.f121333a;
    }

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    /* renamed from: d */
    public final void mo127675d(C31653d c31653d) {
        super.mo127675d(c31653d);
        this.f121333a = c31653d.m127754a("app_id");
        this.f121334b = c31653d.m127754a(Constants.PARAM_CLIENT_ID);
        this.f121335c = c31653d.m127754a("client_token");
        this.f121336d = c31653d.m127754a("client_token_validity_period");
    }

    /* renamed from: e */
    public final String m127688e() {
        return this.f121335c;
    }

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    public final String toString() {
        return "OnBindCommand";
    }

    public C31628i(int i11) {
        super(i11);
    }

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    /* renamed from: c */
    public final void mo127674c(C31653d c31653d) {
        super.mo127674c(c31653d);
        c31653d.m127758a("app_id", this.f121333a);
        c31653d.m127758a(Constants.PARAM_CLIENT_ID, this.f121334b);
        c31653d.m127758a("client_token", this.f121335c);
        c31653d.m127758a("client_token_validity_period", this.f121336d);
    }
}
