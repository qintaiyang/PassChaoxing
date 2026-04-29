package com.landicorp.android.band.openmobileapi.internal;

import com.landicorp.android.band.openmobileapi.FileViewProvider;
import com.landicorp.android.band.openmobileapi.util.ISO7816;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class DerTlvCoder {
    public static final byte[] TAG_INTEGER = {2};
    public static final byte[] TAG_OCTET_STRING = {4};
    public static final byte[] TAG_SEQUENCE = {48};

    public static byte[] encodeOctetString(byte[] bArr) throws IllegalArgumentException {
        byte[] bArrEncodeLength = encodeLength(bArr.length);
        byte[] bArr2 = TAG_OCTET_STRING;
        byte[] bArr3 = new byte[bArr2.length + bArrEncodeLength.length + bArr.length];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArrEncodeLength, 0, bArr3, bArr2.length, bArrEncodeLength.length);
        System.arraycopy(bArr, 0, bArr3, bArr2.length + bArrEncodeLength.length, bArr.length);
        return bArr3;
    }

    public static byte[] encodeSequence(byte[] bArr) throws IllegalArgumentException {
        byte[] bArrEncodeLength = encodeLength(bArr.length);
        byte[] bArr2 = TAG_SEQUENCE;
        byte[] bArr3 = new byte[bArr2.length + bArrEncodeLength.length + bArr.length];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArrEncodeLength, 0, bArr3, bArr2.length, bArrEncodeLength.length);
        System.arraycopy(bArr, 0, bArr3, bArr2.length + bArrEncodeLength.length, bArr.length);
        return bArr3;
    }

    public static byte[] encodeLength(int i11) throws IllegalArgumentException {
        if (i11 < 0) {
            throw new IllegalArgumentException(ErrorStrings.paramInvalidValue("lengthValue"));
        }
        byte[] bArrIntToByteArray = ByteArrayConverter.intToByteArray(i11);
        return i11 <= 127 ? new byte[]{(byte) (bArrIntToByteArray[3] & Byte.MAX_VALUE)} : i11 <= 255 ? new byte[]{FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, bArrIntToByteArray[3]} : i11 <= 65535 ? new byte[]{-126, bArrIntToByteArray[2], bArrIntToByteArray[3]} : i11 <= 16777215 ? new byte[]{FileViewProvider.FCP.FCPTAG_FILE_ID, bArrIntToByteArray[1], bArrIntToByteArray[2], bArrIntToByteArray[3]} : new byte[]{ISO7816.INS_GET_CHALLENGE, bArrIntToByteArray[0], bArrIntToByteArray[1], bArrIntToByteArray[2], bArrIntToByteArray[3]};
    }

    private DerTlvCoder() {
    }

    public static byte[] encodeInteger(int i11) throws IllegalArgumentException {
        byte[] bArrIntToByteArray = ByteArrayConverter.intToByteArray(i11);
        while (bArrIntToByteArray[0] == 0) {
            int length = bArrIntToByteArray.length - 1;
            byte[] bArr = new byte[length];
            System.arraycopy(bArrIntToByteArray, 1, bArr, 0, length);
            bArrIntToByteArray = new byte[length];
            System.arraycopy(bArr, 0, bArrIntToByteArray, 0, length);
        }
        byte[] bArrEncodeLength = encodeLength(bArrIntToByteArray.length);
        byte[] bArr2 = TAG_INTEGER;
        byte[] bArr3 = new byte[bArr2.length + bArrEncodeLength.length + bArrIntToByteArray.length];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArrEncodeLength, 0, bArr3, bArr2.length, bArrEncodeLength.length);
        System.arraycopy(bArrIntToByteArray, 0, bArr3, bArr2.length + bArrEncodeLength.length, bArrIntToByteArray.length);
        return bArr3;
    }
}
