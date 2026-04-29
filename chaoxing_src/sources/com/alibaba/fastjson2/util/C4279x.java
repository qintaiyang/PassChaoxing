package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.C3885l;
import io.noties.markwon.ext.latex.C34207e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4279x {

    /* renamed from: a */
    public static final long f8954a = -3750763034362895579L;

    /* renamed from: b */
    public static final long f8955b = 1099511628211L;

    /* renamed from: a */
    public static long m11246a(String str) {
        if (C3885l.f7888f && str.length() <= 8) {
            int i11 = 0;
            while (true) {
                if (i11 < str.length()) {
                    char cCharAt = str.charAt(i11);
                    if (cCharAt > 255 || (i11 == 0 && cCharAt == 0)) {
                        break;
                    }
                    i11++;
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
        for (int i12 = 0; i12 < str.length(); i12++) {
            jCharAt2 = (jCharAt2 ^ str.charAt(i12)) * 1099511628211L;
        }
        return jCharAt2;
    }

    /* renamed from: b */
    public static long m11247b(byte... bArr) {
        byte b11;
        long j11;
        int i11;
        int i12;
        byte b12;
        char c11;
        long j12;
        long j13;
        byte b13;
        if (C3885l.f7888f && bArr.length > 0 && bArr.length <= 8 && (b11 = bArr[0]) != 0) {
            switch (bArr.length) {
                case 1:
                    j11 = b11;
                    break;
                case 2:
                    i11 = bArr[1] << 8;
                    j11 = i11 + (b11 & 255);
                    break;
                case 3:
                    i12 = bArr[2] << 16;
                    b12 = bArr[1];
                    i11 = i12 + ((b12 & 255) << 8);
                    j11 = i11 + (b11 & 255);
                    break;
                case 4:
                    i12 = (bArr[3] << 24) + ((bArr[2] & 255) << 16);
                    b12 = bArr[1];
                    i11 = i12 + ((b12 & 255) << 8);
                    j11 = i11 + (b11 & 255);
                    break;
                case 5:
                    c11 = '\b';
                    j12 = (bArr[4] << 32) + ((bArr[3] & 255) << 24) + ((bArr[2] & 255) << 16);
                    j13 = b11;
                    j11 = j12 + ((j13 & 255) << c11) + (b11 & 255);
                    break;
                case 6:
                    c11 = '\b';
                    j12 = (bArr[5] << 40) + ((bArr[4] & 255) << 32) + ((bArr[3] & 255) << 24) + ((bArr[2] & 255) << 16);
                    b13 = bArr[1];
                    j13 = b13;
                    j11 = j12 + ((j13 & 255) << c11) + (b11 & 255);
                    break;
                case 7:
                    c11 = '\b';
                    j12 = (bArr[6] << 48) + ((bArr[5] & 255) << 40) + ((bArr[4] & 255) << 32) + ((bArr[3] & 255) << 24) + ((bArr[2] & 255) << 16);
                    b13 = bArr[1];
                    j13 = b13;
                    j11 = j12 + ((j13 & 255) << c11) + (b11 & 255);
                    break;
                case 8:
                    c11 = '\b';
                    j12 = (bArr[7] << 56) + ((bArr[6] & 255) << 48) + ((bArr[5] & 255) << 40) + ((bArr[4] & 255) << 32) + ((bArr[3] & 255) << 24) + ((bArr[2] & 255) << 16);
                    b13 = bArr[1];
                    j13 = b13;
                    j11 = j12 + ((j13 & 255) << c11) + (b11 & 255);
                    break;
                default:
                    j11 = 0;
                    break;
            }
            if (j11 != 0) {
                return j11;
            }
        }
        long j14 = -3750763034362895579L;
        for (byte b14 : bArr) {
            j14 = (j14 ^ ((char) b14)) * 1099511628211L;
        }
        return j14;
    }

    /* renamed from: c */
    public static long m11248c(String str) {
        if (C3885l.f7888f) {
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (i11 < str.length()) {
                    char cCharAt = str.charAt(i11);
                    if (cCharAt > 255 || (i11 == 0 && cCharAt == 0)) {
                        break;
                    }
                    if (cCharAt == '-' || cCharAt == '_') {
                        i12++;
                    }
                    i11++;
                } else if (str.length() - i12 <= 8) {
                    long j11 = 0;
                    int i13 = 0;
                    for (int length = str.length() - 1; length >= 0; length--) {
                        char cCharAt2 = str.charAt(length);
                        if (cCharAt2 != '-' && cCharAt2 != '_') {
                            if (cCharAt2 >= 'A' && cCharAt2 <= 'Z') {
                                cCharAt2 = (char) (cCharAt2 + C34207e.f129636e);
                            }
                            j11 = i13 == 0 ? (byte) cCharAt2 : (j11 << 8) + cCharAt2;
                            i13++;
                        }
                    }
                    if (j11 != 0) {
                        return j11;
                    }
                }
            }
        }
        long j12 = -3750763034362895579L;
        for (int i14 = 0; i14 < str.length(); i14++) {
            char cCharAt3 = str.charAt(i14);
            if (cCharAt3 != '-' && cCharAt3 != '_') {
                if (cCharAt3 >= 'A' && cCharAt3 <= 'Z') {
                    cCharAt3 = (char) (cCharAt3 + C34207e.f129636e);
                }
                j12 = (j12 ^ cCharAt3) * 1099511628211L;
            }
        }
        return j12;
    }
}
