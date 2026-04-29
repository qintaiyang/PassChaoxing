package com.airbnb.lottie;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3185t0<V> {

    /* renamed from: a */
    @Nullable
    public final V f5585a;

    /* renamed from: b */
    @Nullable
    public final Throwable f5586b;

    public C3185t0(V v9) {
        this.f5585a = v9;
        this.f5586b = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3185t0)) {
            return false;
        }
        C3185t0 c3185t0 = (C3185t0) obj;
        if (m6287b() != null && m6287b().equals(c3185t0.m6287b())) {
            return true;
        }
        if (m6286a() == null || c3185t0.m6286a() == null) {
            return false;
        }
        return m6286a().toString().equals(m6286a().toString());
    }

    @Nullable
    /* renamed from: a */
    public Throwable m6286a() {
        return this.f5586b;
    }

    @Nullable
    /* renamed from: b */
    public V m6287b() {
        return this.f5585a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{m6287b(), m6286a()});
    }

    public C3185t0(Throwable th) {
        this.f5586b = th;
        this.f5585a = null;
    }
}
