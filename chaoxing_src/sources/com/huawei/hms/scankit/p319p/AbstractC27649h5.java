package com.huawei.hms.scankit.p319p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.h5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27649h5 implements InterfaceC27692l8 {
    /* renamed from: a */
    public int mo111410a() {
        return 10;
    }

    /* renamed from: a */
    public abstract boolean[] mo111411a(String str);

    @Override // com.huawei.hms.scankit.p319p.InterfaceC27692l8
    /* renamed from: a */
    public C27751s mo111183a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map<EnumC27772u2, ?> map) throws WriterException, NumberFormatException {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (i11 < 0 || i12 < 0) {
            throw new IllegalArgumentException("Negative size is not allowed. Input: " + i11 + 'x' + i12);
        }
        int iMo111410a = mo111410a();
        if (map != null) {
            EnumC27772u2 enumC27772u2 = EnumC27772u2.MARGIN;
            if (map.containsKey(enumC27772u2)) {
                try {
                    iMo111410a = Integer.parseInt(map.get(enumC27772u2).toString());
                } catch (NumberFormatException unused) {
                    throw new IllegalArgumentException("EncodeHintType MARGIN can not format integer");
                }
            }
        }
        return m111409a(mo111411a(str), i11, i12, iMo111410a);
    }

    /* renamed from: a */
    private static C27751s m111409a(boolean[] zArr, int i11, int i12, int i13) {
        int length = zArr.length;
        int i14 = i13 + length;
        int iMax = Math.max(i11, i14);
        int iMax2 = Math.max(1, i12);
        int i15 = iMax / i14;
        int i16 = (iMax - (length * i15)) / 2;
        C27751s c27751s = new C27751s(iMax, iMax2);
        int i17 = 0;
        while (i17 < length) {
            if (zArr[i17]) {
                c27751s.m111977a(i16, 0, i15, iMax2);
            }
            i17++;
            i16 += i15;
        }
        return c27751s;
    }

    /* renamed from: a */
    public static int m111408a(boolean[] zArr, int i11, int[] iArr, boolean z11) {
        int i12 = 0;
        for (int i13 : iArr) {
            int i14 = 0;
            while (i14 < i13) {
                zArr[i11] = z11;
                i14++;
                i11++;
            }
            i12 += i13;
            z11 = !z11;
        }
        return i12;
    }
}
