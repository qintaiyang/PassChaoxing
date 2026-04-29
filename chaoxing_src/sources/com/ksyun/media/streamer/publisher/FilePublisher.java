package com.ksyun.media.streamer.publisher;

import com.ksyun.media.streamer.logstats.StatsLogReport;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class FilePublisher extends Publisher {
    public static final int FILE_PUBLISHER_ERROR_CLOSE_FAILED = -4003;
    public static final int FILE_PUBLISHER_ERROR_OPEN_FAILED = -4001;
    public static final int FILE_PUBLISHER_ERROR_UNKNOWN = -4000;
    public static final int FILE_PUBLISHER_ERROR_WRITE_FAILED = -4002;
    public static final int FILE_PUBLISHER_FORMAT_NOT_SUPPORTED = -4004;
    public static final int INFO_OPENED = 1;
    public static final int INFO_STOPED = 4;

    /* renamed from: a */
    private static final String f107950a = "FilePublisher";

    /* renamed from: b */
    private static final boolean f107951b = false;

    /* renamed from: c */
    private boolean f107952c;

    @Override // com.ksyun.media.streamer.publisher.Publisher
    public boolean isAddExtraForVideoKeyFrame() {
        return false;
    }

    public FilePublisher() {
        super("FilePub");
        this.f107952c = false;
        setForceVideoFrameFirst(true);
    }

    public boolean isMp4FastStartEnabled() {
        return this.f107952c;
    }

    public void setEnableMp4FastStart(boolean z11) {
        this.mPubWrapper.m114495c(z11);
        this.f107952c = z11;
    }

    @Override // com.ksyun.media.streamer.publisher.Publisher
    public void postInfo(int i11, long j11) {
        super.postInfo(i11, j11);
        if (i11 != 1) {
            if (i11 != 4) {
                return;
            }
            StatsLogReport.getInstance().stopRecord();
            return;
        }
        StatsLogReport.getInstance().startRecordSuccess();
    }

    @Override // com.ksyun.media.streamer.publisher.Publisher
    public void release() {
        stop();
        super.release();
    }

    public void startRecording(String str) {
        super.start(str);
    }
}
