package com.ksyun.media.player.recorder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class KSYMediaRecorderConfig {

    /* renamed from: b */
    private int f106766b = 800000;

    /* renamed from: c */
    private int f106767c = 3;

    /* renamed from: a */
    private int f106765a = 64000;

    /* renamed from: d */
    private boolean f106768d = true;

    public int getAudioBitrate() {
        return this.f106765a;
    }

    public boolean getAudioRecordState() {
        return this.f106768d;
    }

    public int getKeyFrameIntervalSecond() {
        return this.f106767c;
    }

    public int getVideoBitrate() {
        return this.f106766b;
    }

    public void setAudioBitrate(int i11) {
        this.f106765a = i11;
    }

    public void setAudioRecordState(boolean z11) {
        this.f106768d = z11;
    }

    public void setKeyFrameIntervalSecond(int i11) {
        this.f106767c = i11;
    }

    public void setVideoBitrate(int i11) {
        this.f106766b = i11;
    }
}
