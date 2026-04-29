package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27036z extends AbstractC27034x {

    /* renamed from: l */
    public static final int[] f101798l = {1, 1, 1, 1, 1, 1};

    /* renamed from: m */
    public static final int[][] f101799m = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};

    /* renamed from: k */
    public final int[] f101800k = new int[4];

    /* renamed from: s */
    public static String m108764s(String str) {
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

    /* renamed from: t */
    public static void m108765t(StringBuilder sb2, int i11) throws NotFoundException {
        for (int i12 = 0; i12 <= 1; i12++) {
            for (int i13 = 0; i13 < 10; i13++) {
                if (i11 == f101799m[i12][i13]) {
                    sb2.insert(0, (char) (i12 + 48));
                    sb2.append((char) (i13 + 48));
                    return;
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.oned.AbstractC27034x
    /* renamed from: k */
    public int[] mo108763k(C33701a c33701a, int i11) throws NotFoundException {
        return AbstractC27034x.m108758n(c33701a, i11, true, f101798l);
    }

    @Override // com.google.zxing.oned.AbstractC27034x
    /* renamed from: l */
    public int mo108669l(C33701a c33701a, int[] iArr, StringBuilder sb2) throws NotFoundException {
        int[] iArr2 = this.f101800k;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iM136450n = c33701a.m136450n();
        int i11 = iArr[1];
        int i12 = 0;
        for (int i13 = 0; i13 < 6 && i11 < iM136450n; i13++) {
            int iM108757j = AbstractC27034x.m108757j(c33701a, iArr2, i11, AbstractC27034x.f101794j);
            sb2.append((char) ((iM108757j % 10) + 48));
            for (int i14 : iArr2) {
                i11 += i14;
            }
            if (iM108757j >= 10) {
                i12 |= 1 << (5 - i13);
            }
        }
        m108765t(sb2, i12);
        return i11;
    }

    @Override // com.google.zxing.oned.AbstractC27034x
    /* renamed from: q */
    public BarcodeFormat mo108670q() {
        return BarcodeFormat.UPC_E;
    }

    @Override // com.google.zxing.oned.AbstractC27034x
    /* renamed from: h */
    public boolean mo108762h(String str) throws FormatException {
        return super.mo108762h(m108764s(str));
    }
}
