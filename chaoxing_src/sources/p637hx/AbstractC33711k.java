package p637hx;

import com.google.zxing.NotFoundException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hx.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC33711k {

    /* renamed from: a */
    public static AbstractC33711k f129042a = new C33705e();

    /* renamed from: c */
    public abstract C33702b mo136504c(C33702b c33702b, int i11, int i12, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25, float f26, float f27) throws NotFoundException;

    /* renamed from: d */
    public abstract C33702b mo136505d(C33702b c33702b, int i11, int i12, C33714n c33714n) throws NotFoundException;

    /* renamed from: b */
    public static AbstractC33711k m136531b() {
        return f129042a;
    }

    /* renamed from: e */
    public static void m136532e(AbstractC33711k abstractC33711k) {
        f129042a = abstractC33711k;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m136530a(C33702b c33702b, float[] fArr) throws NotFoundException {
        int iM136474o = c33702b.m136474o();
        int iM136470k = c33702b.m136470k();
        int length = fArr.length - 1;
        boolean z11 = true;
        for (int i11 = 0; i11 < length && z11; i11 += 2) {
            int i12 = (int) fArr[i11];
            int i13 = i11 + 1;
            int i14 = (int) fArr[i13];
            if (i12 >= -1 && i12 <= iM136474o && i14 >= -1 && i14 <= iM136470k) {
                if (i12 == -1) {
                    fArr[i11] = 0.0f;
                } else if (i12 == iM136474o) {
                    fArr[i11] = iM136474o - 1;
                } else {
                    z11 = false;
                    if (i14 != -1) {
                        fArr[i13] = 0.0f;
                    } else if (i14 == iM136470k) {
                        fArr[i13] = iM136470k - 1;
                    }
                    z11 = true;
                }
                z11 = true;
                if (i14 != -1) {
                }
                z11 = true;
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        boolean z12 = true;
        for (int length2 = fArr.length - 2; length2 >= 0 && z12; length2 -= 2) {
            int i15 = (int) fArr[length2];
            int i16 = length2 + 1;
            int i17 = (int) fArr[i16];
            if (i15 >= -1 && i15 <= iM136474o && i17 >= -1 && i17 <= iM136470k) {
                if (i15 == -1) {
                    fArr[length2] = 0.0f;
                } else if (i15 == iM136474o) {
                    fArr[length2] = iM136474o - 1;
                } else {
                    z12 = false;
                    if (i17 != -1) {
                        fArr[i16] = 0.0f;
                    } else if (i17 == iM136470k) {
                        fArr[i16] = iM136470k - 1;
                    }
                    z12 = true;
                }
                z12 = true;
                if (i17 != -1) {
                }
                z12 = true;
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }
}
