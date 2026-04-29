package p232i0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i0.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6004h {

    /* renamed from: a */
    public float f18712a;

    /* renamed from: b */
    public int f18713b;

    /* renamed from: a */
    public void m20224a(float f10) {
        float f11 = this.f18712a + f10;
        this.f18712a = f11;
        int i9 = this.f18713b + 1;
        this.f18713b = i9;
        if (i9 == Integer.MAX_VALUE) {
            this.f18712a = f11 / 2.0f;
            this.f18713b = i9 / 2;
        }
    }

    /* renamed from: b */
    public float m20225b() {
        int i9 = this.f18713b;
        if (i9 == 0) {
            return 0.0f;
        }
        return this.f18712a / i9;
    }
}
