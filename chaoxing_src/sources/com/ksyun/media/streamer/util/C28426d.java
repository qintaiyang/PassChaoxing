package com.ksyun.media.streamer.util;

import com.alibaba.fastjson2.InterfaceC3877j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.util.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28426d {

    /* renamed from: a */
    private static final char[] f108105a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b */
    private static final char[] f108106b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    public static char[] m114528a(byte[] bArr) {
        return m114529a(bArr, true);
    }

    /* renamed from: b */
    public static String m114531b(byte[] bArr) {
        return m114532b(bArr, true);
    }

    /* renamed from: a */
    public static char[] m114529a(byte[] bArr, boolean z11) {
        return m114530a(bArr, z11 ? f108105a : f108106b);
    }

    /* renamed from: b */
    public static String m114532b(byte[] bArr, boolean z11) {
        return m114533b(bArr, z11 ? f108105a : f108106b);
    }

    /* renamed from: a */
    public static char[] m114530a(byte[] bArr, char[] cArr) {
        char[] cArr2 = new char[bArr.length << 1];
        int i11 = 0;
        for (byte b11 : bArr) {
            int i12 = i11 + 1;
            cArr2[i11] = cArr[(b11 & InterfaceC3877j.a.f7822b0) >>> 4];
            i11 += 2;
            cArr2[i12] = cArr[b11 & 15];
        }
        return cArr2;
    }

    /* renamed from: b */
    public static String m114533b(byte[] bArr, char[] cArr) {
        return new String(m114530a(bArr, cArr));
    }

    /* renamed from: a */
    public static byte[] m114527a(char[] cArr) {
        int length = cArr.length;
        if ((length & 1) == 0) {
            byte[] bArr = new byte[length >> 1];
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                int i13 = i11 + 1;
                int iM114526a = (m114526a(cArr[i11], i11) << 4) | m114526a(cArr[i13], i13);
                i11 += 2;
                bArr[i12] = (byte) (iM114526a & 255);
                i12++;
            }
            return bArr;
        }
        throw new RuntimeException("Odd number of characters.");
    }

    /* renamed from: a */
    public static int m114526a(char c11, int i11) {
        int iDigit = Character.digit(c11, 16);
        if (iDigit != -1) {
            return iDigit;
        }
        throw new RuntimeException("Illegal hexadecimal character " + c11 + " at index " + i11);
    }
}
