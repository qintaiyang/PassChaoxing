package com.baidu.p088b.p091c.p092a;

import java.lang.reflect.Array;
import java.security.InvalidKeyException;

/* renamed from: com.baidu.b.c.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4068b implements InterfaceC4067a {

    /* renamed from: b */
    private static int[] f8338b;

    /* renamed from: c */
    private static int[] f8339c;

    /* renamed from: d */
    private static final byte[] f8340d = new byte[256];

    /* renamed from: e */
    private static final byte[] f8341e = new byte[256];

    /* renamed from: f */
    private static final int[] f8342f = new int[256];

    /* renamed from: g */
    private static final int[] f8343g = new int[256];

    /* renamed from: h */
    private static final int[] f8344h = new int[256];

    /* renamed from: i */
    private static final int[] f8345i = new int[256];

    /* renamed from: j */
    private static final int[] f8346j = new int[256];

    /* renamed from: k */
    private static final int[] f8347k = new int[256];

    /* renamed from: l */
    private static final int[] f8348l = new int[256];

    /* renamed from: m */
    private static final int[] f8349m = new int[256];

    /* renamed from: n */
    private static final int[] f8350n = new int[256];

    /* renamed from: o */
    private static final int[] f8351o = new int[256];

    /* renamed from: p */
    private static final int[] f8352p = new int[256];

    /* renamed from: q */
    private static final int[] f8353q = new int[256];

    /* renamed from: r */
    private static final byte[] f8354r = new byte[30];

    /* renamed from: s */
    private boolean f8355s = false;

    /* renamed from: t */
    private boolean f8356t = false;

    /* renamed from: u */
    private Object[] f8357u = null;

    /* renamed from: v */
    private int[] f8358v = null;

    /* renamed from: w */
    private int f8359w = 0;

    /* renamed from: b */
    private static int m9192b(int i9) {
        return (i9 >> 2) + 6;
    }

    /* renamed from: a */
    public int m9193a() {
        return 16;
    }

    static {
        int[] iArr = new int[256];
        f8338b = iArr;
        f8339c = new int[256];
        iArr[0] = 1;
        for (int i9 = 1; i9 < 256; i9++) {
            int[] iArr2 = f8338b;
            int i10 = iArr2[i9 - 1];
            int i11 = i10 ^ (i10 << 1);
            if ((i11 & 256) != 0) {
                i11 ^= 283;
            }
            iArr2[i9] = i11;
        }
        for (int i12 = 1; i12 < 255; i12++) {
            f8339c[f8338b[i12]] = i12;
        }
        byte[][] bArr = {new byte[]{1, 1, 1, 1, 1, 0, 0, 0}, new byte[]{0, 1, 1, 1, 1, 1, 0, 0}, new byte[]{0, 0, 1, 1, 1, 1, 1, 0}, new byte[]{0, 0, 0, 1, 1, 1, 1, 1}, new byte[]{1, 0, 0, 0, 1, 1, 1, 1}, new byte[]{1, 1, 0, 0, 0, 1, 1, 1}, new byte[]{1, 1, 1, 0, 0, 0, 1, 1}, new byte[]{1, 1, 1, 1, 0, 0, 0, 1}};
        byte[] bArr2 = {0, 1, 1, 0, 0, 0, 1, 1};
        Class cls = Byte.TYPE;
        byte[][] bArr3 = (byte[][]) Array.newInstance((Class<?>) cls, 256, 8);
        bArr3[1][7] = 1;
        for (int i13 = 2; i13 < 256; i13++) {
            int i14 = f8338b[255 - f8339c[i13]];
            for (int i15 = 0; i15 < 8; i15++) {
                bArr3[i13][i15] = (byte) ((i14 >>> (7 - i15)) & 1);
            }
        }
        byte[][] bArr4 = (byte[][]) Array.newInstance((Class<?>) cls, 256, 8);
        for (int i16 = 0; i16 < 256; i16++) {
            for (int i17 = 0; i17 < 8; i17++) {
                bArr4[i16][i17] = bArr2[i17];
                for (int i18 = 0; i18 < 8; i18++) {
                    byte[] bArr5 = bArr4[i16];
                    bArr5[i17] = (byte) (bArr5[i17] ^ (bArr[i17][i18] * bArr3[i16][i18]));
                }
            }
        }
        for (int i19 = 0; i19 < 256; i19++) {
            f8340d[i19] = (byte) (bArr4[i19][0] << 7);
            for (int i20 = 1; i20 < 8; i20++) {
                byte[] bArr6 = f8340d;
                bArr6[i19] = (byte) (bArr6[i19] ^ (bArr4[i19][i20] << (7 - i20)));
            }
            f8341e[f8340d[i19] & 255] = (byte) i19;
        }
        byte[][] bArr7 = {new byte[]{2, 1, 1, 3}, new byte[]{3, 2, 1, 1}, new byte[]{1, 3, 2, 1}, new byte[]{1, 1, 3, 2}};
        byte[][] bArr8 = (byte[][]) Array.newInstance((Class<?>) cls, 4, 8);
        for (int i21 = 0; i21 < 4; i21++) {
            for (int i22 = 0; i22 < 4; i22++) {
                bArr8[i21][i22] = bArr7[i21][i22];
            }
            bArr8[i21][i21 + 4] = 1;
        }
        byte[][] bArr9 = (byte[][]) Array.newInstance((Class<?>) cls, 4, 4);
        for (int i23 = 0; i23 < 4; i23++) {
            byte b2 = bArr8[i23][i23];
            if (b2 == 0) {
                int i24 = i23 + 1;
                while (bArr8[i24][i23] == 0 && i24 < 4) {
                    i24++;
                }
                if (i24 == 4) {
                    throw new RuntimeException("G matrix is not invertible");
                }
                for (int i25 = 0; i25 < 8; i25++) {
                    byte[] bArr10 = bArr8[i23];
                    byte b10 = bArr10[i25];
                    byte[] bArr11 = bArr8[i24];
                    bArr10[i25] = bArr11[i25];
                    bArr11[i25] = b10;
                }
                b2 = bArr8[i23][i23];
            }
            for (int i26 = 0; i26 < 8; i26++) {
                byte[] bArr12 = bArr8[i23];
                byte b11 = bArr12[i26];
                if (b11 != 0) {
                    int[] iArr3 = f8338b;
                    int[] iArr4 = f8339c;
                    bArr12[i26] = (byte) iArr3[((iArr4[b11 & 255] + 255) - iArr4[b2 & 255]) % 255];
                }
            }
            for (int i27 = 0; i27 < 4; i27++) {
                if (i23 != i27) {
                    for (int i28 = i23 + 1; i28 < 8; i28++) {
                        byte[] bArr13 = bArr8[i27];
                        bArr13[i28] = (byte) (bArr13[i28] ^ m9187a(bArr8[i23][i28], bArr13[i23]));
                    }
                    bArr8[i27][i23] = 0;
                }
            }
        }
        for (int i29 = 0; i29 < 4; i29++) {
            for (int i30 = 0; i30 < 4; i30++) {
                bArr9[i29][i30] = bArr8[i29][i30 + 4];
            }
        }
        for (int i31 = 0; i31 < 256; i31++) {
            byte b12 = f8340d[i31];
            f8342f[i31] = m9188a(b12, bArr7[0]);
            f8343g[i31] = m9188a(b12, bArr7[1]);
            f8344h[i31] = m9188a(b12, bArr7[2]);
            f8345i[i31] = m9188a(b12, bArr7[3]);
            byte b13 = f8341e[i31];
            f8346j[i31] = m9188a(b13, bArr9[0]);
            f8347k[i31] = m9188a(b13, bArr9[1]);
            f8348l[i31] = m9188a(b13, bArr9[2]);
            f8349m[i31] = m9188a(b13, bArr9[3]);
            f8350n[i31] = m9188a(i31, bArr9[0]);
            f8351o[i31] = m9188a(i31, bArr9[1]);
            f8352p[i31] = m9188a(i31, bArr9[2]);
            f8353q[i31] = m9188a(i31, bArr9[3]);
        }
        f8354r[0] = 1;
        int iM9187a = 1;
        for (int i32 = 1; i32 < 30; i32++) {
            iM9187a = m9187a(2, iM9187a);
            f8354r[i32] = (byte) iM9187a;
        }
        f8339c = null;
        f8338b = null;
    }

    /* renamed from: a */
    private static final int m9187a(int i9, int i10) {
        if (i9 == 0 || i10 == 0) {
            return 0;
        }
        int[] iArr = f8338b;
        int[] iArr2 = f8339c;
        return iArr[(iArr2[i9 & 255] + iArr2[i10 & 255]) % 255];
    }

    /* renamed from: b */
    public void m9196b(byte[] bArr, int i9, byte[] bArr2, int i10) {
        int i11;
        int i12 = ((bArr[i9 + 1] & 255) << 16) | (bArr[i9] << 24) | ((bArr[i9 + 2] & 255) << 8) | (bArr[i9 + 3] & 255);
        int[] iArr = this.f8358v;
        int i13 = i12 ^ iArr[4];
        int i14 = ((((bArr[i9 + 4] << 24) | ((bArr[i9 + 5] & 255) << 16)) | ((bArr[i9 + 6] & 255) << 8)) | (bArr[i9 + 7] & 255)) ^ iArr[5];
        int i15 = (((((bArr[i9 + 9] & 255) << 16) | (bArr[i9 + 8] << 24)) | ((bArr[i9 + 10] & 255) << 8)) | (bArr[i9 + 11] & 255)) ^ iArr[6];
        int i16 = (((((bArr[i9 + 13] & 255) << 16) | (bArr[i9 + 12] << 24)) | ((bArr[i9 + 14] & 255) << 8)) | (bArr[i9 + 15] & 255)) ^ iArr[7];
        if (this.f8355s) {
            int[] iArr2 = f8346j;
            int i17 = iArr2[i13 >>> 24];
            int[] iArr3 = f8347k;
            int i18 = i17 ^ iArr3[(i16 >>> 16) & 255];
            int[] iArr4 = f8348l;
            int i19 = i18 ^ iArr4[(i15 >>> 8) & 255];
            int[] iArr5 = f8349m;
            int i20 = (i19 ^ iArr5[i14 & 255]) ^ iArr[8];
            int i21 = (((iArr3[(i13 >>> 16) & 255] ^ iArr2[i14 >>> 24]) ^ iArr4[(i16 >>> 8) & 255]) ^ iArr5[i15 & 255]) ^ iArr[9];
            int i22 = (((iArr3[(i14 >>> 16) & 255] ^ iArr2[i15 >>> 24]) ^ iArr4[(i13 >>> 8) & 255]) ^ iArr5[i16 & 255]) ^ iArr[10];
            int i23 = (iArr5[i13 & 255] ^ (iArr4[(i14 >>> 8) & 255] ^ (iArr3[(i15 >>> 16) & 255] ^ iArr2[i16 >>> 24]))) ^ iArr[11];
            int i24 = (((iArr2[i20 >>> 24] ^ iArr3[(i23 >>> 16) & 255]) ^ iArr4[(i22 >>> 8) & 255]) ^ iArr5[i21 & 255]) ^ iArr[12];
            int i25 = (((iArr2[i21 >>> 24] ^ iArr3[(i20 >>> 16) & 255]) ^ iArr4[(i23 >>> 8) & 255]) ^ iArr5[i22 & 255]) ^ iArr[13];
            int i26 = (((iArr2[i22 >>> 24] ^ iArr3[(i21 >>> 16) & 255]) ^ iArr4[(i20 >>> 8) & 255]) ^ iArr5[i23 & 255]) ^ iArr[14];
            int i27 = (((iArr2[i23 >>> 24] ^ iArr3[(i22 >>> 16) & 255]) ^ iArr4[(i21 >>> 8) & 255]) ^ iArr5[i20 & 255]) ^ iArr[15];
            if (this.f8356t) {
                int i28 = (((iArr2[i24 >>> 24] ^ iArr3[(i27 >>> 16) & 255]) ^ iArr4[(i26 >>> 8) & 255]) ^ iArr5[i25 & 255]) ^ iArr[16];
                int i29 = (((iArr2[i25 >>> 24] ^ iArr3[(i24 >>> 16) & 255]) ^ iArr4[(i27 >>> 8) & 255]) ^ iArr5[i26 & 255]) ^ iArr[17];
                int i30 = (((iArr2[i26 >>> 24] ^ iArr3[(i25 >>> 16) & 255]) ^ iArr4[(i24 >>> 8) & 255]) ^ iArr5[i27 & 255]) ^ iArr[18];
                int i31 = (((iArr2[i27 >>> 24] ^ iArr3[(i26 >>> 16) & 255]) ^ iArr4[(i25 >>> 8) & 255]) ^ iArr5[i24 & 255]) ^ iArr[19];
                int i32 = (((iArr2[i28 >>> 24] ^ iArr3[(i31 >>> 16) & 255]) ^ iArr4[(i30 >>> 8) & 255]) ^ iArr5[i29 & 255]) ^ iArr[20];
                int i33 = (((iArr2[i29 >>> 24] ^ iArr3[(i28 >>> 16) & 255]) ^ iArr4[(i31 >>> 8) & 255]) ^ iArr5[i30 & 255]) ^ iArr[21];
                int i34 = (((iArr2[i30 >>> 24] ^ iArr3[(i29 >>> 16) & 255]) ^ iArr4[(i28 >>> 8) & 255]) ^ iArr5[i31 & 255]) ^ iArr[22];
                i16 = (((iArr2[i31 >>> 24] ^ iArr3[(i30 >>> 16) & 255]) ^ iArr4[(i29 >>> 8) & 255]) ^ iArr5[i28 & 255]) ^ iArr[23];
                i13 = i32;
                i14 = i33;
                i15 = i34;
                i11 = 24;
            } else {
                i16 = i27;
                i13 = i24;
                i14 = i25;
                i15 = i26;
                i11 = 16;
            }
        } else {
            i11 = 8;
        }
        int[] iArr6 = f8346j;
        int i35 = iArr6[i13 >>> 24];
        int[] iArr7 = f8347k;
        int i36 = i35 ^ iArr7[(i16 >>> 16) & 255];
        int[] iArr8 = f8348l;
        int i37 = i36 ^ iArr8[(i15 >>> 8) & 255];
        int[] iArr9 = f8349m;
        int i38 = (i37 ^ iArr9[i14 & 255]) ^ iArr[i11];
        int i39 = (((iArr7[(i13 >>> 16) & 255] ^ iArr6[i14 >>> 24]) ^ iArr8[(i16 >>> 8) & 255]) ^ iArr9[i15 & 255]) ^ iArr[i11 + 1];
        int i40 = (((iArr7[(i14 >>> 16) & 255] ^ iArr6[i15 >>> 24]) ^ iArr8[(i13 >>> 8) & 255]) ^ iArr9[i16 & 255]) ^ iArr[i11 + 2];
        int i41 = (iArr9[i13 & 255] ^ (iArr8[(i14 >>> 8) & 255] ^ (iArr7[(i15 >>> 16) & 255] ^ iArr6[i16 >>> 24]))) ^ iArr[i11 + 3];
        int i42 = iArr[i11 + 4] ^ (((iArr6[i38 >>> 24] ^ iArr7[(i41 >>> 16) & 255]) ^ iArr8[(i40 >>> 8) & 255]) ^ iArr9[i39 & 255]);
        int i43 = (((iArr6[i39 >>> 24] ^ iArr7[(i38 >>> 16) & 255]) ^ iArr8[(i41 >>> 8) & 255]) ^ iArr9[i40 & 255]) ^ iArr[i11 + 5];
        int i44 = (((iArr6[i40 >>> 24] ^ iArr7[(i39 >>> 16) & 255]) ^ iArr8[(i38 >>> 8) & 255]) ^ iArr9[i41 & 255]) ^ iArr[i11 + 6];
        int i45 = (((iArr6[i41 >>> 24] ^ iArr7[(i40 >>> 16) & 255]) ^ iArr8[(i39 >>> 8) & 255]) ^ iArr9[i38 & 255]) ^ iArr[i11 + 7];
        int i46 = iArr[i11 + 8] ^ (((iArr6[i42 >>> 24] ^ iArr7[(i45 >>> 16) & 255]) ^ iArr8[(i44 >>> 8) & 255]) ^ iArr9[i43 & 255]);
        int i47 = (((iArr6[i43 >>> 24] ^ iArr7[(i42 >>> 16) & 255]) ^ iArr8[(i45 >>> 8) & 255]) ^ iArr9[i44 & 255]) ^ iArr[i11 + 9];
        int i48 = (((iArr6[i44 >>> 24] ^ iArr7[(i43 >>> 16) & 255]) ^ iArr8[(i42 >>> 8) & 255]) ^ iArr9[i45 & 255]) ^ iArr[i11 + 10];
        int i49 = (((iArr6[i45 >>> 24] ^ iArr7[(i44 >>> 16) & 255]) ^ iArr8[(i43 >>> 8) & 255]) ^ iArr9[i42 & 255]) ^ iArr[i11 + 11];
        int i50 = iArr[i11 + 12] ^ (((iArr6[i46 >>> 24] ^ iArr7[(i49 >>> 16) & 255]) ^ iArr8[(i48 >>> 8) & 255]) ^ iArr9[i47 & 255]);
        int i51 = (((iArr6[i47 >>> 24] ^ iArr7[(i46 >>> 16) & 255]) ^ iArr8[(i49 >>> 8) & 255]) ^ iArr9[i48 & 255]) ^ iArr[i11 + 13];
        int i52 = (((iArr6[i48 >>> 24] ^ iArr7[(i47 >>> 16) & 255]) ^ iArr8[(i46 >>> 8) & 255]) ^ iArr9[i49 & 255]) ^ iArr[i11 + 14];
        int i53 = (((iArr6[i49 >>> 24] ^ iArr7[(i48 >>> 16) & 255]) ^ iArr8[(i47 >>> 8) & 255]) ^ iArr9[i46 & 255]) ^ iArr[i11 + 15];
        int i54 = iArr[i11 + 16] ^ (((iArr6[i50 >>> 24] ^ iArr7[(i53 >>> 16) & 255]) ^ iArr8[(i52 >>> 8) & 255]) ^ iArr9[i51 & 255]);
        int i55 = (((iArr6[i51 >>> 24] ^ iArr7[(i50 >>> 16) & 255]) ^ iArr8[(i53 >>> 8) & 255]) ^ iArr9[i52 & 255]) ^ iArr[i11 + 17];
        int i56 = (((iArr6[i52 >>> 24] ^ iArr7[(i51 >>> 16) & 255]) ^ iArr8[(i50 >>> 8) & 255]) ^ iArr9[i53 & 255]) ^ iArr[i11 + 18];
        int i57 = (((iArr6[i53 >>> 24] ^ iArr7[(i52 >>> 16) & 255]) ^ iArr8[(i51 >>> 8) & 255]) ^ iArr9[i50 & 255]) ^ iArr[i11 + 19];
        int i58 = iArr[i11 + 20] ^ (((iArr6[i54 >>> 24] ^ iArr7[(i57 >>> 16) & 255]) ^ iArr8[(i56 >>> 8) & 255]) ^ iArr9[i55 & 255]);
        int i59 = (((iArr6[i55 >>> 24] ^ iArr7[(i54 >>> 16) & 255]) ^ iArr8[(i57 >>> 8) & 255]) ^ iArr9[i56 & 255]) ^ iArr[i11 + 21];
        int i60 = (((iArr6[i56 >>> 24] ^ iArr7[(i55 >>> 16) & 255]) ^ iArr8[(i54 >>> 8) & 255]) ^ iArr9[i57 & 255]) ^ iArr[i11 + 22];
        int i61 = (((iArr6[i57 >>> 24] ^ iArr7[(i56 >>> 16) & 255]) ^ iArr8[(i55 >>> 8) & 255]) ^ iArr9[i54 & 255]) ^ iArr[i11 + 23];
        int i62 = iArr[i11 + 24] ^ (((iArr6[i58 >>> 24] ^ iArr7[(i61 >>> 16) & 255]) ^ iArr8[(i60 >>> 8) & 255]) ^ iArr9[i59 & 255]);
        int i63 = (((iArr6[i59 >>> 24] ^ iArr7[(i58 >>> 16) & 255]) ^ iArr8[(i61 >>> 8) & 255]) ^ iArr9[i60 & 255]) ^ iArr[i11 + 25];
        int i64 = (((iArr6[i60 >>> 24] ^ iArr7[(i59 >>> 16) & 255]) ^ iArr8[(i58 >>> 8) & 255]) ^ iArr9[i61 & 255]) ^ iArr[i11 + 26];
        int i65 = (((iArr6[i61 >>> 24] ^ iArr7[(i60 >>> 16) & 255]) ^ iArr8[(i59 >>> 8) & 255]) ^ iArr9[i58 & 255]) ^ iArr[i11 + 27];
        int i66 = iArr[i11 + 28] ^ (((iArr6[i62 >>> 24] ^ iArr7[(i65 >>> 16) & 255]) ^ iArr8[(i64 >>> 8) & 255]) ^ iArr9[i63 & 255]);
        int i67 = (((iArr6[i63 >>> 24] ^ iArr7[(i62 >>> 16) & 255]) ^ iArr8[(i65 >>> 8) & 255]) ^ iArr9[i64 & 255]) ^ iArr[i11 + 29];
        int i68 = (((iArr6[i64 >>> 24] ^ iArr7[(i63 >>> 16) & 255]) ^ iArr8[(i62 >>> 8) & 255]) ^ iArr9[i65 & 255]) ^ iArr[i11 + 30];
        int i69 = (((iArr6[i65 >>> 24] ^ iArr7[(i64 >>> 16) & 255]) ^ iArr8[(i63 >>> 8) & 255]) ^ iArr9[i62 & 255]) ^ iArr[i11 + 31];
        int i70 = iArr[i11 + 32] ^ (((iArr6[i66 >>> 24] ^ iArr7[(i69 >>> 16) & 255]) ^ iArr8[(i68 >>> 8) & 255]) ^ iArr9[i67 & 255]);
        int i71 = (((iArr6[i67 >>> 24] ^ iArr7[(i66 >>> 16) & 255]) ^ iArr8[(i69 >>> 8) & 255]) ^ iArr9[i68 & 255]) ^ iArr[i11 + 33];
        int i72 = (((iArr6[i68 >>> 24] ^ iArr7[(i67 >>> 16) & 255]) ^ iArr8[(i66 >>> 8) & 255]) ^ iArr9[i69 & 255]) ^ iArr[i11 + 34];
        int i73 = (((iArr6[i69 >>> 24] ^ iArr7[(i68 >>> 16) & 255]) ^ iArr8[(i67 >>> 8) & 255]) ^ iArr9[i66 & 255]) ^ iArr[i11 + 35];
        int i74 = iArr[0];
        byte[] bArr3 = f8341e;
        bArr2[i10] = (byte) (bArr3[i70 >>> 24] ^ (i74 >>> 24));
        bArr2[i10 + 1] = (byte) (bArr3[(i73 >>> 16) & 255] ^ (i74 >>> 16));
        bArr2[i10 + 2] = (byte) (bArr3[(i72 >>> 8) & 255] ^ (i74 >>> 8));
        bArr2[i10 + 3] = (byte) (i74 ^ bArr3[i71 & 255]);
        int i75 = iArr[1];
        bArr2[i10 + 4] = (byte) (bArr3[i71 >>> 24] ^ (i75 >>> 24));
        bArr2[i10 + 5] = (byte) (bArr3[(i70 >>> 16) & 255] ^ (i75 >>> 16));
        bArr2[i10 + 6] = (byte) (bArr3[(i73 >>> 8) & 255] ^ (i75 >>> 8));
        bArr2[i10 + 7] = (byte) (i75 ^ bArr3[i72 & 255]);
        int i76 = iArr[2];
        bArr2[i10 + 8] = (byte) (bArr3[i72 >>> 24] ^ (i76 >>> 24));
        bArr2[i10 + 9] = (byte) (bArr3[(i71 >>> 16) & 255] ^ (i76 >>> 16));
        bArr2[i10 + 10] = (byte) (bArr3[(i70 >>> 8) & 255] ^ (i76 >>> 8));
        bArr2[i10 + 11] = (byte) (i76 ^ bArr3[i73 & 255]);
        int i77 = iArr[3];
        bArr2[i10 + 12] = (byte) (bArr3[i73 >>> 24] ^ (i77 >>> 24));
        bArr2[i10 + 13] = (byte) (bArr3[(i72 >>> 16) & 255] ^ (i77 >>> 16));
        bArr2[i10 + 14] = (byte) (bArr3[(i71 >>> 8) & 255] ^ (i77 >>> 8));
        bArr2[i10 + 15] = (byte) (bArr3[i70 & 255] ^ i77);
    }

    /* renamed from: a */
    private static final int m9188a(int i9, byte[] bArr) {
        if (i9 == 0) {
            return 0;
        }
        int[] iArr = f8339c;
        int i10 = iArr[i9 & 255];
        byte b2 = bArr[0];
        int i11 = b2 != 0 ? f8338b[(iArr[b2 & 255] + i10) % 255] & 255 : 0;
        byte b10 = bArr[1];
        int i12 = b10 != 0 ? f8338b[(iArr[b10 & 255] + i10) % 255] & 255 : 0;
        byte b11 = bArr[2];
        int i13 = b11 != 0 ? f8338b[(iArr[b11 & 255] + i10) % 255] & 255 : 0;
        byte b12 = bArr[3];
        return (i11 << 24) | (i12 << 16) | (i13 << 8) | (b12 != 0 ? f8338b[(i10 + iArr[b12 & 255]) % 255] & 255 : 0);
    }

    /* renamed from: a */
    private void m9189a(boolean z9) {
        int[][] iArr = (int[][]) this.f8357u[z9 ? 1 : 0];
        int length = iArr.length;
        this.f8358v = new int[length * 4];
        for (int i9 = 0; i9 < length; i9++) {
            for (int i10 = 0; i10 < 4; i10++) {
                this.f8358v[(i9 * 4) + i10] = iArr[i9][i10];
            }
        }
        if (z9) {
            int[] iArr2 = this.f8358v;
            int i11 = iArr2[iArr2.length - 4];
            int i12 = iArr2[iArr2.length - 3];
            int i13 = iArr2[iArr2.length - 2];
            int i14 = iArr2[iArr2.length - 1];
            for (int length2 = iArr2.length - 1; length2 > 3; length2--) {
                int[] iArr3 = this.f8358v;
                iArr3[length2] = iArr3[length2 - 4];
            }
            int[] iArr4 = this.f8358v;
            iArr4[0] = i11;
            iArr4[1] = i12;
            iArr4[2] = i13;
            iArr4[3] = i14;
        }
        this.f8355s = length >= 13;
        this.f8356t = length == 15;
        this.f8359w = (length - 1) * 4;
    }

    /* renamed from: a */
    public void m9194a(boolean z9, String str, byte[] bArr) throws InvalidKeyException {
        if (m9190a(bArr.length)) {
            this.f8357u = m9191a(bArr);
            m9189a(z9);
        } else {
            throw new InvalidKeyException("Invalid AES key length: " + bArr.length + " bytes");
        }
    }

    /* renamed from: a */
    public void m9195a(byte[] bArr, int i9, byte[] bArr2, int i10) {
        int i11 = ((bArr[i9 + 1] & 255) << 16) | (bArr[i9] << 24) | ((bArr[i9 + 2] & 255) << 8) | (bArr[i9 + 3] & 255);
        int[] iArr = this.f8358v;
        int i12 = i11 ^ iArr[0];
        int i13 = ((((bArr[i9 + 4] << 24) | ((bArr[i9 + 5] & 255) << 16)) | ((bArr[i9 + 6] & 255) << 8)) | (bArr[i9 + 7] & 255)) ^ iArr[1];
        int i14 = (((((bArr[i9 + 9] & 255) << 16) | (bArr[i9 + 8] << 24)) | ((bArr[i9 + 10] & 255) << 8)) | (bArr[i9 + 11] & 255)) ^ iArr[2];
        int i15 = iArr[3] ^ (((((bArr[i9 + 13] & 255) << 16) | (bArr[i9 + 12] << 24)) | ((bArr[i9 + 14] & 255) << 8)) | (bArr[i9 + 15] & 255));
        int i16 = 4;
        while (i16 < this.f8359w) {
            int[] iArr2 = f8342f;
            int i17 = iArr2[i12 >>> 24];
            int[] iArr3 = f8343g;
            int i18 = i17 ^ iArr3[(i13 >>> 16) & 255];
            int[] iArr4 = f8344h;
            int i19 = i18 ^ iArr4[(i14 >>> 8) & 255];
            int[] iArr5 = f8345i;
            int i20 = i19 ^ iArr5[i15 & 255];
            int[] iArr6 = this.f8358v;
            int i21 = i20 ^ iArr6[i16];
            int i22 = iArr6[i16 + 1] ^ (((iArr2[i13 >>> 24] ^ iArr3[(i14 >>> 16) & 255]) ^ iArr4[(i15 >>> 8) & 255]) ^ iArr5[i12 & 255]);
            int i23 = ((iArr3[(i15 >>> 16) & 255] ^ iArr2[i14 >>> 24]) ^ iArr4[(i12 >>> 8) & 255]) ^ iArr5[i13 & 255];
            int i24 = i16 + 3;
            int i25 = i23 ^ iArr6[i16 + 2];
            i16 += 4;
            i15 = iArr6[i24] ^ (((iArr3[(i12 >>> 16) & 255] ^ iArr2[i15 >>> 24]) ^ iArr4[(i13 >>> 8) & 255]) ^ iArr5[i14 & 255]);
            i14 = i25;
            i12 = i21;
            i13 = i22;
        }
        int[] iArr7 = this.f8358v;
        int i26 = iArr7[i16];
        byte[] bArr3 = f8340d;
        bArr2[i10] = (byte) (bArr3[i12 >>> 24] ^ (i26 >>> 24));
        bArr2[i10 + 1] = (byte) (bArr3[(i13 >>> 16) & 255] ^ (i26 >>> 16));
        bArr2[i10 + 2] = (byte) (bArr3[(i14 >>> 8) & 255] ^ (i26 >>> 8));
        bArr2[i10 + 3] = (byte) (i26 ^ bArr3[i15 & 255]);
        int i27 = iArr7[i16 + 1];
        bArr2[i10 + 4] = (byte) (bArr3[i13 >>> 24] ^ (i27 >>> 24));
        bArr2[i10 + 5] = (byte) (bArr3[(i14 >>> 16) & 255] ^ (i27 >>> 16));
        bArr2[i10 + 6] = (byte) (bArr3[(i15 >>> 8) & 255] ^ (i27 >>> 8));
        bArr2[i10 + 7] = (byte) (i27 ^ bArr3[i12 & 255]);
        int i28 = iArr7[i16 + 2];
        bArr2[i10 + 8] = (byte) (bArr3[i14 >>> 24] ^ (i28 >>> 24));
        bArr2[i10 + 9] = (byte) (bArr3[(i15 >>> 16) & 255] ^ (i28 >>> 16));
        bArr2[i10 + 10] = (byte) (bArr3[(i12 >>> 8) & 255] ^ (i28 >>> 8));
        bArr2[i10 + 11] = (byte) (i28 ^ bArr3[i13 & 255]);
        int i29 = iArr7[i16 + 3];
        bArr2[i10 + 12] = (byte) (bArr3[i15 >>> 24] ^ (i29 >>> 24));
        bArr2[i10 + 13] = (byte) (bArr3[(i12 >>> 16) & 255] ^ (i29 >>> 16));
        bArr2[i10 + 14] = (byte) (bArr3[(i13 >>> 8) & 255] ^ (i29 >>> 8));
        bArr2[i10 + 15] = (byte) (bArr3[i14 & 255] ^ i29);
    }

    /* renamed from: a */
    public static final boolean m9190a(int i9) {
        int i10 = 0;
        while (true) {
            int[] iArr = InterfaceC4067a.f8337a;
            if (i10 >= iArr.length) {
                return false;
            }
            if (i9 == iArr[i10]) {
                return true;
            }
            i10++;
        }
    }

    /* renamed from: a */
    private static Object[] m9191a(byte[] bArr) throws InvalidKeyException {
        int i9;
        int i10;
        if (bArr == null) {
            throw new InvalidKeyException("Empty key");
        }
        if (m9190a(bArr.length)) {
            int iM9192b = m9192b(bArr.length);
            int i11 = iM9192b + 1;
            int i12 = i11 * 4;
            char c10 = 0;
            Class cls = Integer.TYPE;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) cls, i11, 4);
            int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) cls, i11, 4);
            int length = bArr.length / 4;
            int[] iArr3 = new int[length];
            int i13 = 0;
            int i14 = 0;
            while (true) {
                i9 = 8;
                if (i13 >= length) {
                    break;
                }
                iArr3[i13] = ((bArr[i14 + 2] & 255) << 8) | (bArr[i14] << 24) | ((bArr[i14 + 1] & 255) << 16) | (bArr[i14 + 3] & 255);
                i13++;
                i14 += 4;
            }
            int i15 = 0;
            int i16 = 0;
            while (i15 < length && i16 < i12) {
                int i17 = i16 / 4;
                int i18 = i16 % 4;
                iArr[i17][i18] = iArr3[i15];
                iArr2[iM9192b - i17][i18] = iArr3[i15];
                i15++;
                i16++;
            }
            int i19 = 0;
            while (i16 < i12) {
                int i20 = iArr3[length - 1];
                int i21 = iArr3[c10];
                byte[] bArr2 = f8340d;
                int i22 = (((bArr2[(i20 >>> 16) & 255] << 24) ^ ((bArr2[(i20 >>> 8) & 255] & 255) << 16)) ^ ((bArr2[i20 & 255] & 255) << i9)) ^ (bArr2[i20 >>> 24] & 255);
                int i23 = i19 + 1;
                iArr3[0] = ((f8354r[i19] << 24) ^ i22) ^ i21;
                int i24 = 1;
                int i25 = 0;
                if (length != i9) {
                    while (i24 < length) {
                        iArr3[i24] = iArr3[i24] ^ iArr3[i25];
                        i24++;
                        i25++;
                    }
                } else {
                    while (true) {
                        i10 = length / 2;
                        if (i24 >= i10) {
                            break;
                        }
                        iArr3[i24] = iArr3[i24] ^ iArr3[i25];
                        i24++;
                        i25++;
                    }
                    int i26 = iArr3[i10 - 1];
                    int i27 = iArr3[i10];
                    byte[] bArr3 = f8340d;
                    iArr3[i10] = ((bArr3[i26 >>> 24] << 24) ^ ((((bArr3[(i26 >>> 8) & 255] & 255) << 8) ^ (bArr3[i26 & 255] & 255)) ^ ((bArr3[(i26 >>> 16) & 255] & 255) << 16))) ^ i27;
                    int i28 = i10 + 1;
                    while (i28 < length) {
                        iArr3[i28] = iArr3[i28] ^ iArr3[i10];
                        i28++;
                        i10++;
                    }
                }
                int i29 = 0;
                while (i29 < length && i16 < i12) {
                    int i30 = i16 / 4;
                    int i31 = i16 % 4;
                    iArr[i30][i31] = iArr3[i29];
                    iArr2[iM9192b - i30][i31] = iArr3[i29];
                    i29++;
                    i16++;
                }
                i19 = i23;
                c10 = 0;
                i9 = 8;
            }
            for (int i32 = 1; i32 < iM9192b; i32++) {
                for (int i33 = 0; i33 < 4; i33++) {
                    int[] iArr4 = iArr2[i32];
                    int i34 = iArr4[i33];
                    iArr4[i33] = f8353q[i34 & 255] ^ ((f8350n[(i34 >>> 24) & 255] ^ f8351o[(i34 >>> 16) & 255]) ^ f8352p[(i34 >>> 8) & 255]);
                }
            }
            return new Object[]{iArr, iArr2};
        }
        throw new InvalidKeyException("Invalid AES key length: " + bArr.length + " bytes");
    }
}
