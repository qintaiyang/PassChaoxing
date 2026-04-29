package g90;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g90.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C33324e<T> {

    /* renamed from: a */
    public final long f127813a;

    /* renamed from: b */
    public final T f127814b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C33324e c33324e = (C33324e) obj;
        if (this.f127813a != c33324e.f127813a) {
            return false;
        }
        T t11 = this.f127814b;
        if (t11 == null) {
            if (c33324e.f127814b != null) {
                return false;
            }
        } else if (!t11.equals(c33324e.f127814b)) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public long m135096a() {
        return this.f127813a;
    }

    /* renamed from: b */
    public T m135097b() {
        return this.f127814b;
    }

    public int hashCode() {
        long j11 = this.f127813a;
        int i11 = (((int) (j11 ^ (j11 >>> 32))) + 31) * 31;
        T t11 = this.f127814b;
        return i11 + (t11 == null ? 0 : t11.hashCode());
    }

    public String toString() {
        return "TimeInterval [intervalInMilliseconds=" + this.f127813a + ", value=" + this.f127814b + "]";
    }

    public C33324e(long j11, T t11) {
        this.f127814b = t11;
        this.f127813a = j11;
    }
}
