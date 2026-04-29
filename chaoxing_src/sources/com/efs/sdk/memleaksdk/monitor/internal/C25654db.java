package com.efs.sdk.memleaksdk.monitor.internal;

import androidx.collection.C0990a;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.db */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25654db<B> {

    /* renamed from: a */
    public final long f98132a;

    /* renamed from: b */
    public final B f98133b;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25654db)) {
            return false;
        }
        C25654db c25654db = (C25654db) obj;
        return this.f98132a == c25654db.f98132a && C35645f0.m144267g(this.f98133b, c25654db.f98133b);
    }

    public int hashCode() {
        int iM1535a = C0990a.m1535a(this.f98132a) * 31;
        B b11 = this.f98133b;
        return iM1535a + (b11 != null ? b11.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LongObjectPair(first=" + this.f98132a + ", second=" + this.f98133b + ")";
    }

    public C25654db(long j11, B b11) {
        this.f98132a = j11;
        this.f98133b = b11;
    }
}
