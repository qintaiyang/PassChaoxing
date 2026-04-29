package p1069x0;

import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41259a {

    /* renamed from: a */
    public static final char[] f149911a;

    /* renamed from: b */
    public static final int[] f149912b;

    static {
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        f149911a = charArray;
        int[] iArr = new int[256];
        f149912b = iArr;
        Arrays.fill(iArr, -1);
        int length = charArray.length;
        for (int i11 = 0; i11 < length; i11++) {
            f149912b[f149911a[i11]] = i11;
        }
        f149912b[61] = 0;
    }

    /* renamed from: a */
    public static byte[] m166955a(String str) {
        int i11;
        int length = str.length();
        if (length == 0) {
            return new byte[0];
        }
        int i12 = length - 1;
        int i13 = 0;
        while (i13 < i12 && f149912b[str.charAt(i13) & 255] < 0) {
            i13++;
        }
        while (i12 > 0 && f149912b[str.charAt(i12) & 255] < 0) {
            i12--;
        }
        int i14 = str.charAt(i12) == '=' ? str.charAt(i12 + (-1)) == '=' ? 2 : 1 : 0;
        int i15 = (i12 - i13) + 1;
        if (length > 76) {
            i11 = (str.charAt(76) == '\r' ? i15 / 78 : 0) << 1;
        } else {
            i11 = 0;
        }
        int i16 = (((i15 - i11) * 6) >> 3) - i14;
        byte[] bArr = new byte[i16];
        int i17 = (i16 / 3) * 3;
        int i18 = 0;
        int i19 = 0;
        while (i18 < i17) {
            int[] iArr = f149912b;
            int i21 = i13 + 4;
            int i22 = iArr[str.charAt(i13 + 3)] | (iArr[str.charAt(i13 + 1)] << 12) | (iArr[str.charAt(i13)] << 18) | (iArr[str.charAt(i13 + 2)] << 6);
            bArr[i18] = (byte) (i22 >> 16);
            int i23 = i18 + 2;
            bArr[i18 + 1] = (byte) (i22 >> 8);
            i18 += 3;
            bArr[i23] = (byte) i22;
            if (i11 <= 0 || (i19 = i19 + 1) != 19) {
                i13 = i21;
            } else {
                i13 += 6;
                i19 = 0;
            }
        }
        if (i18 < i16) {
            int i24 = 0;
            int i25 = 0;
            while (i13 <= i12 - i14) {
                i24 |= f149912b[str.charAt(i13)] << (18 - (i25 * 6));
                i25++;
                i13++;
            }
            int i26 = 16;
            while (i18 < i16) {
                bArr[i18] = (byte) (i24 >> i26);
                i26 -= 8;
                i18++;
            }
        }
        return bArr;
    }

    /* renamed from: b */
    public static byte[] m166956b(String str, int i11, int i12) {
        int i13;
        if (i12 == 0) {
            return new byte[0];
        }
        int i14 = (i11 + i12) - 1;
        int i15 = i11;
        while (i15 < i14 && f149912b[str.charAt(i15)] < 0) {
            i15++;
        }
        while (i14 > 0 && f149912b[str.charAt(i14)] < 0) {
            i14--;
        }
        int i16 = str.charAt(i14) == '=' ? str.charAt(i14 + (-1)) == '=' ? 2 : 1 : 0;
        int i17 = (i14 - i15) + 1;
        if (i12 > 76) {
            i13 = (str.charAt(76) == '\r' ? i17 / 78 : 0) << 1;
        } else {
            i13 = 0;
        }
        int i18 = (((i17 - i13) * 6) >> 3) - i16;
        byte[] bArr = new byte[i18];
        int i19 = (i18 / 3) * 3;
        int i21 = 0;
        int i22 = 0;
        while (i21 < i19) {
            int[] iArr = f149912b;
            int i23 = i15 + 4;
            int i24 = iArr[str.charAt(i15 + 3)] | (iArr[str.charAt(i15 + 1)] << 12) | (iArr[str.charAt(i15)] << 18) | (iArr[str.charAt(i15 + 2)] << 6);
            bArr[i21] = (byte) (i24 >> 16);
            int i25 = i21 + 2;
            bArr[i21 + 1] = (byte) (i24 >> 8);
            i21 += 3;
            bArr[i25] = (byte) i24;
            if (i13 <= 0 || (i22 = i22 + 1) != 19) {
                i15 = i23;
            } else {
                i15 += 6;
                i22 = 0;
            }
        }
        if (i21 < i18) {
            int i26 = 0;
            int i27 = 0;
            while (i15 <= i14 - i16) {
                i26 |= f149912b[str.charAt(i15)] << (18 - (i27 * 6));
                i27++;
                i15++;
            }
            int i28 = 16;
            while (i21 < i18) {
                bArr[i21] = (byte) (i26 >> i28);
                i28 -= 8;
                i21++;
            }
        }
        return bArr;
    }

    /* renamed from: c */
    public static byte[] m166957c(char[] cArr, int i11, int i12) {
        int i13;
        int i14 = 0;
        if (i12 == 0) {
            return new byte[0];
        }
        int i15 = (i11 + i12) - 1;
        int i16 = i11;
        while (i16 < i15 && f149912b[cArr[i16]] < 0) {
            i16++;
        }
        while (i15 > 0 && f149912b[cArr[i15]] < 0) {
            i15--;
        }
        int i17 = cArr[i15] == '=' ? cArr[i15 + (-1)] == '=' ? 2 : 1 : 0;
        int i18 = (i15 - i16) + 1;
        if (i12 > 76) {
            i13 = (cArr[76] == '\r' ? i18 / 78 : 0) << 1;
        } else {
            i13 = 0;
        }
        int i19 = (((i18 - i13) * 6) >> 3) - i17;
        byte[] bArr = new byte[i19];
        int i21 = (i19 / 3) * 3;
        int i22 = 0;
        loop2: while (true) {
            int i23 = 0;
            while (i22 < i21) {
                int[] iArr = f149912b;
                int i24 = i16 + 4;
                int i25 = iArr[cArr[i16 + 3]] | (iArr[cArr[i16 + 1]] << 12) | (iArr[cArr[i16]] << 18) | (iArr[cArr[i16 + 2]] << 6);
                bArr[i22] = (byte) (i25 >> 16);
                int i26 = i22 + 2;
                bArr[i22 + 1] = (byte) (i25 >> 8);
                i22 += 3;
                bArr[i26] = (byte) i25;
                if (i13 <= 0 || (i23 = i23 + 1) != 19) {
                    i16 = i24;
                }
            }
            i16 += 6;
        }
        if (i22 < i19) {
            int i27 = 0;
            while (i16 <= i15 - i17) {
                i14 |= f149912b[cArr[i16]] << (18 - (i27 * 6));
                i27++;
                i16++;
            }
            int i28 = 16;
            while (i22 < i19) {
                bArr[i22] = (byte) (i14 >> i28);
                i28 -= 8;
                i22++;
            }
        }
        return bArr;
    }
}
