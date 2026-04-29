package g90;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g90.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C5933f<T> {

    /* renamed from: a */
    public final long f18583a;

    /* renamed from: b */
    public final T f18584b;

    public boolean equals(Object obj) {
        T t9;
        T t10;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C5933f)) {
            return false;
        }
        C5933f c5933f = (C5933f) obj;
        return this.f18583a == c5933f.f18583a && ((t9 = this.f18584b) == (t10 = c5933f.f18584b) || (t9 != null && t9.equals(t10)));
    }

    /* renamed from: a */
    public long m20003a() {
        return this.f18583a;
    }

    /* renamed from: b */
    public T m20004b() {
        return this.f18584b;
    }

    public int hashCode() {
        long j9 = this.f18583a;
        int i9 = (((int) (j9 ^ (j9 >>> 32))) + 31) * 31;
        T t9 = this.f18584b;
        return i9 + (t9 == null ? 0 : t9.hashCode());
    }

    public String toString() {
        return String.format("Timestamped(timestampMillis = %d, value = %s)", Long.valueOf(this.f18583a), this.f18584b.toString());
    }

    public C5933f(long j9, T t9) {
        this.f18584b = t9;
        this.f18583a = j9;
    }
}
