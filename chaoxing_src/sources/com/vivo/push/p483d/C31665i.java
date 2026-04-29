package com.vivo.push.p483d;

import com.vivo.push.p483d.p484a.C31656b;
import com.vivo.push.restructure.request.InterfaceC31758c;
import com.vivo.push.restructure.request.p492a.p493a.InterfaceC31752b;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.d.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31665i implements InterfaceC31758c<C31656b> {

    /* renamed from: a */
    final /* synthetic */ RunnableC31664h f121401a;

    @Override // com.vivo.push.restructure.request.InterfaceC31758c
    /* renamed from: a */
    public final /* synthetic */ void mo127780a(InterfaceC31752b interfaceC31752b) {
        C31656b c31656b = (C31656b) interfaceC31752b;
        if (this.f121401a.f121399a != null) {
            C31802u.m128146b("query success");
            this.f121401a.f121399a.onSuccess(c31656b.m127770a());
        }
    }

    public C31665i(RunnableC31664h runnableC31664h) {
        this.f121401a = runnableC31664h;
    }

    @Override // com.vivo.push.restructure.request.InterfaceC31758c
    /* renamed from: a */
    public final void mo127779a(int i11) {
        if (this.f121401a.f121399a != null) {
            C31802u.m128146b("query err : ".concat(String.valueOf(i11)));
            this.f121401a.f121399a.onError(i11);
        }
    }
}
