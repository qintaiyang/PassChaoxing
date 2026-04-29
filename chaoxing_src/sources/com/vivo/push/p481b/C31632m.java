package com.vivo.push.p481b;

import com.vivo.push.C31653d;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.b.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31632m extends C31638s {

    /* renamed from: a */
    private ArrayList<String> f121341a;

    /* renamed from: d */
    public final ArrayList<String> m127693d() {
        return this.f121341a;
    }

    public C31632m() {
        super(8);
    }

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    /* renamed from: d */
    public final void mo127675d(C31653d c31653d) {
        super.mo127675d(c31653d);
        this.f121341a = c31653d.m127766c("tags_list");
    }

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    public final String toString() {
        return "OnListTagCommand";
    }

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    /* renamed from: c */
    public final void mo127674c(C31653d c31653d) {
        super.mo127674c(c31653d);
        c31653d.m127759a("tags_list", this.f121341a);
    }
}
