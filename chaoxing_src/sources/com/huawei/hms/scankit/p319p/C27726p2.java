package com.huawei.hms.scankit.p319p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.p2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27726p2 extends AbstractC27750r7 {
    @Override // com.huawei.hms.scankit.p319p.AbstractC27649h5, com.huawei.hms.scankit.p319p.InterfaceC27692l8
    /* renamed from: a */
    public C27751s mo111183a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map<EnumC27772u2, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.EAN_13) {
            return super.mo111183a(str, barcodeFormat, i11, i12, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_13, but got " + barcodeFormat);
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27649h5
    /* renamed from: a */
    public boolean[] mo111411a(String str) {
        int length = str.length();
        if (length == 12) {
            try {
                str = str + AbstractC27741q7.m111901b(str);
            } catch (C27573a e11) {
                throw new IllegalArgumentException(e11);
            }
        } else if (length == 13) {
            try {
                if (!AbstractC27741q7.m111897a((CharSequence) str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (C27573a unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        } else {
            throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got " + length);
        }
        int i11 = C27716o2.f104542j[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int iM111408a = AbstractC27649h5.m111408a(zArr, 0, AbstractC27741q7.f104617c, true);
        for (int i12 = 1; i12 <= 6; i12++) {
            int iDigit = Character.digit(str.charAt(i12), 10);
            if (((i11 >> (6 - i12)) & 1) == 1) {
                iDigit += 10;
            }
            iM111408a += AbstractC27649h5.m111408a(zArr, iM111408a, AbstractC27741q7.f104621g[iDigit], false);
        }
        int iM111408a2 = iM111408a + AbstractC27649h5.m111408a(zArr, iM111408a, AbstractC27741q7.f104618d, false);
        for (int i13 = 7; i13 <= 12; i13++) {
            iM111408a2 += AbstractC27649h5.m111408a(zArr, iM111408a2, AbstractC27741q7.f104620f[Character.digit(str.charAt(i13), 10)], true);
        }
        AbstractC27649h5.m111408a(zArr, iM111408a2, AbstractC27741q7.f104617c, true);
        return zArr;
    }
}
