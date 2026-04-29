package com.vivo.push.p481b;

import android.text.TextUtils;
import com.vivo.push.C31653d;
import com.vivo.push.model.UnvarnishedMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.b.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31634o extends AbstractC31641v {

    /* renamed from: a */
    protected UnvarnishedMessage f121345a;

    public C31634o() {
        super(3);
    }

    @Override // com.vivo.push.p481b.AbstractC31641v, com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    /* renamed from: d */
    public final void mo127675d(C31653d c31653d) {
        super.mo127675d(c31653d);
        String strM127754a = c31653d.m127754a("msg_v1");
        if (TextUtils.isEmpty(strM127754a)) {
            return;
        }
        UnvarnishedMessage unvarnishedMessage = new UnvarnishedMessage(strM127754a);
        this.f121345a = unvarnishedMessage;
        unvarnishedMessage.setMsgId(m127723f());
    }

    /* renamed from: e */
    public final UnvarnishedMessage m127701e() {
        return this.f121345a;
    }

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    public final String toString() {
        return "OnMessageCommand";
    }

    @Override // com.vivo.push.p481b.AbstractC31641v, com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    /* renamed from: c */
    public final void mo127674c(C31653d c31653d) {
        super.mo127674c(c31653d);
        c31653d.m127758a("msg_v1", this.f121345a.unpackToJson());
    }

    /* renamed from: d */
    public final String m127700d() {
        UnvarnishedMessage unvarnishedMessage = this.f121345a;
        if (unvarnishedMessage == null) {
            return null;
        }
        return unvarnishedMessage.unpackToJson();
    }
}
