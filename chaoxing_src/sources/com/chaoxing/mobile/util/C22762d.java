package com.chaoxing.mobile.util;

import p501d1.C32365n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C22762d {

    /* renamed from: a */
    public static final int f84123a = 128;

    /* renamed from: b */
    public static final int f84124b = 64;

    /* renamed from: c */
    public static final int f84125c = 24;

    /* renamed from: d */
    public static final int f84126d = 8;

    /* renamed from: e */
    public static final int f84127e = 16;

    /* renamed from: f */
    public static final int f84128f = 4;

    /* renamed from: g */
    public static final int f84129g = -128;

    /* renamed from: h */
    public static char f84130h = '=';

    /* renamed from: i */
    public static byte[] f84131i = new byte[128];

    /* renamed from: j */
    public static char[] f84132j = new char[64];

    /* renamed from: a */
    public static byte[] m91316a(String encoded) {
        if (encoded == null) {
            return null;
        }
        char[] charArray = encoded.toCharArray();
        int iM91321f = m91321f(charArray);
        if (iM91321f % 4 != 0) {
            return null;
        }
        int i11 = iM91321f / 4;
        if (i11 == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i11 * 3];
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i12 < i11 - 1) {
            int i15 = i13 + 1;
            char c11 = charArray[i13];
            if (m91318c(c11)) {
                int i16 = i13 + 2;
                char c12 = charArray[i15];
                if (m91318c(c12)) {
                    int i17 = i13 + 3;
                    char c13 = charArray[i16];
                    if (m91318c(c13)) {
                        i13 += 4;
                        char c14 = charArray[i17];
                        if (m91318c(c14)) {
                            byte[] bArr2 = f84131i;
                            byte b11 = bArr2[c11];
                            byte b12 = bArr2[c12];
                            byte b13 = bArr2[c13];
                            byte b14 = bArr2[c14];
                            bArr[i14] = (byte) ((b11 << 2) | (b12 >> 4));
                            int i18 = i14 + 2;
                            bArr[i14 + 1] = (byte) (((b12 & 15) << 4) | ((b13 >> 2) & 15));
                            i14 += 3;
                            bArr[i18] = (byte) ((b13 << 6) | b14);
                            i12++;
                        }
                    }
                }
            }
            return null;
        }
        int i19 = i13 + 1;
        char c15 = charArray[i13];
        if (!m91318c(c15)) {
            return null;
        }
        int i21 = i13 + 2;
        char c16 = charArray[i19];
        if (!m91318c(c16)) {
            return null;
        }
        byte[] bArr3 = f84131i;
        byte b15 = bArr3[c15];
        byte b16 = bArr3[c16];
        char c17 = charArray[i21];
        char c18 = charArray[i13 + 3];
        if (m91318c(c17) && m91318c(c18)) {
            byte[] bArr4 = f84131i;
            byte b17 = bArr4[c17];
            byte b18 = bArr4[c18];
            bArr[i14] = (byte) ((b15 << 2) | (b16 >> 4));
            bArr[i14 + 1] = (byte) (((b16 & 15) << 4) | ((b17 >> 2) & 15));
            bArr[i14 + 2] = (byte) (b18 | (b17 << 6));
            return bArr;
        }
        if (m91319d(c17) && m91319d(c18)) {
            if ((b16 & 15) != 0) {
                return null;
            }
            int i22 = i12 * 3;
            byte[] bArr5 = new byte[i22 + 1];
            System.arraycopy(bArr, 0, bArr5, 0, i22);
            bArr5[i14] = (byte) ((b15 << 2) | (b16 >> 4));
            return bArr5;
        }
        if (m91319d(c17) || !m91319d(c18)) {
            return null;
        }
        byte b19 = f84131i[c17];
        if ((b19 & 3) != 0) {
            return null;
        }
        int i23 = i12 * 3;
        byte[] bArr6 = new byte[i23 + 2];
        System.arraycopy(bArr, 0, bArr6, 0, i23);
        bArr6[i14] = (byte) ((b15 << 2) | (b16 >> 4));
        bArr6[i14 + 1] = (byte) (((b19 >> 2) & 15) | ((b16 & 15) << 4));
        return bArr6;
    }

    /* renamed from: f */
    public static int m91321f(char[] data) {
        if (data == null) {
            return 0;
        }
        int length = data.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (!m91320e(data[i12])) {
                data[i11] = data[i12];
                i11++;
            }
        }
        return i11;
    }

    static {
        int i11 = 0;
        for (int i12 = 0; i12 < 128; i12++) {
            f84131i[i12] = -1;
        }
        for (int i13 = 90; i13 >= 65; i13--) {
            f84131i[i13] = (byte) (i13 - 65);
        }
        for (int i14 = 122; i14 >= 97; i14--) {
            f84131i[i14] = (byte) (i14 - 71);
        }
        for (int i15 = 57; i15 >= 48; i15--) {
            f84131i[i15] = (byte) (i15 + 4);
        }
        byte[] bArr = f84131i;
        bArr[43] = 62;
        bArr[47] = 63;
        for (int i16 = 0; i16 <= 25; i16++) {
            f84132j[i16] = (char) (i16 + 65);
        }
        int i17 = 26;
        int i18 = 0;
        while (i17 <= 51) {
            f84132j[i17] = (char) (i18 + 97);
            i17++;
            i18++;
        }
        int i19 = 52;
        while (i19 <= 61) {
            f84132j[i19] = (char) (i11 + 48);
            i19++;
            i11++;
        }
        char[] cArr = f84132j;
        cArr[62] = '+';
        cArr[63] = '/';
    }

    /* renamed from: b */
    public static String m91317b(byte[] binaryData) {
        if (binaryData == null) {
            return null;
        }
        int length = binaryData.length * 8;
        if (length == 0) {
            return "";
        }
        int i11 = length % 24;
        int i12 = length / 24;
        char[] cArr = new char[(i11 != 0 ? i12 + 1 : i12) * 4];
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < i12; i15++) {
            byte b11 = binaryData[i13];
            int i16 = i13 + 2;
            byte b12 = binaryData[i13 + 1];
            i13 += 3;
            byte b13 = binaryData[i16];
            byte b14 = (byte) (b12 & 15);
            byte b15 = (byte) (b11 & 3);
            byte b16 = (byte) ((b11 & Byte.MIN_VALUE) == 0 ? b11 >> 2 : (b11 >> 2) ^ 192);
            byte b17 = (byte) ((b12 & Byte.MIN_VALUE) == 0 ? b12 >> 4 : (b12 >> 4) ^ 240);
            byte b18 = (byte) ((b13 & Byte.MIN_VALUE) == 0 ? b13 >> 6 : (b13 >> 6) ^ C32365n.f125068o);
            char[] cArr2 = f84132j;
            cArr[i14] = cArr2[b16];
            cArr[i14 + 1] = cArr2[b17 | (b15 << 4)];
            int i17 = i14 + 3;
            cArr[i14 + 2] = cArr2[(b14 << 2) | b18];
            i14 += 4;
            cArr[i17] = cArr2[b13 & 63];
        }
        if (i11 == 8) {
            byte b19 = binaryData[i13];
            byte b21 = (byte) (b19 & 3);
            byte b22 = (byte) ((b19 & Byte.MIN_VALUE) == 0 ? b19 >> 2 : (b19 >> 2) ^ 192);
            char[] cArr3 = f84132j;
            cArr[i14] = cArr3[b22];
            cArr[i14 + 1] = cArr3[b21 << 4];
            char c11 = f84130h;
            cArr[i14 + 2] = c11;
            cArr[i14 + 3] = c11;
        } else if (i11 == 16) {
            byte b23 = binaryData[i13];
            byte b24 = binaryData[i13 + 1];
            byte b25 = (byte) (b24 & 15);
            byte b26 = (byte) (b23 & 3);
            byte b27 = (byte) ((b23 & Byte.MIN_VALUE) == 0 ? b23 >> 2 : (b23 >> 2) ^ 192);
            byte b28 = (byte) ((b24 & Byte.MIN_VALUE) == 0 ? b24 >> 4 : (b24 >> 4) ^ 240);
            char[] cArr4 = f84132j;
            cArr[i14] = cArr4[b27];
            cArr[i14 + 1] = cArr4[b28 | (b26 << 4)];
            cArr[i14 + 2] = cArr4[b25 << 2];
            cArr[i14 + 3] = f84130h;
        }
        return new String(cArr);
    }

    /* renamed from: c */
    public static boolean m91318c(char octect) {
        return octect < 128 && f84131i[octect] != -1;
    }

    /* renamed from: d */
    public static boolean m91319d(char octect) {
        return octect == f84130h;
    }

    /* renamed from: e */
    public static boolean m91320e(char octect) {
        return octect == ' ' || octect == '\r' || octect == '\n' || octect == '\t';
    }
}
