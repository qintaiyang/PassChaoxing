package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.o7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27721o7 {

    /* renamed from: c */
    private static final int[] f104563c = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};

    /* renamed from: a */
    private final int[] f104564a = new int[4];

    /* renamed from: b */
    private final StringBuilder f104565b = new StringBuilder();

    /* renamed from: a */
    public C27758s6 m111801a(int i11, C27742r c27742r, int[] iArr) throws C27573a {
        StringBuilder sb2 = this.f104565b;
        sb2.setLength(0);
        float f11 = i11;
        return new C27758s6(sb2.toString(), null, new C27776u6[]{new C27776u6((iArr[0] + iArr[1]) / 2.0f, f11), new C27776u6(m111799a(c27742r, iArr, sb2), f11)}, BarcodeFormat.UPC_EAN_EXTENSION);
    }

    /* renamed from: a */
    private int m111799a(C27742r c27742r, int[] iArr, StringBuilder sb2) throws C27573a {
        int[] iArr2 = this.f104564a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iM111924e = c27742r.m111924e();
        int iM111922d = iArr[1];
        int i11 = 0;
        for (int i12 = 0; i12 < 5 && iM111922d < iM111924e; i12++) {
            int iM111895a = AbstractC27741q7.m111895a(c27742r, iArr2, iM111922d, AbstractC27741q7.f104621g);
            sb2.append((char) ((iM111895a % 10) + 48));
            for (int i13 : iArr2) {
                iM111922d += i13;
            }
            if (iM111895a >= 10) {
                i11 |= 1 << (4 - i12);
            }
            if (i12 != 4) {
                iM111922d = c27742r.m111922d(c27742r.m111919c(iM111922d));
            }
        }
        if (sb2.length() == 5) {
            if (m111800a(sb2.toString()) == m111798a(i11)) {
                return iM111922d;
            }
            throw C27573a.m110993a();
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    private static int m111800a(CharSequence charSequence) {
        int length = charSequence.length();
        int iCharAt = 0;
        for (int i11 = length - 2; i11 >= 0; i11 -= 2) {
            iCharAt += charSequence.charAt(i11) - '0';
        }
        int iCharAt2 = iCharAt * 3;
        for (int i12 = length - 1; i12 >= 0; i12 -= 2) {
            iCharAt2 += charSequence.charAt(i12) - '0';
        }
        return (iCharAt2 * 3) % 10;
    }

    /* renamed from: a */
    private static int m111798a(int i11) throws C27573a {
        for (int i12 = 0; i12 < 10; i12++) {
            if (i11 == f104563c[i12]) {
                return i12;
            }
        }
        throw C27573a.m110993a();
    }
}
