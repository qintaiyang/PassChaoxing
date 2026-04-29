package io.agora.rtc2.audio;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UserAudioSpectrumInfo {
    private AudioSpectrumInfo audioSpectrumInfo;
    private int uid;

    public AudioSpectrumInfo getAudioSpectrumInfo() {
        return this.audioSpectrumInfo;
    }

    public int getUid() {
        return this.uid;
    }

    @CalledByNative
    public UserAudioSpectrumInfo(int uid, AudioSpectrumInfo audioSpectrumInfo) {
        this.uid = uid;
        this.audioSpectrumInfo = audioSpectrumInfo;
    }
}
