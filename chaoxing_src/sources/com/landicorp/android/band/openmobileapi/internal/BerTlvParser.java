package com.landicorp.android.band.openmobileapi.internal;

import com.alibaba.android.arouter.utils.C3734b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class BerTlvParser extends TlvParser {
    @Override // com.landicorp.android.band.openmobileapi.internal.TlvParser
    public int getLengthValue(byte[] bArr) {
        byte[] bArr2;
        int i11 = 1;
        if (bArr.length == 1) {
            bArr2 = new byte[1];
            i11 = 0;
        } else {
            bArr2 = new byte[bArr.length - 1];
        }
        System.arraycopy(bArr, i11, bArr2, 0, bArr2.length);
        return ByteArrayConverter.byteArrayToInt(bArr2);
    }

    @Override // com.landicorp.android.band.openmobileapi.internal.TlvParser
    public byte[] getLengthBytes(byte[] bArr, int i11) throws IllegalArgumentException {
        byte[] bArr2;
        byte b11 = bArr[i11];
        if ((b11 & 255) < 128) {
            bArr2 = new byte[1];
        } else if ((b11 & 255) == 129) {
            bArr2 = new byte[2];
        } else if ((b11 & 255) == 130) {
            bArr2 = new byte[3];
        } else if ((b11 & 255) == 131) {
            bArr2 = new byte[4];
        } else {
            if ((b11 & 255) != 132) {
                throw new IllegalArgumentException("Invalid length field at position " + i11 + C3734b.f7400h);
            }
            bArr2 = new byte[5];
        }
        System.arraycopy(bArr, i11, bArr2, 0, bArr2.length);
        return bArr2;
    }

    @Override // com.landicorp.android.band.openmobileapi.internal.TlvParser
    public byte[] getTagBytes(byte[] bArr, int i11) throws IllegalArgumentException {
        byte[] bArr2;
        if ((bArr[i11] & 31) != 31) {
            bArr2 = new byte[1];
        } else {
            byte b11 = bArr[i11 + 1];
            if ((b11 >= 0 && b11 <= 30) || (b11 & 255) == 128) {
                throw new IllegalArgumentException("Invalid \"tag\" field at position " + i11 + C3734b.f7400h);
            }
            if ((b11 & 128) == 0) {
                bArr2 = new byte[2];
            } else {
                if ((b11 & 128) != 128 || (bArr[i11 + 2] & 128) != 0) {
                    throw new IllegalArgumentException("Invalid \"tag\" field at position " + i11 + C3734b.f7400h);
                }
                bArr2 = new byte[3];
            }
        }
        System.arraycopy(bArr, i11, bArr2, 0, bArr2.length);
        return bArr2;
    }
}
