package io.agora.rtc2.video;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class VideoSubscriptionOptions {
    private Boolean encodedFrameOnly;
    private REMOTE_VIDEO_STREAM_TYPE streamType;

    public enum REMOTE_VIDEO_STREAM_TYPE {
        REMOTE_VIDEO_STREAM_HIGH,
        REMOTE_VIDEO_STREAM_LOW
    }

    public VideoSubscriptionOptions() {
    }

    public VideoSubscriptionOptions(REMOTE_VIDEO_STREAM_TYPE streamType, boolean encodedFrameOnly) {
        this.encodedFrameOnly = Boolean.valueOf(encodedFrameOnly);
        this.streamType = streamType;
    }

    @CalledByNative
    public int getStreamType() {
        return this.streamType.ordinal();
    }

    @CalledByNative
    public boolean isEncodedFrameOnly() {
        return this.encodedFrameOnly.booleanValue();
    }

    public void setStreamType(REMOTE_VIDEO_STREAM_TYPE streamType) {
        this.streamType = streamType;
    }

    public void setEncodedFrameOnly(boolean encodedFrameOnly) {
        this.encodedFrameOnly = Boolean.valueOf(encodedFrameOnly);
    }
}
