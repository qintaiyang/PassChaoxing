package com.toofifi.mobile.utils;

import com.squareup.moshi.InterfaceC30153g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.utils.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30688d {
    /* renamed from: a */
    public static int m124462a(byte[] bArr) {
        if (bArr.length != 4) {
            return 0;
        }
        return ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
    }

    /* renamed from: c */
    public static int m124464c(byte[] bArr, int i11, int i12) {
        if (i12 == 1) {
            return bArr[i11] & 255;
        }
        if (i12 == 2) {
            return (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8);
        }
        if (i12 != 4) {
            return 0;
        }
        return (bArr[i11] & 255) | ((bArr[i11 + 3] & 255) << 24) | ((bArr[i11 + 2] & 255) << 16) | ((bArr[i11 + 1] & 255) << 8);
    }

    /* renamed from: d */
    public static short m124465d(byte[] bArr) {
        if (bArr.length != 2) {
            return (short) 0;
        }
        return (short) (((bArr[1] & 255) << 8) | (bArr[0] & 255));
    }

    /* renamed from: e */
    public static boolean m124466e(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return false;
        }
        for (int i11 = 0; i11 < bArr.length; i11++) {
            if (bArr[i11] != bArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static int m124463b(byte[] bArr, int i11) {
        return (bArr[i11] & 255) | ((bArr[i11 + 3] & 255) << 24) | ((bArr[i11 + 2] & 255) << 16) | ((bArr[i11 + 1] & 255) << 8);
    }

    /* renamed from: f */
    public static byte[] m124467f(int i11) {
        return new byte[]{(byte) (i11 & 255), (byte) ((i11 >> 8) & 255), (byte) ((i11 >> 16) & 255), (byte) ((i11 >> 24) & 255)};
    }

    /* renamed from: g */
    public static byte[] m124468g(long j11) {
        byte[] bArr = new byte[8];
        for (int i11 = 0; i11 < 8; i11++) {
            bArr[i11] = (byte) ((j11 >> (56 - (i11 * 8))) & 255);
        }
        return bArr;
    }

    /* renamed from: h */
    public static byte[] m124469h(String str, int i11) {
        if (str == null) {
            return null;
        }
        while (str.getBytes().length < i11) {
            str = str + InterfaceC30153g.f114645I;
        }
        return str.getBytes();
    }

    /* renamed from: i */
    public static byte[] m124470i(long j11) {
        byte[] bArr = new byte[8];
        for (int i11 = 0; i11 < 8; i11++) {
            bArr[i11] = (byte) ((j11 >> (i11 * 8)) & 255);
        }
        return bArr;
    }
}
