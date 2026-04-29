package com.ksyun.media.streamer.framework;

import com.ksyun.media.streamer.encoder.AudioEncodeFormat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioCodecFormat {
    public long avCodecParPtr;
    public int bitrate;
    public int channels;
    public int codecId;
    public int profile;
    public int sampleFmt;
    public int sampleRate;

    public AudioCodecFormat(int i11, int i12, int i13, int i14, int i15) {
        this.codecId = i11;
        if (i11 == 256) {
            this.profile = 1;
        }
        this.sampleFmt = i12;
        this.sampleRate = i13;
        this.channels = i14;
        this.bitrate = i15;
        this.avCodecParPtr = 0L;
    }

    public AudioCodecFormat(AudioCodecFormat audioCodecFormat) {
        this.codecId = audioCodecFormat.codecId;
        this.profile = audioCodecFormat.profile;
        this.sampleFmt = audioCodecFormat.sampleFmt;
        this.sampleRate = audioCodecFormat.sampleRate;
        this.channels = audioCodecFormat.channels;
        this.bitrate = audioCodecFormat.bitrate;
        this.avCodecParPtr = audioCodecFormat.avCodecParPtr;
    }

    public AudioCodecFormat(AudioEncodeFormat audioEncodeFormat) {
        this.codecId = audioEncodeFormat.getCodecId();
        this.profile = audioEncodeFormat.getProfile();
        this.sampleFmt = audioEncodeFormat.getSampleFmt();
        this.sampleRate = audioEncodeFormat.getSampleRate();
        this.channels = audioEncodeFormat.getChannels();
        this.bitrate = audioEncodeFormat.getBitrate();
        this.avCodecParPtr = 0L;
    }
}
