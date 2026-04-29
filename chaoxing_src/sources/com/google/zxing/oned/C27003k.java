package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import java.util.Collection;
import java.util.Collections;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27003k extends AbstractC27035y {

    /* renamed from: b */
    public static final int f101716b = 67;

    @Override // com.google.zxing.oned.AbstractC27010r
    /* renamed from: h */
    public Collection<BarcodeFormat> mo108636h() {
        return Collections.singleton(BarcodeFormat.EAN_8);
    }

    @Override // com.google.zxing.oned.AbstractC27010r
    /* renamed from: e */
    public boolean[] mo108634e(String str) {
        int length = str.length();
        if (length != 7) {
            if (length == 8) {
                try {
                    if (!AbstractC27034x.m108756i(str)) {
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
                str = str + AbstractC27034x.m108761r(str);
            } catch (FormatException e11) {
                throw new IllegalArgumentException(e11);
            }
        }
        AbstractC27010r.m108686d(str);
        boolean[] zArr = new boolean[67];
        int iM108685c = AbstractC27010r.m108685c(zArr, 0, AbstractC27034x.f101790f, true);
        for (int i11 = 0; i11 <= 3; i11++) {
            iM108685c += AbstractC27010r.m108685c(zArr, iM108685c, AbstractC27034x.f101793i[Character.digit(str.charAt(i11), 10)], false);
        }
        int iM108685c2 = iM108685c + AbstractC27010r.m108685c(zArr, iM108685c, AbstractC27034x.f101791g, false);
        for (int i12 = 4; i12 <= 7; i12++) {
            iM108685c2 += AbstractC27010r.m108685c(zArr, iM108685c2, AbstractC27034x.f101793i[Character.digit(str.charAt(i12), 10)], true);
        }
        AbstractC27010r.m108685c(zArr, iM108685c2, AbstractC27034x.f101790f, true);
        return zArr;
    }
}
