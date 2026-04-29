package com.coremedia.iso;

import com.alibaba.fastjson2.InterfaceC3877j;
import java.io.ByteArrayOutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Hex {
    private static final char[] DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static String encodeHex(byte[] bArr) {
        return encodeHex(bArr, 0);
    }

    public static byte[] decodeHex(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i11 = 0;
        while (i11 < str.length()) {
            int i12 = i11 + 2;
            byteArrayOutputStream.write(Integer.parseInt(str.substring(i11, i12), 16));
            i11 = i12;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static String encodeHex(byte[] bArr, int i11) {
        int length = bArr.length;
        char[] cArr = new char[(length << 1) + (i11 > 0 ? length / i11 : 0)];
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            if (i11 > 0 && i13 % i11 == 0 && i12 > 0) {
                cArr[i12] = '-';
                i12++;
            }
            int i14 = i12 + 1;
            char[] cArr2 = DIGITS;
            byte b11 = bArr[i13];
            cArr[i12] = cArr2[(b11 & InterfaceC3877j.a.f7822b0) >>> 4];
            i12 += 2;
            cArr[i14] = cArr2[b11 & 15];
        }
        return new String(cArr);
    }
}
