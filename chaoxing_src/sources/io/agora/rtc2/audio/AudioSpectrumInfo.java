package io.agora.rtc2.audio;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AudioSpectrumInfo {
    private float[] audioSpectrumData;
    private int dataLength;

    public float[] getAudioSpectrumData() {
        return this.audioSpectrumData;
    }

    public int getDataLength() {
        return this.dataLength;
    }

    @CalledByNative
    public AudioSpectrumInfo(float[] audioSpectrumData, int dataLength) {
        this.audioSpectrumData = audioSpectrumData;
        this.dataLength = dataLength;
    }
}
