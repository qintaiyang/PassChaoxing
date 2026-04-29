package com.baidu.lbsapi.auth;

import androidx.core.view.MotionEventCompat;
import com.alibaba.fastjson2.InterfaceC3351j;
import java.io.UnsupportedEncodingException;

/* renamed from: com.baidu.lbsapi.auth.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4114c {

    /* renamed from: a */
    private static final byte[] f8589a = {65, 66, 67, InterfaceC3351j.a.f6107h0, 69, 70, InterfaceC3351j.a.f6109i0, InterfaceC3351j.a.f6111j0, 73, InterfaceC3351j.a.f6123p0, 75, 76, InterfaceC3351j.a.f6125q0, InterfaceC3351j.a.f6127r0, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, InterfaceC3351j.a.f6129s0, 106, 107, 108, InterfaceC3351j.a.f6131t0, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, InterfaceC3351j.a.f6137w0, InterfaceC3351j.a.f6139x0, InterfaceC3351j.a.f6141y0, InterfaceC3351j.a.f6099d0, 49, 50, 51, 52, 53, 54, 55, InterfaceC3351j.a.f6101e0, 57, 43, InterfaceC3351j.a.f6097c0};

    /* renamed from: a */
    public static String m9430a(byte[] bArr, String str) throws UnsupportedEncodingException {
        int length = (bArr.length * 4) / 3;
        byte[] bArr2 = new byte[length + (length / 76) + 3];
        int length2 = bArr.length - (bArr.length % 3);
        int i9 = 0;
        for (int i10 = 0; i10 < length2; i10 += 3) {
            byte[] bArr3 = f8589a;
            bArr2[i9] = bArr3[(bArr[i10] & 255) >> 2];
            int i11 = i10 + 1;
            bArr2[i9 + 1] = bArr3[((bArr[i10] & 3) << 4) | ((bArr[i11] & 255) >> 4)];
            int i12 = i9 + 3;
            int i13 = i10 + 2;
            bArr2[i9 + 2] = bArr3[((bArr[i11] & 15) << 2) | ((bArr[i13] & 255) >> 6)];
            i9 += 4;
            bArr2[i12] = bArr3[bArr[i13] & InterfaceC3351j.a.f6103f0];
        }
        int length3 = bArr.length % 3;
        if (length3 == 1) {
            byte[] bArr4 = f8589a;
            bArr2[i9] = bArr4[(bArr[length2] & 255) >> 2];
            bArr2[i9 + 1] = bArr4[(bArr[length2] & 3) << 4];
            int i14 = i9 + 3;
            bArr2[i9 + 2] = 61;
            i9 += 4;
            bArr2[i14] = 61;
        } else if (length3 == 2) {
            byte[] bArr5 = f8589a;
            bArr2[i9] = bArr5[(bArr[length2] & 255) >> 2];
            int i15 = (bArr[length2] & 3) << 4;
            int i16 = length2 + 1;
            bArr2[i9 + 1] = bArr5[((bArr[i16] & 255) >> 4) | i15];
            int i17 = i9 + 3;
            bArr2[i9 + 2] = bArr5[(bArr[i16] & 15) << 2];
            i9 += 4;
            bArr2[i17] = 61;
        }
        return new String(bArr2, 0, i9, str);
    }

    /* renamed from: a */
    public static byte[] m9431a(byte[] bArr) {
        return m9432a(bArr, bArr.length);
    }

    /* renamed from: a */
    public static byte[] m9432a(byte[] bArr, int i9) {
        byte b2;
        int i10;
        int i11 = (i9 / 4) * 3;
        if (i11 == 0) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[i11];
        int i12 = i9;
        int i13 = 0;
        while (true) {
            byte b10 = bArr[i12 - 1];
            b2 = 10;
            if (b10 != 10 && b10 != 13 && b10 != 32 && b10 != 9) {
                if (b10 != 61) {
                    break;
                }
                i13++;
            }
            i12--;
        }
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i14 < i12) {
            byte b11 = bArr[i14];
            if (b11 != b2 && b11 != 13 && b11 != 32 && b11 != 9) {
                if (b11 >= 65 && b11 <= 90) {
                    i10 = b11 + InterfaceC3351j.a.f6075J;
                } else if (b11 >= 97 && b11 <= 122) {
                    i10 = b11 + InterfaceC3351j.a.f6068D;
                } else if (b11 >= 48 && b11 <= 57) {
                    i10 = b11 + 4;
                } else if (b11 == 43) {
                    i10 = 62;
                } else {
                    if (b11 != 47) {
                        return null;
                    }
                    i10 = 63;
                }
                i15 = ((byte) i10) | (i15 << 6);
                if (i17 % 4 == 3) {
                    bArr2[i16] = (byte) ((16711680 & i15) >> 16);
                    int i18 = i16 + 2;
                    bArr2[i16 + 1] = (byte) ((65280 & i15) >> 8);
                    i16 += 3;
                    bArr2[i18] = (byte) (i15 & 255);
                }
                i17++;
            }
            i14++;
            b2 = 10;
        }
        if (i13 > 0) {
            int i19 = i15 << (i13 * 6);
            int i20 = i16 + 1;
            bArr2[i16] = (byte) ((i19 & 16711680) >> 16);
            if (i13 == 1) {
                i16 += 2;
                bArr2[i20] = (byte) ((i19 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
            } else {
                i16 = i20;
            }
        }
        byte[] bArr3 = new byte[i16];
        System.arraycopy(bArr2, 0, bArr3, 0, i16);
        return bArr3;
    }
}
