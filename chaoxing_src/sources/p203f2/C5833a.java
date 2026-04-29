package p203f2;

import com.alibaba.fastjson2.InterfaceC3351j;
import p179d1.C5683n;
import p179d1.InterfaceC5687r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5833a {

    /* renamed from: a */
    public static final int f18321a = 128;

    /* renamed from: b */
    public static final int f18322b = 64;

    /* renamed from: c */
    public static final int f18323c = 24;

    /* renamed from: d */
    public static final int f18324d = 8;

    /* renamed from: e */
    public static final int f18325e = 16;

    /* renamed from: f */
    public static final int f18326f = 4;

    /* renamed from: g */
    public static final int f18327g = -128;

    /* renamed from: h */
    public static final char f18328h = '=';

    /* renamed from: i */
    public static final byte[] f18329i = new byte[128];

    /* renamed from: j */
    public static final char[] f18330j = new char[64];

    /* renamed from: a */
    public static int m19663a(char[] cArr) {
        if (cArr == null) {
            return 0;
        }
        int length = cArr.length;
        int i9 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            if (!m19668f(cArr[i10])) {
                cArr[i9] = cArr[i10];
                i9++;
            }
        }
        return i9;
    }

    /* renamed from: d */
    public static byte[] m19666d(String str) {
        if (str == null) {
            return null;
        }
        char[] charArray = str.toCharArray();
        int iM19663a = m19663a(charArray);
        if (iM19663a % 4 != 0) {
            return null;
        }
        int i9 = iM19663a / 4;
        if (i9 == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i9 * 3];
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < i9 - 1) {
            int i13 = i11 + 1;
            char c10 = charArray[i11];
            if (m19665c(c10)) {
                int i14 = i11 + 2;
                char c11 = charArray[i13];
                if (m19665c(c11)) {
                    int i15 = i11 + 3;
                    char c12 = charArray[i14];
                    if (m19665c(c12)) {
                        i11 += 4;
                        char c13 = charArray[i15];
                        if (m19665c(c13)) {
                            byte[] bArr2 = f18329i;
                            byte b2 = bArr2[c10];
                            byte b10 = bArr2[c11];
                            byte b11 = bArr2[c12];
                            byte b12 = bArr2[c13];
                            bArr[i12] = (byte) ((b2 << 2) | (b10 >> 4));
                            int i16 = i12 + 2;
                            bArr[i12 + 1] = (byte) (((b10 & 15) << 4) | ((b11 >> 2) & 15));
                            i12 += 3;
                            bArr[i16] = (byte) ((b11 << 6) | b12);
                            i10++;
                        }
                    }
                }
            }
            return null;
        }
        int i17 = i11 + 1;
        char c14 = charArray[i11];
        if (!m19665c(c14)) {
            return null;
        }
        int i18 = i11 + 2;
        char c15 = charArray[i17];
        if (!m19665c(c15)) {
            return null;
        }
        byte[] bArr3 = f18329i;
        byte b13 = bArr3[c14];
        byte b14 = bArr3[c15];
        char c16 = charArray[i18];
        char c17 = charArray[i11 + 3];
        if (m19665c(c16) && m19665c(c17)) {
            byte b15 = bArr3[c16];
            byte b16 = bArr3[c17];
            bArr[i12] = (byte) ((b13 << 2) | (b14 >> 4));
            bArr[i12 + 1] = (byte) (((b14 & 15) << 4) | ((b15 >> 2) & 15));
            bArr[i12 + 2] = (byte) (b16 | (b15 << 6));
            return bArr;
        }
        if (m19667e(c16) && m19667e(c17)) {
            if ((b14 & 15) != 0) {
                return null;
            }
            int i19 = i10 * 3;
            byte[] bArr4 = new byte[i19 + 1];
            System.arraycopy(bArr, 0, bArr4, 0, i19);
            bArr4[i12] = (byte) ((b13 << 2) | (b14 >> 4));
            return bArr4;
        }
        if (m19667e(c16) || !m19667e(c17)) {
            return null;
        }
        byte b17 = bArr3[c16];
        if ((b17 & 3) != 0) {
            return null;
        }
        int i20 = i10 * 3;
        byte[] bArr5 = new byte[i20 + 2];
        System.arraycopy(bArr, 0, bArr5, 0, i20);
        bArr5[i12] = (byte) ((b13 << 2) | (b14 >> 4));
        bArr5[i12 + 1] = (byte) (((b17 >> 2) & 15) | ((b14 & 15) << 4));
        return bArr5;
    }

    static {
        int i9 = 0;
        for (int i10 = 0; i10 < 128; i10++) {
            f18329i[i10] = -1;
        }
        for (int i11 = 90; i11 >= 65; i11--) {
            f18329i[i11] = (byte) (i11 - 65);
        }
        for (int i12 = 122; i12 >= 97; i12--) {
            f18329i[i12] = (byte) (i12 - 71);
        }
        for (int i13 = 57; i13 >= 48; i13--) {
            f18329i[i13] = (byte) (i13 + 4);
        }
        byte[] bArr = f18329i;
        bArr[43] = 62;
        bArr[47] = InterfaceC3351j.a.f6103f0;
        for (int i14 = 0; i14 <= 25; i14++) {
            f18330j[i14] = (char) (i14 + 65);
        }
        int i15 = 26;
        int i16 = 0;
        while (i15 <= 51) {
            f18330j[i15] = (char) (i16 + 97);
            i15++;
            i16++;
        }
        int i17 = 52;
        while (i17 <= 61) {
            f18330j[i17] = (char) (i9 + 48);
            i17++;
            i9++;
        }
        char[] cArr = f18330j;
        cArr[62] = '+';
        cArr[63] = '/';
    }

    /* renamed from: b */
    public static String m19664b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length * 8;
        if (length == 0) {
            return "";
        }
        int i9 = length % 24;
        int i10 = length / 24;
        char[] cArr = new char[(i9 != 0 ? i10 + 1 : i10) * 4];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < i10; i13++) {
            byte b2 = bArr[i11];
            int i14 = i11 + 2;
            byte b10 = bArr[i11 + 1];
            i11 += 3;
            byte b11 = bArr[i14];
            byte b12 = (byte) (b10 & 15);
            byte b13 = (byte) (b2 & 3);
            int i15 = b2 & Byte.MIN_VALUE;
            int i16 = b2 >> 2;
            if (i15 != 0) {
                i16 ^= InterfaceC5687r.f17574p1;
            }
            byte b14 = (byte) i16;
            int i17 = b10 & Byte.MIN_VALUE;
            int i18 = b10 >> 4;
            if (i17 != 0) {
                i18 ^= 240;
            }
            byte b15 = (byte) i18;
            byte b16 = (byte) ((b11 & Byte.MIN_VALUE) == 0 ? b11 >> 6 : (b11 >> 6) ^ C5683n.f17411o);
            char[] cArr2 = f18330j;
            cArr[i12] = cArr2[b14];
            cArr[i12 + 1] = cArr2[b15 | (b13 << 4)];
            int i19 = i12 + 3;
            cArr[i12 + 2] = cArr2[(b12 << 2) | b16];
            i12 += 4;
            cArr[i19] = cArr2[b11 & InterfaceC3351j.a.f6103f0];
        }
        if (i9 == 8) {
            byte b17 = bArr[i11];
            byte b18 = (byte) (b17 & 3);
            int i20 = b17 & Byte.MIN_VALUE;
            int i21 = b17 >> 2;
            if (i20 != 0) {
                i21 ^= InterfaceC5687r.f17574p1;
            }
            byte b19 = (byte) i21;
            char[] cArr3 = f18330j;
            cArr[i12] = cArr3[b19];
            cArr[i12 + 1] = cArr3[b18 << 4];
            cArr[i12 + 2] = f18328h;
            cArr[i12 + 3] = f18328h;
        } else if (i9 == 16) {
            byte b20 = bArr[i11];
            byte b21 = bArr[i11 + 1];
            byte b22 = (byte) (b21 & 15);
            byte b23 = (byte) (b20 & 3);
            int i22 = b20 & Byte.MIN_VALUE;
            int i23 = b20 >> 2;
            if (i22 != 0) {
                i23 ^= InterfaceC5687r.f17574p1;
            }
            byte b24 = (byte) i23;
            int i24 = b21 & Byte.MIN_VALUE;
            int i25 = b21 >> 4;
            if (i24 != 0) {
                i25 ^= 240;
            }
            byte b25 = (byte) i25;
            char[] cArr4 = f18330j;
            cArr[i12] = cArr4[b24];
            cArr[i12 + 1] = cArr4[b25 | (b23 << 4)];
            cArr[i12 + 2] = cArr4[b22 << 2];
            cArr[i12 + 3] = f18328h;
        }
        return new String(cArr);
    }

    /* renamed from: c */
    public static boolean m19665c(char c10) {
        return c10 < 128 && f18329i[c10] != -1;
    }

    /* renamed from: e */
    public static boolean m19667e(char c10) {
        return c10 == '=';
    }

    /* renamed from: f */
    public static boolean m19668f(char c10) {
        return c10 == ' ' || c10 == '\r' || c10 == '\n' || c10 == '\t';
    }
}
