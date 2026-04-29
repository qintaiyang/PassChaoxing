package com.huawei.hms.scankit.p319p;

import com.google.zxing.oned.C26996d;
import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.u0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27770u0 extends AbstractC27649h5 {
    @Override // com.huawei.hms.scankit.p319p.AbstractC27649h5, com.huawei.hms.scankit.p319p.InterfaceC27692l8
    /* renamed from: a */
    public C27751s mo111183a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map<EnumC27772u2, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.CODE_39) {
            return super.mo111183a(str, barcodeFormat, i11, i12, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_39, but got " + barcodeFormat);
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27649h5
    /* renamed from: a */
    public boolean[] mo111411a(String str) {
        int length = str.length();
        if (length <= 80) {
            int[] iArr = new int[9];
            int i11 = length + 25;
            for (int i12 = 0; i12 < length; i12++) {
                int iIndexOf = C26996d.f101699e.indexOf(str.charAt(i12));
                if (iIndexOf >= 0) {
                    m112129a(C27761t0.f104719e[iIndexOf], iArr);
                    for (int i13 = 0; i13 < 9; i13++) {
                        i11 += iArr[i13];
                    }
                } else {
                    throw new IllegalArgumentException("Bad contents: error contents");
                }
            }
            boolean[] zArr = new boolean[i11];
            m112129a(148, iArr);
            int iM111408a = AbstractC27649h5.m111408a(zArr, 0, iArr, true);
            int[] iArr2 = {1};
            int iM111408a2 = iM111408a + AbstractC27649h5.m111408a(zArr, iM111408a, iArr2, false);
            for (int i14 = 0; i14 < length; i14++) {
                m112129a(C27761t0.f104719e[C26996d.f101699e.indexOf(str.charAt(i14))], iArr);
                int iM111408a3 = iM111408a2 + AbstractC27649h5.m111408a(zArr, iM111408a2, iArr, true);
                iM111408a2 = iM111408a3 + AbstractC27649h5.m111408a(zArr, iM111408a3, iArr2, false);
            }
            m112129a(148, iArr);
            AbstractC27649h5.m111408a(zArr, iM111408a2, iArr, true);
            return zArr;
        }
        throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length);
    }

    /* renamed from: a */
    private static void m112129a(int i11, int[] iArr) {
        for (int i12 = 0; i12 < 9; i12++) {
            int i13 = 1;
            if (((1 << (8 - i12)) & i11) != 0) {
                i13 = 2;
            }
            iArr[i12] = i13;
        }
    }
}
