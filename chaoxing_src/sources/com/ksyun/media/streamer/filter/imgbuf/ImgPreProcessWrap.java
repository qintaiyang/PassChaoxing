package com.ksyun.media.streamer.filter.imgbuf;

import com.ksyun.media.streamer.framework.ImgBufFrame;
import com.ksyun.media.streamer.util.LibraryLoader;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgPreProcessWrap {

    /* renamed from: a */
    private boolean f107592a = false;

    /* renamed from: b */
    private int f107593b = 1;

    /* renamed from: c */
    private long f107594c;

    private native ImgBufFrame convertI420ToNv21(long j11, ImgBufFrame imgBufFrame);

    private native long create();

    private native ImgBufFrame doBeauty(long j11, ImgBufFrame imgBufFrame);

    private native ImgBufFrame doMixer(long j11, ImgBufFrame[] imgBufFrameArr, int i11, ImgBufMixerConfig[] imgBufMixerConfigArr, int i12);

    private native ImgBufFrame doScale(long j11, ImgBufFrame imgBufFrame);

    private native ImgBufFrame doScaleAndConvert2RGBA(long j11, ImgBufFrame imgBufFrame);

    private native void releaseInfo(long j11);

    private native void setBeautyInfo(long j11, int i11);

    private native void setTargetSize(long j11, int i11, int i12);

    private native void updateIsFrontMirror(long j11, boolean z11);

    /* renamed from: a */
    public void m114244a(int i11, int i12) {
        setTargetSize(this.f107594c, i11, i12);
    }

    public native void debugBeautyFlag(long j11, boolean z11);

    public native void debugMixerFlag(long j11, boolean z11);

    public native void debugScaleFlag(long j11, boolean z11);

    public native void priteByteBuffer(long j11, ByteBuffer byteBuffer);

    /* renamed from: a */
    public void m114245a(boolean z11) {
        if (this.f107592a != z11) {
            this.f107592a = z11;
            updateIsFrontMirror(this.f107594c, z11);
        }
    }

    /* renamed from: b */
    public ImgBufFrame m114246b(ImgBufFrame imgBufFrame) {
        return doScaleAndConvert2RGBA(this.f107594c, imgBufFrame);
    }

    /* renamed from: c */
    public ImgBufFrame m114247c(ImgBufFrame imgBufFrame) {
        return doBeauty(this.f107594c, imgBufFrame);
    }

    /* renamed from: d */
    public ImgBufFrame m114248d(ImgBufFrame imgBufFrame) {
        return convertI420ToNv21(this.f107594c, imgBufFrame);
    }

    static {
        LibraryLoader.load();
    }

    public ImgPreProcessWrap() {
        this.f107594c = 0L;
        this.f107594c = create();
    }

    /* renamed from: a */
    public void m114243a(int i11) {
        if (this.f107593b != i11) {
            this.f107593b = i11;
            setBeautyInfo(this.f107594c, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ImgBufMixerConfig {
        public int alpha;
        public int color;

        /* renamed from: h */
        public int f107595h;

        /* renamed from: w */
        public int f107596w;

        /* renamed from: x */
        public int f107597x;

        /* renamed from: y */
        public int f107598y;

        public ImgBufMixerConfig(int i11, int i12, int i13, int i14, int i15) {
            this.f107597x = i11;
            this.f107598y = i12;
            this.f107596w = i13;
            this.f107595h = i14;
            this.color = 0;
            this.alpha = i15;
        }

        public ImgBufMixerConfig(int i11, int i12, int i13, int i14, int i15, int i16) {
            this.f107597x = i11;
            this.f107598y = i12;
            this.f107596w = i13;
            this.f107595h = i14;
            this.color = i15;
            this.alpha = i16;
        }

        public ImgBufMixerConfig() {
        }
    }

    /* renamed from: a */
    public ImgBufFrame m114240a(ImgBufFrame imgBufFrame) {
        return doScale(this.f107594c, imgBufFrame);
    }

    /* renamed from: a */
    public ImgBufFrame m114241a(ImgBufFrame[] imgBufFrameArr, ImgBufMixerConfig[] imgBufMixerConfigArr) {
        return doMixer(this.f107594c, imgBufFrameArr, imgBufFrameArr.length, imgBufMixerConfigArr, imgBufMixerConfigArr.length);
    }

    /* renamed from: a */
    public void m114242a() {
        long j11 = this.f107594c;
        if (j11 != 0) {
            releaseInfo(j11);
            this.f107594c = 0L;
        }
    }
}
