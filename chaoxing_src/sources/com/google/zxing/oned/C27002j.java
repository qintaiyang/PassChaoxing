package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27002j extends AbstractC27034x {

    /* renamed from: k */
    public final int[] f101715k = new int[4];

    @Override // com.google.zxing.oned.AbstractC27034x
    /* renamed from: l */
    public int mo108669l(C33701a c33701a, int[] iArr, StringBuilder sb2) throws NotFoundException {
        int[] iArr2 = this.f101715k;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iM136450n = c33701a.m136450n();
        int i11 = iArr[1];
        for (int i12 = 0; i12 < 4 && i11 < iM136450n; i12++) {
            sb2.append((char) (AbstractC27034x.m108757j(c33701a, iArr2, i11, AbstractC27034x.f101793i) + 48));
            for (int i13 : iArr2) {
                i11 += i13;
            }
        }
        int i14 = AbstractC27034x.m108758n(c33701a, i11, true, AbstractC27034x.f101791g)[1];
        for (int i15 = 0; i15 < 4 && i14 < iM136450n; i15++) {
            sb2.append((char) (AbstractC27034x.m108757j(c33701a, iArr2, i14, AbstractC27034x.f101793i) + 48));
            for (int i16 : iArr2) {
                i14 += i16;
            }
        }
        return i14;
    }

    @Override // com.google.zxing.oned.AbstractC27034x
    /* renamed from: q */
    public BarcodeFormat mo108670q() {
        return BarcodeFormat.EAN_8;
    }
}
