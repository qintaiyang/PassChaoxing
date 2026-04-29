package com.airbnb.lottie;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3710t0<V> {

    /* renamed from: a */
    @Nullable
    public final V f7312a;

    /* renamed from: b */
    @Nullable
    public final Throwable f7313b;

    public C3710t0(V v11) {
        this.f7312a = v11;
        this.f7313b = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3710t0)) {
            return false;
        }
        C3710t0 c3710t0 = (C3710t0) obj;
        if (m9575b() != null && m9575b().equals(c3710t0.m9575b())) {
            return true;
        }
        if (m9574a() == null || c3710t0.m9574a() == null) {
            return false;
        }
        return m9574a().toString().equals(m9574a().toString());
    }

    @Nullable
    /* renamed from: a */
    public Throwable m9574a() {
        return this.f7313b;
    }

    @Nullable
    /* renamed from: b */
    public V m9575b() {
        return this.f7312a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{m9575b(), m9574a()});
    }

    public C3710t0(Throwable th2) {
        this.f7313b = th2;
        this.f7312a = null;
    }
}
