package com.vivo.push.p481b;

import com.vivo.push.C31653d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.b.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31640u extends AbstractC31641v {

    /* renamed from: a */
    private long f121362a;

    /* renamed from: b */
    private int f121363b;

    /* renamed from: d */
    public final long m127721d() {
        return this.f121362a;
    }

    public C31640u() {
        super(20);
        this.f121362a = -1L;
    }

    @Override // com.vivo.push.p481b.AbstractC31641v, com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    /* renamed from: d */
    public final void mo127675d(C31653d c31653d) {
        super.mo127675d(c31653d);
        this.f121362a = c31653d.m127763b("undo_msg_v1", this.f121362a);
        this.f121363b = c31653d.m127762b("undo_msg_type_v1", 0);
    }

    /* renamed from: e */
    public final String m127722e() {
        long j11 = this.f121362a;
        if (j11 != -1) {
            return String.valueOf(j11);
        }
        return null;
    }

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    public final String toString() {
        return "OnUndoMsgCommand";
    }

    @Override // com.vivo.push.p481b.AbstractC31641v, com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    /* renamed from: c */
    public final void mo127674c(C31653d c31653d) {
        super.mo127674c(c31653d);
        c31653d.m127756a("undo_msg_v1", this.f121362a);
        c31653d.m127755a("undo_msg_type_v1", this.f121363b);
    }
}
