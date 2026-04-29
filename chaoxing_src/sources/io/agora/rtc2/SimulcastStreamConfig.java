package io.agora.rtc2;

import io.agora.base.internal.CalledByNative;
import io.agora.rtc2.video.VideoEncoderConfiguration;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SimulcastStreamConfig {
    public int bitrate;
    public VideoEncoderConfiguration.VideoDimensions dimensions;
    public int framerate;

    public SimulcastStreamConfig() {
        this.dimensions = new VideoEncoderConfiguration.VideoDimensions(-1, -1);
        this.bitrate = -1;
        this.framerate = 5;
    }

    public SimulcastStreamConfig(VideoEncoderConfiguration.VideoDimensions dimensions, int bitrate, int framerate) {
        this.dimensions = dimensions;
        this.bitrate = bitrate;
        this.framerate = framerate;
    }

    @CalledByNative
    public int getBitrate() {
        return this.bitrate;
    }

    @CalledByNative
    public int getDimensionsHeight() {
        return this.dimensions.height;
    }

    @CalledByNative
    public int getDimensionsWidth() {
        return this.dimensions.width;
    }

    @CalledByNative
    public int getFramerate() {
        return this.framerate;
    }
}
