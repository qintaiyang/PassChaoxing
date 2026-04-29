package com.vivo.push.p486f;

import com.vivo.push.AbstractC31808v;
import com.vivo.push.C31715m;
import com.vivo.push.C31766t;
import com.vivo.push.p481b.C31628i;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.f.ae */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31677ae extends AbstractC31673aa {
    @Override // com.vivo.push.AbstractRunnableC31762s
    /* renamed from: a */
    public final void mo127793a(AbstractC31808v abstractC31808v) {
        C31628i c31628i = (C31628i) abstractC31808v;
        C31802u.m128148c("OnUnBindTask", "doTask,解订阅APP结果 = " + c31628i.m127718i() + " clientToken= " + c31628i.m127688e());
        C31715m.m127857a().m127876a(c31628i.m127717h(), c31628i.m127718i(), new Object[0]);
        C31766t.m128011b(new RunnableC31678af(this, c31628i));
    }

    public C31677ae(AbstractC31808v abstractC31808v) {
        super(abstractC31808v);
    }
}
