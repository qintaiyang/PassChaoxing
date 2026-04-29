package com.vivo.push;

import com.vivo.push.restructure.request.p492a.p493a.C31751a;
import com.vivo.push.restructure.request.p492a.p493a.InterfaceC31753c;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31671f implements InterfaceC31753c.a<C31667e> {
    /* renamed from: b */
    private static C31667e m127792b(String str) {
        try {
            return new C31667e(new C31751a(str));
        } catch (Exception e11) {
            C31802u.m128138a(8101, e11.getMessage());
            return null;
        }
    }

    @Override // com.vivo.push.restructure.request.p492a.p493a.InterfaceC31753c.a
    /* renamed from: a */
    public final /* synthetic */ C31667e mo127777a(String str) {
        return m127792b(str);
    }
}
