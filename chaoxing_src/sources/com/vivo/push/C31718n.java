package com.vivo.push;

import com.vivo.push.C31715m;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31718n implements IPushActionListener {

    /* renamed from: a */
    final /* synthetic */ C31715m.a f121509a;

    /* renamed from: b */
    final /* synthetic */ String f121510b;

    /* renamed from: c */
    final /* synthetic */ String f121511c;

    /* renamed from: d */
    final /* synthetic */ C31715m f121512d;

    public C31718n(C31715m c31715m, C31715m.a aVar, String str, String str2) {
        this.f121512d = c31715m;
        this.f121509a = aVar;
        this.f121510b = str;
        this.f121511c = str2;
    }

    @Override // com.vivo.push.IPushActionListener
    public final void onStateChanged(int i11) {
        if (i11 != 0) {
            C31723a.m127910a().m127918h().mo127850a("");
            return;
        }
        Object[] objArrM127898b = this.f121509a.m127898b();
        if (objArrM127898b == null || objArrM127898b.length == 0) {
            C31802u.m128134a("PushClientManager", "bind app result is null");
        } else {
            C31723a.m127910a().m127918h().mo127851a((String) this.f121509a.m127898b()[0], this.f121510b, this.f121511c);
        }
    }
}
