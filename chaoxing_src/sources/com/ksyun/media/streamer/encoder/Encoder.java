package com.ksyun.media.streamer.encoder;

import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.ksyun.media.streamer.framework.AVFrameBase;
import com.ksyun.media.streamer.framework.AVPacketBase;
import com.ksyun.media.streamer.framework.AudioCodecFormat;
import com.ksyun.media.streamer.framework.AudioPacket;
import com.ksyun.media.streamer.framework.ImgPacket;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.framework.SrcPin;
import com.ksyun.media.streamer.framework.VideoCodecFormat;
import com.ksyun.media.streamer.logstats.StatsLogReport;
import com.ksyun.media.streamer.util.C28425c;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class Encoder<I extends AVFrameBase, O extends AVPacketBase> {
    public static final int ENCODER_ERROR_UNKNOWN = -1001;
    public static final int ENCODER_ERROR_UNSUPPORTED = -1002;
    public static final int ENCODER_STATE_ENCODING = 2;
    public static final int ENCODER_STATE_FLUSHED = 5;
    public static final int ENCODER_STATE_FLUSHING = 4;
    public static final int ENCODER_STATE_IDLE = 0;
    public static final int ENCODER_STATE_INITIALIZING = 1;
    public static final int ENCODER_STATE_STOPPING = 3;
    public static final int INFO_STARTED = 1;
    public static final int INFO_STOPPED = 2;

    /* renamed from: k */
    private static final String f107339k = "Encoder";

    /* renamed from: l */
    private static final boolean f107340l = false;

    /* renamed from: m */
    private static final boolean f107341m = false;

    /* renamed from: n */
    private static final int f107342n = 1;

    /* renamed from: o */
    private static final int f107343o = 2;

    /* renamed from: p */
    private static final int f107344p = 3;

    /* renamed from: q */
    private static final int f107345q = 4;

    /* renamed from: r */
    private static final int f107346r = 5;

    /* renamed from: s */
    private static final int f107347s = 10;

    /* renamed from: t */
    private static final int f107348t = 11;

    /* renamed from: u */
    private static final int f107349u = 12;

    /* renamed from: B */
    private ByteBuffer f107351B;

    /* renamed from: C */
    private AVPacketBase f107352C;

    /* renamed from: D */
    private Timer f107353D;

    /* renamed from: E */
    private I f107354E;

    /* renamed from: b */
    protected Object f107356b;

    /* renamed from: e */
    protected boolean f107359e;

    /* renamed from: g */
    protected HandlerThread f107361g;

    /* renamed from: h */
    protected Handler f107362h;

    /* renamed from: w */
    private EncoderInfoListener f107366w;

    /* renamed from: x */
    private EncoderListener f107367x;

    /* renamed from: a */
    protected int f107355a = 0;

    /* renamed from: i */
    protected ConditionVariable f107363i = new ConditionVariable();

    /* renamed from: z */
    private boolean f107369z = false;

    /* renamed from: A */
    private boolean f107350A = false;
    public SinkPin<I> mSinkPin = new C28355a();
    public SrcPin<O> mSrcPin = new SrcPin<>();

    /* renamed from: f */
    protected AtomicInteger f107360f = new AtomicInteger(0);

    /* renamed from: d */
    protected AtomicInteger f107358d = new AtomicInteger(0);

    /* renamed from: c */
    protected AtomicInteger f107357c = new AtomicInteger(0);

    /* renamed from: v */
    private final Handler f107365v = new Handler(Looper.getMainLooper());

    /* renamed from: y */
    private C28425c f107368y = new C28425c();

    /* renamed from: j */
    protected volatile boolean f107364j = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface EncoderInfoListener {
        void onInfo(Encoder encoder, int i11, int i12);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface EncoderListener {
        void onError(Encoder encoder, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.encoder.Encoder$a */
    public class C28355a extends SinkPin<I> {
        private C28355a() {
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onDisconnect(boolean z11) throws InterruptedException {
            if (z11) {
                Encoder.this.release();
            }
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onFormatChanged(Object obj) {
            if (Encoder.this.getState() != 0 || !Encoder.this.getAutoWork()) {
                Encoder encoder = Encoder.this;
                if (encoder.f107361g != null) {
                    Encoder.this.f107362h.sendMessage(encoder.f107362h.obtainMessage(10, obj));
                    return;
                }
                return;
            }
            Encoder encoder2 = Encoder.this;
            if (encoder2.mo114060a(obj, encoder2.f107356b)) {
                if (Encoder.this.getUseSyncMode()) {
                    Encoder.this.f107363i.close();
                }
                Encoder.this.start();
                if (Encoder.this.getUseSyncMode()) {
                    Encoder.this.f107363i.block();
                }
            }
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onFrameAvailable(I i11) {
            if (Encoder.this.isEncoding()) {
                Encoder encoder = Encoder.this;
                if (encoder.f107355a == 2 && (i11.flags & 4) == 0) {
                    float f11 = ((VideoCodecFormat) encoder.f107356b).frameRate;
                    if (f11 > 0.0f) {
                        long j11 = i11.pts;
                        if (encoder.f107357c.get() == 0) {
                            Encoder.this.f107368y.m114524a(f11, j11);
                        }
                        if (Encoder.this.f107368y.m114525a(j11)) {
                            return;
                        }
                    }
                }
                Encoder encoder2 = Encoder.this;
                if ((encoder2.f107355a == 2 && encoder2.f107362h.hasMessages(11)) || Encoder.this.mo114065c((Encoder) i11)) {
                    Encoder.this.f107358d.incrementAndGet();
                    return;
                }
                boolean z11 = Encoder.this.getUseSyncMode() && (i11.flags & 4) == 0;
                if (z11) {
                    Encoder.this.f107363i.close();
                }
                Encoder.this.f107362h.sendMessage(Encoder.this.f107362h.obtainMessage(11, i11));
                if (z11) {
                    Encoder.this.f107363i.block();
                }
            }
        }
    }

    /* renamed from: a */
    public abstract int mo114055a(Object obj);

    /* renamed from: a */
    public abstract void mo114056a();

    /* renamed from: a */
    public abstract void mo114057a(int i11);

    /* renamed from: a */
    public void mo114058a(I i11) {
    }

    /* renamed from: b */
    public abstract int mo114061b(I i11);

    /* renamed from: b */
    public void mo114063b() {
    }

    /* renamed from: c */
    public boolean mo114065c(I i11) {
        return false;
    }

    public void forceKeyFrame() {
        this.f107364j = true;
    }

    /* renamed from: a */
    public boolean mo114060a(Object obj, Object obj2) {
        return false;
    }

    public void adjustBitrate(int i11) {
        if (this.f107360f.get() != 2) {
            Log.e(f107339k, "Call adjustBitrate on invalid state");
        } else if (this.f107361g != null) {
            this.f107362h.sendMessage(this.f107362h.obtainMessage(4, i11, 0));
        }
    }

    /* renamed from: b */
    public void mo114077b(Object obj) {
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void configure(Object obj) {
        Object videoCodecFormat;
        Log.d(f107339k, "config encoder width " + obj);
        if (!(obj instanceof AudioEncodeFormat)) {
            if (obj instanceof VideoEncodeFormat) {
                videoCodecFormat = new VideoCodecFormat((VideoEncodeFormat) obj);
            }
            this.f107356b = obj;
            if (this.f107355a != 0) {
                if (obj instanceof AudioCodecFormat) {
                    this.f107355a = 1;
                    return;
                } else {
                    if (obj instanceof VideoCodecFormat) {
                        this.f107355a = 2;
                        return;
                    }
                    return;
                }
            }
            return;
        }
        videoCodecFormat = new AudioCodecFormat((AudioEncodeFormat) obj);
        obj = videoCodecFormat;
        this.f107356b = obj;
        if (this.f107355a != 0) {
        }
    }

    public void flush() {
        if (this.f107360f.get() != 2) {
            Log.e(f107339k, "Call flush on invalid state");
        } else if (this.f107361g != null) {
            this.f107362h.sendEmptyMessage(5);
        }
    }

    public boolean getAutoWork() {
        return this.f107350A;
    }

    public Object getEncodeFormat() {
        return this.f107356b;
    }

    public AVPacketBase getExtra() {
        AVPacketBase aVPacketBase = this.f107352C;
        if (aVPacketBase == null) {
            return null;
        }
        if (aVPacketBase instanceof ImgPacket) {
            return new ImgPacket((ImgPacket) aVPacketBase);
        }
        if (aVPacketBase instanceof AudioPacket) {
            return new AudioPacket((AudioPacket) aVPacketBase);
        }
        return null;
    }

    public SinkPin<I> getSinkPin() {
        return this.mSinkPin;
    }

    public SrcPin<O> getSrcPin() {
        return this.mSrcPin;
    }

    public int getState() {
        return this.f107360f.get();
    }

    public boolean getUseSyncMode() {
        return this.f107369z;
    }

    public boolean isEncoding() {
        return this.f107360f.get() == 2;
    }

    public void setAutoWork(boolean z11) {
        this.f107350A = z11;
    }

    public void setEncoderInfoListener(EncoderInfoListener encoderInfoListener) {
        this.f107366w = encoderInfoListener;
    }

    public void setEncoderListener(EncoderListener encoderListener) {
        this.f107367x = encoderListener;
    }

    public void setMute(boolean z11) {
        this.f107359e = z11;
    }

    public void setUseSyncMode(boolean z11) {
        this.f107369z = z11;
    }

    public void start() {
        if (this.f107360f.get() != 0 && this.f107360f.get() != 3) {
            Log.i(f107339k, "Call start on invalid state");
        } else if (this.f107361g != null) {
            this.f107362h.sendMessage(this.f107362h.obtainMessage(1, this.f107356b));
        }
    }

    public void startRepeatLastFrame() {
        if (this.f107360f.get() != 2 || this.f107355a != 2 || this.f107353D != null || this.f107354E == null) {
            Log.e(f107339k, "Call startRepeatLastFrame on invalid state");
            return;
        }
        int i11 = (int) (1000.0f / ((VideoCodecFormat) this.f107356b).frameRate);
        Timer timer = new Timer();
        this.f107353D = timer;
        long j11 = i11;
        timer.schedule(new TimerTask() { // from class: com.ksyun.media.streamer.encoder.Encoder.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (Encoder.this.f107362h.hasMessages(12)) {
                    Encoder.this.f107358d.incrementAndGet();
                    return;
                }
                if (Encoder.this.f107354E != null) {
                    Encoder encoder = Encoder.this;
                    if (encoder.mo114065c((Encoder) encoder.f107354E)) {
                        return;
                    }
                    Encoder.this.f107354E.pts = (System.nanoTime() / 1000) / 1000;
                    Encoder encoder2 = Encoder.this;
                    Encoder.this.f107362h.sendMessage(encoder2.f107362h.obtainMessage(12, encoder2.f107354E));
                }
            }
        }, j11, j11);
    }

    public void stop() {
        if (this.f107360f.get() == 0 || this.f107360f.get() == 3) {
            return;
        }
        stopRepeatLastFrame();
        if (getUseSyncMode()) {
            this.f107363i.open();
        }
        if (this.f107361g != null) {
            this.f107362h.sendEmptyMessage(2);
        }
    }

    public void stopRepeatLastFrame() {
        Timer timer = this.f107353D;
        if (timer != null) {
            timer.cancel();
            this.f107353D = null;
        }
    }

    public Encoder() {
        m114098c();
    }

    /* renamed from: c */
    public void m114103c(Object obj) {
        this.mSrcPin.onFormatChanged(obj);
    }

    public int getFrameDropped() {
        if (StatsLogReport.getInstance().isPermitLogReport()) {
            return this.f107358d.get();
        }
        Log.w(f107339k, "you must enableStreamStatModule");
        return 0;
    }

    public int getFrameEncoded() {
        if (StatsLogReport.getInstance().isPermitLogReport()) {
            return this.f107357c.get();
        }
        Log.w(f107339k, "you must enableStreamStatModule");
        return 0;
    }

    public void release() throws InterruptedException {
        stop();
        this.mSrcPin.disconnect(true);
        if (this.f107361g != null) {
            this.f107362h.sendEmptyMessage(3);
            try {
                this.f107361g.join();
            } catch (InterruptedException unused) {
                Log.d(f107339k, "Encode Thread Interrupted!");
            }
            this.f107361g = null;
        }
    }

    /* renamed from: b */
    private void m114096b(O o11) {
        if ((o11.flags & 2) == 0 || o11.buf == null) {
            return;
        }
        Log.d(f107339k, "Cache Extra: " + o11.buf.limit() + " bytes");
        ByteBuffer byteBuffer = this.f107351B;
        if (byteBuffer == null || byteBuffer.capacity() < o11.buf.limit()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(o11.buf.limit());
            this.f107351B = byteBufferAllocateDirect;
            byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        }
        this.f107351B.clear();
        this.f107351B.put(o11.buf);
        this.f107351B.flip();
        o11.buf.rewind();
        if (o11 instanceof ImgPacket) {
            ImgPacket imgPacket = new ImgPacket((ImgPacket) o11);
            this.f107352C = imgPacket;
            imgPacket.buf = this.f107351B;
        } else if (o11 instanceof AudioPacket) {
            AudioPacket audioPacket = new AudioPacket((AudioPacket) o11);
            this.f107352C = audioPacket;
            audioPacket.buf = this.f107351B;
        }
    }

    /* renamed from: c */
    private void m114098c() {
        HandlerThread handlerThread = new HandlerThread("EncodeThread");
        this.f107361g = handlerThread;
        handlerThread.start();
        this.f107362h = new Handler(this.f107361g.getLooper()) { // from class: com.ksyun.media.streamer.encoder.Encoder.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* renamed from: a */
            private void m114104a(I i11) {
                int iMo114061b;
                if (Encoder.this.f107360f.get() != 2) {
                    Encoder.this.mo114058a((Encoder) i11);
                    Encoder.this.f107358d.incrementAndGet();
                    StatsLogReport.getInstance().setEncodeDroppedFrameCount(Encoder.this.f107358d.get());
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if ((i11.flags & 4) == 0) {
                    if (i11.isRefCounted()) {
                        i11.ref();
                    }
                    iMo114061b = Encoder.this.mo114061b((Encoder) i11);
                } else {
                    if (Encoder.this.getAutoWork()) {
                        Log.d(Encoder.f107339k, "end of stream, flushing...");
                        Encoder.this.mo114063b();
                        Encoder.this.stop();
                        return;
                    }
                    iMo114061b = 0;
                }
                int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                if (Encoder.this.f107355a == 2) {
                    StatsLogReport.getInstance().setVideoEncodeDelay(iCurrentTimeMillis);
                }
                if (iMo114061b != 0) {
                    if (i11.isRefCounted()) {
                        i11.unref();
                    }
                    Encoder.this.m114102b(iMo114061b);
                    return;
                }
                if (Encoder.this.f107354E != null && Encoder.this.f107354E.isRefCounted()) {
                    Encoder.this.f107354E.unref();
                }
                Encoder.this.f107354E = i11;
                Encoder.this.f107357c.incrementAndGet();
                if (Encoder.this.f107355a == 2) {
                    StatsLogReport.getInstance().setEncodedFrames(Encoder.this.f107357c.get());
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 != 4) {
                                if (i11 != 5) {
                                    switch (i11) {
                                        case 10:
                                            Encoder.this.mo114077b(message.obj);
                                            break;
                                        case 11:
                                            m114104a((AVFrameBase) message.obj);
                                            if (Encoder.this.getUseSyncMode()) {
                                                Encoder.this.f107363i.open();
                                                break;
                                            }
                                            break;
                                        case 12:
                                            m114104a((AVFrameBase) message.obj);
                                            break;
                                    }
                                } else if (Encoder.this.f107360f.get() == 2) {
                                    Encoder.this.f107360f.set(4);
                                    Encoder.this.mo114063b();
                                    Encoder.this.f107360f.set(5);
                                }
                            } else if (Encoder.this.f107360f.get() == 2) {
                                Encoder.this.mo114057a(message.arg1);
                            }
                        } else {
                            Encoder.this.f107361g.quit();
                        }
                    } else {
                        if (Encoder.this.f107360f.get() == 2 || Encoder.this.f107360f.get() == 5) {
                            Encoder.this.f107360f.set(3);
                            Encoder.this.mo114056a();
                            Encoder.this.f107360f.set(0);
                            Encoder.this.m114100a(2, 0);
                        }
                        Encoder.this.f107351B = null;
                        Encoder.this.f107352C = null;
                    }
                } else {
                    if (Encoder.this.f107360f.get() == 0) {
                        Encoder.this.f107360f.set(1);
                        Encoder.this.f107357c.set(0);
                        Encoder.this.f107358d.set(0);
                        Encoder.this.f107354E = null;
                        Encoder.this.f107351B = null;
                        Encoder.this.f107352C = null;
                        int iMo114055a = Encoder.this.mo114055a(message.obj);
                        if (iMo114055a == 0) {
                            Encoder.this.f107360f.set(2);
                            Encoder.this.m114100a(1, 0);
                        } else {
                            Encoder.this.f107360f.set(0);
                            Encoder.this.m114102b(iMo114055a);
                        }
                    }
                    if (Encoder.this.getAutoWork() && Encoder.this.getUseSyncMode()) {
                        Encoder.this.f107363i.open();
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
    }

    /* renamed from: a */
    public void m114101a(O o11) {
        m114096b((Encoder<I, O>) o11);
        this.mSrcPin.onFrameAvailable(o11);
    }

    /* renamed from: a */
    public void m114100a(final int i11, final int i12) {
        this.f107365v.post(new Runnable() { // from class: com.ksyun.media.streamer.encoder.Encoder.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (Encoder.this.f107366w != null) {
                    Encoder.this.f107366w.onInfo(Encoder.this, i11, i12);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: b */
    public void m114102b(final int i11) {
        this.f107365v.post(new Runnable() { // from class: com.ksyun.media.streamer.encoder.Encoder.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                int i12 = Encoder.this.f107355a;
                if (i12 == 2) {
                    StatsLogReport.getInstance().reportError(i11, 4);
                } else if (i12 == 1) {
                    StatsLogReport.getInstance().reportError(i11, 3);
                }
                if (Encoder.this.f107367x != null) {
                    Encoder.this.f107367x.onError(Encoder.this, i11);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }
}
