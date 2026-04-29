package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.InterfaceC3351j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3753x {

    /* renamed from: a */
    public static final long f7227a = -3750763034362895579L;

    /* renamed from: b */
    public static final long f7228b = 1099511628211L;

    /* renamed from: a */
    public static long m7964a(String str) {
        if (C3359l.f6161f && str.length() <= 8) {
            int i9 = 0;
            while (true) {
                if (i9 < str.length()) {
                    char cCharAt = str.charAt(i9);
                    if (cCharAt > 255 || (i9 == 0 && cCharAt == 0)) {
                        break;
                    }
                    i9++;
                } else {
                    int length = str.length() - 1;
                    long jCharAt = 0;
                    while (length >= 0) {
                        jCharAt = length == str.length() + (-1) ? (byte) r7 : (jCharAt << 8) + str.charAt(length);
                        length--;
                    }
                    if (jCharAt != 0) {
                        return jCharAt;
                    }
                }
            }
        }
        long jCharAt2 = -3750763034362895579L;
        for (int i10 = 0; i10 < str.length(); i10++) {
            jCharAt2 = (jCharAt2 ^ str.charAt(i10)) * 1099511628211L;
        }
        return jCharAt2;
    }

    /* renamed from: b */
    public static long m7965b(byte... bArr) {
        byte b2;
        long j9;
        int i9;
        int i10;
        byte b10;
        char c10;
        long j10;
        long j11;
        byte b11;
        if (C3359l.f6161f && bArr.length > 0 && bArr.length <= 8 && (b2 = bArr[0]) != 0) {
            switch (bArr.length) {
                case 1:
                    j9 = b2;
                    break;
                case 2:
                    i9 = bArr[1] << 8;
                    j9 = i9 + (b2 & 255);
                    break;
                case 3:
                    i10 = bArr[2] << InterfaceC3351j.a.f6093a0;
                    b10 = bArr[1];
                    i9 = i10 + ((b10 & 255) << 8);
                    j9 = i9 + (b2 & 255);
                    break;
                case 4:
                    i10 = (bArr[3] << 24) + ((bArr[2] & 255) << 16);
                    b10 = bArr[1];
                    i9 = i10 + ((b10 & 255) << 8);
                    j9 = i9 + (b2 & 255);
                    break;
                case 5:
                    c10 = '\b';
                    j10 = (bArr[4] << 32) + ((bArr[3] & 255) << 24) + ((bArr[2] & 255) << 16);
                    j11 = b2;
                    j9 = j10 + ((j11 & 255) << c10) + (b2 & 255);
                    break;
                case 6:
                    c10 = '\b';
                    j10 = (bArr[5] << 40) + ((bArr[4] & 255) << 32) + ((bArr[3] & 255) << 24) + ((bArr[2] & 255) << 16);
                    b11 = bArr[1];
                    j11 = b11;
                    j9 = j10 + ((j11 & 255) << c10) + (b2 & 255);
                    break;
                case 7:
                    c10 = '\b';
                    j10 = (bArr[6] << 48) + ((bArr[5] & 255) << 40) + ((bArr[4] & 255) << 32) + ((bArr[3] & 255) << 24) + ((bArr[2] & 255) << 16);
                    b11 = bArr[1];
                    j11 = b11;
                    j9 = j10 + ((j11 & 255) << c10) + (b2 & 255);
                    break;
                case 8:
                    c10 = '\b';
                    j10 = (bArr[7] << 56) + ((bArr[6] & 255) << 48) + ((bArr[5] & 255) << 40) + ((bArr[4] & 255) << 32) + ((bArr[3] & 255) << 24) + ((bArr[2] & 255) << 16);
                    b11 = bArr[1];
                    j11 = b11;
                    j9 = j10 + ((j11 & 255) << c10) + (b2 & 255);
                    break;
                default:
                    j9 = 0;
                    break;
            }
            if (j9 != 0) {
                return j9;
            }
        }
        long j12 = -3750763034362895579L;
        for (byte b12 : bArr) {
            j12 = (j12 ^ ((char) b12)) * 1099511628211L;
        }
        return j12;
    }

    /* renamed from: c */
    public static long m7966c(String str) {
        if (C3359l.f6161f) {
            int i9 = 0;
            int i10 = 0;
            while (true) {
                if (i9 < str.length()) {
                    char cCharAt = str.charAt(i9);
                    if (cCharAt > 255 || (i9 == 0 && cCharAt == 0)) {
                        break;
                    }
                    if (cCharAt == '-' || cCharAt == '_') {
                        i10++;
                    }
                    i9++;
                } else if (str.length() - i10 <= 8) {
                    long j9 = 0;
                    int i11 = 0;
                    for (int length = str.length() - 1; length >= 0; length--) {
                        char cCharAt2 = str.charAt(length);
                        if (cCharAt2 != '-' && cCharAt2 != '_') {
                            if (cCharAt2 >= 'A' && cCharAt2 <= 'Z') {
                                cCharAt2 = (char) (cCharAt2 + ' ');
                            }
                            j9 = i11 == 0 ? (byte) cCharAt2 : (j9 << 8) + cCharAt2;
                            i11++;
                        }
                    }
                    if (j9 != 0) {
                        return j9;
                    }
                }
            }
        }
        long j10 = -3750763034362895579L;
        for (int i12 = 0; i12 < str.length(); i12++) {
            char cCharAt3 = str.charAt(i12);
            if (cCharAt3 != '-' && cCharAt3 != '_') {
                if (cCharAt3 >= 'A' && cCharAt3 <= 'Z') {
                    cCharAt3 = (char) (cCharAt3 + ' ');
                }
                j10 = (j10 ^ cCharAt3) * 1099511628211L;
            }
        }
        return j10;
    }
}
