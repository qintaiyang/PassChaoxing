package io.agora.rtc2.video;

import io.agora.base.VideoFrame;
import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface IVideoFrameObserver {
    public static final int POSITION_POST_CAPTURER = 1;
    public static final int POSITION_PRE_ENCODER = 4;
    public static final int POSITION_PRE_RENDERER = 2;
    public static final int PROCESS_MODE_READ_ONLY = 0;
    public static final int PROCESS_MODE_READ_WRITE = 1;
    public static final int VIDEO_PIXEL_BGRA = 2;
    public static final int VIDEO_PIXEL_DEFAULT = 0;
    public static final int VIDEO_PIXEL_I420 = 1;
    public static final int VIDEO_PIXEL_I422 = 16;
    public static final int VIDEO_PIXEL_NV12 = 8;
    public static final int VIDEO_PIXEL_NV21 = 3;
    public static final int VIDEO_PIXEL_RGBA = 4;
    public static final int VIDEO_TEXTURE_2D = 10;
    public static final int VIDEO_TEXTURE_OES = 11;

    @CalledByNative
    boolean getMirrorApplied();

    @CalledByNative
    int getObservedFramePosition();

    @CalledByNative
    boolean getRotationApplied();

    @CalledByNative
    int getVideoFormatPreference();

    @CalledByNative
    int getVideoFrameProcessMode();

    @CalledByNative
    boolean onCaptureVideoFrame(int type, VideoFrame videoFrame);

    @CalledByNative
    boolean onMediaPlayerVideoFrame(VideoFrame videoFrame, int mediaPlayerId);

    @CalledByNative
    boolean onPreEncodeVideoFrame(int type, VideoFrame videoFrame);

    @CalledByNative
    boolean onRenderVideoFrame(String channelId, int uid, VideoFrame videoFrame);
}
