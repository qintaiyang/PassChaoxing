package p866px;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: px.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C39148b {

    /* renamed from: a */
    public final int f142350a;

    /* renamed from: b */
    public final int f142351b;

    /* renamed from: a */
    public final int m159439a() {
        return this.f142351b;
    }

    /* renamed from: b */
    public final int m159440b() {
        return this.f142350a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C39148b)) {
            return false;
        }
        C39148b c39148b = (C39148b) obj;
        return this.f142350a == c39148b.f142350a && this.f142351b == c39148b.f142351b;
    }

    public final int hashCode() {
        return this.f142350a ^ this.f142351b;
    }

    public final String toString() {
        return this.f142350a + "(" + this.f142351b + ')';
    }

    public C39148b(int i11, int i12) {
        this.f142350a = i11;
        this.f142351b = i12;
    }
}
