package com.landicorp.android.band.openmobileapi.service.security;

import com.landicorp.android.band.openmobileapi.internal.Util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AccessFilterUtil {
    public static ApduFilter[] parseAccessConditions(byte[] bArr) {
        int i11 = 0;
        if (bArr.length == 0) {
            return new ApduFilter[0];
        }
        if (bArr.length % 8 != 0) {
            throw new IllegalArgumentException("Access Conditions must have a length of 8 bytes");
        }
        ApduFilter[] apduFilterArr = new ApduFilter[bArr.length / 8];
        int i12 = 0;
        while (true) {
            int i13 = i11 + 8;
            if (i13 > bArr.length) {
                return apduFilterArr;
            }
            apduFilterArr[i12] = new ApduFilter(Util.getMid(bArr, i11, 8));
            i12++;
            i11 = i13;
        }
    }
}
