package com.vivo.push.p481b;

import com.vivo.push.C31653d;
import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.b.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31645z extends C31622c {

    /* renamed from: a */
    private ArrayList<String> f121370a;

    public C31645z(boolean z11, String str, ArrayList<String> arrayList) {
        super(z11 ? 2004 : 2005, str);
        this.f121370a = arrayList;
    }

    @Override // com.vivo.push.p481b.C31622c, com.vivo.push.AbstractC31808v
    public final String toString() {
        return "TagCommand";
    }

    @Override // com.vivo.push.p481b.C31622c, com.vivo.push.AbstractC31808v
    /* renamed from: c */
    public final void mo127674c(C31653d c31653d) {
        super.mo127674c(c31653d);
        c31653d.m127757a("tags", (Serializable) this.f121370a);
    }

    @Override // com.vivo.push.p481b.C31622c, com.vivo.push.AbstractC31808v
    /* renamed from: d */
    public final void mo127675d(C31653d c31653d) {
        super.mo127675d(c31653d);
        this.f121370a = c31653d.m127766c("tags");
    }
}
