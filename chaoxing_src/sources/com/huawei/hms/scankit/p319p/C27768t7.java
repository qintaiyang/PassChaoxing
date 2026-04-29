package com.huawei.hms.scankit.p319p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.t7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27768t7 extends AbstractC27750r7 {
    @Override // com.huawei.hms.scankit.p319p.AbstractC27649h5, com.huawei.hms.scankit.p319p.InterfaceC27692l8
    /* renamed from: a */
    public C27751s mo111183a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map<EnumC27772u2, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.UPC_E) {
            return super.mo111183a(str, barcodeFormat, i11, i12, map);
        }
        throw new IllegalArgumentException("Can only encode UPC_E, but got " + barcodeFormat);
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27649h5
    /* renamed from: a */
    public boolean[] mo111411a(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + AbstractC27741q7.m111901b(C27759s7.m112055b(str));
            } catch (C27573a e11) {
                throw new IllegalArgumentException(e11);
            }
        } else if (length == 8) {
            try {
                if (!AbstractC27741q7.m111897a((CharSequence) str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (C27573a unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        } else {
            throw new IllegalArgumentException("Requested contents should be 8 digits long, but got " + length);
        }
        int iDigit = Character.digit(str.charAt(0), 10);
        if (iDigit != 0 && iDigit != 1) {
            throw new IllegalArgumentException("Number system must be 0 or 1");
        }
        int i11 = C27759s7.f104713j[iDigit][Character.digit(str.charAt(7), 10)];
        boolean[] zArr = new boolean[51];
        int iM111408a = AbstractC27649h5.m111408a(zArr, 0, AbstractC27741q7.f104617c, true);
        for (int i12 = 1; i12 <= 6; i12++) {
            int iDigit2 = Character.digit(str.charAt(i12), 10);
            if (((i11 >> (6 - i12)) & 1) == 1) {
                iDigit2 += 10;
            }
            iM111408a += AbstractC27649h5.m111408a(zArr, iM111408a, AbstractC27741q7.f104621g[iDigit2], false);
        }
        AbstractC27649h5.m111408a(zArr, iM111408a, AbstractC27741q7.f104619e, false);
        return zArr;
    }
}
