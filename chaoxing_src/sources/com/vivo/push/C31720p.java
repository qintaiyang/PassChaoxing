package com.vivo.push;

import com.vivo.push.restructure.C31723a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31720p implements IPushActionListener {

    /* renamed from: a */
    final /* synthetic */ C31715m f121516a;

    public C31720p(C31715m c31715m) {
        this.f121516a = c31715m;
    }

    @Override // com.vivo.push.IPushActionListener
    public final void onStateChanged(int i11) {
        if (i11 == 0) {
            C31723a.m127910a().m127918h().mo127853b("");
        } else {
            C31723a.m127910a().m127918h().mo127854c("");
        }
    }
}
