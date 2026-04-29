package com.hyphenate.chat.adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAStatisticsManager extends EMABase {
    public native EMAMessageStatistics nativeGetMsgStatistics(String str);

    public native boolean nativeRemoveMsgStatisticsBeforeTime(long j11);

    public native int nativeSearchMsgStatisticsNumber(long j11, long j12, int i11, int i12);

    public native long nativeSearchMsgStatisticsSize(long j11, long j12, int i11, int i12);

    public EMAMessageStatistics getMsgStatistics(String str) {
        return nativeGetMsgStatistics(str);
    }

    public boolean removeMsgStatisticsBeforeTime(long j11) {
        return nativeRemoveMsgStatisticsBeforeTime(j11);
    }

    public int searchMsgStatisticsNumber(long j11, long j12, int i11, int i12) {
        return nativeSearchMsgStatisticsNumber(j11, j12, i11, i12);
    }

    public long searchMsgStatisticsSize(long j11, long j12, int i11, int i12) {
        return nativeSearchMsgStatisticsSize(j11, j12, i11, i12);
    }
}
