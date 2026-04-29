package com.vivo.push.p481b;

import com.vivo.push.AbstractC31808v;
import com.vivo.push.C31653d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.b.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31638s extends AbstractC31808v {

    /* renamed from: a */
    private String f121358a;

    /* renamed from: b */
    private int f121359b;

    @Override // com.vivo.push.AbstractC31808v
    /* renamed from: c */
    public void mo127674c(C31653d c31653d) {
        c31653d.m127758a("req_id", this.f121358a);
        c31653d.m127755a("status_msg_code", this.f121359b);
    }

    @Override // com.vivo.push.AbstractC31808v
    /* renamed from: d */
    public void mo127675d(C31653d c31653d) {
        this.f121358a = c31653d.m127754a("req_id");
        this.f121359b = c31653d.m127762b("status_msg_code", this.f121359b);
    }

    /* renamed from: h */
    public final String m127717h() {
        return this.f121358a;
    }

    /* renamed from: i */
    public final int m127718i() {
        return this.f121359b;
    }

    @Override // com.vivo.push.AbstractC31808v
    public String toString() {
        return "OnReceiveCommand";
    }

    public C31638s(int i11) {
        super(i11);
        this.f121358a = null;
        this.f121359b = 0;
    }
}
