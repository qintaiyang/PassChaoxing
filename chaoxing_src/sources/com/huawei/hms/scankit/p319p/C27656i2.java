package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.i2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27656i2 implements Comparable<C27656i2> {

    /* renamed from: a */
    private float f104268a;

    /* renamed from: b */
    private float f104269b;

    /* renamed from: c */
    private float f104270c;

    /* renamed from: d */
    private float f104271d;

    /* renamed from: e */
    private float f104272e;

    /* renamed from: f */
    private float f104273f;

    /* renamed from: g */
    private float f104274g;

    /* renamed from: h */
    private float f104275h;

    /* renamed from: i */
    private float f104276i;

    /* renamed from: j */
    private float f104277j;

    /* renamed from: k */
    private float f104278k;

    /* renamed from: l */
    public C27723p f104279l;

    /* renamed from: m */
    public float[] f104280m = new float[5];

    /* renamed from: n */
    public float f104281n = 0.0f;

    /* renamed from: o */
    public float f104282o = 0.0f;

    /* renamed from: p */
    public int f104283p = 0;

    /* renamed from: q */
    public int f104284q = 0;

    /* renamed from: r */
    public int f104285r = 0;

    /* renamed from: s */
    public int f104286s = 0;

    /* renamed from: t */
    public int f104287t = 0;

    /* renamed from: u */
    public int f104288u = 0;

    /* renamed from: v */
    public float f104289v = 0.0f;

    public C27656i2(boolean z11, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21) {
        this.f104268a = f11;
        this.f104269b = f12;
        this.f104270c = f13;
        this.f104271d = f14;
        this.f104272e = f15;
        this.f104273f = f16;
        this.f104278k = f21;
        if (!z11) {
            this.f104276i = f19;
            this.f104277j = f18;
        } else {
            this.f104274g = f17;
            this.f104275h = f18;
            this.f104277j = f19;
        }
    }

    /* renamed from: a */
    private float m111433a(float f11, int i11, int i12) {
        float f12 = i11;
        if (f11 <= f12) {
            f11 = f12;
        }
        float f13 = i12 - 1;
        return f11 < f13 ? f11 : f13;
    }

    /* renamed from: b */
    public void m111439b(float f11, float f12) {
        this.f104268a = 0.0f;
        this.f104269b = 0.0f;
        this.f104270c = f11;
        this.f104271d = f12;
        this.f104272e = f11 / 2.0f;
        this.f104273f = f12 / 2.0f;
        this.f104274g = f11;
        this.f104275h = f12;
        this.f104277j = 0.0f;
    }

    /* renamed from: a */
    public void m111437a(int i11, int i12, float f11, float f12) {
        float f13 = this.f104268a + f11;
        this.f104268a = f13;
        float f14 = this.f104269b + f12;
        this.f104269b = f14;
        if (f13 < 0.0f) {
            this.f104270c += f13;
        }
        if (f14 < 0.0f) {
            this.f104271d += f14;
        }
        this.f104272e += f11;
        this.f104273f += f12;
        this.f104268a = m111433a(f13, 0, i11);
        this.f104272e = m111433a(this.f104272e, 0, i11);
        this.f104269b = m111433a(this.f104269b, 0, i12);
        this.f104273f = m111433a(this.f104273f, 0, i12);
        float f15 = this.f104268a;
        float f16 = i11 - f11;
        if (this.f104270c + f15 >= f16) {
            this.f104270c = (f16 - 1.0f) - f15;
        }
        float f17 = this.f104269b;
        float f18 = i12 - f12;
        if (this.f104271d + f17 >= f18) {
            this.f104271d = (f18 - 1.0f) - f17;
        }
    }

    /* renamed from: c */
    public float m111440c() {
        return this.f104271d;
    }

    /* renamed from: d */
    public float m111441d() {
        return this.f104268a;
    }

    /* renamed from: e */
    public float m111442e() {
        return this.f104269b;
    }

    /* renamed from: f */
    public float m111443f() {
        return this.f104270c;
    }

    /* renamed from: g */
    public float m111444g() {
        return this.f104278k;
    }

    /* renamed from: h */
    public float m111445h() {
        return this.f104276i;
    }

    /* renamed from: i */
    public float m111446i() {
        return this.f104277j;
    }

    /* renamed from: j */
    public float m111447j() {
        return this.f104272e;
    }

    /* renamed from: k */
    public float m111448k() {
        return this.f104273f;
    }

    /* renamed from: l */
    public float m111449l() {
        return this.f104275h;
    }

    /* renamed from: m */
    public float m111450m() {
        return this.f104274g;
    }

    /* renamed from: n */
    public float m111451n() {
        return this.f104289v;
    }

    /* renamed from: b */
    public float m111438b() {
        return this.f104281n;
    }

    /* renamed from: a */
    public void m111436a(float f11, float f12) {
        this.f104268a += f11;
        this.f104269b += f12;
        this.f104272e += f11;
        this.f104273f += f12;
    }

    /* renamed from: a */
    public float m111434a() {
        return this.f104282o;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C27656i2 c27656i2) {
        return Float.compare((-c27656i2.m111444g()) + c27656i2.m111445h(), (-m111444g()) + m111445h());
    }
}
