package com.vivo.push.p481b;

import com.vivo.push.C31653d;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.b.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31639t extends C31638s {

    /* renamed from: a */
    private ArrayList<String> f121360a;

    /* renamed from: b */
    private ArrayList<String> f121361b;

    /* renamed from: d */
    public final ArrayList<String> m127719d() {
        return this.f121360a;
    }

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    /* renamed from: d */
    public final void mo127675d(C31653d c31653d) {
        super.mo127675d(c31653d);
        this.f121360a = c31653d.m127766c("content");
        this.f121361b = c31653d.m127766c("error_msg");
    }

    /* renamed from: e */
    public final List<String> m127720e() {
        return this.f121361b;
    }

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    public final String toString() {
        return "OnSetTagsCommand";
    }

    public C31639t(int i11) {
        super(i11);
        this.f121360a = null;
        this.f121361b = null;
    }

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    /* renamed from: c */
    public final void mo127674c(C31653d c31653d) {
        super.mo127674c(c31653d);
        c31653d.m127759a("content", this.f121360a);
        c31653d.m127759a("error_msg", this.f121361b);
    }
}
