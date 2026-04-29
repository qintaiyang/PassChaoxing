package com.landicorp.android.band.utils;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ArraysUtils {
    public static byte[] mergeByteArray(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + bArr2.length);
        byteBufferAllocate.put(bArr);
        byteBufferAllocate.put(bArr2);
        return byteBufferAllocate.array();
    }
}
