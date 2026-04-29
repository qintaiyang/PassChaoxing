package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27000h extends AbstractC27034x {

    /* renamed from: l */
    public static final int[] f101712l = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};

    /* renamed from: k */
    public final int[] f101713k = new int[4];

    /* renamed from: s */
    public static void m108668s(StringBuilder sb2, int i11) throws NotFoundException {
        for (int i12 = 0; i12 < 10; i12++) {
            if (i11 == f101712l[i12]) {
                sb2.insert(0, (char) (i12 + 48));
                return;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.oned.AbstractC27034x
    /* renamed from: l */
    public int mo108669l(C33701a c33701a, int[] iArr, StringBuilder sb2) throws NotFoundException {
        int[] iArr2 = this.f101713k;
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
        m108668s(sb2, i12);
        int i15 = AbstractC27034x.m108758n(c33701a, i11, true, AbstractC27034x.f101791g)[1];
        for (int i16 = 0; i16 < 6 && i15 < iM136450n; i16++) {
            sb2.append((char) (AbstractC27034x.m108757j(c33701a, iArr2, i15, AbstractC27034x.f101793i) + 48));
            for (int i17 : iArr2) {
                i15 += i17;
            }
        }
        return i15;
    }

    @Override // com.google.zxing.oned.AbstractC27034x
    /* renamed from: q */
    public BarcodeFormat mo108670q() {
        return BarcodeFormat.EAN_13;
    }
}
