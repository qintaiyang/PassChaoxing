package com.efs.sdk.memleaksdk.monitor.internal;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cy */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25650cy<B> {

    /* renamed from: a */
    public final int f98114a;

    /* renamed from: b */
    public final B f98115b;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25650cy)) {
            return false;
        }
        C25650cy c25650cy = (C25650cy) obj;
        return this.f98114a == c25650cy.f98114a && C35645f0.m144267g(this.f98115b, c25650cy.f98115b);
    }

    public int hashCode() {
        int i11 = this.f98114a * 31;
        B b11 = this.f98115b;
        return i11 + (b11 != null ? b11.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IntObjectPair(first=" + this.f98114a + ", second=" + this.f98115b + ")";
    }

    public C25650cy(int i11, B b11) {
        this.f98114a = i11;
        this.f98115b = b11;
    }
}
