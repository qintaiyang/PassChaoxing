package com.iflytek.cloud.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class VolumeUtil {
    public static int computeVolume(byte[] bArr, int i11) {
        int i12;
        if (bArr == null || i11 <= 2) {
            return 0;
        }
        int i13 = i11 / 2;
        long j11 = 0;
        long j12 = 0;
        int i14 = 0;
        while (true) {
            i12 = (i13 * 2) - 1;
            if (i14 >= i12) {
                break;
            }
            j12 += bArr[i14] + (bArr[i14 + 1] * 256);
            i14 += 2;
        }
        long j13 = i13;
        long j14 = j12 / j13;
        for (int i15 = 0; i15 < i12; i15 += 2) {
            int i16 = (int) ((bArr[i15] + (bArr[i15 + 1] * 256)) - j14);
            j11 += (i16 * i16) >> 9;
        }
        long j15 = j11 / j13;
        if (j15 < 329) {
            return 0;
        }
        if (j15 < 421) {
            return 1;
        }
        if (j15 < 543) {
            return 2;
        }
        if (j15 < 694) {
            return 3;
        }
        if (j15 < 895) {
            return 4;
        }
        if (j15 < 1146) {
            return 5;
        }
        if (j15 < 1476) {
            return 6;
        }
        if (j15 < 1890) {
            return 7;
        }
        if (j15 < 2433) {
            return 8;
        }
        if (j15 < 3118) {
            return 9;
        }
        if (j15 < 4011) {
            return 10;
        }
        if (j15 < 5142) {
            return 11;
        }
        if (j15 < 6612) {
            return 12;
        }
        if (j15 < 8478) {
            return 13;
        }
        if (j15 < 10900) {
            return 14;
        }
        if (j15 < 13982) {
            return 15;
        }
        if (j15 < 17968) {
            return 16;
        }
        if (j15 < 23054) {
            return 17;
        }
        if (j15 < 29620) {
            return 18;
        }
        if (j15 < 38014) {
            return 19;
        }
        if (j15 < 48828) {
            return 20;
        }
        if (j15 < 62654) {
            return 21;
        }
        if (j15 < 80491) {
            return 22;
        }
        if (j15 < 103294) {
            return 23;
        }
        if (j15 < 132686) {
            return 24;
        }
        if (j15 < 170366) {
            return 25;
        }
        if (j15 < 218728) {
            return 26;
        }
        return j15 < 280830 ? 27 : 30;
    }
}
