package com.ksyun.media.streamer.decoder;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.ksyun.media.streamer.framework.AVFrameBase;
import com.ksyun.media.streamer.framework.AVPacketBase;
import com.ksyun.media.streamer.framework.ImgBufFormat;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.framework.SrcPin;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class Decoder<I extends AVPacketBase, O extends AVFrameBase> {
    public static final int DECODER_STATE_DECODING = 2;
    public static final int DECODER_STATE_FLUSHED = 5;
    public static final int DECODER_STATE_FLUSHING = 4;
    public static final int DECODER_STATE_IDLE = 0;
    public static final int DECODER_STATE_INITIALIZING = 1;
    public static final int DECODER_STATE_STOPPING = 3;
    public static final int ERROR_UNKNOWN = -1;
    public static final int ERROR_UNSUPPORTED = -2;
    public static final int INFO_STARTED = 1;
    public static final int INFO_STOPPED = 2;

    /* renamed from: a */
    protected static final boolean f107118a = false;

    /* renamed from: g */
    private static final String f107119g = "Decoder";

    /* renamed from: h */
    private static final int f107120h = 0;

    /* renamed from: i */
    private static final int f107121i = 1;

    /* renamed from: j */
    private static final int f107122j = 2;

    /* renamed from: b */
    protected int f107123b;

    /* renamed from: c */
    protected Object f107124c;

    /* renamed from: f */
    protected long f107127f;

    /* renamed from: l */
    private DecoderInfoListener f107129l;

    /* renamed from: m */
    private DecoderErrorListener f107130m;

    /* renamed from: n */
    private boolean f107131n = false;

    /* renamed from: e */
    protected float f107126e = 1.0f;
    public SinkPin<I> mSinkPin = new C28341a();
    public SrcPin<O> mSrcPin = new SrcPin<>();

    /* renamed from: d */
    protected AtomicInteger f107125d = new AtomicInteger(0);

    /* renamed from: k */
    private final Handler f107128k = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface DecoderErrorListener {
        void onError(Decoder decoder, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface DecoderInfoListener {
        void onInfo(Decoder decoder, int i11, int i12);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.decoder.Decoder$a */
    public class C28341a extends SinkPin<I> {
        private C28341a() {
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onFrameAvailable(I i11) {
            Decoder.this.mo113967a((Decoder) i11);
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onDisconnect(boolean z11) {
            if (z11) {
                Decoder.this.release();
            }
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onFormatChanged(Object obj) {
            Decoder decoder = Decoder.this;
            if (decoder.f107123b == 0) {
                decoder.f107124c = obj;
                if (obj instanceof ImgBufFormat) {
                    decoder.f107123b = 2;
                } else {
                    decoder.f107123b = 1;
                }
            }
            decoder.mo113969a(obj);
            if (Decoder.this.getAutoWork()) {
                Decoder.this.start();
            }
        }
    }

    /* renamed from: a */
    public abstract int mo113966a();

    /* renamed from: a */
    public abstract int mo113967a(I i11);

    /* renamed from: a */
    public void mo113969a(Object obj) {
    }

    /* renamed from: b */
    public abstract void mo113970b();

    /* renamed from: a */
    public boolean m113983a(Object obj, Object obj2) {
        return false;
    }

    public void flush() {
        if (this.f107125d.get() != 2) {
            Log.e(f107119g, "Call flush on invalid state");
            return;
        }
        this.f107125d.set(4);
        mo113971c();
        this.f107125d.set(5);
    }

    public boolean getAutoWork() {
        return this.f107131n;
    }

    public boolean isDecoding() {
        return this.f107125d.get() == 2;
    }

    public void setAutoWork(boolean z11) {
        this.f107131n = z11;
    }

    public void setDecoderErrorListener(DecoderErrorListener decoderErrorListener) {
        this.f107130m = decoderErrorListener;
    }

    public void setDecoderInfoListener(DecoderInfoListener decoderInfoListener) {
        this.f107129l = decoderInfoListener;
    }

    public void setSpeed(float f11) {
        this.f107126e = f11;
    }

    public void start() {
        if (this.f107125d.get() != 0 && this.f107125d.get() != 3) {
            Log.i(f107119g, "Call start on invalid state");
            return;
        }
        if (this.f107125d.get() == 0) {
            this.f107125d.set(1);
            int iMo113966a = mo113966a();
            if (iMo113966a == 0) {
                this.f107125d.set(2);
                m113982a(1, 0);
            } else {
                this.f107125d.set(0);
                m113981a(iMo113966a);
            }
        }
    }

    public void stop() {
        if (this.f107125d.get() == 0 || this.f107125d.get() == 3) {
            return;
        }
        if (this.f107125d.get() == 2 || this.f107125d.get() == 5) {
            this.f107125d.set(3);
            mo113970b();
            this.f107125d.set(0);
            m113982a(2, 0);
        }
    }

    public Decoder() {
        this.f107123b = 0;
        this.f107123b = 0;
    }

    public void release() {
        stop();
        this.mSrcPin.disconnect(true);
    }

    /* renamed from: a */
    public void m113982a(final int i11, final int i12) {
        this.f107128k.post(new Runnable() { // from class: com.ksyun.media.streamer.decoder.Decoder.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (Decoder.this.f107129l != null) {
                    Decoder.this.f107129l.onInfo(Decoder.this, i11, i12);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: a */
    public void m113981a(final int i11) {
        this.f107128k.post(new Runnable() { // from class: com.ksyun.media.streamer.decoder.Decoder.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (Decoder.this.f107130m != null) {
                    Decoder.this.f107130m.onError(Decoder.this, i11);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: c */
    public void mo113971c() {
    }
}
