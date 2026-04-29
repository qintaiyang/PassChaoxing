package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.j4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27668j4 extends AbstractC27639g5 {

    /* renamed from: c */
    private static final int[] f104341c = {6, 8, 10, 12, 14};

    /* renamed from: d */
    private static final int[] f104342d = {1, 1, 1, 1};

    /* renamed from: e */
    private static final int[][] f104343e = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};

    /* renamed from: f */
    public static final int[][] f104344f = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* renamed from: a */
    private int f104345a = -1;

    /* renamed from: b */
    private int f104346b = -1;

    /* renamed from: b */
    private int[] m111562b(C27742r c27742r) throws C27573a {
        int iM111564c = m111564c(c27742r);
        while (true) {
            int[] iArrM111565c = m111565c(c27742r, iM111564c, f104342d);
            int i11 = iArrM111565c[1];
            int i12 = iArrM111565c[0];
            this.f104345a = (i11 - i12) / 4;
            if (m111559a(c27742r, i12)) {
                return iArrM111565c;
            }
            iM111564c = iArrM111565c[2];
        }
    }

    /* renamed from: c */
    private static int m111564c(C27742r c27742r) throws C27573a {
        int iM111924e = c27742r.m111924e();
        int iM111919c = c27742r.m111919c(0);
        if (iM111919c != iM111924e) {
            return iM111919c;
        }
        throw C27573a.m110993a();
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27639g5
    /* renamed from: a */
    public C27758s6 mo111091a(int i11, C27742r c27742r, Map<EnumC27685l1, ?> map) throws C27573a {
        boolean z11;
        int[] iArrM111562b = m111562b(c27742r);
        int[] iArrM111560a = m111560a(c27742r);
        StringBuilder sb2 = new StringBuilder(20);
        m111558a(c27742r, iArrM111562b[1], iArrM111560a[0], sb2);
        String string = sb2.toString();
        int[] iArr = f104341c;
        int length = string.length();
        int length2 = iArr.length;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i12 >= length2) {
                z11 = false;
                break;
            }
            int i14 = iArr[i12];
            if (length == i14) {
                z11 = true;
                break;
            }
            if (i14 > i13) {
                i13 = i14;
            }
            i12++;
        }
        if (!z11 && length > i13) {
            z11 = true;
        }
        if (!z11) {
            throw C27573a.m110993a();
        }
        float f11 = i11;
        return new C27758s6(string, null, new C27776u6[]{new C27776u6(iArrM111562b[0], f11), new C27776u6(iArrM111560a[1], f11)}, BarcodeFormat.ITF);
    }

    /* renamed from: c */
    private int[] m111565c(C27742r c27742r, int i11, int[] iArr) throws C27573a {
        int i12;
        int i13;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int iM111924e = c27742r.m111924e();
        char c11 = 0;
        int i14 = i11;
        int i15 = i14;
        boolean z11 = false;
        int i16 = 0;
        while (i14 < iM111924e) {
            if (c27742r.m111918b(i14) == z11) {
                if (i16 == length - 1) {
                    int[] iArr3 = (int[]) iArr2.clone();
                    Arrays.sort(iArr3);
                    int i17 = iArr3[c11];
                    double d11 = (iArr3[1] + i17) * 0.5d;
                    i13 = 1;
                    int i18 = iArr3[2];
                    int i19 = iArr3[3];
                    int i21 = i14;
                    if (((i18 + i19) * 0.5d) / d11 < 4.0d && (i19 * 1.0d) / i17 <= 3.0d) {
                        int[] iArr4 = new int[10];
                        AbstractC27639g5.m111371a(c27742r, i21, iArr4);
                        this.f104346b = -1;
                        for (int i22 = 0; i22 < 10; i22++) {
                            int i23 = iArr4[i22];
                            if (i23 > this.f104346b) {
                                this.f104346b = i23;
                            }
                        }
                        return new int[]{i15, i21, iArr2[0] + i15 + iArr2[1]};
                    }
                    i12 = i21;
                    i15 += iArr2[0] + iArr2[1];
                    int i24 = i16 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i24);
                    iArr2[i24] = 0;
                    iArr2[i16] = 0;
                    i16--;
                } else {
                    i12 = i14;
                    i13 = 1;
                    i16++;
                }
                iArr2[i16] = i13;
                z11 = !z11;
            } else if (i16 >= 0 && i16 < length) {
                iArr2[i16] = iArr2[i16] + 1;
                i12 = i14;
            } else {
                throw C27573a.m110993a();
            }
            i14 = i12 + 1;
            c11 = 0;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: b */
    private int[] m111563b(C27742r c27742r, int i11, int[] iArr) throws C27573a {
        int i12;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int iM111924e = c27742r.m111924e();
        int i13 = i11;
        int i14 = i13;
        boolean z11 = false;
        int i15 = 0;
        while (i13 < iM111924e) {
            if (c27742r.m111918b(i13) == z11) {
                if (i15 != length - 1) {
                    i12 = 1;
                    i15++;
                } else if (Math.min(iArr2[0], iArr2[1]) != 0 && Math.max(iArr2[0], iArr2[1]) != 0) {
                    float fMax = Math.max(iArr2[0], iArr2[1]) / Math.min(iArr2[0], iArr2[1]);
                    int i16 = iArr2[0];
                    int i17 = iArr2[1];
                    float f11 = (iArr2[2] * 2.0f) / (i16 + i17);
                    i12 = 1;
                    if (fMax <= 3.0f && f11 > 1.5d && f11 < 4.0f) {
                        return new int[]{i14, i13, i16 + i14 + i17};
                    }
                    i14 += i16 + i17;
                    int i18 = i15 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i18);
                    iArr2[i18] = 0;
                    iArr2[i15] = 0;
                    i15--;
                } else {
                    throw C27573a.m110993a();
                }
                iArr2[i15] = i12;
                z11 = !z11;
            } else if (i15 >= 0 && i15 < length) {
                iArr2[i15] = iArr2[i15] + 1;
            } else {
                throw C27573a.m110993a();
            }
            i13++;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    private static void m111558a(C27742r c27742r, int i11, int i12, StringBuilder sb2) throws C27573a {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i11 < i12) {
            AbstractC27639g5.m111371a(c27742r, i11, iArr);
            int i13 = -1;
            int i14 = 10000;
            for (int i15 = 0; i15 < 10; i15++) {
                int i16 = iArr[i15];
                if (i13 <= i16) {
                    i13 = i16;
                }
                if (i14 >= i16) {
                    i14 = i16;
                }
            }
            if (i13 / i14 <= 8) {
                for (int i17 = 0; i17 < 5; i17++) {
                    int i18 = i17 * 2;
                    iArr2[i17] = iArr[i18];
                    iArr3[i17] = iArr[i18 + 1];
                }
                sb2.append((char) (m111561b(iArr2) + 48));
                sb2.append((char) (m111561b(iArr3) + 48));
                for (int i19 = 0; i19 < 10; i19++) {
                    i11 += iArr[i19];
                }
            } else {
                throw C27573a.m110993a();
            }
        }
        if (i11 != i12) {
            throw C27573a.m110993a();
        }
    }

    /* renamed from: b */
    private static int m111561b(int[] iArr) throws C27573a {
        int length = f104344f.length;
        float f11 = 0.3f;
        int i11 = -1;
        for (int i12 = 0; i12 < length; i12++) {
            float fM111368a = AbstractC27639g5.m111368a(iArr, f104344f[i12], 0.75f);
            if (fM111368a < f11) {
                i11 = i12;
                f11 = fM111368a;
            } else if (Math.abs(fM111368a - f11) < 1.0E-7d) {
                i11 = -1;
            }
        }
        if (i11 >= 0) {
            return i11 % 10;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    private boolean m111559a(C27742r c27742r, int i11) {
        int i12 = this.f104345a * 10;
        int i13 = (int) (this.f104346b * 1.5d);
        if (i12 < i13) {
            i12 = i13;
        }
        for (int i14 = i11 - 1; i12 > 0 && i14 >= 0 && !c27742r.m111918b(i14); i14--) {
            i12--;
        }
        return i12 == 0;
    }

    /* renamed from: a */
    private int[] m111560a(C27742r c27742r) throws C27573a {
        try {
            c27742r.m111928h();
            int iM111564c = m111564c(c27742r);
            while (true) {
                int[] iArrM111563b = m111563b(c27742r, iM111564c, f104343e[0]);
                if (m111559a(c27742r, iArrM111563b[0])) {
                    int i11 = iArrM111563b[0];
                    iArrM111563b[0] = c27742r.m111924e() - iArrM111563b[1];
                    iArrM111563b[1] = c27742r.m111924e() - i11;
                    return iArrM111563b;
                }
                iM111564c = iArrM111563b[2];
            }
        } finally {
            c27742r.m111928h();
        }
    }
}
