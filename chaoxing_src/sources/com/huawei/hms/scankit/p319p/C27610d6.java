package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.d6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27610d6 {

    /* renamed from: a */
    private final float f104019a;

    /* renamed from: b */
    private final float f104020b;

    /* renamed from: c */
    private final float f104021c;

    /* renamed from: d */
    private final float f104022d;

    /* renamed from: e */
    private final float f104023e;

    /* renamed from: f */
    private final float f104024f;

    /* renamed from: g */
    private final float f104025g;

    /* renamed from: h */
    private final float f104026h;

    /* renamed from: i */
    private final float f104027i;

    /* renamed from: j */
    private float f104028j;

    /* renamed from: k */
    private float f104029k;

    /* renamed from: l */
    private float f104030l;

    /* renamed from: m */
    private float f104031m;

    /* renamed from: n */
    private float f104032n;

    /* renamed from: o */
    private float f104033o;

    /* renamed from: p */
    private float f104034p;

    /* renamed from: q */
    private float f104035q;

    /* renamed from: r */
    private float f104036r;

    /* renamed from: s */
    private float f104037s = 0.0f;

    /* renamed from: t */
    private float f104038t = 0.0f;

    /* renamed from: u */
    private float f104039u = 0.0f;

    /* renamed from: v */
    private float f104040v = 0.0f;

    /* renamed from: w */
    private float f104041w = 0.0f;

    /* renamed from: a */
    public void m111239a(float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25) {
        this.f104028j = f11;
        this.f104029k = f12;
        this.f104030l = f13;
        this.f104031m = f14;
        this.f104032n = f15;
        this.f104033o = f16;
        this.f104034p = f17;
        this.f104035q = f18;
        this.f104036r = f19;
        this.f104037s = f21;
        this.f104038t = f22;
        this.f104039u = f23;
        this.f104040v = f24;
        this.f104041w = f25;
    }

    /* renamed from: b */
    public void m111241b(float[] fArr) {
        int length = fArr.length;
        for (int i11 = 0; i11 < length; i11 += 2) {
            float f11 = fArr[i11];
            int i12 = i11 + 1;
            float f12 = fArr[i12];
            float f13 = (this.f104038t * f11) + (this.f104039u * f12) + (this.f104040v * f11 * f11) + (this.f104041w * f12 * f12) + 1.0f;
            fArr[i11] = (((((this.f104028j * f11) + (this.f104029k * f12)) + ((this.f104030l * f11) * f11)) + ((this.f104031m * f12) * f12)) + this.f104032n) / f13;
            fArr[i12] = (((((this.f104033o * f11) + (this.f104034p * f12)) + ((this.f104035q * f11) * f11)) + ((this.f104036r * f12) * f12)) + this.f104037s) / f13;
        }
    }

    public C27610d6(float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19) {
        this.f104019a = f11;
        this.f104020b = f14;
        this.f104021c = f17;
        this.f104022d = f12;
        this.f104023e = f15;
        this.f104024f = f18;
        this.f104025g = f13;
        this.f104026h = f16;
        this.f104027i = f19;
        this.f104028j = f11;
        this.f104029k = f12;
        this.f104030l = f13;
        this.f104031m = f14;
        this.f104032n = f15;
        this.f104033o = f16;
        this.f104034p = f17;
        this.f104035q = f18;
        this.f104036r = f19;
    }

    /* renamed from: b */
    public static C27610d6 m111236b(float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        float f19 = ((f11 - f13) + f15) - f17;
        float f21 = ((f12 - f14) + f16) - f18;
        if (f19 == 0.0f && f21 == 0.0f) {
            return new C27610d6(f13 - f11, f15 - f13, f11, f14 - f12, f16 - f14, f12, 0.0f, 0.0f, 1.0f);
        }
        float f22 = f13 - f15;
        float f23 = f17 - f15;
        float f24 = f14 - f16;
        float f25 = f18 - f16;
        float f26 = (f22 * f25) - (f23 * f24);
        float f27 = ((f25 * f19) - (f23 * f21)) / f26;
        float f28 = ((f22 * f21) - (f19 * f24)) / f26;
        return new C27610d6((f13 - f11) + (f27 * f13), (f17 - f11) + (f28 * f17), f11, (f14 - f12) + (f27 * f14), (f18 - f12) + (f28 * f18), f12, f27, f28, 1.0f);
    }

    /* renamed from: a */
    public static C27610d6 m111235a(float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25, float f26, float f27) {
        return m111236b(f19, f21, f22, f23, f24, f25, f26, f27).m111238a(m111234a(f11, f12, f13, f14, f15, f16, f17, f18));
    }

    /* renamed from: a */
    public void m111240a(float[] fArr) {
        int length = fArr.length;
        float f11 = this.f104019a;
        float f12 = this.f104020b;
        float f13 = this.f104021c;
        float f14 = this.f104022d;
        float f15 = this.f104023e;
        float f16 = this.f104024f;
        float f17 = this.f104025g;
        float f18 = this.f104026h;
        float f19 = this.f104027i;
        for (int i11 = 0; i11 < length; i11 += 2) {
            float f21 = fArr[i11];
            int i12 = i11 + 1;
            float f22 = fArr[i12];
            float f23 = (f13 * f21) + (f16 * f22) + f19;
            fArr[i11] = (((f11 * f21) + (f14 * f22)) + f17) / f23;
            fArr[i12] = (((f21 * f12) + (f22 * f15)) + f18) / f23;
        }
    }

    /* renamed from: a */
    public static C27610d6 m111234a(float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        return m111236b(f11, f12, f13, f14, f15, f16, f17, f18).m111237a();
    }

    /* renamed from: a */
    public C27610d6 m111237a() {
        float f11 = this.f104023e;
        float f12 = this.f104027i;
        float f13 = this.f104024f;
        float f14 = this.f104026h;
        float f15 = (f11 * f12) - (f13 * f14);
        float f16 = this.f104025g;
        float f17 = this.f104022d;
        float f18 = (f13 * f16) - (f17 * f12);
        float f19 = (f17 * f14) - (f11 * f16);
        float f21 = this.f104021c;
        float f22 = this.f104020b;
        float f23 = (f21 * f14) - (f22 * f12);
        float f24 = this.f104019a;
        return new C27610d6(f15, f18, f19, f23, (f12 * f24) - (f21 * f16), (f16 * f22) - (f14 * f24), (f22 * f13) - (f21 * f11), (f21 * f17) - (f13 * f24), (f24 * f11) - (f22 * f17));
    }

    /* renamed from: a */
    public C27610d6 m111238a(C27610d6 c27610d6) {
        float f11 = this.f104019a;
        float f12 = c27610d6.f104019a;
        float f13 = this.f104022d;
        float f14 = c27610d6.f104020b;
        float f15 = this.f104025g;
        float f16 = c27610d6.f104021c;
        float f17 = (f11 * f12) + (f13 * f14) + (f15 * f16);
        float f18 = c27610d6.f104022d;
        float f19 = c27610d6.f104023e;
        float f21 = c27610d6.f104024f;
        float f22 = (f11 * f18) + (f13 * f19) + (f15 * f21);
        float f23 = c27610d6.f104025g;
        float f24 = c27610d6.f104026h;
        float f25 = c27610d6.f104027i;
        float f26 = (f11 * f23) + (f13 * f24) + (f15 * f25);
        float f27 = this.f104020b;
        float f28 = this.f104023e;
        float f29 = (f27 * f12) + (f28 * f14);
        float f31 = this.f104026h;
        float f32 = f29 + (f31 * f16);
        float f33 = (f27 * f18) + (f28 * f19) + (f31 * f21);
        float f34 = (f27 * f23) + (f28 * f24) + (f31 * f25);
        float f35 = this.f104021c;
        float f36 = f12 * f35;
        float f37 = this.f104024f;
        float f38 = f36 + (f14 * f37);
        float f39 = this.f104027i;
        return new C27610d6(f17, f22, f26, f32, f33, f34, f38 + (f16 * f39), (f35 * f18) + (f19 * f37) + (f21 * f39), (f35 * f23) + (f37 * f24) + (f39 * f25));
    }
}
