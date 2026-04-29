package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.q2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27736q2 extends AbstractC27741q7 {

    /* renamed from: h */
    private final int[] f104604h = new int[4];

    @Override // com.huawei.hms.scankit.p319p.AbstractC27741q7
    /* renamed from: a */
    public boolean mo111644a(int i11, int i12, C27742r c27742r) {
        return c27742r.m111914a(i12, ((int) ((i12 - i11) * 1.5d)) + i12, false, true);
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27741q7
    /* renamed from: a */
    public int mo111641a(C27742r c27742r, int[] iArr, StringBuilder sb2) throws C27573a {
        int[] iArr2 = this.f104604h;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iM111924e = c27742r.m111924e();
        int i11 = iArr[1];
        for (int i12 = 0; i12 < 4 && i11 < iM111924e; i12++) {
            sb2.append((char) (m111876b(c27742r, iArr2, i11, AbstractC27741q7.f104620f) + 48));
            for (int i13 : iArr2) {
                i11 += i13;
            }
        }
        int i14 = AbstractC27741q7.m111899a(c27742r, i11, true, AbstractC27741q7.f104618d)[1];
        for (int i15 = 0; i15 < 4 && i14 < iM111924e; i15++) {
            sb2.append((char) (m111876b(c27742r, iArr2, i14, AbstractC27741q7.f104620f) + 48));
            for (int i16 : iArr2) {
                i14 += i16;
            }
        }
        return i14;
    }

    /* renamed from: b */
    private int m111876b(C27742r c27742r, int[] iArr, int i11, int[][] iArr2) throws C27573a {
        AbstractC27639g5.m111371a(c27742r, i11, iArr);
        int length = iArr2.length;
        float f11 = 0.43f;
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
    public BarcodeFormat mo111642a() {
        return BarcodeFormat.EAN_8;
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27741q7
    /* renamed from: a */
    public boolean mo111645a(int[] iArr, int[] iArr2) throws C27573a {
        int i11 = iArr[1];
        int i12 = iArr[0];
        double d11 = (i11 - i12) / 3.0d;
        int i13 = iArr2[1];
        int i14 = iArr2[0];
        return ((double) Math.abs(((int) Math.round(((double) (i13 - i12)) / (((double) ((i13 - i14) + (i11 - i12))) / 6.0d))) + (-67))) <= 6.7d && Math.abs(1.0d - (d11 / (((double) (i13 - i14)) / 3.0d))) < 0.2d;
    }
}
