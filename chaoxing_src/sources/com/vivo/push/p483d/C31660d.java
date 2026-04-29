package com.vivo.push.p483d;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.p483d.p484a.C31655a;
import com.vivo.push.p483d.p484a.C31656b;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.restructure.request.C31757b;
import com.vivo.push.restructure.request.C31759d;
import com.vivo.push.restructure.request.IPushRequestCallback;
import com.vivo.push.util.C31788g;
import com.vivo.push.util.C31802u;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.d.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31660d implements InterfaceC31654a {
    /* renamed from: a */
    public static /* synthetic */ void m127778a(C31660d c31660d, String str, IPushRequestCallback iPushRequestCallback, int i11) {
        if (C31723a.m127910a().m127917g().m127733b() != 0) {
            C31802u.m128146b("core not support sync profileInfo");
            if (iPushRequestCallback != null) {
                iPushRequestCallback.onError(8102);
                return;
            }
        }
        Context contextM127912b = C31723a.m127910a().m127912b();
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            arrayList.add(new C31658b(str));
        }
        C31759d.m127996a().m128000a(new C31757b(new C31655a(new C31656b(contextM127912b.getPackageName(), arrayList, i11)), new C31666j(c31660d, iPushRequestCallback, i11), (byte) 0));
    }

    @Override // com.vivo.push.p483d.InterfaceC31654a
    public final void addProfileId(String str, IPushRequestCallback<Integer> iPushRequestCallback) {
        C31788g.m128092a().execute(new RunnableC31661e(this, str, iPushRequestCallback));
    }

    @Override // com.vivo.push.p483d.InterfaceC31654a
    public final void deleteAllProfileId(IPushRequestCallback<Integer> iPushRequestCallback) {
        C31788g.m128092a().execute(new RunnableC31663g(this, iPushRequestCallback));
    }

    @Override // com.vivo.push.p483d.InterfaceC31654a
    public final void deleteProfileId(String str, IPushRequestCallback<Integer> iPushRequestCallback) {
        C31788g.m128092a().execute(new RunnableC31662f(this, str, iPushRequestCallback));
    }

    @Override // com.vivo.push.p483d.InterfaceC31654a
    public final void queryProfileIds(IPushRequestCallback<List<String>> iPushRequestCallback) {
        C31788g.m128092a().execute(new RunnableC31664h(this, iPushRequestCallback));
    }
}
