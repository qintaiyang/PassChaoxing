package com.vivo.push.p486f;

import android.content.pm.PackageManager;
import com.vivo.push.AbstractC31808v;
import com.vivo.push.AbstractRunnableC31762s;
import com.vivo.push.C31715m;
import com.vivo.push.model.C31717b;
import com.vivo.push.p480a.C31616a;
import com.vivo.push.p481b.C31622c;
import com.vivo.push.p481b.C31624e;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.util.C31776aa;
import com.vivo.push.util.C31806y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.f.aj */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31682aj extends AbstractRunnableC31762s {
    @Override // com.vivo.push.AbstractRunnableC31762s
    /* renamed from: a */
    public final void mo127793a(AbstractC31808v abstractC31808v) throws PackageManager.NameNotFoundException {
        C31622c c31622c = (C31622c) abstractC31808v;
        C31717b c31717bM128021a = C31776aa.m128021a(this.f121596a, C31723a.m127910a().m127916f());
        if (c31717bM128021a == null) {
            C31715m.m127857a().m127876a(c31622c.m127684f(), 1005, new Object[0]);
            return;
        }
        String strM127901a = c31717bM128021a.m127901a();
        if (c31717bM128021a.m127908c()) {
            C31715m.m127857a().m127876a(c31622c.m127684f(), 1004, new Object[0]);
            abstractC31808v = new C31624e();
        } else {
            int iM128158a = C31806y.m128158a(c31622c);
            if (iM128158a != 0) {
                C31715m.m127857a().m127876a(c31622c.m127684f(), iM128158a, new Object[0]);
                return;
            }
        }
        C31616a.m127669a(this.f121596a, strM127901a, abstractC31808v);
    }

    public C31682aj(AbstractC31808v abstractC31808v) {
        super(abstractC31808v);
    }
}
