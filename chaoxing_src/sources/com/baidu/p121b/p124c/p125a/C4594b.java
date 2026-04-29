package com.baidu.p121b.p124c.p125a;

import java.lang.reflect.Array;
import java.security.InvalidKeyException;

/* renamed from: com.baidu.b.c.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4594b implements InterfaceC4593a {

    /* renamed from: b */
    private static int[] f10065b;

    /* renamed from: c */
    private static int[] f10066c;

    /* renamed from: d */
    private static final byte[] f10067d = new byte[256];

    /* renamed from: e */
    private static final byte[] f10068e = new byte[256];

    /* renamed from: f */
    private static final int[] f10069f = new int[256];

    /* renamed from: g */
    private static final int[] f10070g = new int[256];

    /* renamed from: h */
    private static final int[] f10071h = new int[256];

    /* renamed from: i */
    private static final int[] f10072i = new int[256];

    /* renamed from: j */
    private static final int[] f10073j = new int[256];

    /* renamed from: k */
    private static final int[] f10074k = new int[256];

    /* renamed from: l */
    private static final int[] f10075l = new int[256];

    /* renamed from: m */
    private static final int[] f10076m = new int[256];

    /* renamed from: n */
    private static final int[] f10077n = new int[256];

    /* renamed from: o */
    private static final int[] f10078o = new int[256];

    /* renamed from: p */
    private static final int[] f10079p = new int[256];

    /* renamed from: q */
    private static final int[] f10080q = new int[256];

    /* renamed from: r */
    private static final byte[] f10081r = new byte[30];

    /* renamed from: s */
    private boolean f10082s = false;

    /* renamed from: t */
    private boolean f10083t = false;

    /* renamed from: u */
    private Object[] f10084u = null;

    /* renamed from: v */
    private int[] f10085v = null;

    /* renamed from: w */
    private int f10086w = 0;

    /* renamed from: b */
    private static int m12473b(int i11) {
        return (i11 >> 2) + 6;
    }

    /* renamed from: a */
    public int m12474a() {
        return 16;
    }

    static {
        int[] iArr = new int[256];
        f10065b = iArr;
        f10066c = new int[256];
        iArr[0] = 1;
        for (int i11 = 1; i11 < 256; i11++) {
            int[] iArr2 = f10065b;
            int i12 = iArr2[i11 - 1];
            int i13 = i12 ^ (i12 << 1);
            if ((i13 & 256) != 0) {
                i13 ^= 283;
            }
            iArr2[i11] = i13;
        }
        for (int i14 = 1; i14 < 255; i14++) {
            f10066c[f10065b[i14]] = i14;
        }
        byte[][] bArr = {new byte[]{1, 1, 1, 1, 1, 0, 0, 0}, new byte[]{0, 1, 1, 1, 1, 1, 0, 0}, new byte[]{0, 0, 1, 1, 1, 1, 1, 0}, new byte[]{0, 0, 0, 1, 1, 1, 1, 1}, new byte[]{1, 0, 0, 0, 1, 1, 1, 1}, new byte[]{1, 1, 0, 0, 0, 1, 1, 1}, new byte[]{1, 1, 1, 0, 0, 0, 1, 1}, new byte[]{1, 1, 1, 1, 0, 0, 0, 1}};
        byte[] bArr2 = {0, 1, 1, 0, 0, 0, 1, 1};
        Class cls = Byte.TYPE;
        byte[][] bArr3 = (byte[][]) Array.newInstance((Class<?>) cls, 256, 8);
        bArr3[1][7] = 1;
        for (int i15 = 2; i15 < 256; i15++) {
            int i16 = f10065b[255 - f10066c[i15]];
            for (int i17 = 0; i17 < 8; i17++) {
                bArr3[i15][i17] = (byte) ((i16 >>> (7 - i17)) & 1);
            }
        }
        byte[][] bArr4 = (byte[][]) Array.newInstance((Class<?>) cls, 256, 8);
        for (int i18 = 0; i18 < 256; i18++) {
            for (int i19 = 0; i19 < 8; i19++) {
                bArr4[i18][i19] = bArr2[i19];
                for (int i21 = 0; i21 < 8; i21++) {
                    byte[] bArr5 = bArr4[i18];
                    bArr5[i19] = (byte) (bArr5[i19] ^ (bArr[i19][i21] * bArr3[i18][i21]));
                }
            }
        }
        for (int i22 = 0; i22 < 256; i22++) {
            f10067d[i22] = (byte) (bArr4[i22][0] << 7);
            for (int i23 = 1; i23 < 8; i23++) {
                byte[] bArr6 = f10067d;
                bArr6[i22] = (byte) (bArr6[i22] ^ (bArr4[i22][i23] << (7 - i23)));
            }
            f10068e[f10067d[i22] & 255] = (byte) i22;
        }
        byte[][] bArr7 = {new byte[]{2, 1, 1, 3}, new byte[]{3, 2, 1, 1}, new byte[]{1, 3, 2, 1}, new byte[]{1, 1, 3, 2}};
        byte[][] bArr8 = (byte[][]) Array.newInstance((Class<?>) cls, 4, 8);
        for (int i24 = 0; i24 < 4; i24++) {
            for (int i25 = 0; i25 < 4; i25++) {
                bArr8[i24][i25] = bArr7[i24][i25];
            }
            bArr8[i24][i24 + 4] = 1;
        }
        byte[][] bArr9 = (byte[][]) Array.newInstance((Class<?>) cls, 4, 4);
        for (int i26 = 0; i26 < 4; i26++) {
            byte b11 = bArr8[i26][i26];
            if (b11 == 0) {
                int i27 = i26 + 1;
                while (bArr8[i27][i26] == 0 && i27 < 4) {
                    i27++;
                }
                if (i27 == 4) {
                    throw new RuntimeException("G matrix is not invertible");
                }
                for (int i28 = 0; i28 < 8; i28++) {
                    byte[] bArr10 = bArr8[i26];
                    byte b12 = bArr10[i28];
                    byte[] bArr11 = bArr8[i27];
                    bArr10[i28] = bArr11[i28];
                    bArr11[i28] = b12;
                }
                b11 = bArr8[i26][i26];
            }
            for (int i29 = 0; i29 < 8; i29++) {
                byte[] bArr12 = bArr8[i26];
                byte b13 = bArr12[i29];
                if (b13 != 0) {
                    int[] iArr3 = f10065b;
                    int[] iArr4 = f10066c;
                    bArr12[i29] = (byte) iArr3[((iArr4[b13 & 255] + 255) - iArr4[b11 & 255]) % 255];
                }
            }
            for (int i31 = 0; i31 < 4; i31++) {
                if (i26 != i31) {
                    for (int i32 = i26 + 1; i32 < 8; i32++) {
                        byte[] bArr13 = bArr8[i31];
                        bArr13[i32] = (byte) (bArr13[i32] ^ m12468a(bArr8[i26][i32], bArr13[i26]));
                    }
                    bArr8[i31][i26] = 0;
                }
            }
        }
        for (int i33 = 0; i33 < 4; i33++) {
            for (int i34 = 0; i34 < 4; i34++) {
                bArr9[i33][i34] = bArr8[i33][i34 + 4];
            }
        }
        for (int i35 = 0; i35 < 256; i35++) {
            byte b14 = f10067d[i35];
            f10069f[i35] = m12469a(b14, bArr7[0]);
            f10070g[i35] = m12469a(b14, bArr7[1]);
            f10071h[i35] = m12469a(b14, bArr7[2]);
            f10072i[i35] = m12469a(b14, bArr7[3]);
            byte b15 = f10068e[i35];
            f10073j[i35] = m12469a(b15, bArr9[0]);
            f10074k[i35] = m12469a(b15, bArr9[1]);
            f10075l[i35] = m12469a(b15, bArr9[2]);
            f10076m[i35] = m12469a(b15, bArr9[3]);
            f10077n[i35] = m12469a(i35, bArr9[0]);
            f10078o[i35] = m12469a(i35, bArr9[1]);
            f10079p[i35] = m12469a(i35, bArr9[2]);
            f10080q[i35] = m12469a(i35, bArr9[3]);
        }
        f10081r[0] = 1;
        int iM12468a = 1;
        for (int i36 = 1; i36 < 30; i36++) {
            iM12468a = m12468a(2, iM12468a);
            f10081r[i36] = (byte) iM12468a;
        }
        f10066c = null;
        f10065b = null;
    }

    /* renamed from: a */
    private static final int m12468a(int i11, int i12) {
        if (i11 == 0 || i12 == 0) {
            return 0;
        }
        int[] iArr = f10065b;
        int[] iArr2 = f10066c;
        return iArr[(iArr2[i11 & 255] + iArr2[i12 & 255]) % 255];
    }

    /* renamed from: b */
    public void m12477b(byte[] bArr, int i11, byte[] bArr2, int i12) {
        int i13;
        int i14 = ((bArr[i11 + 1] & 255) << 16) | (bArr[i11] << 24) | ((bArr[i11 + 2] & 255) << 8) | (bArr[i11 + 3] & 255);
        int[] iArr = this.f10085v;
        int i15 = i14 ^ iArr[4];
        int i16 = ((((bArr[i11 + 4] << 24) | ((bArr[i11 + 5] & 255) << 16)) | ((bArr[i11 + 6] & 255) << 8)) | (bArr[i11 + 7] & 255)) ^ iArr[5];
        int i17 = (((((bArr[i11 + 9] & 255) << 16) | (bArr[i11 + 8] << 24)) | ((bArr[i11 + 10] & 255) << 8)) | (bArr[i11 + 11] & 255)) ^ iArr[6];
        int i18 = (((((bArr[i11 + 13] & 255) << 16) | (bArr[i11 + 12] << 24)) | ((bArr[i11 + 14] & 255) << 8)) | (bArr[i11 + 15] & 255)) ^ iArr[7];
        if (this.f10082s) {
            int[] iArr2 = f10073j;
            int i19 = iArr2[i15 >>> 24];
            int[] iArr3 = f10074k;
            int i21 = i19 ^ iArr3[(i18 >>> 16) & 255];
            int[] iArr4 = f10075l;
            int i22 = i21 ^ iArr4[(i17 >>> 8) & 255];
            int[] iArr5 = f10076m;
            int i23 = (i22 ^ iArr5[i16 & 255]) ^ iArr[8];
            int i24 = (((iArr3[(i15 >>> 16) & 255] ^ iArr2[i16 >>> 24]) ^ iArr4[(i18 >>> 8) & 255]) ^ iArr5[i17 & 255]) ^ iArr[9];
            int i25 = (((iArr3[(i16 >>> 16) & 255] ^ iArr2[i17 >>> 24]) ^ iArr4[(i15 >>> 8) & 255]) ^ iArr5[i18 & 255]) ^ iArr[10];
            int i26 = (iArr5[i15 & 255] ^ (iArr4[(i16 >>> 8) & 255] ^ (iArr3[(i17 >>> 16) & 255] ^ iArr2[i18 >>> 24]))) ^ iArr[11];
            int i27 = (((iArr2[i23 >>> 24] ^ iArr3[(i26 >>> 16) & 255]) ^ iArr4[(i25 >>> 8) & 255]) ^ iArr5[i24 & 255]) ^ iArr[12];
            int i28 = (((iArr2[i24 >>> 24] ^ iArr3[(i23 >>> 16) & 255]) ^ iArr4[(i26 >>> 8) & 255]) ^ iArr5[i25 & 255]) ^ iArr[13];
            int i29 = (((iArr2[i25 >>> 24] ^ iArr3[(i24 >>> 16) & 255]) ^ iArr4[(i23 >>> 8) & 255]) ^ iArr5[i26 & 255]) ^ iArr[14];
            int i31 = (((iArr2[i26 >>> 24] ^ iArr3[(i25 >>> 16) & 255]) ^ iArr4[(i24 >>> 8) & 255]) ^ iArr5[i23 & 255]) ^ iArr[15];
            if (this.f10083t) {
                int i32 = (((iArr2[i27 >>> 24] ^ iArr3[(i31 >>> 16) & 255]) ^ iArr4[(i29 >>> 8) & 255]) ^ iArr5[i28 & 255]) ^ iArr[16];
                int i33 = (((iArr2[i28 >>> 24] ^ iArr3[(i27 >>> 16) & 255]) ^ iArr4[(i31 >>> 8) & 255]) ^ iArr5[i29 & 255]) ^ iArr[17];
                int i34 = (((iArr2[i29 >>> 24] ^ iArr3[(i28 >>> 16) & 255]) ^ iArr4[(i27 >>> 8) & 255]) ^ iArr5[i31 & 255]) ^ iArr[18];
                int i35 = (((iArr2[i31 >>> 24] ^ iArr3[(i29 >>> 16) & 255]) ^ iArr4[(i28 >>> 8) & 255]) ^ iArr5[i27 & 255]) ^ iArr[19];
                int i36 = (((iArr2[i32 >>> 24] ^ iArr3[(i35 >>> 16) & 255]) ^ iArr4[(i34 >>> 8) & 255]) ^ iArr5[i33 & 255]) ^ iArr[20];
                int i37 = (((iArr2[i33 >>> 24] ^ iArr3[(i32 >>> 16) & 255]) ^ iArr4[(i35 >>> 8) & 255]) ^ iArr5[i34 & 255]) ^ iArr[21];
                int i38 = (((iArr2[i34 >>> 24] ^ iArr3[(i33 >>> 16) & 255]) ^ iArr4[(i32 >>> 8) & 255]) ^ iArr5[i35 & 255]) ^ iArr[22];
                i18 = (((iArr2[i35 >>> 24] ^ iArr3[(i34 >>> 16) & 255]) ^ iArr4[(i33 >>> 8) & 255]) ^ iArr5[i32 & 255]) ^ iArr[23];
                i15 = i36;
                i16 = i37;
                i17 = i38;
                i13 = 24;
            } else {
                i18 = i31;
                i15 = i27;
                i16 = i28;
                i17 = i29;
                i13 = 16;
            }
        } else {
            i13 = 8;
        }
        int[] iArr6 = f10073j;
        int i39 = iArr6[i15 >>> 24];
        int[] iArr7 = f10074k;
        int i41 = i39 ^ iArr7[(i18 >>> 16) & 255];
        int[] iArr8 = f10075l;
        int i42 = i41 ^ iArr8[(i17 >>> 8) & 255];
        int[] iArr9 = f10076m;
        int i43 = (i42 ^ iArr9[i16 & 255]) ^ iArr[i13];
        int i44 = (((iArr7[(i15 >>> 16) & 255] ^ iArr6[i16 >>> 24]) ^ iArr8[(i18 >>> 8) & 255]) ^ iArr9[i17 & 255]) ^ iArr[i13 + 1];
        int i45 = (((iArr7[(i16 >>> 16) & 255] ^ iArr6[i17 >>> 24]) ^ iArr8[(i15 >>> 8) & 255]) ^ iArr9[i18 & 255]) ^ iArr[i13 + 2];
        int i46 = (iArr9[i15 & 255] ^ (iArr8[(i16 >>> 8) & 255] ^ (iArr7[(i17 >>> 16) & 255] ^ iArr6[i18 >>> 24]))) ^ iArr[i13 + 3];
        int i47 = iArr[i13 + 4] ^ (((iArr6[i43 >>> 24] ^ iArr7[(i46 >>> 16) & 255]) ^ iArr8[(i45 >>> 8) & 255]) ^ iArr9[i44 & 255]);
        int i48 = (((iArr6[i44 >>> 24] ^ iArr7[(i43 >>> 16) & 255]) ^ iArr8[(i46 >>> 8) & 255]) ^ iArr9[i45 & 255]) ^ iArr[i13 + 5];
        int i49 = (((iArr6[i45 >>> 24] ^ iArr7[(i44 >>> 16) & 255]) ^ iArr8[(i43 >>> 8) & 255]) ^ iArr9[i46 & 255]) ^ iArr[i13 + 6];
        int i51 = (((iArr6[i46 >>> 24] ^ iArr7[(i45 >>> 16) & 255]) ^ iArr8[(i44 >>> 8) & 255]) ^ iArr9[i43 & 255]) ^ iArr[i13 + 7];
        int i52 = iArr[i13 + 8] ^ (((iArr6[i47 >>> 24] ^ iArr7[(i51 >>> 16) & 255]) ^ iArr8[(i49 >>> 8) & 255]) ^ iArr9[i48 & 255]);
        int i53 = (((iArr6[i48 >>> 24] ^ iArr7[(i47 >>> 16) & 255]) ^ iArr8[(i51 >>> 8) & 255]) ^ iArr9[i49 & 255]) ^ iArr[i13 + 9];
        int i54 = (((iArr6[i49 >>> 24] ^ iArr7[(i48 >>> 16) & 255]) ^ iArr8[(i47 >>> 8) & 255]) ^ iArr9[i51 & 255]) ^ iArr[i13 + 10];
        int i55 = (((iArr6[i51 >>> 24] ^ iArr7[(i49 >>> 16) & 255]) ^ iArr8[(i48 >>> 8) & 255]) ^ iArr9[i47 & 255]) ^ iArr[i13 + 11];
        int i56 = iArr[i13 + 12] ^ (((iArr6[i52 >>> 24] ^ iArr7[(i55 >>> 16) & 255]) ^ iArr8[(i54 >>> 8) & 255]) ^ iArr9[i53 & 255]);
        int i57 = (((iArr6[i53 >>> 24] ^ iArr7[(i52 >>> 16) & 255]) ^ iArr8[(i55 >>> 8) & 255]) ^ iArr9[i54 & 255]) ^ iArr[i13 + 13];
        int i58 = (((iArr6[i54 >>> 24] ^ iArr7[(i53 >>> 16) & 255]) ^ iArr8[(i52 >>> 8) & 255]) ^ iArr9[i55 & 255]) ^ iArr[i13 + 14];
        int i59 = (((iArr6[i55 >>> 24] ^ iArr7[(i54 >>> 16) & 255]) ^ iArr8[(i53 >>> 8) & 255]) ^ iArr9[i52 & 255]) ^ iArr[i13 + 15];
        int i61 = iArr[i13 + 16] ^ (((iArr6[i56 >>> 24] ^ iArr7[(i59 >>> 16) & 255]) ^ iArr8[(i58 >>> 8) & 255]) ^ iArr9[i57 & 255]);
        int i62 = (((iArr6[i57 >>> 24] ^ iArr7[(i56 >>> 16) & 255]) ^ iArr8[(i59 >>> 8) & 255]) ^ iArr9[i58 & 255]) ^ iArr[i13 + 17];
        int i63 = (((iArr6[i58 >>> 24] ^ iArr7[(i57 >>> 16) & 255]) ^ iArr8[(i56 >>> 8) & 255]) ^ iArr9[i59 & 255]) ^ iArr[i13 + 18];
        int i64 = (((iArr6[i59 >>> 24] ^ iArr7[(i58 >>> 16) & 255]) ^ iArr8[(i57 >>> 8) & 255]) ^ iArr9[i56 & 255]) ^ iArr[i13 + 19];
        int i65 = iArr[i13 + 20] ^ (((iArr6[i61 >>> 24] ^ iArr7[(i64 >>> 16) & 255]) ^ iArr8[(i63 >>> 8) & 255]) ^ iArr9[i62 & 255]);
        int i66 = (((iArr6[i62 >>> 24] ^ iArr7[(i61 >>> 16) & 255]) ^ iArr8[(i64 >>> 8) & 255]) ^ iArr9[i63 & 255]) ^ iArr[i13 + 21];
        int i67 = (((iArr6[i63 >>> 24] ^ iArr7[(i62 >>> 16) & 255]) ^ iArr8[(i61 >>> 8) & 255]) ^ iArr9[i64 & 255]) ^ iArr[i13 + 22];
        int i68 = (((iArr6[i64 >>> 24] ^ iArr7[(i63 >>> 16) & 255]) ^ iArr8[(i62 >>> 8) & 255]) ^ iArr9[i61 & 255]) ^ iArr[i13 + 23];
        int i69 = iArr[i13 + 24] ^ (((iArr6[i65 >>> 24] ^ iArr7[(i68 >>> 16) & 255]) ^ iArr8[(i67 >>> 8) & 255]) ^ iArr9[i66 & 255]);
        int i71 = (((iArr6[i66 >>> 24] ^ iArr7[(i65 >>> 16) & 255]) ^ iArr8[(i68 >>> 8) & 255]) ^ iArr9[i67 & 255]) ^ iArr[i13 + 25];
        int i72 = (((iArr6[i67 >>> 24] ^ iArr7[(i66 >>> 16) & 255]) ^ iArr8[(i65 >>> 8) & 255]) ^ iArr9[i68 & 255]) ^ iArr[i13 + 26];
        int i73 = (((iArr6[i68 >>> 24] ^ iArr7[(i67 >>> 16) & 255]) ^ iArr8[(i66 >>> 8) & 255]) ^ iArr9[i65 & 255]) ^ iArr[i13 + 27];
        int i74 = iArr[i13 + 28] ^ (((iArr6[i69 >>> 24] ^ iArr7[(i73 >>> 16) & 255]) ^ iArr8[(i72 >>> 8) & 255]) ^ iArr9[i71 & 255]);
        int i75 = (((iArr6[i71 >>> 24] ^ iArr7[(i69 >>> 16) & 255]) ^ iArr8[(i73 >>> 8) & 255]) ^ iArr9[i72 & 255]) ^ iArr[i13 + 29];
        int i76 = (((iArr6[i72 >>> 24] ^ iArr7[(i71 >>> 16) & 255]) ^ iArr8[(i69 >>> 8) & 255]) ^ iArr9[i73 & 255]) ^ iArr[i13 + 30];
        int i77 = (((iArr6[i73 >>> 24] ^ iArr7[(i72 >>> 16) & 255]) ^ iArr8[(i71 >>> 8) & 255]) ^ iArr9[i69 & 255]) ^ iArr[i13 + 31];
        int i78 = iArr[i13 + 32] ^ (((iArr6[i74 >>> 24] ^ iArr7[(i77 >>> 16) & 255]) ^ iArr8[(i76 >>> 8) & 255]) ^ iArr9[i75 & 255]);
        int i79 = (((iArr6[i75 >>> 24] ^ iArr7[(i74 >>> 16) & 255]) ^ iArr8[(i77 >>> 8) & 255]) ^ iArr9[i76 & 255]) ^ iArr[i13 + 33];
        int i81 = (((iArr6[i76 >>> 24] ^ iArr7[(i75 >>> 16) & 255]) ^ iArr8[(i74 >>> 8) & 255]) ^ iArr9[i77 & 255]) ^ iArr[i13 + 34];
        int i82 = (((iArr6[i77 >>> 24] ^ iArr7[(i76 >>> 16) & 255]) ^ iArr8[(i75 >>> 8) & 255]) ^ iArr9[i74 & 255]) ^ iArr[i13 + 35];
        int i83 = iArr[0];
        byte[] bArr3 = f10068e;
        bArr2[i12] = (byte) (bArr3[i78 >>> 24] ^ (i83 >>> 24));
        bArr2[i12 + 1] = (byte) (bArr3[(i82 >>> 16) & 255] ^ (i83 >>> 16));
        bArr2[i12 + 2] = (byte) (bArr3[(i81 >>> 8) & 255] ^ (i83 >>> 8));
        bArr2[i12 + 3] = (byte) (i83 ^ bArr3[i79 & 255]);
        int i84 = iArr[1];
        bArr2[i12 + 4] = (byte) (bArr3[i79 >>> 24] ^ (i84 >>> 24));
        bArr2[i12 + 5] = (byte) (bArr3[(i78 >>> 16) & 255] ^ (i84 >>> 16));
        bArr2[i12 + 6] = (byte) (bArr3[(i82 >>> 8) & 255] ^ (i84 >>> 8));
        bArr2[i12 + 7] = (byte) (i84 ^ bArr3[i81 & 255]);
        int i85 = iArr[2];
        bArr2[i12 + 8] = (byte) (bArr3[i81 >>> 24] ^ (i85 >>> 24));
        bArr2[i12 + 9] = (byte) (bArr3[(i79 >>> 16) & 255] ^ (i85 >>> 16));
        bArr2[i12 + 10] = (byte) (bArr3[(i78 >>> 8) & 255] ^ (i85 >>> 8));
        bArr2[i12 + 11] = (byte) (i85 ^ bArr3[i82 & 255]);
        int i86 = iArr[3];
        bArr2[i12 + 12] = (byte) (bArr3[i82 >>> 24] ^ (i86 >>> 24));
        bArr2[i12 + 13] = (byte) (bArr3[(i81 >>> 16) & 255] ^ (i86 >>> 16));
        bArr2[i12 + 14] = (byte) (bArr3[(i79 >>> 8) & 255] ^ (i86 >>> 8));
        bArr2[i12 + 15] = (byte) (bArr3[i78 & 255] ^ i86);
    }

    /* renamed from: a */
    private static final int m12469a(int i11, byte[] bArr) {
        if (i11 == 0) {
            return 0;
        }
        int[] iArr = f10066c;
        int i12 = iArr[i11 & 255];
        byte b11 = bArr[0];
        int i13 = b11 != 0 ? f10065b[(iArr[b11 & 255] + i12) % 255] & 255 : 0;
        byte b12 = bArr[1];
        int i14 = b12 != 0 ? f10065b[(iArr[b12 & 255] + i12) % 255] & 255 : 0;
        byte b13 = bArr[2];
        int i15 = b13 != 0 ? f10065b[(iArr[b13 & 255] + i12) % 255] & 255 : 0;
        byte b14 = bArr[3];
        return (i13 << 24) | (i14 << 16) | (i15 << 8) | (b14 != 0 ? f10065b[(i12 + iArr[b14 & 255]) % 255] & 255 : 0);
    }

    /* renamed from: a */
    private void m12470a(boolean z11) {
        int[][] iArr = (int[][]) this.f10084u[z11 ? 1 : 0];
        int length = iArr.length;
        this.f10085v = new int[length * 4];
        for (int i11 = 0; i11 < length; i11++) {
            for (int i12 = 0; i12 < 4; i12++) {
                this.f10085v[(i11 * 4) + i12] = iArr[i11][i12];
            }
        }
        if (z11) {
            int[] iArr2 = this.f10085v;
            int i13 = iArr2[iArr2.length - 4];
            int i14 = iArr2[iArr2.length - 3];
            int i15 = iArr2[iArr2.length - 2];
            int i16 = iArr2[iArr2.length - 1];
            for (int length2 = iArr2.length - 1; length2 > 3; length2--) {
                int[] iArr3 = this.f10085v;
                iArr3[length2] = iArr3[length2 - 4];
            }
            int[] iArr4 = this.f10085v;
            iArr4[0] = i13;
            iArr4[1] = i14;
            iArr4[2] = i15;
            iArr4[3] = i16;
        }
        this.f10082s = length >= 13;
        this.f10083t = length == 15;
        this.f10086w = (length - 1) * 4;
    }

    /* renamed from: a */
    public void m12475a(boolean z11, String str, byte[] bArr) throws InvalidKeyException {
        if (m12471a(bArr.length)) {
            this.f10084u = m12472a(bArr);
            m12470a(z11);
        } else {
            throw new InvalidKeyException("Invalid AES key length: " + bArr.length + " bytes");
        }
    }

    /* renamed from: a */
    public void m12476a(byte[] bArr, int i11, byte[] bArr2, int i12) {
        int i13 = ((bArr[i11 + 1] & 255) << 16) | (bArr[i11] << 24) | ((bArr[i11 + 2] & 255) << 8) | (bArr[i11 + 3] & 255);
        int[] iArr = this.f10085v;
        int i14 = i13 ^ iArr[0];
        int i15 = ((((bArr[i11 + 4] << 24) | ((bArr[i11 + 5] & 255) << 16)) | ((bArr[i11 + 6] & 255) << 8)) | (bArr[i11 + 7] & 255)) ^ iArr[1];
        int i16 = (((((bArr[i11 + 9] & 255) << 16) | (bArr[i11 + 8] << 24)) | ((bArr[i11 + 10] & 255) << 8)) | (bArr[i11 + 11] & 255)) ^ iArr[2];
        int i17 = iArr[3] ^ (((((bArr[i11 + 13] & 255) << 16) | (bArr[i11 + 12] << 24)) | ((bArr[i11 + 14] & 255) << 8)) | (bArr[i11 + 15] & 255));
        int i18 = 4;
        while (i18 < this.f10086w) {
            int[] iArr2 = f10069f;
            int i19 = iArr2[i14 >>> 24];
            int[] iArr3 = f10070g;
            int i21 = i19 ^ iArr3[(i15 >>> 16) & 255];
            int[] iArr4 = f10071h;
            int i22 = i21 ^ iArr4[(i16 >>> 8) & 255];
            int[] iArr5 = f10072i;
            int i23 = i22 ^ iArr5[i17 & 255];
            int[] iArr6 = this.f10085v;
            int i24 = i23 ^ iArr6[i18];
            int i25 = iArr6[i18 + 1] ^ (((iArr2[i15 >>> 24] ^ iArr3[(i16 >>> 16) & 255]) ^ iArr4[(i17 >>> 8) & 255]) ^ iArr5[i14 & 255]);
            int i26 = ((iArr3[(i17 >>> 16) & 255] ^ iArr2[i16 >>> 24]) ^ iArr4[(i14 >>> 8) & 255]) ^ iArr5[i15 & 255];
            int i27 = i18 + 3;
            int i28 = i26 ^ iArr6[i18 + 2];
            i18 += 4;
            i17 = iArr6[i27] ^ (((iArr3[(i14 >>> 16) & 255] ^ iArr2[i17 >>> 24]) ^ iArr4[(i15 >>> 8) & 255]) ^ iArr5[i16 & 255]);
            i16 = i28;
            i14 = i24;
            i15 = i25;
        }
        int[] iArr7 = this.f10085v;
        int i29 = iArr7[i18];
        byte[] bArr3 = f10067d;
        bArr2[i12] = (byte) (bArr3[i14 >>> 24] ^ (i29 >>> 24));
        bArr2[i12 + 1] = (byte) (bArr3[(i15 >>> 16) & 255] ^ (i29 >>> 16));
        bArr2[i12 + 2] = (byte) (bArr3[(i16 >>> 8) & 255] ^ (i29 >>> 8));
        bArr2[i12 + 3] = (byte) (i29 ^ bArr3[i17 & 255]);
        int i31 = iArr7[i18 + 1];
        bArr2[i12 + 4] = (byte) (bArr3[i15 >>> 24] ^ (i31 >>> 24));
        bArr2[i12 + 5] = (byte) (bArr3[(i16 >>> 16) & 255] ^ (i31 >>> 16));
        bArr2[i12 + 6] = (byte) (bArr3[(i17 >>> 8) & 255] ^ (i31 >>> 8));
        bArr2[i12 + 7] = (byte) (i31 ^ bArr3[i14 & 255]);
        int i32 = iArr7[i18 + 2];
        bArr2[i12 + 8] = (byte) (bArr3[i16 >>> 24] ^ (i32 >>> 24));
        bArr2[i12 + 9] = (byte) (bArr3[(i17 >>> 16) & 255] ^ (i32 >>> 16));
        bArr2[i12 + 10] = (byte) (bArr3[(i14 >>> 8) & 255] ^ (i32 >>> 8));
        bArr2[i12 + 11] = (byte) (i32 ^ bArr3[i15 & 255]);
        int i33 = iArr7[i18 + 3];
        bArr2[i12 + 12] = (byte) (bArr3[i17 >>> 24] ^ (i33 >>> 24));
        bArr2[i12 + 13] = (byte) (bArr3[(i14 >>> 16) & 255] ^ (i33 >>> 16));
        bArr2[i12 + 14] = (byte) (bArr3[(i15 >>> 8) & 255] ^ (i33 >>> 8));
        bArr2[i12 + 15] = (byte) (bArr3[i16 & 255] ^ i33);
    }

    /* renamed from: a */
    public static final boolean m12471a(int i11) {
        int i12 = 0;
        while (true) {
            int[] iArr = InterfaceC4593a.f10064a;
            if (i12 >= iArr.length) {
                return false;
            }
            if (i11 == iArr[i12]) {
                return true;
            }
            i12++;
        }
    }

    /* renamed from: a */
    private static Object[] m12472a(byte[] bArr) throws InvalidKeyException {
        int i11;
        int i12;
        if (bArr == null) {
            throw new InvalidKeyException("Empty key");
        }
        if (m12471a(bArr.length)) {
            int iM12473b = m12473b(bArr.length);
            int i13 = iM12473b + 1;
            int i14 = i13 * 4;
            char c11 = 0;
            Class cls = Integer.TYPE;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) cls, i13, 4);
            int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) cls, i13, 4);
            int length = bArr.length / 4;
            int[] iArr3 = new int[length];
            int i15 = 0;
            int i16 = 0;
            while (true) {
                i11 = 8;
                if (i15 >= length) {
                    break;
                }
                iArr3[i15] = ((bArr[i16 + 2] & 255) << 8) | (bArr[i16] << 24) | ((bArr[i16 + 1] & 255) << 16) | (bArr[i16 + 3] & 255);
                i15++;
                i16 += 4;
            }
            int i17 = 0;
            int i18 = 0;
            while (i17 < length && i18 < i14) {
                int i19 = i18 / 4;
                int i21 = i18 % 4;
                iArr[i19][i21] = iArr3[i17];
                iArr2[iM12473b - i19][i21] = iArr3[i17];
                i17++;
                i18++;
            }
            int i22 = 0;
            while (i18 < i14) {
                int i23 = iArr3[length - 1];
                int i24 = iArr3[c11];
                byte[] bArr2 = f10067d;
                int i25 = (((bArr2[(i23 >>> 16) & 255] << 24) ^ ((bArr2[(i23 >>> 8) & 255] & 255) << 16)) ^ ((bArr2[i23 & 255] & 255) << i11)) ^ (bArr2[i23 >>> 24] & 255);
                int i26 = i22 + 1;
                iArr3[0] = ((f10081r[i22] << 24) ^ i25) ^ i24;
                int i27 = 1;
                int i28 = 0;
                if (length != i11) {
                    while (i27 < length) {
                        iArr3[i27] = iArr3[i27] ^ iArr3[i28];
                        i27++;
                        i28++;
                    }
                } else {
                    while (true) {
                        i12 = length / 2;
                        if (i27 >= i12) {
                            break;
                        }
                        iArr3[i27] = iArr3[i27] ^ iArr3[i28];
                        i27++;
                        i28++;
                    }
                    int i29 = iArr3[i12 - 1];
                    int i31 = iArr3[i12];
                    byte[] bArr3 = f10067d;
                    iArr3[i12] = ((bArr3[i29 >>> 24] << 24) ^ ((((bArr3[(i29 >>> 8) & 255] & 255) << 8) ^ (bArr3[i29 & 255] & 255)) ^ ((bArr3[(i29 >>> 16) & 255] & 255) << 16))) ^ i31;
                    int i32 = i12 + 1;
                    while (i32 < length) {
                        iArr3[i32] = iArr3[i32] ^ iArr3[i12];
                        i32++;
                        i12++;
                    }
                }
                int i33 = 0;
                while (i33 < length && i18 < i14) {
                    int i34 = i18 / 4;
                    int i35 = i18 % 4;
                    iArr[i34][i35] = iArr3[i33];
                    iArr2[iM12473b - i34][i35] = iArr3[i33];
                    i33++;
                    i18++;
                }
                i22 = i26;
                c11 = 0;
                i11 = 8;
            }
            for (int i36 = 1; i36 < iM12473b; i36++) {
                for (int i37 = 0; i37 < 4; i37++) {
                    int[] iArr4 = iArr2[i36];
                    int i38 = iArr4[i37];
                    iArr4[i37] = f10080q[i38 & 255] ^ ((f10077n[(i38 >>> 24) & 255] ^ f10078o[(i38 >>> 16) & 255]) ^ f10079p[(i38 >>> 8) & 255]);
                }
            }
            return new Object[]{iArr, iArr2};
        }
        throw new InvalidKeyException("Invalid AES key length: " + bArr.length + " bytes");
    }
}
