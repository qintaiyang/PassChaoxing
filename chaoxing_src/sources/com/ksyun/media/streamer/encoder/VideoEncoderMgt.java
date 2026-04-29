package com.ksyun.media.streamer.encoder;

import com.ksyun.media.streamer.encoder.Encoder;
import com.ksyun.media.streamer.encoder.ImgTexToBuf;
import com.ksyun.media.streamer.filter.imgbuf.ImgBufBeautyFilter;
import com.ksyun.media.streamer.filter.imgbuf.ImgBufMixer;
import com.ksyun.media.streamer.filter.imgbuf.ImgBufScaleFilter;
import com.ksyun.media.streamer.filter.imgbuf.ImgPreProcessWrap;
import com.ksyun.media.streamer.framework.AVFrameBase;
import com.ksyun.media.streamer.framework.ImgBufFrame;
import com.ksyun.media.streamer.framework.ImgPacket;
import com.ksyun.media.streamer.framework.ImgTexFrame;
import com.ksyun.media.streamer.framework.PinAdapter;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.framework.SrcPin;
import com.ksyun.media.streamer.framework.VideoCodecFormat;
import com.ksyun.media.streamer.logstats.StatsLogReport;
import com.ksyun.media.streamer.util.gles.GLRender;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class VideoEncoderMgt {
    public static final int METHOD_HARDWARE = 2;
    public static final int METHOD_SOFTWARE = 3;
    public static final int METHOD_SOFTWARE_COMPAT = 1;

    /* renamed from: a */
    private static final String f107448a = "VideoEncoderMgt";

    /* renamed from: b */
    private GLRender f107449b;

    /* renamed from: c */
    private ImgTexToBuf f107450c;

    /* renamed from: d */
    private Encoder f107451d;

    /* renamed from: e */
    private int f107452e;

    /* renamed from: f */
    private VideoCodecFormat f107453f;

    /* renamed from: g */
    private Encoder.EncoderListener f107454g;

    /* renamed from: h */
    private ImgBufScaleFilter f107455h;

    /* renamed from: i */
    private ImgBufBeautyFilter f107456i;

    /* renamed from: j */
    private boolean f107457j;

    /* renamed from: k */
    private ImgBufMixer f107458k;

    /* renamed from: l */
    private ImgPreProcessWrap f107459l;

    /* renamed from: m */
    private PinAdapter<ImgTexFrame> f107460m;

    /* renamed from: n */
    private PinAdapter<ImgBufFrame> f107461n;

    /* renamed from: o */
    private PinAdapter<ImgPacket> f107462o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.encoder.VideoEncoderMgt$a */
    public class C28363a<T extends AVFrameBase> extends PinAdapter<T> {
        private C28363a() {
        }

        @Override // com.ksyun.media.streamer.framework.PinAdapter
        public void onDisconnect(boolean z11) {
            if (z11) {
                VideoEncoderMgt.this.release();
            }
        }
    }

    /* renamed from: a */
    private int m114140a(int i11) {
        return i11;
    }

    public synchronized int getEncodeMethod() {
        return this.f107452e;
    }

    public synchronized Encoder getEncoder() {
        return this.f107451d;
    }

    public synchronized void release() {
        this.f107451d.release();
        this.f107459l.m114242a();
        this.f107455h.release();
        this.f107456i.release();
        this.f107458k.release();
    }

    @Deprecated
    public synchronized void setEncodeFormat(VideoEncodeFormat videoEncodeFormat) {
        if (videoEncodeFormat != null) {
            setEncodeFormat(new VideoCodecFormat(videoEncodeFormat));
        }
    }

    public synchronized void setEncodeMethod(int i11) {
        try {
            int iM114140a = m114140a(i11);
            StatsLogReport.getInstance().setEncodeMethod(iM114140a);
            int i12 = this.f107452e;
            if (iM114140a == i12) {
                return;
            }
            if (i12 == 2) {
                MediaCodecSurfaceEncoder mediaCodecSurfaceEncoderM114146d = m114146d();
                mediaCodecSurfaceEncoderM114146d.mSrcPin.disconnect(false);
                this.f107460m.mSrcPin.disconnect(mediaCodecSurfaceEncoderM114146d.mSinkPin, false);
            } else if (i12 == 3) {
                m114143b().mSrcPin.disconnect(false);
                this.f107450c.mSrcPin.disconnect(false);
                this.f107460m.mSrcPin.disconnect(this.f107450c.mSinkPin, false);
            } else {
                AVCodecVideoEncoder aVCodecVideoEncoderM114143b = m114143b();
                aVCodecVideoEncoderM114143b.mSrcPin.disconnect(false);
                this.f107458k.getSrcPin().disconnect(aVCodecVideoEncoderM114143b.mSinkPin, false);
                this.f107461n.mSrcPin.disconnect(this.f107455h.getSinkPin(), false);
            }
            this.f107451d.release();
            this.f107452e = iM114140a;
            m114142a();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void setEncoderListener(Encoder.EncoderListener encoderListener) {
        this.f107454g = encoderListener;
        this.f107451d.setEncoderListener(encoderListener);
    }

    public synchronized void start() {
        try {
            int i11 = this.f107452e;
            if (i11 == 3) {
                this.f107460m.mSrcPin.connect(this.f107450c.mSinkPin);
            } else if (i11 == 1) {
                this.f107461n.mSrcPin.connect(this.f107455h.getSinkPin());
            }
            this.f107451d.start();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void stop() {
        try {
            int i11 = this.f107452e;
            if (i11 == 3) {
                this.f107460m.mSrcPin.disconnect(this.f107450c.mSinkPin, false);
            } else if (i11 == 1) {
                this.f107461n.mSrcPin.disconnect(this.f107455h.getSinkPin(), false);
            }
            this.f107451d.stop();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    private AVCodecVideoEncoder m114143b() {
        return (AVCodecVideoEncoder) AVCodecVideoEncoder.class.cast(this.f107451d);
    }

    /* renamed from: c */
    private AVCodecSurfaceEncoder m114145c() {
        return (AVCodecSurfaceEncoder) AVCodecSurfaceEncoder.class.cast(this.f107451d);
    }

    /* renamed from: d */
    private MediaCodecSurfaceEncoder m114146d() {
        return (MediaCodecSurfaceEncoder) MediaCodecSurfaceEncoder.class.cast(this.f107451d);
    }

    public VideoCodecFormat getEncodeFormat() {
        return this.f107453f;
    }

    public ImgBufMixer getImgBufMixer() {
        return this.f107458k;
    }

    public SinkPin<ImgBufFrame> getImgBufSinkPin() {
        return this.f107461n.mSinkPin;
    }

    public SinkPin<ImgTexFrame> getImgTexSinkPin() {
        return this.f107460m.mSinkPin;
    }

    public SrcPin<ImgPacket> getSrcPin() {
        return this.f107462o.mSrcPin;
    }

    public void setEnableImgBufBeauty(boolean z11) {
        if (this.f107457j != z11) {
            if (z11) {
                this.f107455h.getSrcPin().disconnect(this.f107458k.getSinkPin(), false);
                this.f107455h.getSrcPin().connect(this.f107456i.getSinkPin());
                this.f107456i.getSrcPin().connect(this.f107458k.getSinkPin());
            } else {
                this.f107456i.getSrcPin().disconnect(false);
                this.f107455h.getSrcPin().disconnect(this.f107456i.getSinkPin(), false);
                this.f107455h.getSrcPin().connect(this.f107458k.getSinkPin());
            }
            this.f107457j = z11;
        }
    }

    public void setImgBufMirror(boolean z11) {
        this.f107455h.setMirror(z11);
    }

    public void setImgBufTargetSize(int i11, int i12) {
        VideoCodecFormat videoCodecFormat = this.f107453f;
        if (videoCodecFormat != null) {
            if (i11 == videoCodecFormat.width && i12 == videoCodecFormat.height) {
                return;
            }
            this.f107455h.setTargetSize(i11, i12);
            this.f107458k.setTargetSize(i11, i12);
        }
    }

    public VideoEncoderMgt(GLRender gLRender) {
        this.f107449b = gLRender;
        ImgPreProcessWrap imgPreProcessWrap = new ImgPreProcessWrap();
        this.f107459l = imgPreProcessWrap;
        this.f107455h = new ImgBufScaleFilter(imgPreProcessWrap);
        this.f107456i = new ImgBufBeautyFilter(this.f107459l);
        this.f107458k = new ImgBufMixer(this.f107459l);
        this.f107462o = new PinAdapter<>();
        this.f107460m = new C28363a();
        this.f107461n = new C28363a();
        this.f107455h.getSrcPin().connect(this.f107458k.getSinkPin());
        ImgTexToBuf imgTexToBuf = new ImgTexToBuf(gLRender);
        this.f107450c = imgTexToBuf;
        imgTexToBuf.setErrorListener(new ImgTexToBuf.ErrorListener() { // from class: com.ksyun.media.streamer.encoder.VideoEncoderMgt.1
            @Override // com.ksyun.media.streamer.encoder.ImgTexToBuf.ErrorListener
            public void onError(ImgTexToBuf imgTexToBuf2, int i11) {
                if (VideoEncoderMgt.this.f107454g != null) {
                    VideoEncoderMgt.this.f107454g.onError(VideoEncoderMgt.this.f107451d, i11 == -1 ? -1002 : -1001);
                }
            }
        });
        this.f107452e = m114140a(3);
        m114142a();
    }

    /* renamed from: a */
    private void m114142a() {
        int i11 = this.f107452e;
        if (i11 == 2) {
            MediaCodecSurfaceEncoder mediaCodecSurfaceEncoder = new MediaCodecSurfaceEncoder(this.f107449b);
            this.f107460m.mSrcPin.connect(mediaCodecSurfaceEncoder.mSinkPin);
            mediaCodecSurfaceEncoder.mSrcPin.connect(this.f107462o.mSinkPin);
            this.f107451d = mediaCodecSurfaceEncoder;
        } else if (i11 == 3) {
            AVCodecVideoEncoder aVCodecVideoEncoder = new AVCodecVideoEncoder();
            this.f107450c.mSrcPin.connect(aVCodecVideoEncoder.mSinkPin);
            aVCodecVideoEncoder.mSrcPin.connect(this.f107462o.mSinkPin);
            this.f107451d = aVCodecVideoEncoder;
        } else {
            AVCodecVideoEncoder aVCodecVideoEncoder2 = new AVCodecVideoEncoder();
            this.f107458k.getSrcPin().connect(aVCodecVideoEncoder2.mSinkPin);
            aVCodecVideoEncoder2.mSrcPin.connect(this.f107462o.mSinkPin);
            this.f107451d = aVCodecVideoEncoder2;
        }
        VideoCodecFormat videoCodecFormat = this.f107453f;
        if (videoCodecFormat != null) {
            this.f107451d.configure(videoCodecFormat);
        }
        Encoder.EncoderListener encoderListener = this.f107454g;
        if (encoderListener != null) {
            this.f107451d.setEncoderListener(encoderListener);
        }
    }

    public synchronized void setEncodeFormat(VideoCodecFormat videoCodecFormat) {
        this.f107453f = videoCodecFormat;
        this.f107451d.configure(videoCodecFormat);
        this.f107455h.setTargetSize(videoCodecFormat.width, videoCodecFormat.height);
        this.f107458k.setTargetSize(videoCodecFormat.width, videoCodecFormat.height);
        StatsLogReport.getInstance().setEncodeFormat(this.f107453f.codecId);
        StatsLogReport.getInstance().setVideoEncodeProfile(this.f107453f.profile);
        StatsLogReport.getInstance().setVideoEncodeScence(this.f107453f.scene);
        StatsLogReport.getInstance().setIFrameIntervalSec(this.f107453f.iFrameInterval);
        StatsLogReport statsLogReport = StatsLogReport.getInstance();
        VideoCodecFormat videoCodecFormat2 = this.f107453f;
        statsLogReport.setTargetResolution(videoCodecFormat2.width, videoCodecFormat2.height);
    }
}
