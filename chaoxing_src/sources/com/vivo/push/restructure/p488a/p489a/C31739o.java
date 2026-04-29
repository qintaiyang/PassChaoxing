package com.vivo.push.restructure.p488a.p489a;

import android.text.TextUtils;
import com.vivo.push.restructure.p488a.InterfaceC31724a;
import com.vivo.push.util.C31802u;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.restructure.a.a.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31739o implements InterfaceC31738n {

    /* renamed from: a */
    private Map<String, C31737m> f121551a = new ConcurrentHashMap();

    @Override // com.vivo.push.restructure.p488a.p489a.InterfaceC31738n
    /* renamed from: a */
    public final void mo127948a(InterfaceC31724a interfaceC31724a, AbstractC31725a abstractC31725a) {
        if (interfaceC31724a == null) {
            C31802u.m128140a("addToCache error. msg is null");
        } else if (TextUtils.isEmpty(interfaceC31724a.mo127919a())) {
            C31802u.m128140a("addToCache error. messageID is null");
        } else if (abstractC31725a == null) {
            C31802u.m128140a("addToCache error. firstNode is null");
        }
    }
}
