package com.ksyun.media.streamer.capture.audio;

import android.media.AudioRecord;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioRecordParams {
    public static int AUDIO_CHANNEL_MONO = 16;
    public static int AUDIO_CHANNEL_STEREO = 12;
    public static int AUDIO_FORMAT_DEFAULT = 2;
    public static int AUDIO_RATE_DEFAULT = 44100;
    public static int AUDIO_SOURCE_DEFAULT = 1;
    public int bufferSize;
    public int channel;
    public int format;
    public int rate;
    public int source;

    public AudioRecordParams() {
        this.format = AUDIO_FORMAT_DEFAULT;
        this.source = AUDIO_SOURCE_DEFAULT;
        this.channel = AUDIO_CHANNEL_MONO;
        this.rate = AUDIO_RATE_DEFAULT;
        getAudioBufferSize();
    }

    private void getAudioBufferSize() {
        this.bufferSize = AudioRecord.getMinBufferSize(this.rate, this.channel, this.format);
    }

    public int getBufferSize() {
        return this.bufferSize;
    }

    public int getChannel() {
        return this.channel;
    }

    public int getFormat() {
        return this.format;
    }

    public int getRate() {
        return this.rate;
    }

    public int getSource() {
        return this.source;
    }

    public void setBufferSize(int i11) {
        this.bufferSize = i11;
    }

    public void setChannel(int i11) {
        this.channel = i11;
    }

    public void setFormat(int i11) {
        this.format = i11;
    }

    public void setRate(int i11) {
        this.rate = i11;
    }

    public void setSource(int i11) {
        this.source = i11;
    }

    public AudioRecordParams(int i11, int i12, int i13, int i14) {
        this.format = i11;
        this.source = i12;
        this.channel = i13;
        this.rate = i14;
        getAudioBufferSize();
    }

    public AudioRecordParams(int i11) {
        this.format = AUDIO_FORMAT_DEFAULT;
        this.source = AUDIO_SOURCE_DEFAULT;
        this.channel = AUDIO_CHANNEL_MONO;
        this.rate = i11;
        getAudioBufferSize();
    }
}
