package com.baidu.speech.utils.cuid.security;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.io.UnsupportedEncodingException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class Base64 {
    private static final byte[] MAP = {65, 66, 67, 68, 69, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, InterfaceC3877j.a.f7836i0, InterfaceC3877j.a.f7838j0, 73, InterfaceC3877j.a.f7850p0, 75, 76, 77, 78, ASN1.TAG_ApplIdentifier, 80, ASN1.TAG_ApplPath, 82, 83, 84, 85, 86, 87, 88, 89, 90, ASN1.TAG_ApplTemplate, 98, ISO7816.SW1_63, 100, 101, 102, 103, 104, InterfaceC3877j.a.f7856s0, 106, 107, 108, InterfaceC3877j.a.f7858t0, 110, 111, ISO7816.INS_MANAGE_CHANNEL, 113, 114, 115, 116, 117, 118, 119, InterfaceC3877j.a.f7864w0, InterfaceC3877j.a.f7866x0, InterfaceC3877j.a.f7868y0, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, InterfaceC3877j.a.f7824c0};

    public static byte[] decode(byte[] bArr) {
        return decode(bArr, bArr.length);
    }

    public static String encode(byte[] bArr, String str) throws UnsupportedEncodingException {
        int length = (bArr.length * 4) / 3;
        byte[] bArr2 = new byte[length + (length / 76) + 3];
        int length2 = bArr.length - (bArr.length % 3);
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < length2; i13 += 3) {
            byte[] bArr3 = MAP;
            bArr2[i11] = bArr3[(bArr[i13] & 255) >> 2];
            int i14 = i13 + 1;
            bArr2[i11 + 1] = bArr3[((bArr[i13] & 3) << 4) | ((bArr[i14] & 255) >> 4)];
            int i15 = i13 + 2;
            bArr2[i11 + 2] = bArr3[((bArr[i14] & 15) << 2) | ((bArr[i15] & 255) >> 6)];
            int i16 = i11 + 4;
            bArr2[i11 + 3] = bArr3[bArr[i15] & 63];
            if ((i16 - i12) % 76 != 0 || i16 == 0) {
                i11 = i16;
            } else {
                i11 += 5;
                bArr2[i16] = 10;
                i12++;
            }
        }
        int length3 = bArr.length % 3;
        if (length3 == 1) {
            byte[] bArr4 = MAP;
            bArr2[i11] = bArr4[(bArr[length2] & 255) >> 2];
            bArr2[i11 + 1] = bArr4[(bArr[length2] & 3) << 4];
            int i17 = i11 + 3;
            bArr2[i11 + 2] = kotlin.p721io.encoding.Base64.f133528k;
            i11 += 4;
            bArr2[i17] = kotlin.p721io.encoding.Base64.f133528k;
        } else if (length3 == 2) {
            byte[] bArr5 = MAP;
            bArr2[i11] = bArr5[(bArr[length2] & 255) >> 2];
            int i18 = (bArr[length2] & 3) << 4;
            int i19 = length2 + 1;
            bArr2[i11 + 1] = bArr5[((bArr[i19] & 255) >> 4) | i18];
            int i21 = i11 + 3;
            bArr2[i11 + 2] = bArr5[(bArr[i19] & 15) << 2];
            i11 += 4;
            bArr2[i21] = kotlin.p721io.encoding.Base64.f133528k;
        }
        return new String(bArr2, 0, i11, str);
    }

    public static byte[] decode(byte[] bArr, int i11) {
        byte b11;
        int i12;
        int i13 = (i11 / 4) * 3;
        if (i13 == 0) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[i13];
        int i14 = i11;
        int i15 = 0;
        while (true) {
            byte b12 = bArr[i14 - 1];
            b11 = 10;
            if (b12 != 10 && b12 != 13 && b12 != 32 && b12 != 9) {
                if (b12 != 61) {
                    break;
                }
                i15++;
            }
            i14--;
        }
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (i16 < i14) {
            byte b13 = bArr[i16];
            if (b13 != b11 && b13 != 13 && b13 != 32 && b13 != 9) {
                if (b13 >= 65 && b13 <= 90) {
                    i12 = b13 + InterfaceC3877j.a.f7802J;
                } else if (b13 >= 97 && b13 <= 122) {
                    i12 = b13 + InterfaceC3877j.a.f7795D;
                } else if (b13 >= 48 && b13 <= 57) {
                    i12 = b13 + 4;
                } else if (b13 == 43) {
                    i12 = 62;
                } else {
                    if (b13 != 47) {
                        return null;
                    }
                    i12 = 63;
                }
                i17 = ((byte) i12) | (i17 << 6);
                if (i19 % 4 == 3) {
                    bArr2[i18] = (byte) ((16711680 & i17) >> 16);
                    int i21 = i18 + 2;
                    bArr2[i18 + 1] = (byte) ((65280 & i17) >> 8);
                    i18 += 3;
                    bArr2[i21] = (byte) (i17 & 255);
                }
                i19++;
            }
            i16++;
            b11 = 10;
        }
        if (i15 > 0) {
            int i22 = i17 << (i15 * 6);
            int i23 = i18 + 1;
            bArr2[i18] = (byte) ((i22 & 16711680) >> 16);
            if (i15 == 1) {
                i18 += 2;
                bArr2[i23] = (byte) ((i22 & 65280) >> 8);
            } else {
                i18 = i23;
            }
        }
        byte[] bArr3 = new byte[i18];
        System.arraycopy(bArr2, 0, bArr3, 0, i18);
        return bArr3;
    }

    private Base64() {
    }
}
