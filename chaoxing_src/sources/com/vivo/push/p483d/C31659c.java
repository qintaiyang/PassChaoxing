package com.vivo.push.p483d;

import com.vivo.push.restructure.request.p492a.p493a.C31751a;
import com.vivo.push.restructure.request.p492a.p493a.InterfaceC31753c;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.d.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31659c implements InterfaceC31753c.a<C31658b> {
    /* renamed from: b */
    private static C31658b m127776b(String str) {
        try {
            return new C31658b(new C31751a(str));
        } catch (Exception e11) {
            C31802u.m128138a(8101, e11.getMessage());
            return null;
        }
    }

    @Override // com.vivo.push.restructure.request.p492a.p493a.InterfaceC31753c.a
    /* renamed from: a */
    public final /* synthetic */ C31658b mo127777a(String str) {
        return m127776b(str);
    }
}
