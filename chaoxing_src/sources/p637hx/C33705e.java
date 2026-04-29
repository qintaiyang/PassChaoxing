package p637hx;

import com.google.zxing.NotFoundException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hx.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33705e extends AbstractC33711k {
    @Override // p637hx.AbstractC33711k
    /* renamed from: d */
    public C33702b mo136505d(C33702b c33702b, int i11, int i12, C33714n c33714n) throws NotFoundException {
        if (i11 <= 0 || i12 <= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        C33702b c33702b2 = new C33702b(i11, i12);
        int i13 = i11 * 2;
        float[] fArr = new float[i13];
        for (int i14 = 0; i14 < i12; i14++) {
            float f11 = i14 + 0.5f;
            for (int i15 = 0; i15 < i13; i15 += 2) {
                fArr[i15] = (i15 / 2) + 0.5f;
                fArr[i15 + 1] = f11;
            }
            c33714n.m136552f(fArr);
            AbstractC33711k.m136530a(c33702b, fArr);
            for (int i16 = 0; i16 < i13; i16 += 2) {
                try {
                    if (c33702b.m136467f((int) fArr[i16], (int) fArr[i16 + 1])) {
                        c33702b2.m136478u(i16 / 2, i14);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw NotFoundException.getNotFoundInstance();
                }
            }
        }
        return c33702b2;
    }

    @Override // p637hx.AbstractC33711k
    /* renamed from: c */
    public C33702b mo136504c(C33702b c33702b, int i11, int i12, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25, float f26, float f27) throws NotFoundException {
        return mo136505d(c33702b, i11, i12, C33714n.m136547b(f11, f12, f13, f14, f15, f16, f17, f18, f19, f21, f22, f23, f24, f25, f26, f27));
    }
}
