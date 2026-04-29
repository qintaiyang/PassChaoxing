package io.agora.rtc2.video;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CodecCapInfo {
    public int codecCapMask;
    public CodecCapLevels codecLevels;
    public int codecType;

    @CalledByNative
    public void SetCodecCapMask(int codecCapMask) {
        this.codecCapMask = codecCapMask;
    }

    @CalledByNative
    public void SetCodecType(int codecType) {
        this.codecType = codecType;
    }

    @CalledByNative
    public CodecCapInfo(int codecType, int codecCapMask, CodecCapLevels levels) {
        this.codecType = codecType;
        this.codecCapMask = codecCapMask;
        this.codecLevels = levels;
    }
}
