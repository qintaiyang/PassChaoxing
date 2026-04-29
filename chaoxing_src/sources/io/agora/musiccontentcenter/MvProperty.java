package io.agora.musiccontentcenter;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MvProperty {
    public String bandwidth;
    public String resolution;

    @CalledByNative
    public String getBandwidth() {
        return this.bandwidth;
    }

    @CalledByNative
    public String getResolution() {
        return this.resolution;
    }

    @CalledByNative
    public MvProperty(String bandwidth, String resolution) {
        this.bandwidth = bandwidth;
        this.resolution = resolution;
    }
}
