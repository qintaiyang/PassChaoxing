package com.bumptech.glide.load.engine;

import androidx.annotation.VisibleForTesting;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p275m3.InterfaceC6223b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4949p {

    /* renamed from: a */
    public final Map<InterfaceC6223b, C4943j<?>> f14354a = new HashMap();

    /* renamed from: b */
    public final Map<InterfaceC6223b, C4943j<?>> f14355b = new HashMap();

    @VisibleForTesting
    /* renamed from: b */
    public Map<InterfaceC6223b, C4943j<?>> m14616b() {
        return Collections.unmodifiableMap(this.f14354a);
    }

    /* renamed from: c */
    public final Map<InterfaceC6223b, C4943j<?>> m14617c(boolean z9) {
        return z9 ? this.f14355b : this.f14354a;
    }

    /* renamed from: a */
    public C4943j<?> m14615a(InterfaceC6223b interfaceC6223b, boolean z9) {
        return m14617c(z9).get(interfaceC6223b);
    }

    /* renamed from: d */
    public void m14618d(InterfaceC6223b interfaceC6223b, C4943j<?> c4943j) {
        m14617c(c4943j.m14600p()).put(interfaceC6223b, c4943j);
    }

    /* renamed from: e */
    public void m14619e(InterfaceC6223b interfaceC6223b, C4943j<?> c4943j) {
        Map<InterfaceC6223b, C4943j<?>> mapM14617c = m14617c(c4943j.m14600p());
        if (c4943j.equals(mapM14617c.get(interfaceC6223b))) {
            mapM14617c.remove(interfaceC6223b);
        }
    }
}
