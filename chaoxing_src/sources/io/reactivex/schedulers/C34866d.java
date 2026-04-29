package io.reactivex.schedulers;

import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.TimeUnit;
import p40.InterfaceC38909e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.schedulers.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34866d<T> {

    /* renamed from: a */
    public final T f132179a;

    /* renamed from: b */
    public final long f132180b;

    /* renamed from: c */
    public final TimeUnit f132181c;

    /* renamed from: a */
    public long m138680a() {
        return this.f132180b;
    }

    /* renamed from: b */
    public long m138681b(@InterfaceC38909e TimeUnit timeUnit) {
        return timeUnit.convert(this.f132180b, this.f132181c);
    }

    @InterfaceC38909e
    /* renamed from: c */
    public TimeUnit m138682c() {
        return this.f132181c;
    }

    @InterfaceC38909e
    /* renamed from: d */
    public T m138683d() {
        return this.f132179a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C34866d) {
            C34866d c34866d = (C34866d) obj;
            if (C34394a.m138166c(this.f132179a, c34866d.f132179a) && this.f132180b == c34866d.f132180b && C34394a.m138166c(this.f132181c, c34866d.f132181c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        T t11 = this.f132179a;
        int iHashCode = t11 != null ? t11.hashCode() : 0;
        long j11 = this.f132180b;
        return (((iHashCode * 31) + ((int) (j11 ^ (j11 >>> 31)))) * 31) + this.f132181c.hashCode();
    }

    public String toString() {
        return "Timed[time=" + this.f132180b + ", unit=" + this.f132181c + ", value=" + this.f132179a + "]";
    }

    public C34866d(@InterfaceC38909e T t11, long j11, @InterfaceC38909e TimeUnit timeUnit) {
        this.f132179a = t11;
        this.f132180b = j11;
        this.f132181c = (TimeUnit) C34394a.m138170g(timeUnit, "unit is null");
    }
}
