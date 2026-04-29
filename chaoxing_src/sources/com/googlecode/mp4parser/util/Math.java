package com.googlecode.mp4parser.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Math {
    public static long gcd(long j11, long j12) {
        while (true) {
            long j13 = j12;
            long j14 = j11;
            j11 = j13;
            if (j11 <= 0) {
                return j14;
            }
            j12 = j14 % j11;
        }
    }

    public static long lcm(long j11, long j12) {
        return j11 * (j12 / gcd(j11, j12));
    }

    public static int gcd(int i11, int i12) {
        while (true) {
            int i13 = i12;
            int i14 = i11;
            i11 = i13;
            if (i11 <= 0) {
                return i14;
            }
            i12 = i14 % i11;
        }
    }

    public static int lcm(int i11, int i12) {
        return i11 * (i12 / gcd(i11, i12));
    }
}
