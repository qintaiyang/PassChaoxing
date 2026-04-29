package com.vivo.push.ups;

import com.vivo.push.IPushActionListener;
import com.vivo.push.restructure.C31723a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.ups.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31769a implements IPushActionListener {

    /* renamed from: a */
    final /* synthetic */ UPSRegisterCallback f121612a;

    /* renamed from: b */
    final /* synthetic */ VUpsManager f121613b;

    public C31769a(VUpsManager vUpsManager, UPSRegisterCallback uPSRegisterCallback) {
        this.f121613b = vUpsManager;
        this.f121612a = uPSRegisterCallback;
    }

    @Override // com.vivo.push.IPushActionListener
    public final void onStateChanged(int i11) {
        this.f121612a.onResult(new TokenResult(i11, C31723a.m127910a().m127918h().mo127852b()));
    }
}
