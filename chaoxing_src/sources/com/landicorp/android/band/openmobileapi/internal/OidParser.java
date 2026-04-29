package com.landicorp.android.band.openmobileapi.internal;

import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class OidParser {
    public static byte[] encodeInteger(int i11) throws IllegalArgumentException {
        if (i11 < 0) {
            throw new IllegalArgumentException();
        }
        if (i11 == 0) {
            return new byte[1];
        }
        byte[] bArr = new byte[0];
        boolean z11 = true;
        while (i11 != 0) {
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            bArr = new byte[bArr.length + 1];
            System.arraycopy(bArr2, 0, bArr, 1, length);
            byte b11 = (byte) (i11 & 127);
            if (z11) {
                z11 = false;
            } else {
                b11 = (byte) (b11 | 128);
            }
            bArr[0] = b11;
            i11 >>= 7;
        }
        return bArr;
    }

    public static byte[] encodeOid(String str) throws IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length < 3) {
            throw new IllegalArgumentException();
        }
        try {
            arrayList.add(Byte.valueOf(encondeFirstDigits(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]))));
            for (int i11 = 2; i11 < strArrSplit.length; i11++) {
                try {
                    for (byte b11 : encodeInteger(Integer.parseInt(strArrSplit[i11]))) {
                        arrayList.add(Byte.valueOf(b11));
                    }
                } catch (Exception unused) {
                    throw new IllegalArgumentException();
                }
            }
            byte[] bArr = new byte[arrayList.size()];
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                bArr[i12] = ((Byte) arrayList.get(i12)).byteValue();
            }
            return bArr;
        } catch (Exception unused2) {
            throw new IllegalArgumentException();
        }
    }

    public static byte encondeFirstDigits(int i11, int i12) throws IllegalArgumentException {
        if (i11 < 0 || i12 < 0) {
            throw new IllegalArgumentException();
        }
        return (byte) ((i11 * 40) + i12);
    }

    private OidParser() {
    }
}
