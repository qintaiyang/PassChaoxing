package com.ksyun.media.streamer.encoder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class VideoEncodeFormat {
    public static final int ENCODE_BITRATE_MODE_CBR = 2;
    public static final int ENCODE_BITRATE_MODE_CQ = 0;
    public static final int ENCODE_BITRATE_MODE_VBR = 1;
    public static final int ENCODE_PROFILE_BALANCE = 2;
    public static final int ENCODE_PROFILE_DEFAULT = 0;
    public static final int ENCODE_PROFILE_HIGH_PERFORMANCE = 1;
    public static final int ENCODE_PROFILE_LOW_POWER = 3;
    public static final int ENCODE_SCENE_DEFAULT = 0;
    public static final int ENCODE_SCENE_GAME = 2;
    public static final int ENCODE_SCENE_SHOWSELF = 1;

    /* renamed from: b */
    private int f107437b;

    /* renamed from: c */
    private int f107438c;

    /* renamed from: d */
    private int f107439d;

    /* renamed from: e */
    private int f107440e;

    /* renamed from: f */
    private float f107441f = 15.0f;

    /* renamed from: g */
    private float f107442g = 5.0f;

    /* renamed from: h */
    private int f107443h = 1;

    /* renamed from: i */
    private int f107444i = 3;

    /* renamed from: a */
    private int f107436a = 3;

    /* renamed from: j */
    private int f107445j = 23;

    /* renamed from: k */
    private boolean f107446k = true;

    /* renamed from: l */
    private int f107447l = 1;

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public VideoEncodeFormat m170482clone() {
        VideoEncodeFormat videoEncodeFormat = new VideoEncodeFormat(this.f107437b, this.f107438c, this.f107439d, this.f107440e);
        videoEncodeFormat.setFramerate(this.f107441f);
        videoEncodeFormat.setIframeinterval(this.f107442g);
        videoEncodeFormat.setScene(this.f107443h);
        videoEncodeFormat.setProfile(this.f107444i);
        videoEncodeFormat.setPixFmt(this.f107436a);
        videoEncodeFormat.setCrf(this.f107445j);
        videoEncodeFormat.setLiveStreaming(this.f107446k);
        videoEncodeFormat.setBitrateMode(this.f107447l);
        return videoEncodeFormat;
    }

    public int getBitrate() {
        return this.f107440e;
    }

    public int getBitrateMode() {
        return this.f107447l;
    }

    public int getCodecId() {
        return this.f107437b;
    }

    public int getCrf() {
        return this.f107445j;
    }

    public float getFramerate() {
        return this.f107441f;
    }

    public int getHeight() {
        return this.f107439d;
    }

    public float getIframeinterval() {
        return this.f107442g;
    }

    public boolean getLiveStreaming() {
        return this.f107446k;
    }

    public int getPixFmt() {
        return this.f107436a;
    }

    public int getProfile() {
        return this.f107444i;
    }

    public int getScene() {
        return this.f107443h;
    }

    public int getWidth() {
        return this.f107438c;
    }

    public void setBitrate(int i11) {
        this.f107440e = i11;
    }

    public void setBitrateMode(int i11) {
        if (i11 < 0 || i11 > 2) {
            return;
        }
        this.f107447l = i11;
    }

    public void setCodecId(int i11) {
        this.f107437b = i11;
    }

    public void setCrf(int i11) {
        this.f107445j = i11;
    }

    public void setFramerate(float f11) {
        this.f107441f = f11;
    }

    public void setHeight(int i11) {
        this.f107439d = i11;
    }

    public void setIframeinterval(float f11) {
        this.f107442g = f11;
    }

    public void setLiveStreaming(boolean z11) {
        this.f107446k = z11;
    }

    public void setPixFmt(int i11) {
        this.f107436a = i11;
    }

    public void setProfile(int i11) {
        this.f107444i = i11;
    }

    public void setScene(int i11) {
        this.f107443h = i11;
    }

    public void setWidth(int i11) {
        this.f107438c = i11;
    }

    public VideoEncodeFormat(int i11, int i12, int i13, int i14) {
        this.f107437b = i11;
        this.f107438c = i12;
        this.f107439d = i13;
        this.f107440e = i14;
    }
}
