package com.huawei.hms.scankit.p319p;

import com.google.zxing.oned.C26998f;
import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.w0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27788w0 extends AbstractC27649h5 {
    @Override // com.huawei.hms.scankit.p319p.AbstractC27649h5, com.huawei.hms.scankit.p319p.InterfaceC27692l8
    /* renamed from: a */
    public C27751s mo111183a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map<EnumC27772u2, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.CODE_93) {
            return super.mo111183a(str, barcodeFormat, i11, i12, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_93, but got " + barcodeFormat);
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27649h5
    /* renamed from: a */
    public boolean[] mo111411a(String str) {
        int length = str.length();
        if (length <= 80) {
            int[] iArr = new int[9];
            int length2 = ((str.length() + 4) * 9) + 1;
            m112196a(C27779v0.f104787d[47], iArr);
            boolean[] zArr = new boolean[length2];
            int iM112195a = m112195a(zArr, 0, iArr);
            for (int i11 = 0; i11 < length; i11++) {
                int iIndexOf = C26998f.f101706c.indexOf(str.charAt(i11));
                if (iIndexOf >= 0) {
                    m112196a(C27779v0.f104787d[iIndexOf], iArr);
                    iM112195a += m112195a(zArr, iM112195a, iArr);
                } else {
                    throw new IllegalArgumentException("Bad contents: please check contents");
                }
            }
            int iM112194a = m112194a(str, 20);
            int[] iArr2 = C27779v0.f104787d;
            m112196a(iArr2[iM112194a], iArr);
            int iM112195a2 = iM112195a + m112195a(zArr, iM112195a, iArr);
            m112196a(iArr2[m112194a(str + C26998f.f101706c.charAt(iM112194a), 15)], iArr);
            int iM112195a3 = iM112195a2 + m112195a(zArr, iM112195a2, iArr);
            m112196a(iArr2[47], iArr);
            zArr[iM112195a3 + m112195a(zArr, iM112195a3, iArr)] = true;
            return zArr;
        }
        throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length);
    }

    /* renamed from: a */
    private static void m112196a(int i11, int[] iArr) {
        for (int i12 = 0; i12 < 9; i12++) {
            int i13 = 1;
            if (((1 << (8 - i12)) & i11) == 0) {
                i13 = 0;
            }
            iArr[i12] = i13;
        }
    }

    /* renamed from: a */
    private static int m112195a(boolean[] zArr, int i11, int[] iArr) {
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = i11 + 1;
            zArr[i11] = iArr[i12] != 0;
            i12++;
            i11 = i13;
        }
        return 9;
    }

    /* renamed from: a */
    private static int m112194a(String str, int i11) {
        int iIndexOf = 0;
        int i12 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            iIndexOf += C26998f.f101706c.indexOf(str.charAt(length)) * i12;
            i12++;
            if (i12 > i11) {
                i12 = 1;
            }
        }
        return iIndexOf % 47;
    }
}
