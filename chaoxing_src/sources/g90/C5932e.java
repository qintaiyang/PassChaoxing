package g90;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g90.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C5932e<T> {

    /* renamed from: a */
    public final long f18581a;

    /* renamed from: b */
    public final T f18582b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C5932e c5932e = (C5932e) obj;
        if (this.f18581a != c5932e.f18581a) {
            return false;
        }
        T t9 = this.f18582b;
        if (t9 == null) {
            if (c5932e.f18582b != null) {
                return false;
            }
        } else if (!t9.equals(c5932e.f18582b)) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public long m20001a() {
        return this.f18581a;
    }

    /* renamed from: b */
    public T m20002b() {
        return this.f18582b;
    }

    public int hashCode() {
        long j9 = this.f18581a;
        int i9 = (((int) (j9 ^ (j9 >>> 32))) + 31) * 31;
        T t9 = this.f18582b;
        return i9 + (t9 == null ? 0 : t9.hashCode());
    }

    public String toString() {
        return "TimeInterval [intervalInMilliseconds=" + this.f18581a + ", value=" + this.f18582b + "]";
    }

    public C5932e(long j9, T t9) {
        this.f18582b = t9;
        this.f18581a = j9;
    }
}
