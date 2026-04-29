package com.huawei.hms.scankit.p319p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.nio.charset.Charset;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.u5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27775u5 implements InterfaceC27692l8 {
    @Override // com.huawei.hms.scankit.p319p.InterfaceC27692l8
    /* renamed from: a */
    public C27751s mo111183a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map<EnumC27772u2, ?> map) throws WriterException {
        int i13;
        int i14;
        if (barcodeFormat != BarcodeFormat.PDF_417) {
            throw new IllegalArgumentException("Can only encode PDF_417, but got " + barcodeFormat);
        }
        C27689l5 c27689l5 = new C27689l5();
        if (map != null) {
            EnumC27772u2 enumC27772u2 = EnumC27772u2.PDF417_COMPACT;
            if (map.containsKey(enumC27772u2)) {
                c27689l5.m111638a(Boolean.valueOf(map.get(enumC27772u2).toString()).booleanValue());
            }
            EnumC27772u2 enumC27772u22 = EnumC27772u2.PDF417_COMPACTION;
            if (map.containsKey(enumC27772u22)) {
                c27689l5.m111635a(EnumC27806y0.valueOf(map.get(enumC27772u22).toString()));
            }
            EnumC27772u2 enumC27772u23 = EnumC27772u2.PDF417_DIMENSIONS;
            if (map.containsKey(enumC27772u23)) {
                C27696m2 c27696m2 = (C27696m2) map.get(enumC27772u23);
                c27689l5.m111639b(c27696m2.m111670a(), c27696m2.m111672c(), c27696m2.m111671b(), c27696m2.m111673d());
            }
            EnumC27772u2 enumC27772u24 = EnumC27772u2.MARGIN;
            int i15 = map.containsKey(enumC27772u24) ? Integer.parseInt(map.get(enumC27772u24).toString()) : 30;
            EnumC27772u2 enumC27772u25 = EnumC27772u2.ERROR_CORRECTION;
            int i16 = map.containsKey(enumC27772u25) ? Integer.parseInt(map.get(enumC27772u25).toString()) : 2;
            EnumC27772u2 enumC27772u26 = EnumC27772u2.CHARACTER_SET;
            if (map.containsKey(enumC27772u26)) {
                c27689l5.m111637a(Charset.forName(map.get(enumC27772u26).toString()));
            }
            i14 = i15;
            i13 = i16;
        } else {
            i13 = 2;
            i14 = 30;
        }
        return m112147a(c27689l5, str, i13, i11, i12, i14);
    }

    /* renamed from: a */
    private static C27751s m112147a(C27689l5 c27689l5, String str, int i11, int i12, int i13, int i14) throws WriterException {
        c27689l5.m111636a(str, i11);
        byte[][] bArrM111506a = c27689l5.m111634a().m111506a(1, 4);
        int length = i12 / bArrM111506a[0].length;
        int length2 = i13 / bArrM111506a.length;
        if (length >= length2) {
            length = length2;
        }
        if (length > 1) {
            return m112148a(c27689l5.m111634a().m111506a(length, length * 4), i14);
        }
        return m112148a(bArrM111506a, i14);
    }

    /* renamed from: a */
    private static C27751s m112148a(byte[][] bArr, int i11) {
        int i12 = i11 * 2;
        C27751s c27751s = new C27751s(bArr[0].length + i12, bArr.length + i12);
        c27751s.m111975a();
        int iM111981c = (c27751s.m111981c() - i11) - 1;
        int i13 = 0;
        while (i13 < bArr.length) {
            byte[] bArr2 = bArr[i13];
            for (int i14 = 0; i14 < bArr[0].length; i14++) {
                if (bArr2[i14] == 1) {
                    c27751s.m111982c(i14 + i11, iM111981c);
                }
            }
            i13++;
            iM111981c--;
        }
        return c27751s;
    }
}
