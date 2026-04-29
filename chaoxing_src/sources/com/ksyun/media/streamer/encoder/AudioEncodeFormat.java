package com.ksyun.media.streamer.encoder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioEncodeFormat {
    public static final String MIME_AAC = "audio/mp4a-latm";

    /* renamed from: a */
    private int f107326a;

    /* renamed from: b */
    private int f107327b;

    /* renamed from: c */
    private int f107328c;

    /* renamed from: d */
    private int f107329d;

    /* renamed from: e */
    private int f107330e;

    /* renamed from: f */
    private int f107331f;

    public AudioEncodeFormat(String str, int i11, int i12, int i13, int i14) {
        this.f107327b = 4;
        this.f107326a = 256;
        this.f107328c = i11;
        this.f107329d = i12;
        this.f107330e = i13;
        this.f107331f = i14;
    }

    public int getBitrate() {
        return this.f107331f;
    }

    public int getChannels() {
        return this.f107330e;
    }

    public int getCodecId() {
        return this.f107326a;
    }

    public String getMime() {
        return MIME_AAC;
    }

    public int getProfile() {
        return this.f107327b;
    }

    public int getSampleFmt() {
        return this.f107328c;
    }

    public int getSampleRate() {
        return this.f107329d;
    }

    public void setBitrate(int i11) {
        this.f107331f = i11;
    }

    public void setChannels(int i11) {
        this.f107330e = i11;
    }

    public void setProfile(int i11) {
        this.f107327b = i11;
    }

    public void setSampleFmt(int i11) {
        this.f107328c = i11;
    }

    public void setSampleRate(int i11) {
        this.f107329d = i11;
    }

    public AudioEncodeFormat(int i11, int i12, int i13, int i14, int i15) {
        this.f107327b = 4;
        this.f107326a = i11;
        this.f107328c = i12;
        this.f107329d = i13;
        this.f107330e = i14;
        this.f107331f = i15;
    }
}
