package com.hyphenate.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PerfUtils {
    public static int getSpeed(long j11, long j12) {
        return (int) (j11 / (j12 / 1000));
    }

    public static int getTimeSpendSecond(long j11) {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - j11);
        if (iCurrentTimeMillis == 0) {
            return 1;
        }
        return iCurrentTimeMillis;
    }
}
