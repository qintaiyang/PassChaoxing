package com.bumptech.glide.load.engine;

import androidx.annotation.VisibleForTesting;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p758m3.InterfaceC37612b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5475p {

    /* renamed from: a */
    public final Map<InterfaceC37612b, C5469j<?>> f16081a = new HashMap();

    /* renamed from: b */
    public final Map<InterfaceC37612b, C5469j<?>> f16082b = new HashMap();

    @VisibleForTesting
    /* renamed from: b */
    public Map<InterfaceC37612b, C5469j<?>> m17886b() {
        return Collections.unmodifiableMap(this.f16081a);
    }

    /* renamed from: c */
    public final Map<InterfaceC37612b, C5469j<?>> m17887c(boolean z11) {
        return z11 ? this.f16082b : this.f16081a;
    }

    /* renamed from: a */
    public C5469j<?> m17885a(InterfaceC37612b interfaceC37612b, boolean z11) {
        return m17887c(z11).get(interfaceC37612b);
    }

    /* renamed from: d */
    public void m17888d(InterfaceC37612b interfaceC37612b, C5469j<?> c5469j) {
        m17887c(c5469j.m17870p()).put(interfaceC37612b, c5469j);
    }

    /* renamed from: e */
    public void m17889e(InterfaceC37612b interfaceC37612b, C5469j<?> c5469j) {
        Map<InterfaceC37612b, C5469j<?>> mapM17887c = m17887c(c5469j.m17870p());
        if (c5469j.equals(mapM17887c.get(interfaceC37612b))) {
            mapM17887c.remove(interfaceC37612b);
        }
    }
}
