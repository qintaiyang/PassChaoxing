package com.vivo.push.p486f;

import androidx.core.view.PointerIconCompat;
import com.vivo.push.AbstractC31808v;
import com.vivo.push.C31715m;
import com.vivo.push.cache.ClientConfigManagerImpl;
import com.vivo.push.model.UnvarnishedMessage;
import com.vivo.push.p481b.C31627h;
import com.vivo.push.p481b.C31634o;
import com.vivo.push.util.C31782ag;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.f.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31701t extends AbstractC31673aa {
    @Override // com.vivo.push.AbstractRunnableC31762s
    /* renamed from: a */
    public final void mo127793a(AbstractC31808v abstractC31808v) {
        C31634o c31634o = (C31634o) abstractC31808v;
        C31715m.m127857a().m127873a(new C31627h(String.valueOf(c31634o.m127723f())));
        if (!ClientConfigManagerImpl.getInstance(this.f121596a).isEnablePush()) {
            C31802u.m128151d("OnMessageTask", "command  " + abstractC31808v + " is ignore by disable push ");
            super.m127795a(1020);
            return;
        }
        if (C31715m.m127857a().m127889g() && !m127797a(C31782ag.m128063c(this.f121596a), c31634o.m127700d(), c31634o.m127724g())) {
            super.m127795a(PointerIconCompat.TYPE_GRABBING);
            return;
        }
        UnvarnishedMessage unvarnishedMessageM127701e = c31634o.m127701e();
        if (unvarnishedMessageM127701e == null) {
            super.m127795a(2807);
            C31802u.m128134a("OnMessageTask", " message is null");
            return;
        }
        C31802u.m128151d("OnMessageTask", "tragetType is " + unvarnishedMessageM127701e.getTargetType() + " ; messageId is " + unvarnishedMessageM127701e.getMsgId());
        ((AbstractC31673aa) this).f121419b.onTransmissionMessage(this.f121596a, unvarnishedMessageM127701e);
        super.m127795a(0);
    }

    public C31701t(AbstractC31808v abstractC31808v) {
        super(abstractC31808v);
    }
}
