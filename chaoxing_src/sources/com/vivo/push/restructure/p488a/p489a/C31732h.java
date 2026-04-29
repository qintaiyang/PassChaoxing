package com.vivo.push.restructure.p488a.p489a;

import android.content.Context;
import com.vivo.push.C31715m;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.restructure.p488a.InterfaceC31724a;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.restructure.a.a.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31732h extends AbstractC31725a<InterfaceC31724a> {
    public C31732h(InterfaceC31724a interfaceC31724a, InterfaceC31733i interfaceC31733i) {
        super("InitNode", interfaceC31724a, interfaceC31733i);
    }

    @Override // com.vivo.push.restructure.p488a.p489a.AbstractC31725a
    /* renamed from: a */
    public final /* synthetic */ int mo127933a(InterfaceC31724a interfaceC31724a) {
        Context contextM127912b = C31723a.m127910a().m127912b();
        C31715m.m127857a().m127871a(contextM127912b);
        C31802u.m128151d("InitNode", "PushMessageReceiver " + contextM127912b.getPackageName() + " ; requestId = " + interfaceC31724a.mo127921c());
        return 0;
    }
}
