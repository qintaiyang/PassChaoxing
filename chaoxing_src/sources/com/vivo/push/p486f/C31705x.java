package com.vivo.push.p486f;

import android.content.Context;
import com.vivo.push.AbstractC31808v;
import com.vivo.push.util.C31776aa;
import java.net.URISyntaxException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.f.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31705x extends AbstractC31673aa {
    @Override // com.vivo.push.AbstractRunnableC31762s
    /* renamed from: a */
    public final void mo127793a(AbstractC31808v abstractC31808v) throws URISyntaxException {
        Context context = this.f121596a;
        if (C31776aa.m128029c(context, context.getPackageName())) {
            C31686e c31686e = new C31686e(abstractC31808v);
            c31686e.m127796a(((AbstractC31673aa) this).f121419b);
            c31686e.mo127793a(abstractC31808v);
        } else {
            C31685d c31685d = new C31685d(abstractC31808v);
            c31685d.m127796a(((AbstractC31673aa) this).f121419b);
            c31685d.mo127793a(abstractC31808v);
        }
    }

    public C31705x(AbstractC31808v abstractC31808v) {
        super(abstractC31808v);
    }
}
