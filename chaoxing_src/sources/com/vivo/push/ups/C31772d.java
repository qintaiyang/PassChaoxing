package com.vivo.push.ups;

import com.vivo.push.IPushActionListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.ups.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31772d implements IPushActionListener {

    /* renamed from: a */
    final /* synthetic */ UPSTurnCallback f121618a;

    /* renamed from: b */
    final /* synthetic */ VUpsManager f121619b;

    public C31772d(VUpsManager vUpsManager, UPSTurnCallback uPSTurnCallback) {
        this.f121619b = vUpsManager;
        this.f121618a = uPSTurnCallback;
    }

    @Override // com.vivo.push.IPushActionListener
    public final void onStateChanged(int i11) {
        this.f121618a.onResult(new CodeResult(i11));
    }
}
