package com.landicorp.android.band.utils;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ByteUtils {
    public static int bytesToInt(byte[] bArr) {
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 0, bArr2, 4 - bArr.length, bArr.length);
        return ByteBuffer.wrap(bArr2).getInt();
    }

    public static byte[] intToByteArray(int i11) {
        return ByteBuffer.allocate(4).putInt(i11).array();
    }

    public static byte[] shortToByteArray(short s11) {
        return ByteBuffer.allocate(2).putShort(s11).array();
    }

    public static short bytesToShort(byte[] bArr) {
        return ByteBuffer.wrap(bArr).getShort();
    }
}
