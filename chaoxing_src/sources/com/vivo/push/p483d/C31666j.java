package com.vivo.push.p483d;

import com.vivo.push.p483d.p484a.C31656b;
import com.vivo.push.restructure.request.IPushRequestCallback;
import com.vivo.push.restructure.request.InterfaceC31758c;
import com.vivo.push.restructure.request.p492a.p493a.InterfaceC31752b;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.d.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31666j implements InterfaceC31758c<C31656b> {

    /* renamed from: a */
    final /* synthetic */ IPushRequestCallback f121402a;

    /* renamed from: b */
    final /* synthetic */ int f121403b;

    /* renamed from: c */
    final /* synthetic */ C31660d f121404c;

    @Override // com.vivo.push.restructure.request.InterfaceC31758c
    /* renamed from: a */
    public final void mo127779a(int i11) {
        if (this.f121402a != null) {
            C31802u.m128146b(this.f121403b + " sync err : " + i11);
            this.f121402a.onError(i11);
        }
    }

    public C31666j(C31660d c31660d, IPushRequestCallback iPushRequestCallback, int i11) {
        this.f121404c = c31660d;
        this.f121402a = iPushRequestCallback;
        this.f121403b = i11;
    }

    @Override // com.vivo.push.restructure.request.InterfaceC31758c
    /* renamed from: a */
    public final /* synthetic */ void mo127780a(InterfaceC31752b interfaceC31752b) {
        if (this.f121402a != null) {
            C31802u.m128146b(this.f121403b + " sync success");
            this.f121402a.onSuccess(0);
        }
    }
}
