package g90;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g90.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C33325f<T> {

    /* renamed from: a */
    public final long f127815a;

    /* renamed from: b */
    public final T f127816b;

    public boolean equals(Object obj) {
        T t11;
        T t12;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C33325f)) {
            return false;
        }
        C33325f c33325f = (C33325f) obj;
        return this.f127815a == c33325f.f127815a && ((t11 = this.f127816b) == (t12 = c33325f.f127816b) || (t11 != null && t11.equals(t12)));
    }

    /* renamed from: a */
    public long m135098a() {
        return this.f127815a;
    }

    /* renamed from: b */
    public T m135099b() {
        return this.f127816b;
    }

    public int hashCode() {
        long j11 = this.f127815a;
        int i11 = (((int) (j11 ^ (j11 >>> 32))) + 31) * 31;
        T t11 = this.f127816b;
        return i11 + (t11 == null ? 0 : t11.hashCode());
    }

    public String toString() {
        return String.format("Timestamped(timestampMillis = %d, value = %s)", Long.valueOf(this.f127815a), this.f127816b.toString());
    }

    public C33325f(long j11, T t11) {
        this.f127816b = t11;
        this.f127815a = j11;
    }
}
