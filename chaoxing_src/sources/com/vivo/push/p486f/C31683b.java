package com.vivo.push.p486f;

import android.content.pm.PackageManager;
import com.vivo.push.AbstractC31808v;
import com.vivo.push.AbstractRunnableC31762s;
import com.vivo.push.model.C31717b;
import com.vivo.push.p480a.C31616a;
import com.vivo.push.p481b.C31623d;
import com.vivo.push.p481b.C31625f;
import com.vivo.push.p481b.C31644y;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.util.C31776aa;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.f.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31683b extends AbstractRunnableC31762s {
    @Override // com.vivo.push.AbstractRunnableC31762s
    /* renamed from: a */
    public final void mo127793a(AbstractC31808v abstractC31808v) throws PackageManager.NameNotFoundException {
        C31717b c31717bM128021a = C31776aa.m128021a(this.f121596a, C31723a.m127910a().m127916f());
        try {
            if (((C31623d) abstractC31808v).m127685d() ? C31691j.m127811a(this.f121596a) : C31691j.m127812b(this.f121596a)) {
                C31717b c31717bM128021a2 = C31776aa.m128021a(this.f121596a, C31723a.m127910a().m127916f());
                if (c31717bM128021a == null || c31717bM128021a2 == null || c31717bM128021a2.m127901a() == null || !c31717bM128021a2.m127901a().equals(c31717bM128021a.m127901a())) {
                    if (c31717bM128021a != null && c31717bM128021a.m127901a() != null) {
                        C31616a.m127669a(this.f121596a, c31717bM128021a.m127901a(), new C31644y(c31717bM128021a.m127901a()));
                    }
                    if (c31717bM128021a2 == null || c31717bM128021a2.m127901a() == null) {
                        return;
                    }
                    C31625f c31625f = new C31625f();
                    C31723a.m127910a();
                    c31625f.m127686d();
                    C31616a.m127669a(this.f121596a, c31717bM128021a2.m127901a(), c31625f);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C31683b(AbstractC31808v abstractC31808v) {
        super(abstractC31808v);
    }
}
