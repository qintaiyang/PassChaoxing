package com.tencent.aai.audio.utils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CharUtils {
    public static short[] byteArray2ShortArray(byte[] bArr, int i11) {
        int i12 = 0;
        if (bArr == null || bArr.length < 2 || i11 < 2) {
            return new short[0];
        }
        int i13 = i11 / 2;
        short[] sArr = new short[i13];
        int i14 = 0;
        while (i12 < i13) {
            sArr[i12] = (short) (((short) (bArr[i14] & 255)) | ((short) ((bArr[i14 + 1] << 8) & 65280)));
            i12++;
            i14 += 2;
        }
        return sArr;
    }

    public static byte[] shortArray2ByteArray(short[] sArr) {
        int i11 = 0;
        if (sArr == null || sArr.length == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[sArr.length * 2];
        int i12 = 0;
        while (i11 < sArr.length) {
            short s11 = sArr[i11];
            bArr[i12] = (byte) (s11 & 255);
            bArr[i12 + 1] = (byte) ((s11 >> 8) & 255);
            i11++;
            i12 += 2;
        }
        return bArr;
    }
}
