package p637hx;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hx.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33714n {

    /* renamed from: a */
    public final float f129056a;

    /* renamed from: b */
    public final float f129057b;

    /* renamed from: c */
    public final float f129058c;

    /* renamed from: d */
    public final float f129059d;

    /* renamed from: e */
    public final float f129060e;

    /* renamed from: f */
    public final float f129061f;

    /* renamed from: g */
    public final float f129062g;

    /* renamed from: h */
    public final float f129063h;

    /* renamed from: i */
    public final float f129064i;

    /* renamed from: g */
    public void m136553g(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            float f11 = fArr[i11];
            float f12 = fArr2[i11];
            float f13 = (this.f129058c * f11) + (this.f129061f * f12) + this.f129064i;
            fArr[i11] = (((this.f129056a * f11) + (this.f129059d * f12)) + this.f129062g) / f13;
            fArr2[i11] = (((this.f129057b * f11) + (this.f129060e * f12)) + this.f129063h) / f13;
        }
    }

    /* renamed from: d */
    public static C33714n m136549d(float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        float f19 = ((f11 - f13) + f15) - f17;
        float f21 = ((f12 - f14) + f16) - f18;
        if (f19 == 0.0f && f21 == 0.0f) {
            return new C33714n(f13 - f11, f15 - f13, f11, f14 - f12, f16 - f14, f12, 0.0f, 0.0f, 1.0f);
        }
        float f22 = f13 - f15;
        float f23 = f17 - f15;
        float f24 = f14 - f16;
        float f25 = f18 - f16;
        float f26 = (f22 * f25) - (f23 * f24);
        float f27 = ((f25 * f19) - (f23 * f21)) / f26;
        float f28 = ((f22 * f21) - (f19 * f24)) / f26;
        return new C33714n((f13 - f11) + (f27 * f13), (f17 - f11) + (f28 * f17), f11, (f14 - f12) + (f27 * f14), (f18 - f12) + (f28 * f18), f12, f27, f28, 1.0f);
    }

    /* renamed from: a */
    public C33714n m136550a() {
        float f11 = this.f129060e;
        float f12 = this.f129064i;
        float f13 = this.f129061f;
        float f14 = this.f129063h;
        float f15 = (f11 * f12) - (f13 * f14);
        float f16 = this.f129062g;
        float f17 = this.f129059d;
        float f18 = (f13 * f16) - (f17 * f12);
        float f19 = (f17 * f14) - (f11 * f16);
        float f21 = this.f129058c;
        float f22 = this.f129057b;
        float f23 = (f21 * f14) - (f22 * f12);
        float f24 = this.f129056a;
        return new C33714n(f15, f18, f19, f23, (f12 * f24) - (f21 * f16), (f16 * f22) - (f14 * f24), (f22 * f13) - (f21 * f11), (f21 * f17) - (f13 * f24), (f24 * f11) - (f22 * f17));
    }

    /* renamed from: e */
    public C33714n m136551e(C33714n c33714n) {
        float f11 = this.f129056a;
        float f12 = c33714n.f129056a;
        float f13 = this.f129059d;
        float f14 = c33714n.f129057b;
        float f15 = this.f129062g;
        float f16 = c33714n.f129058c;
        float f17 = (f11 * f12) + (f13 * f14) + (f15 * f16);
        float f18 = c33714n.f129059d;
        float f19 = c33714n.f129060e;
        float f21 = c33714n.f129061f;
        float f22 = (f11 * f18) + (f13 * f19) + (f15 * f21);
        float f23 = c33714n.f129062g;
        float f24 = c33714n.f129063h;
        float f25 = c33714n.f129064i;
        float f26 = (f11 * f23) + (f13 * f24) + (f15 * f25);
        float f27 = this.f129057b;
        float f28 = this.f129060e;
        float f29 = (f27 * f12) + (f28 * f14);
        float f31 = this.f129063h;
        float f32 = f29 + (f31 * f16);
        float f33 = (f27 * f18) + (f28 * f19) + (f31 * f21);
        float f34 = (f27 * f23) + (f28 * f24) + (f31 * f25);
        float f35 = this.f129058c;
        float f36 = f12 * f35;
        float f37 = this.f129061f;
        float f38 = f36 + (f14 * f37);
        float f39 = this.f129064i;
        return new C33714n(f17, f22, f26, f32, f33, f34, f38 + (f16 * f39), (f35 * f18) + (f19 * f37) + (f21 * f39), (f35 * f23) + (f37 * f24) + (f39 * f25));
    }

    /* renamed from: f */
    public void m136552f(float[] fArr) {
        float f11 = this.f129056a;
        float f12 = this.f129057b;
        float f13 = this.f129058c;
        float f14 = this.f129059d;
        float f15 = this.f129060e;
        float f16 = this.f129061f;
        float f17 = this.f129062g;
        float f18 = this.f129063h;
        float f19 = this.f129064i;
        int length = fArr.length - 1;
        for (int i11 = 0; i11 < length; i11 += 2) {
            float f21 = fArr[i11];
            int i12 = i11 + 1;
            float f22 = fArr[i12];
            float f23 = (f13 * f21) + (f16 * f22) + f19;
            fArr[i11] = (((f11 * f21) + (f14 * f22)) + f17) / f23;
            fArr[i12] = (((f21 * f12) + (f22 * f15)) + f18) / f23;
        }
    }

    public C33714n(float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19) {
        this.f129056a = f11;
        this.f129057b = f14;
        this.f129058c = f17;
        this.f129059d = f12;
        this.f129060e = f15;
        this.f129061f = f18;
        this.f129062g = f13;
        this.f129063h = f16;
        this.f129064i = f19;
    }

    /* renamed from: b */
    public static C33714n m136547b(float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25, float f26, float f27) {
        return m136549d(f19, f21, f22, f23, f24, f25, f26, f27).m136551e(m136548c(f11, f12, f13, f14, f15, f16, f17, f18));
    }

    /* renamed from: c */
    public static C33714n m136548c(float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        return m136549d(f11, f12, f13, f14, f15, f16, f17, f18).m136550a();
    }
}
