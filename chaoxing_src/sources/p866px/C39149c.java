package p866px;

import com.google.zxing.C26985l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: px.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C39149c {

    /* renamed from: a */
    public final int f142352a;

    /* renamed from: b */
    public final int[] f142353b;

    /* renamed from: c */
    public final C26985l[] f142354c;

    /* renamed from: a */
    public C26985l[] m159441a() {
        return this.f142354c;
    }

    /* renamed from: b */
    public int[] m159442b() {
        return this.f142353b;
    }

    /* renamed from: c */
    public int m159443c() {
        return this.f142352a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C39149c) && this.f142352a == ((C39149c) obj).f142352a;
    }

    public int hashCode() {
        return this.f142352a;
    }

    public C39149c(int i11, int[] iArr, int i12, int i13, int i14) {
        this.f142352a = i11;
        this.f142353b = iArr;
        float f11 = i12;
        float f12 = i14;
        this.f142354c = new C26985l[]{new C26985l(f11, f12), new C26985l(i13, f12)};
    }
}
