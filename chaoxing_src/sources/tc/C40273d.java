package tc;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tc.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40273d {

    /* renamed from: a */
    public float[] f146650a;

    public C40273d() {
        this.f146650a = new float[9];
    }

    /* renamed from: f */
    public void m163531f(float[] fArr) {
        int length = fArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f146650a[i11] = fArr[i11];
        }
    }

    /* renamed from: a */
    public C40273d m163526a() {
        return new C40273d(m163527b());
    }

    /* renamed from: b */
    public float[] m163527b() {
        float[] fArr = new float[9];
        System.arraycopy(this.f146650a, 0, fArr, 0, 9);
        return fArr;
    }

    /* renamed from: e */
    public void m163530e() {
        System.out.println("data--->" + this.f146650a[0] + "  " + this.f146650a[1] + "  " + this.f146650a[2]);
        System.out.println("              " + this.f146650a[3] + "  " + this.f146650a[4] + "  " + this.f146650a[5]);
        System.out.println("              " + this.f146650a[6] + "  " + this.f146650a[7] + "  " + this.f146650a[8]);
    }

    public C40273d(float[] fArr) {
        this();
        m163531f(fArr);
    }

    /* renamed from: c */
    public C40273d m163528c() {
        float[] fArrM163527b = m163526a().m163527b();
        float f11 = fArrM163527b[0];
        float f12 = fArrM163527b[4];
        fArrM163527b[0] = 1.0f / f11;
        fArrM163527b[1] = 0.0f;
        float[] fArr = this.f146650a;
        fArrM163527b[2] = (fArr[2] / f11) * (-1.0f);
        fArrM163527b[3] = 0.0f;
        fArrM163527b[4] = 1.0f / f12;
        fArrM163527b[5] = (fArr[5] / f12) * (-1.0f);
        fArrM163527b[6] = 0.0f;
        fArrM163527b[7] = 0.0f;
        fArrM163527b[8] = 1.0f;
        return new C40273d(fArrM163527b);
    }

    /* renamed from: d */
    public void m163529d(C40273d c40273d) {
        float[] fArrM163527b = m163526a().m163527b();
        float[] fArrM163527b2 = c40273d.m163526a().m163527b();
        float[] fArr = this.f146650a;
        float f11 = fArrM163527b[0] * fArrM163527b2[0];
        float f12 = fArrM163527b[1];
        float f13 = fArrM163527b2[3];
        float f14 = fArrM163527b[2];
        float f15 = fArrM163527b2[6];
        fArr[0] = f11 + (f12 * f13) + (f14 * f15);
        float f16 = fArrM163527b[0];
        float f17 = fArrM163527b2[1] * f16;
        float f18 = fArrM163527b2[4];
        float f19 = fArrM163527b2[7];
        fArr[1] = f17 + (f12 * f18) + (f14 * f19);
        float f21 = f16 * fArrM163527b2[2];
        float f22 = fArrM163527b[1];
        float f23 = fArrM163527b2[5];
        float f24 = fArrM163527b2[8];
        fArr[2] = f21 + (f22 * f23) + (f14 * f24);
        float f25 = fArrM163527b[3];
        float f26 = fArrM163527b2[0];
        float f27 = fArrM163527b[4];
        float f28 = (f25 * f26) + (f13 * f27);
        float f29 = fArrM163527b[5];
        fArr[3] = f28 + (f29 * f15);
        float f31 = fArrM163527b[3];
        float f32 = fArrM163527b2[1];
        fArr[4] = (f31 * f32) + (f27 * f18) + (f29 * f19);
        float f33 = fArrM163527b2[2];
        fArr[5] = (f31 * f33) + (fArrM163527b[4] * f23) + (f29 * f24);
        float f34 = fArrM163527b[6] * f26;
        float f35 = fArrM163527b[7];
        float f36 = f34 + (fArrM163527b2[3] * f35);
        float f37 = fArrM163527b[8];
        fArr[6] = f36 + (f15 * f37);
        float f38 = fArrM163527b[6];
        fArr[7] = (f32 * f38) + (f35 * fArrM163527b2[4]) + (f19 * f37);
        fArr[8] = (f38 * f33) + (fArrM163527b[7] * fArrM163527b2[5]) + (f37 * f24);
    }
}
