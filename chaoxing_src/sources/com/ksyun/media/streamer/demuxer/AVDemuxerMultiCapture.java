package com.ksyun.media.streamer.demuxer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.ksyun.media.streamer.demuxer.AVDemuxerWrapper;
import com.ksyun.media.streamer.framework.AudioCodecFormat;
import com.ksyun.media.streamer.framework.AudioPacket;
import com.ksyun.media.streamer.framework.ImgPacket;
import com.ksyun.media.streamer.framework.SrcPin;
import com.ksyun.media.streamer.framework.VideoCodecFormat;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AVDemuxerMultiCapture implements AVDemuxerWrapper.InterfaceC28347a {
    public static final int AV_DEMUXER_CAPTURE_CONFIG_DIFF = -2;
    public static final int AV_DEMUXER_CAPTURE_ONPREPARED = 2;
    public static final int AV_DEMUXER_CAPTURE_START = 0;
    public static final int AV_DEMUXER_CAPTURE_START_FAIlED = -1;
    public static final int AV_DEMUXER_CAPTURE_STOP = 1;

    /* renamed from: c */
    private static final int f107223c = 1;

    /* renamed from: d */
    private static final int f107224d = 2;

    /* renamed from: e */
    private static final int f107225e = 3;

    /* renamed from: f */
    private static final int f107226f = 4;

    /* renamed from: g */
    private static final int f107227g = 0;

    /* renamed from: h */
    private static final int f107228h = 1;

    /* renamed from: i */
    private static final int f107229i = 2;

    /* renamed from: j */
    private static final int f107230j = 33;

    /* renamed from: k */
    private static final String f107231k = "AVDemuxerMultiCapture";

    /* renamed from: l */
    private static final boolean f107232l = false;

    /* renamed from: A */
    private int f107233A;

    /* renamed from: B */
    private int f107234B;

    /* renamed from: C */
    private int f107235C;

    /* renamed from: D */
    private int f107236D;

    /* renamed from: E */
    private int f107237E;

    /* renamed from: G */
    private OnInfoListener f107239G;

    /* renamed from: H */
    private OnErrorListener f107240H;

    /* renamed from: L */
    private long f107244L;

    /* renamed from: M */
    private long f107245M;

    /* renamed from: a */
    protected HandlerThread f107247a;

    /* renamed from: b */
    protected Handler f107248b;

    /* renamed from: o */
    private long f107251o;

    /* renamed from: p */
    private long f107252p;

    /* renamed from: r */
    private long f107254r;

    /* renamed from: v */
    private int f107258v;

    /* renamed from: w */
    private int f107259w;

    /* renamed from: x */
    private int f107260x;

    /* renamed from: z */
    private int f107262z;

    /* renamed from: J */
    private boolean f107242J = false;

    /* renamed from: K */
    private boolean f107243K = false;

    /* renamed from: m */
    private SrcPin<AudioPacket> f107249m = new SrcPin<>();

    /* renamed from: n */
    private SrcPin<ImgPacket> f107250n = new SrcPin<>();

    /* renamed from: F */
    private AVDemuxerWrapper f107238F = null;

    /* renamed from: y */
    private int f107261y = 0;

    /* renamed from: q */
    private long f107253q = 0;

    /* renamed from: u */
    private AtomicInteger f107257u = new AtomicInteger(0);

    /* renamed from: I */
    private List<String> f107241I = null;

    /* renamed from: t */
    private VideoCodecFormat f107256t = null;

    /* renamed from: s */
    private AudioCodecFormat f107255s = null;

    /* renamed from: N */
    private AtomicInteger f107246N = new AtomicInteger(0);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnErrorListener {
        void onError(AVDemuxerMultiCapture aVDemuxerMultiCapture, int i11, long j11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnInfoListener {
        void onInfo(AVDemuxerMultiCapture aVDemuxerMultiCapture, int i11, int i12);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnMuxerFormatDetected {
        void onAudioFormatDetected(int i11, int i12, int i13, int i14, long j11);

        void onVideoFormatDetected(int i11, int i12, int i13, int i14, long j11);
    }

    /* renamed from: b */
    private void m114041b() {
        if (this.f107247a != null) {
            this.f107248b.sendMessage(this.f107248b.obtainMessage(1));
        }
    }

    /* renamed from: c */
    private void m114042c() {
        if (this.f107247a != null) {
            this.f107246N.set(2);
            this.f107248b.obtainMessage(2).sendToTarget();
        }
    }

    public int getAudioBitrate() {
        return this.f107236D;
    }

    public SrcPin<AudioPacket> getAudioSrcPin() {
        return this.f107249m;
    }

    public int getChannels() {
        return this.f107234B;
    }

    public int getDegree() {
        return this.f107260x;
    }

    public long getDuration() {
        return this.f107261y;
    }

    public int getFrameRate() {
        return this.f107237E;
    }

    public int getHeight() {
        return this.f107259w;
    }

    public float getProgress() {
        int i11 = this.f107261y;
        if (i11 == 0) {
            return 0.0f;
        }
        return this.f107253q / i11;
    }

    public int getSampleFormat() {
        return this.f107262z;
    }

    public int getSampleRate() {
        return this.f107233A;
    }

    public int getVideoBitrate() {
        return this.f107235C;
    }

    public SrcPin<ImgPacket> getVideoSrcPin() {
        return this.f107250n;
    }

    public int getWidth() {
        return this.f107258v;
    }

    @Override // com.ksyun.media.streamer.demuxer.AVDemuxerWrapper.InterfaceC28347a
    public void onDemuxed(long j11, ByteBuffer byteBuffer, long j12, long j13, int i11, int i12) {
        boolean z11 = false;
        if ((i11 & 4) != 0) {
            if (this.f107257u.get() != this.f107241I.size() - 1) {
                this.f107252p = this.f107254r;
                this.f107251o = this.f107253q + 33;
                m114038a(this.f107257u.incrementAndGet());
                return;
            }
            VideoCodecFormat videoCodecFormat = this.f107256t;
            if (videoCodecFormat != null) {
                ImgPacket imgPacket = new ImgPacket(videoCodecFormat, null, 0L, 0L);
                imgPacket.flags |= 4;
                this.f107250n.onFrameAvailable(imgPacket);
            }
            AudioCodecFormat audioCodecFormat = this.f107255s;
            if (audioCodecFormat != null) {
                AudioPacket audioPacket = new AudioPacket(audioCodecFormat, null, 0L);
                audioPacket.flags |= 4;
                this.f107249m.onFrameAvailable(audioPacket);
            }
            OnInfoListener onInfoListener = this.f107239G;
            if (onInfoListener != null) {
                onInfoListener.onInfo(this, 1, 0);
                return;
            }
            return;
        }
        if ((i11 & 2) != 0) {
            boolean z12 = this.f107242J;
            if (z12 && this.f107243K) {
                return;
            }
            if (!z12) {
                z12 = i12 == 2;
            }
            this.f107242J = z12;
            boolean z13 = this.f107243K;
            if (z13) {
                z11 = z13;
            } else if (i12 == 1) {
                z11 = true;
            }
            this.f107243K = z11;
        }
        if (i12 == 1) {
            long j14 = j13 + this.f107252p;
            AudioPacket audioPacket2 = new AudioPacket(this.f107255s, byteBuffer, j14, j11);
            audioPacket2.flags = i11;
            this.f107254r = j14;
            this.f107249m.onFrameAvailable(audioPacket2);
            audioPacket2.unref();
            return;
        }
        long j15 = this.f107251o;
        long j16 = j13 + j15;
        ImgPacket imgPacket2 = new ImgPacket(this.f107256t, byteBuffer, j16, j12 + j15, j11);
        imgPacket2.flags = i11;
        if (j16 > this.f107253q) {
            this.f107253q = j16;
        }
        this.f107250n.onFrameAvailable(imgPacket2);
        imgPacket2.unref();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b2  */
    @Override // com.ksyun.media.streamer.demuxer.AVDemuxerWrapper.InterfaceC28347a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onPrepared() {
        AudioCodecFormat audioCodecFormat;
        AVDemuxerWrapper aVDemuxerWrapper = this.f107238F;
        if (aVDemuxerWrapper != null) {
            this.f107235C = aVDemuxerWrapper.m114044a(6);
            this.f107236D = this.f107238F.m114044a(2);
            this.f107258v = this.f107238F.m114044a(8);
            this.f107259w = this.f107238F.m114044a(9);
            this.f107260x = this.f107238F.m114044a(11);
            this.f107262z = this.f107238F.m114044a(4);
            this.f107233A = this.f107238F.m114044a(3);
            this.f107234B = this.f107238F.m114044a(5);
            this.f107261y = this.f107238F.m114044a(12) / 1000;
            this.f107237E = this.f107238F.m114044a(7);
            this.f107244L = this.f107238F.m114050b(14);
            this.f107245M = this.f107238F.m114050b(15);
            OnInfoListener onInfoListener = this.f107239G;
            if (onInfoListener != null) {
                onInfoListener.onInfo(this, 2, 0);
            }
            if (this.f107257u.get() == 0 || (audioCodecFormat = this.f107255s) == null) {
                AudioCodecFormat audioCodecFormat2 = new AudioCodecFormat(256, this.f107262z, this.f107233A, this.f107234B, this.f107236D);
                this.f107255s = audioCodecFormat2;
                audioCodecFormat2.avCodecParPtr = this.f107245M;
                this.f107249m.onFormatChanged(audioCodecFormat2);
                VideoCodecFormat videoCodecFormat = new VideoCodecFormat(1, this.f107258v, this.f107259w, this.f107235C);
                this.f107256t = videoCodecFormat;
                videoCodecFormat.orientation = this.f107260x;
                videoCodecFormat.avCodecParPtr = this.f107244L;
                this.f107250n.onFormatChanged(videoCodecFormat);
            } else if (this.f107262z == audioCodecFormat.sampleFmt && this.f107234B == audioCodecFormat.channels && this.f107233A == audioCodecFormat.sampleRate) {
                int i11 = this.f107258v;
                VideoCodecFormat videoCodecFormat2 = this.f107256t;
                if (i11 != videoCodecFormat2.width || this.f107259w != videoCodecFormat2.height || this.f107260x != videoCodecFormat2.orientation) {
                }
            } else {
                Log.e(f107231k, "audio config diff");
                this.f107240H.onError(this, -2, 0L);
            }
            this.f107238F.m114043a();
            this.f107246N.set(1);
            this.f107248b.sendEmptyMessage(3);
        }
    }

    public void release() {
        if (this.f107247a != null) {
            this.f107246N.set(0);
            this.f107248b.sendMessage(this.f107248b.obtainMessage(4));
        }
    }

    public void setOnErrorListener(OnErrorListener onErrorListener) {
        this.f107240H = onErrorListener;
    }

    public void setOnInfoListener(OnInfoListener onInfoListener) {
        this.f107239G = onInfoListener;
    }

    public void start(List<String> list) {
        this.f107241I = list;
        m114041b();
    }

    public AVDemuxerMultiCapture() {
        m114037a();
    }

    /* renamed from: a */
    private void m114037a() {
        HandlerThread handlerThread = new HandlerThread("Demuxer");
        this.f107247a = handlerThread;
        handlerThread.start();
        this.f107248b = new Handler(this.f107247a.getLooper()) { // from class: com.ksyun.media.streamer.demuxer.AVDemuxerMultiCapture.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int iM114049b;
                NBSRunnableInstrumentation.preRunMethod(this);
                int i11 = message.what;
                if (i11 == 1) {
                    AVDemuxerMultiCapture.this.m114038a(0);
                } else if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 == 4 && AVDemuxerMultiCapture.this.f107238F != null) {
                            AVDemuxerMultiCapture.this.f107238F.m114054e();
                        }
                    } else if (AVDemuxerMultiCapture.this.f107246N.get() == 1 && (iM114049b = AVDemuxerMultiCapture.this.f107238F.m114049b()) != 1 && iM114049b >= 0) {
                        AVDemuxerMultiCapture.this.f107248b.sendEmptyMessage(3);
                    }
                } else if (AVDemuxerMultiCapture.this.f107238F != null) {
                    AVDemuxerMultiCapture.this.f107238F.m114051c();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
    }

    public void stop() {
        m114042c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m114038a(int i11) {
        AVDemuxerWrapper aVDemuxerWrapper = this.f107238F;
        if (aVDemuxerWrapper != null) {
            aVDemuxerWrapper.m114054e();
            this.f107238F = null;
        }
        if (i11 == this.f107241I.size()) {
            this.f107256t = null;
            this.f107255s = null;
            return;
        }
        AVDemuxerWrapper aVDemuxerWrapper2 = new AVDemuxerWrapper();
        this.f107238F = aVDemuxerWrapper2;
        aVDemuxerWrapper2.m114048a(this);
        if (this.f107238F.m114047a(this.f107241I.get(i11)) < 0) {
            if (this.f107257u.get() == this.f107241I.size() - 1) {
                VideoCodecFormat videoCodecFormat = this.f107256t;
                if (videoCodecFormat != null) {
                    ImgPacket imgPacket = new ImgPacket(videoCodecFormat, null, 0L, 0L);
                    imgPacket.flags |= 4;
                    this.f107250n.onFrameAvailable(imgPacket);
                }
                AudioCodecFormat audioCodecFormat = this.f107255s;
                if (audioCodecFormat != null) {
                    AudioPacket audioPacket = new AudioPacket(audioCodecFormat, null, 0L);
                    audioPacket.flags |= 4;
                    this.f107249m.onFrameAvailable(audioPacket);
                }
                OnInfoListener onInfoListener = this.f107239G;
                if (onInfoListener != null) {
                    onInfoListener.onInfo(this, 1, 0);
                }
            } else {
                this.f107252p = this.f107254r;
                this.f107251o = this.f107253q + 33;
                m114038a(this.f107257u.incrementAndGet());
            }
            OnErrorListener onErrorListener = this.f107240H;
            if (onErrorListener != null) {
                onErrorListener.onError(this, -1, 0L);
                return;
            }
            return;
        }
        OnInfoListener onInfoListener2 = this.f107239G;
        if (onInfoListener2 != null) {
            onInfoListener2.onInfo(this, 0, i11);
        }
    }
}
