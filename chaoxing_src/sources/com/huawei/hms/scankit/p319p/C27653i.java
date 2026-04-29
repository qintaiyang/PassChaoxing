package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27653i implements InterfaceC27692l8 {
    @Override // com.huawei.hms.scankit.p319p.InterfaceC27692l8
    /* renamed from: a */
    public C27751s mo111183a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map<EnumC27772u2, ?> map) throws NumberFormatException {
        String str2;
        BarcodeFormat barcodeFormat2;
        int i13;
        int i14;
        Charset charset;
        int i15;
        int i16;
        int i17;
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        if (map != null) {
            EnumC27772u2 enumC27772u2 = EnumC27772u2.CHARACTER_SET;
            if (map.containsKey(enumC27772u2)) {
                charsetForName = Charset.forName(map.get(enumC27772u2).toString());
            }
            EnumC27772u2 enumC27772u22 = EnumC27772u2.ERROR_CORRECTION;
            int i18 = map.containsKey(enumC27772u22) ? Integer.parseInt(map.get(enumC27772u22).toString()) : 33;
            EnumC27772u2 enumC27772u23 = EnumC27772u2.AZTEC_LAYERS;
            int i19 = map.containsKey(enumC27772u23) ? Integer.parseInt(map.get(enumC27772u23).toString()) : 0;
            EnumC27772u2 enumC27772u24 = EnumC27772u2.MARGIN;
            if (map.containsKey(enumC27772u24)) {
                int i21 = Integer.parseInt(map.get(enumC27772u24).toString());
                str2 = str;
                barcodeFormat2 = barcodeFormat;
                i13 = i11;
                i14 = i12;
                charset = charsetForName;
                i15 = i18;
                i16 = i19;
                i17 = i21;
                return m111422a(str2, barcodeFormat2, i13, i14, charset, i15, i16, i17);
            }
            str2 = str;
            barcodeFormat2 = barcodeFormat;
            i13 = i11;
            i14 = i12;
            charset = charsetForName;
            i15 = i18;
            i16 = i19;
        } else {
            str2 = str;
            barcodeFormat2 = barcodeFormat;
            i13 = i11;
            i14 = i12;
            charset = charsetForName;
            i15 = 33;
            i16 = 0;
        }
        i17 = 4;
        return m111422a(str2, barcodeFormat2, i13, i14, charset, i15, i16, i17);
    }

    /* renamed from: a */
    private static C27751s m111422a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Charset charset, int i13, int i14, int i15) {
        if (barcodeFormat == BarcodeFormat.AZTEC) {
            return m111421a(C27799x2.m112348a(str.getBytes(charset), i13, i14), i11, i12, i15);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got " + barcodeFormat);
    }

    /* renamed from: a */
    private static C27751s m111421a(C27623f c27623f, int i11, int i12, int i13) {
        C27751s c27751sM111308a = c27623f.m111308a();
        if (c27751sM111308a != null) {
            int iM111984e = c27751sM111308a.m111984e();
            int iM111981c = c27751sM111308a.m111981c();
            int i14 = i13 * 2;
            int i15 = iM111984e + i14;
            int i16 = i14 + iM111981c;
            int iMax = Math.max(i11, i15);
            int iMax2 = Math.max(i12, i16);
            int iMin = Math.min(iMax / i15, iMax2 / i16);
            int i17 = (iMax - (iM111984e * iMin)) / 2;
            int i18 = (iMax2 - (iM111981c * iMin)) / 2;
            C27751s c27751s = new C27751s(iMax, iMax2);
            int i19 = 0;
            while (i19 < iM111981c) {
                int i21 = i17;
                int i22 = 0;
                while (i22 < iM111984e) {
                    if (c27751sM111308a.m111980b(i22, i19)) {
                        c27751s.m111977a(i21, i18, iMin, iMin);
                    }
                    i22++;
                    i21 += iMin;
                }
                i19++;
                i18 += iMin;
            }
            return c27751s;
        }
        throw new IllegalStateException();
    }
}
