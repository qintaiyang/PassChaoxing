package com.googlecode.mp4parser.h264;

import java.nio.ShortBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Debug {
    public static final boolean debug = false;

    public static void print(int i11) {
    }

    public static final void print8x8(int[] iArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < 8; i12++) {
            for (int i13 = 0; i13 < 8; i13++) {
                System.out.printf("%3d, ", Integer.valueOf(iArr[i11]));
                i11++;
            }
            System.out.println();
        }
    }

    public static void print(String str) {
    }

    public static void print(short[] sArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < 8; i12++) {
            for (int i13 = 0; i13 < 8; i13++) {
                System.out.printf("%3d, ", Short.valueOf(sArr[i11]));
                i11++;
            }
            System.out.println();
        }
    }

    public static final void print8x8(short[] sArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < 8; i12++) {
            for (int i13 = 0; i13 < 8; i13++) {
                System.out.printf("%3d, ", Short.valueOf(sArr[i11]));
                i11++;
            }
            System.out.println();
        }
    }

    public static final void print8x8(ShortBuffer shortBuffer) {
        for (int i11 = 0; i11 < 8; i11++) {
            for (int i12 = 0; i12 < 8; i12++) {
                System.out.printf("%3d, ", Short.valueOf(shortBuffer.get()));
            }
            System.out.println();
        }
    }

    public static void println(String str) {
    }

    public static void trace(String str, Object... objArr) {
    }
}
