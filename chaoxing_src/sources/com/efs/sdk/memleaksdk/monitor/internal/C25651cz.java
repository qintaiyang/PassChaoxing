package com.efs.sdk.memleaksdk.monitor.internal;

import androidx.collection.C0990a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cz */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25651cz {

    /* renamed from: a */
    public final long f98116a;

    /* renamed from: b */
    public final long f98117b;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25651cz)) {
            return false;
        }
        C25651cz c25651cz = (C25651cz) obj;
        return this.f98116a == c25651cz.f98116a && this.f98117b == c25651cz.f98117b;
    }

    public int hashCode() {
        return (C0990a.m1535a(this.f98116a) * 31) + C0990a.m1535a(this.f98117b);
    }

    @NotNull
    public String toString() {
        return "LongLongPair(first=" + this.f98116a + ", second=" + this.f98117b + ")";
    }

    public C25651cz(long j11, long j12) {
        this.f98116a = j11;
        this.f98117b = j12;
    }
}
