package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.s7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27759s7 extends AbstractC27741q7 {

    /* renamed from: i */
    private static final int[] f104712i = {1, 1, 1, 1, 1, 1};

    /* renamed from: j */
    public static final int[][] f104713j = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};

    /* renamed from: h */
    private final int[] f104714h = new int[4];

    /* renamed from: b */
    private int m112054b(C27742r c27742r, int[] iArr, int i11, int[][] iArr2) throws C27573a {
        AbstractC27639g5.m111371a(c27742r, i11, iArr);
        int length = iArr2.length;
        float f11 = 0.45f;
        int i12 = -1;
        for (int i13 = 0; i13 < length; i13++) {
            float fM111368a = AbstractC27639g5.m111368a(iArr, iArr2[i13], 0.7f);
            if (fM111368a < f11) {
                i12 = i13;
                f11 = fM111368a;
            }
        }
        if (i12 >= 0) {
            return i12;
        }
        throw C27573a.m110993a();
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27741q7
    /* renamed from: a */
    public boolean mo111644a(int i11, int i12, C27742r c27742r) {
        return c27742r.m111914a(i12, (i12 - i11) + i12, false, true);
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27741q7
    /* renamed from: a */
    public int mo111641a(C27742r c27742r, int[] iArr, StringBuilder sb2) throws C27573a {
        int[] iArr2 = this.f104714h;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iM111924e = c27742r.m111924e();
        int i11 = iArr[1];
        float f11 = 10000.0f;
        int i12 = 0;
        float f12 = 0.0f;
        for (int i13 = 0; i13 < 6 && i11 < iM111924e; i13++) {
            int iM112054b = m112054b(c27742r, iArr2, i11, AbstractC27741q7.f104621g);
            sb2.append((char) ((iM112054b % 10) + 48));
            int i14 = 0;
            float f13 = 0.0f;
            while (true) {
                if (i14 >= AbstractC27741q7.f104621g[iM112054b].length) {
                    break;
                }
                f13 += r4[i14];
                i14++;
            }
            float f14 = (((iArr2[0] + iArr2[1]) + iArr2[2]) + iArr2[3]) / f13;
            if (f14 > f12) {
                f12 = f14;
            }
            if (f14 < f11) {
                f11 = f14;
            }
            for (int i15 : iArr2) {
                i11 += i15;
            }
            if (iM112054b >= 10) {
                i12 |= 1 << (5 - i13);
            }
        }
        if (f12 / f11 > 2.89d) {
            throw C27573a.m110993a();
        }
        m112053a(sb2, i12);
        return i11;
    }

    /* renamed from: b */
    public static String m112055b(String str) {
        char[] cArr = new char[6];
        str.getChars(1, 7, cArr, 0);
        StringBuilder sb2 = new StringBuilder(12);
        sb2.append(str.charAt(0));
        char c11 = cArr[5];
        switch (c11) {
            case '0':
            case '1':
            case '2':
                sb2.append(cArr, 0, 2);
                sb2.append(c11);
                sb2.append("0000");
                sb2.append(cArr, 2, 3);
                break;
            case '3':
                sb2.append(cArr, 0, 3);
                sb2.append("00000");
                sb2.append(cArr, 3, 2);
                break;
            case '4':
                sb2.append(cArr, 0, 4);
                sb2.append("00000");
                sb2.append(cArr[4]);
                break;
            default:
                sb2.append(cArr, 0, 5);
                sb2.append("0000");
                sb2.append(c11);
                break;
        }
        if (str.length() >= 8) {
            sb2.append(str.charAt(7));
        }
        return sb2.toString();
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27741q7
    /* renamed from: a */
    public int[] mo111905a(C27742r c27742r, int i11) throws C27573a {
        return AbstractC27741q7.m111899a(c27742r, i11, true, f104712i);
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27741q7
    /* renamed from: a */
    public boolean mo111904a(String str) throws C27573a {
        return super.mo111904a(m112055b(str));
    }

    /* renamed from: a */
    private static void m112053a(StringBuilder sb2, int i11) throws C27573a {
        for (int i12 = 0; i12 <= 1; i12++) {
            for (int i13 = 0; i13 < 10; i13++) {
                if (i11 == f104713j[i12][i13]) {
                    sb2.insert(0, (char) (i12 + 48));
                    sb2.append((char) (i13 + 48));
                    return;
                }
            }
        }
        throw C27573a.m110993a();
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27741q7
    /* renamed from: a */
    public BarcodeFormat mo111642a() {
        return BarcodeFormat.UPC_E;
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27741q7
    /* renamed from: a */
    public boolean mo111645a(int[] iArr, int[] iArr2) throws C27573a {
        int i11 = iArr[1];
        int i12 = iArr[0];
        double d11 = (i11 - i12) / 3.0d;
        int i13 = iArr2[1];
        int i14 = iArr2[0];
        return ((double) Math.abs(((int) Math.round(((double) (i13 - i12)) / (((double) ((i13 - i14) + (i11 - i12))) / 9.0d))) + (-51))) <= 10.200000000000001d && Math.abs(1.0d - (d11 / (((double) (i13 - i14)) / 6.0d))) < 0.2d;
    }
}
