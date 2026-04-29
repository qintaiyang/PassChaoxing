package p641i0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i0.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33737h {

    /* renamed from: a */
    public float f129090a;

    /* renamed from: b */
    public int f129091b;

    /* renamed from: a */
    public void m136653a(float f11) {
        float f12 = this.f129090a + f11;
        this.f129090a = f12;
        int i11 = this.f129091b + 1;
        this.f129091b = i11;
        if (i11 == Integer.MAX_VALUE) {
            this.f129090a = f12 / 2.0f;
            this.f129091b = i11 / 2;
        }
    }

    /* renamed from: b */
    public float m136654b() {
        int i11 = this.f129091b;
        if (i11 == 0) {
            return 0.0f;
        }
        return this.f129090a / i11;
    }
}
