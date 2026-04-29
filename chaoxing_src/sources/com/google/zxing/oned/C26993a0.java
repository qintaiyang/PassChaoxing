package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import java.util.Collection;
import java.util.Collections;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26993a0 extends AbstractC27035y {

    /* renamed from: b */
    public static final int f101678b = 51;

    @Override // com.google.zxing.oned.AbstractC27010r
    /* renamed from: h */
    public Collection<BarcodeFormat> mo108636h() {
        return Collections.singleton(BarcodeFormat.UPC_E);
    }

    @Override // com.google.zxing.oned.AbstractC27010r
    /* renamed from: e */
    public boolean[] mo108634e(String str) {
        int length = str.length();
        if (length != 7) {
            if (length == 8) {
                try {
                    if (!AbstractC27034x.m108756i(C27036z.m108764s(str))) {
                        throw new IllegalArgumentException("Contents do not pass checksum");
                    }
                } catch (FormatException unused) {
                    throw new IllegalArgumentException("Illegal contents");
                }
            } else {
                throw new IllegalArgumentException("Requested contents should be 7 or 8 digits long, but got " + length);
            }
        } else {
            try {
                str = str + AbstractC27034x.m108761r(C27036z.m108764s(str));
            } catch (FormatException e11) {
                throw new IllegalArgumentException(e11);
            }
        }
        AbstractC27010r.m108686d(str);
        int iDigit = Character.digit(str.charAt(0), 10);
        if (iDigit != 0 && iDigit != 1) {
            throw new IllegalArgumentException("Number system must be 0 or 1");
        }
        int i11 = C27036z.f101799m[iDigit][Character.digit(str.charAt(7), 10)];
        boolean[] zArr = new boolean[51];
        int iM108685c = AbstractC27010r.m108685c(zArr, 0, AbstractC27034x.f101790f, true);
        for (int i12 = 1; i12 <= 6; i12++) {
            int iDigit2 = Character.digit(str.charAt(i12), 10);
            if (((i11 >> (6 - i12)) & 1) == 1) {
                iDigit2 += 10;
            }
            iM108685c += AbstractC27010r.m108685c(zArr, iM108685c, AbstractC27034x.f101794j[iDigit2], false);
        }
        AbstractC27010r.m108685c(zArr, iM108685c, AbstractC27034x.f101792h, false);
        return zArr;
    }
}
