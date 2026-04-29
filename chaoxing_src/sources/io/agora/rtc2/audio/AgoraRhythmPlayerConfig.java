package io.agora.rtc2.audio;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AgoraRhythmPlayerConfig {
    public int beatsPerMeasure = 4;
    public int beatsPerMinute = 60;

    @CalledByNative
    public int getBeatsPerMeasure() {
        return this.beatsPerMeasure;
    }

    @CalledByNative
    public int getBeatsPerMinute() {
        return this.beatsPerMinute;
    }
}
