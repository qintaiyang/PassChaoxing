package io.agora.rtc2.video;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CodecCapLevels {
    public int hwDecodingLevel;
    public int swDecodingLevel;

    public CodecCapLevels() {
        this.hwDecodingLevel = -1;
        this.swDecodingLevel = -1;
    }

    @CalledByNative
    public CodecCapLevels(int hwDecLevel, int swDecLevel) {
        this.hwDecodingLevel = hwDecLevel;
        this.swDecodingLevel = swDecLevel;
    }
}
