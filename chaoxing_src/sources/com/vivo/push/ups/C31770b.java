package com.vivo.push.ups;

import com.vivo.push.IPushActionListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.ups.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31770b implements IPushActionListener {

    /* renamed from: a */
    final /* synthetic */ UPSRegisterCallback f121614a;

    /* renamed from: b */
    final /* synthetic */ VUpsManager f121615b;

    public C31770b(VUpsManager vUpsManager, UPSRegisterCallback uPSRegisterCallback) {
        this.f121615b = vUpsManager;
        this.f121614a = uPSRegisterCallback;
    }

    @Override // com.vivo.push.IPushActionListener
    public final void onStateChanged(int i11) {
        this.f121614a.onResult(new TokenResult(i11, ""));
    }
}
