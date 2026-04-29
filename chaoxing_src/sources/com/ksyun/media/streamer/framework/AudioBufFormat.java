package com.ksyun.media.streamer.framework;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioBufFormat {
    public int channels;
    public long nativeModule;
    public int sampleFormat;
    public int sampleRate;

    public AudioBufFormat(int i11, int i12, int i13) {
        this.sampleFormat = i11;
        this.sampleRate = i12;
        this.channels = i13;
        this.nativeModule = 0L;
    }

    public boolean equals(AudioBufFormat audioBufFormat) {
        return audioBufFormat != null && this.sampleFormat == audioBufFormat.sampleFormat && this.sampleRate == audioBufFormat.sampleRate && this.channels == audioBufFormat.channels;
    }

    public AudioBufFormat(AudioBufFormat audioBufFormat) {
        this.sampleFormat = audioBufFormat.sampleFormat;
        this.sampleRate = audioBufFormat.sampleRate;
        this.channels = audioBufFormat.channels;
        this.nativeModule = audioBufFormat.nativeModule;
    }

    private AudioBufFormat() {
    }
}
