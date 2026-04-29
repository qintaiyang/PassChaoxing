package com.vivo.push.restructure.p488a.p489a;

import android.text.TextUtils;
import com.vivo.push.C31715m;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.restructure.p488a.InterfaceC31724a;
import com.vivo.push.restructure.request.C31759d;
import com.vivo.push.sdk.PushMessageCallback;
import com.vivo.push.util.C31788g;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.restructure.a.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31729e extends AbstractC31725a<InterfaceC31724a> {
    /* renamed from: b */
    private static PushMessageCallback m127942b(InterfaceC31724a interfaceC31724a) {
        try {
            return (PushMessageCallback) Class.forName(C31723a.m127910a().m127915e().mo127954a(C31723a.m127910a().m127912b(), interfaceC31724a.mo127920b().getAction())).getConstructor(null).newInstance(null);
        } catch (Exception e11) {
            C31802u.m128144b("DispatchNode", "reflect e: ", e11);
            return null;
        }
    }

    public C31729e(InterfaceC31724a interfaceC31724a, InterfaceC31733i interfaceC31733i) {
        super("ClientDispatchNode", interfaceC31724a, interfaceC31733i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.vivo.push.restructure.p488a.p489a.AbstractC31725a
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public int mo127933a(InterfaceC31724a interfaceC31724a) {
        PushMessageCallback pushMessageCallbackM127942b = m127942b(interfaceC31724a);
        if (pushMessageCallbackM127942b == null) {
            return 2804;
        }
        int i11 = 0;
        if (interfaceC31724a != null && interfaceC31724a.mo127925g()) {
            C31759d.m127996a().m127999a(interfaceC31724a);
            return 0;
        }
        if (interfaceC31724a != null) {
            int iMo127929k = interfaceC31724a.mo127929k();
            String strMo127930l = interfaceC31724a.mo127930l();
            if (iMo127929k == 3) {
                String strM127891i = C31715m.m127857a().m127891i();
                if (TextUtils.isEmpty(strM127891i) || !TextUtils.equals(strM127891i, strMo127930l)) {
                    i11 = 2810;
                }
            } else if (iMo127929k == 4) {
                C31715m.m127857a();
                if (!C31715m.m127867c().contains(strMo127930l)) {
                    i11 = 2811;
                }
            }
            if (i11 != 0) {
                C31788g.m128092a().execute(new RunnableC31730f(this, iMo127929k, strMo127930l));
                return i11;
            }
        }
        try {
            return C31715m.m127857a().m127870a(interfaceC31724a.mo127920b(), pushMessageCallbackM127942b);
        } catch (Exception unused) {
            return 2808;
        }
    }
}
