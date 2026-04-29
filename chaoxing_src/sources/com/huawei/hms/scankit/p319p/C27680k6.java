package com.huawei.hms.scankit.p319p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.k6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27680k6 implements InterfaceC27692l8 {
    @Override // com.huawei.hms.scankit.p319p.InterfaceC27692l8
    /* renamed from: a */
    public C27751s mo111183a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map<EnumC27772u2, ?> map) throws WriterException {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (barcodeFormat != BarcodeFormat.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got " + barcodeFormat);
        }
        if (i11 < 0 || i12 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i11 + 'x' + i12);
        }
        EnumC27587b3 enumC27587b3ValueOf = EnumC27587b3.L;
        Boolean bool = Boolean.FALSE;
        if (map != null) {
            EnumC27772u2 enumC27772u2 = EnumC27772u2.ERROR_CORRECTION;
            if (map.containsKey(enumC27772u2)) {
                enumC27587b3ValueOf = EnumC27587b3.valueOf(map.get(enumC27772u2).toString());
            }
            EnumC27772u2 enumC27772u22 = EnumC27772u2.MARGIN;
            i = map.containsKey(enumC27772u22) ? Integer.parseInt(map.get(enumC27772u22).toString()) : 4;
            EnumC27772u2 enumC27772u23 = EnumC27772u2.LOGO;
            if (map.containsKey(enumC27772u23)) {
                bool = (Boolean) map.get(enumC27772u23);
            }
        }
        return m111602a(C27790w2.m112211a(str, enumC27587b3ValueOf, map), i11, i12, i, bool.booleanValue());
    }

    /* renamed from: a */
    private static C27751s m111602a(C27650h6 c27650h6, int i11, int i12, int i13, boolean z11) {
        int iMax;
        int iMax2;
        int iMin;
        C27594c0 c27594c0M111413a = c27650h6.m111413a();
        if (c27594c0M111413a != null) {
            int iM111146c = c27594c0M111413a.m111146c();
            int iM111145b = c27594c0M111413a.m111145b();
            if (z11) {
                iMax = Math.max(i11, iM111146c);
                iMax2 = Math.max(i12, iM111145b);
                int i14 = i13 * 2;
                iMin = Math.min((iMax - i14) / iM111146c, (iMax2 - i14) / iM111145b);
            } else {
                int i15 = i13 * 2;
                int i16 = iM111146c + i15;
                int i17 = i15 + iM111145b;
                iMax = Math.max(i11, i16);
                iMax2 = Math.max(i12, i17);
                iMin = Math.min(iMax / i16, iMax2 / i17);
            }
            int i18 = (iMax - (iM111146c * iMin)) / 2;
            int i19 = (iMax2 - (iM111145b * iMin)) / 2;
            C27751s c27751s = new C27751s(iMax, iMax2);
            int i21 = 0;
            while (i21 < iM111145b) {
                int i22 = i18;
                int i23 = 0;
                while (i23 < iM111146c) {
                    if (c27594c0M111413a.m111140a(i23, i21) == 1) {
                        c27751s.m111977a(i22, i19, iMin, iMin);
                    }
                    i23++;
                    i22 += iMin;
                }
                i21++;
                i19 += iMin;
            }
            return c27751s;
        }
        throw new IllegalStateException();
    }
}
