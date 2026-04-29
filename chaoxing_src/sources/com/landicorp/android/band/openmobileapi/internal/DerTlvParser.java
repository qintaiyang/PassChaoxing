package com.landicorp.android.band.openmobileapi.internal;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DerTlvParser extends TlvParser {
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
        int i12 = bArr[i11];
        if ((i12 & 128) != 128) {
            bArr2 = new byte[1];
        } else {
            if ((i12 & 255) == 255) {
                throw new IllegalArgumentException(ErrorStrings.TLV_INVALID_LENGTH);
            }
            bArr2 = new byte[(i12 & 127) + 1];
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
            int i12 = i11 + 1;
            if ((bArr[i12] & Byte.MAX_VALUE) == 0) {
                throw new IllegalArgumentException(ErrorStrings.TLV_INVALID_TAG);
            }
            int i13 = 2;
            while ((bArr[i12] & 128) == 128) {
                i13++;
                i12++;
            }
            bArr2 = new byte[i13];
        }
        System.arraycopy(bArr, i11, bArr2, 0, bArr2.length);
        return bArr2;
    }
}
