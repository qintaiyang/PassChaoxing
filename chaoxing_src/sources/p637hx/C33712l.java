package p637hx;

import com.google.zxing.AbstractC26950a;
import com.google.zxing.AbstractC26978e;
import com.google.zxing.NotFoundException;
import java.lang.reflect.Array;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hx.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33712l extends C33710j {

    /* renamed from: i */
    public static final int f129043i = 3;

    /* renamed from: j */
    public static final int f129044j = 8;

    /* renamed from: k */
    public static final int f129045k = 7;

    /* renamed from: l */
    public static final int f129046l = 40;

    /* renamed from: m */
    public static final int f129047m = 24;

    /* renamed from: h */
    public C33702b f129048h;

    /* renamed from: k */
    public static int m136535k(int i11, int i12) {
        if (i11 < 2) {
            return 2;
        }
        return Math.min(i11, i12);
    }

    /* renamed from: i */
    public static int[][] m136533i(byte[] bArr, int i11, int i12, int i13, int i14) {
        int i15 = 8;
        int i16 = i14 - 8;
        int i17 = i13 - 8;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i12, i11);
        int i18 = 0;
        while (i18 < i12) {
            int i19 = i18 << 3;
            if (i19 > i16) {
                i19 = i16;
            }
            int i21 = 0;
            while (i21 < i11) {
                int i22 = i21 << 3;
                if (i22 > i17) {
                    i22 = i17;
                }
                int i23 = (i19 * i13) + i22;
                int i24 = 255;
                int i25 = 0;
                int i26 = 0;
                int i27 = 0;
                while (i25 < i15) {
                    int i28 = i27;
                    int i29 = 0;
                    while (i29 < i15) {
                        int i31 = bArr[i23 + i29] & 255;
                        i26 += i31;
                        if (i31 < i24) {
                            i24 = i31;
                        }
                        if (i31 > i28) {
                            i28 = i31;
                        }
                        i29++;
                        i15 = 8;
                    }
                    if (i28 - i24 > 24) {
                        while (true) {
                            i25++;
                            i23 += i13;
                            if (i25 < 8) {
                                int i32 = 0;
                                for (int i33 = 8; i32 < i33; i33 = 8) {
                                    i26 += bArr[i23 + i32] & 255;
                                    i32++;
                                }
                            }
                        }
                    }
                    i25++;
                    i23 += i13;
                    i27 = i28;
                    i15 = 8;
                }
                int i34 = i26 >> 6;
                if (i27 - i24 <= 24) {
                    i34 = i24 / 2;
                    if (i18 > 0 && i21 > 0) {
                        int[] iArr2 = iArr[i18 - 1];
                        int i35 = i21 - 1;
                        int i36 = ((iArr2[i21] + (iArr[i18][i35] * 2)) + iArr2[i35]) / 4;
                        if (i24 < i36) {
                            i34 = i36;
                        }
                    }
                }
                iArr[i18][i21] = i34;
                i21++;
                i15 = 8;
            }
            i18++;
            i15 = 8;
        }
        return iArr;
    }

    /* renamed from: j */
    public static void m136534j(byte[] bArr, int i11, int i12, int i13, int i14, int[][] iArr, C33702b c33702b) {
        int i15 = i14 - 8;
        int i16 = i13 - 8;
        for (int i17 = 0; i17 < i12; i17++) {
            int i18 = i17 << 3;
            int i19 = i18 > i15 ? i15 : i18;
            int iM136535k = m136535k(i17, i12 - 3);
            for (int i21 = 0; i21 < i11; i21++) {
                int i22 = i21 << 3;
                int i23 = i22 > i16 ? i16 : i22;
                int iM136535k2 = m136535k(i21, i11 - 3);
                int i24 = 0;
                for (int i25 = -2; i25 <= 2; i25++) {
                    int[] iArr2 = iArr[iM136535k + i25];
                    i24 += iArr2[iM136535k2 - 2] + iArr2[iM136535k2 - 1] + iArr2[iM136535k2] + iArr2[iM136535k2 + 1] + iArr2[2 + iM136535k2];
                }
                m136536l(bArr, i23, i19, i24 / 25, i13, c33702b);
            }
        }
    }

    /* renamed from: l */
    public static void m136536l(byte[] bArr, int i11, int i12, int i13, int i14, C33702b c33702b) {
        int i15 = (i12 * i14) + i11;
        int i16 = 0;
        while (i16 < 8) {
            for (int i17 = 0; i17 < 8; i17++) {
                if ((bArr[i15 + i17] & 255) <= i13) {
                    c33702b.m136478u(i11 + i17, i12 + i16);
                }
            }
            i16++;
            i15 += i14;
        }
    }

    @Override // p637hx.C33710j, com.google.zxing.AbstractC26950a
    /* renamed from: a */
    public AbstractC26950a mo108382a(AbstractC26978e abstractC26978e) {
        return new C33712l(abstractC26978e);
    }

    @Override // p637hx.C33710j, com.google.zxing.AbstractC26950a
    /* renamed from: b */
    public C33702b mo108383b() throws NotFoundException {
        C33702b c33702b = this.f129048h;
        if (c33702b != null) {
            return c33702b;
        }
        AbstractC26978e abstractC26978eM108386e = m108386e();
        int iM108595e = abstractC26978eM108386e.m108595e();
        int iM108594b = abstractC26978eM108386e.m108594b();
        if (iM108595e < 40 || iM108594b < 40) {
            this.f129048h = super.mo108383b();
        } else {
            byte[] bArrMo108413c = abstractC26978eM108386e.mo108413c();
            int i11 = iM108595e >> 3;
            if ((iM108595e & 7) != 0) {
                i11++;
            }
            int i12 = i11;
            int i13 = iM108594b >> 3;
            if ((iM108594b & 7) != 0) {
                i13++;
            }
            int i14 = i13;
            int[][] iArrM136533i = m136533i(bArrMo108413c, i12, i14, iM108595e, iM108594b);
            C33702b c33702b2 = new C33702b(iM108595e, iM108594b);
            m136534j(bArrMo108413c, i12, i14, iM108595e, iM108594b, iArrM136533i, c33702b2);
            this.f129048h = c33702b2;
        }
        return this.f129048h;
    }

    public C33712l(AbstractC26978e abstractC26978e) {
        super(abstractC26978e);
    }
}
