package x743x;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import x743x.C7763b;
import z102z.C7872e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x743x.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7762a {

    /* renamed from: A */
    public boolean f23828A;

    /* renamed from: B */
    public ReentrantLock f23829B;

    /* renamed from: C */
    public Condition f23830C;

    /* renamed from: D */
    public AudioManager.OnAudioFocusChangeListener f23831D;

    /* renamed from: E */
    public int f23832E;

    /* renamed from: F */
    public Handler f23833F;

    /* renamed from: a */
    public AudioTrack f23834a;

    /* renamed from: b */
    public C7763b f23835b;

    /* renamed from: c */
    public Context f23836c;

    /* renamed from: d */
    public b f23837d;

    /* renamed from: e */
    public d f23838e;

    /* renamed from: f */
    public volatile int f23839f;

    /* renamed from: g */
    public boolean f23840g;

    /* renamed from: h */
    public int f23841h;

    /* renamed from: i */
    public int f23842i;

    /* renamed from: j */
    public boolean f23843j;

    /* renamed from: k */
    public boolean f23844k;

    /* renamed from: l */
    public Object f23845l;

    /* renamed from: m */
    public Object f23846m;

    /* renamed from: n */
    public final int f23847n;

    /* renamed from: o */
    public final int f23848o;

    /* renamed from: p */
    public final int f23849p;

    /* renamed from: q */
    public int f23850q;

    /* renamed from: r */
    public final float f23851r;

    /* renamed from: s */
    public final float f23852s;

    /* renamed from: t */
    public final float f23853t;

    /* renamed from: u */
    public int f23854u;

    /* renamed from: v */
    public float f23855v;

    /* renamed from: w */
    public float f23856w;

    /* renamed from: x */
    public float f23857x;

    /* renamed from: y */
    public boolean f23858y;

    /* renamed from: z */
    public boolean f23859z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: x743x.a$a */
    public class a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i9 = message.what;
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            if (i9 == 4 && C7762a.this.f23838e != null) {
                                C7762a.this.f23838e.mo25460b();
                                C7762a.this.f23838e = null;
                            }
                        } else if (C7762a.this.f23838e != null) {
                            C7762a.this.f23838e.mo25459a(message.arg1, message.arg2, C7762a.this.f23832E);
                        }
                    } else if (C7762a.this.f23838e != null) {
                        C7762a.this.f23838e.mo25458a();
                    }
                } else if (C7762a.this.f23838e != null) {
                    C7762a.this.f23838e.mo25461c();
                }
            } else if (C7762a.this.f23838e != null) {
                C7762a.this.f23838e.onError((SpeechError) message.obj);
                C7762a.this.f23838e = null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x743x.a$b */
    public class b extends Thread {

        /* renamed from: a */
        private int f23861a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: x743x.a$b$a */
        public class a implements AudioTrack.OnPlaybackPositionUpdateListener {
            public a() {
            }

            @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
            public void onMarkerReached(AudioTrack audioTrack) {
                DebugLog.LogI("PcmPlayer onMarkerReached");
                C7762a.this.f23829B.lock();
                try {
                    C7762a.this.f23830C.signalAll();
                } catch (Exception unused) {
                } finally {
                    C7762a.this.f23829B.unlock();
                }
            }

            @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
            public void onPeriodicNotification(AudioTrack audioTrack) {
            }
        }

        private b() {
            this.f23861a = C7762a.this.f23841h;
        }

        /* renamed from: a */
        public int m25456a() {
            return this.f23861a;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ReentrantLock reentrantLock;
            try {
                try {
                    DebugLog.LogD("PcmPlayer", "start player");
                    DebugLog.LogD("PcmPlayer", "mAudioFocus= " + C7762a.this.f23840g);
                    if (C7762a.this.f23840g) {
                        C7872e.m25987b(C7762a.this.f23836c, Boolean.valueOf(C7762a.this.f23843j), C7762a.this.f23831D);
                    } else {
                        C7872e.m25987b(C7762a.this.f23836c, Boolean.valueOf(C7762a.this.f23843j), null);
                    }
                    C7762a.this.f23835b.m25462a();
                    synchronized (C7762a.this.f23846m) {
                        try {
                            if (C7762a.this.f23839f != 4 && C7762a.this.f23839f != 3) {
                                C7762a.this.f23839f = 2;
                            }
                        } finally {
                        }
                    }
                    C7762a.this.m25443B();
                } catch (Exception e10) {
                    DebugLog.LogE(e10);
                    Message.obtain(C7762a.this.f23833F, 0, new SpeechError(IjkMediaPlayer.FFP_PROP_INT64_SELECTED_TIMEDTEXT_STREAM)).sendToTarget();
                    synchronized (C7762a.this.f23846m) {
                        C7762a.this.f23839f = 4;
                        if (C7762a.this.f23834a != null) {
                            C7762a.this.f23834a.release();
                            C7762a.this.f23834a = null;
                        }
                        if (C7762a.this.f23840g) {
                        }
                    }
                }
                while (true) {
                    C7762a.this.m25452t();
                    if (C7762a.this.f23839f == 2 || C7762a.this.f23839f == 1 || C7762a.this.f23858y) {
                        if (C7762a.this.f23835b.m25483v()) {
                            if (C7762a.this.m25447f(1, 2)) {
                                Message.obtain(C7762a.this.f23833F, 2).sendToTarget();
                                DebugLog.LogD("BUFFERING to PLAYING  fading ");
                                C7762a.this.m25443B();
                            }
                            int iM25478q = C7762a.this.f23835b.m25478q();
                            C7763b.a aVarM25477p = C7762a.this.f23835b.m25477p();
                            if (aVarM25477p != null) {
                                C7762a.this.f23832E = aVarM25477p.f23892d;
                                Message.obtain(C7762a.this.f23833F, 3, iM25478q, aVarM25477p.f23891c).sendToTarget();
                            }
                            if (C7762a.this.f23834a.getPlayState() != 3) {
                                C7762a.this.f23834a.play();
                            }
                            if (C7762a.this.f23859z) {
                                if (!C7762a.this.f23835b.m25481t() && !C7762a.this.f23835b.m25467f(C7762a.this.f23854u) && Math.abs(C7762a.this.f23856w - 0.0f) >= 0.1f) {
                                    DebugLog.LogD("no more size  fading ");
                                    C7762a.this.m25444D();
                                } else if (2 == C7762a.this.f23839f && ((C7762a.this.f23835b.m25481t() || C7762a.this.f23835b.m25467f(C7762a.this.f23854u)) && Math.abs(C7762a.this.f23856w - 1.0f) >= 0.1f)) {
                                    DebugLog.LogD("has buffer  fading ");
                                    C7762a.this.m25443B();
                                }
                            }
                            if (C7762a.this.f23858y) {
                                C7762a.this.m25449m();
                            }
                            C7762a.this.f23835b.m25463b(C7762a.this.f23834a, C7762a.this.f23850q);
                        } else if (C7762a.this.f23835b.m25482u()) {
                            DebugLog.LogD("play stoped");
                            int playbackHeadPosition = C7762a.this.f23834a.getPlaybackHeadPosition();
                            int iM25480s = (int) (C7762a.this.f23835b.m25480s() / 2);
                            if (iM25480s > playbackHeadPosition && C7762a.this.f23829B.tryLock()) {
                                C7762a.this.f23834a.setNotificationMarkerPosition(iM25480s);
                                DebugLog.LogI("PcmPlayer setNotificationMarkerPosition");
                                C7762a.this.f23834a.setPlaybackPositionUpdateListener(new a());
                                try {
                                    try {
                                        C7762a.this.f23830C.await(1000L, TimeUnit.MILLISECONDS);
                                        reentrantLock = C7762a.this.f23829B;
                                    } catch (Throwable th) {
                                        C7762a.this.f23829B.unlock();
                                        throw th;
                                    }
                                } catch (InterruptedException e11) {
                                    DebugLog.LogI("pcmplayer interrupted");
                                    e11.printStackTrace();
                                    reentrantLock = C7762a.this.f23829B;
                                }
                                reentrantLock.unlock();
                            }
                            synchronized (C7762a.this.f23846m) {
                                try {
                                    DebugLog.LogI("pcmplayer isover stop:" + C7762a.this.f23839f);
                                    if (C7762a.this.f23839f != 4) {
                                        C7762a.this.f23839f = 4;
                                        Message.obtain(C7762a.this.f23833F, 4).sendToTarget();
                                    }
                                    C7762a.this.f23858y = false;
                                } finally {
                                }
                            }
                        } else if (C7762a.this.f23858y) {
                            C7762a.this.f23858y = false;
                        } else {
                            if (C7762a.this.m25447f(2, 1)) {
                                DebugLog.LogD("play onpaused!");
                                Message.obtain(C7762a.this.f23833F, 1).sendToTarget();
                            }
                            Thread.sleep(5L);
                        }
                    } else if (C7762a.this.f23839f == 3) {
                        if (2 != C7762a.this.f23834a.getPlayState()) {
                            C7762a.this.f23834a.pause();
                            DebugLog.LogD("pause done");
                            Message.obtain(C7762a.this.f23833F, 1).sendToTarget();
                            if (C7762a.this.f23858y) {
                                C7762a.this.m25455z();
                            }
                        }
                        Thread.sleep(5L);
                    } else if (4 == C7762a.this.f23839f) {
                        C7762a.this.m25455z();
                        break;
                    }
                    C7762a.this.f23837d = null;
                    DebugLog.LogD("PcmPlayer", "player stopped");
                }
                if (C7762a.this.f23834a != null) {
                    C7762a.this.f23834a.stop();
                }
                synchronized (C7762a.this.f23846m) {
                    C7762a.this.f23839f = 4;
                }
                if (C7762a.this.f23834a != null) {
                    C7762a.this.f23834a.release();
                    C7762a.this.f23834a = null;
                }
                if (C7762a.this.f23840g) {
                    C7872e.m25988c(C7762a.this.f23836c, Boolean.valueOf(C7762a.this.f23843j), C7762a.this.f23831D);
                } else {
                    C7872e.m25988c(C7762a.this.f23836c, Boolean.valueOf(C7762a.this.f23843j), null);
                }
                C7762a.this.f23837d = null;
                DebugLog.LogD("PcmPlayer", "player stopped");
            } catch (Throwable th2) {
                synchronized (C7762a.this.f23846m) {
                    C7762a.this.f23839f = 4;
                    if (C7762a.this.f23834a != null) {
                        C7762a.this.f23834a.release();
                        C7762a.this.f23834a = null;
                    }
                    if (C7762a.this.f23840g) {
                        C7872e.m25988c(C7762a.this.f23836c, Boolean.valueOf(C7762a.this.f23843j), C7762a.this.f23831D);
                    } else {
                        C7872e.m25988c(C7762a.this.f23836c, Boolean.valueOf(C7762a.this.f23843j), null);
                    }
                    C7762a.this.f23837d = null;
                    DebugLog.LogD("PcmPlayer", "player stopped");
                    throw th2;
                }
            }
        }

        /* renamed from: a */
        public void m25457a(int i9) {
            this.f23861a = i9;
        }

        public /* synthetic */ b(C7762a c7762a, c cVar) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x743x.a$c */
    public class c implements AudioManager.OnAudioFocusChangeListener {
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i9) {
            if (i9 == -2 || i9 == -3 || i9 == -1) {
                DebugLog.LogD("PcmPlayer", "pause start");
                if (C7762a.this.m25451r()) {
                    DebugLog.LogD("PcmPlayer", "pause success");
                    C7762a.this.f23844k = true;
                    if (C7762a.this.f23838e != null) {
                        C7762a.this.f23838e.mo25461c();
                        return;
                    }
                    return;
                }
                return;
            }
            if (i9 == 1) {
                DebugLog.LogD("PcmPlayer", "resume start");
                if (C7762a.this.f23844k) {
                    C7762a.this.f23844k = false;
                    if (C7762a.this.m25454w()) {
                        DebugLog.LogD("PcmPlayer", "resume success");
                        if (C7762a.this.f23838e != null) {
                            C7762a.this.f23838e.mo25458a();
                        }
                    }
                }
            }
        }

        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x743x.a$d */
    public interface d {
        /* renamed from: a */
        void mo25458a();

        /* renamed from: a */
        void mo25459a(int i9, int i10, int i11);

        /* renamed from: b */
        void mo25460b();

        /* renamed from: c */
        void mo25461c();

        void onError(SpeechError speechError);
    }

    public C7762a(Context context, int i9, boolean z9, boolean z10, boolean z11) {
        this.f23834a = null;
        this.f23835b = null;
        this.f23836c = null;
        this.f23837d = null;
        this.f23838e = null;
        this.f23839f = 0;
        this.f23840g = true;
        this.f23841h = 3;
        this.f23843j = false;
        this.f23844k = false;
        this.f23845l = new Object();
        this.f23846m = this;
        this.f23847n = 2;
        this.f23848o = 500;
        this.f23849p = 50;
        this.f23850q = 1600;
        this.f23851r = 1.0f;
        this.f23852s = 0.0f;
        this.f23853t = 0.1f;
        this.f23854u = 16000;
        this.f23855v = 0.0f;
        this.f23856w = 1.0f;
        this.f23857x = 0.1f;
        this.f23858y = false;
        this.f23859z = false;
        this.f23828A = false;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f23829B = reentrantLock;
        this.f23830C = reentrantLock.newCondition();
        this.f23831D = new c();
        this.f23832E = 0;
        this.f23833F = new a(Looper.getMainLooper());
        this.f23836c = context;
        this.f23841h = i9;
        this.f23843j = z9;
        this.f23828A = z10;
        this.f23859z = z11;
    }

    /* renamed from: w */
    public boolean m25454w() {
        boolean zM25447f = m25447f(3, 2);
        C7872e.m25987b(this.f23836c, Boolean.valueOf(this.f23843j), this.f23831D);
        if (zM25447f) {
            DebugLog.LogD("resume start fade in");
            Message.obtain(this.f23833F, 2).sendToTarget();
            m25443B();
        }
        return zM25447f;
    }

    /* renamed from: B */
    public void m25443B() {
        if (this.f23828A) {
            synchronized (this.f23846m) {
                DebugLog.LogD("start fade in");
                this.f23858y = true;
                this.f23856w = 1.0f;
                this.f23857x = 0.1f;
            }
        }
    }

    /* renamed from: D */
    public void m25444D() {
        if (this.f23828A) {
            synchronized (this.f23846m) {
                DebugLog.LogD("start fade out");
                this.f23858y = true;
                this.f23856w = 0.0f;
                this.f23857x = -0.1f;
            }
        }
    }

    /* renamed from: F */
    public void m25445F() {
        if (4 != this.f23839f) {
            DebugLog.LogD("stop start fade out");
            m25444D();
        }
        synchronized (this.f23846m) {
            this.f23839f = 4;
        }
    }

    /* renamed from: e */
    public final void m25446e() throws Exception {
        DebugLog.LogD("PcmPlayer", "createAudio start");
        int iM25479r = this.f23835b.m25479r();
        this.f23842i = AudioTrack.getMinBufferSize(iM25479r, 2, 2);
        int i9 = iM25479r / 1000;
        this.f23850q = i9 * 100;
        this.f23854u = i9 * 1000;
        if (this.f23834a != null) {
            m25453v();
        }
        DebugLog.LogD("PcmPlayer", "createAudio || mStreamType = " + this.f23841h + ", buffer size: " + this.f23842i);
        this.f23834a = new AudioTrack(this.f23841h, iM25479r, 2, 2, this.f23842i * 2, 1);
        this.f23835b.m25474m(this.f23842i * 2);
        int i10 = this.f23842i;
        if (i10 == -2 || i10 == -1) {
            throw new Exception();
        }
        DebugLog.LogD("PcmPlayer", "createAudio end");
    }

    /* renamed from: f */
    public final boolean m25447f(int i9, int i10) {
        boolean z9;
        synchronized (this.f23846m) {
            try {
                if (i9 == this.f23839f) {
                    this.f23839f = i10;
                    z9 = true;
                } else {
                    z9 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z9;
    }

    /* renamed from: j */
    public boolean m25448j(C7763b c7763b, d dVar) {
        boolean z9;
        DebugLog.LogD("PcmPlayer", "play mPlaytate= " + this.f23839f + ",mAudioFocus= " + this.f23840g);
        synchronized (this.f23846m) {
            try {
                if (this.f23839f == 4 || this.f23839f == 0 || this.f23839f == 3 || this.f23837d == null) {
                    this.f23835b = c7763b;
                    this.f23838e = dVar;
                    b bVar = new b(this, null);
                    this.f23837d = bVar;
                    bVar.start();
                    z9 = true;
                } else {
                    z9 = false;
                }
            } finally {
            }
        }
        return z9;
    }

    /* renamed from: m */
    public void m25449m() {
        if (!this.f23828A) {
            this.f23858y = false;
            return;
        }
        synchronized (this.f23846m) {
            try {
                if (Math.abs(this.f23856w - this.f23855v) < 0.1f) {
                    this.f23855v = this.f23856w;
                    this.f23858y = false;
                    DebugLog.LogD("fading finish");
                } else {
                    this.f23855v += this.f23857x;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        AudioTrack audioTrack = this.f23834a;
        float f10 = this.f23855v;
        audioTrack.setStereoVolume(f10, f10);
    }

    /* renamed from: o */
    public int m25450o() {
        return this.f23839f;
    }

    /* renamed from: r */
    public boolean m25451r() {
        if (this.f23839f == 4 || this.f23839f == 3) {
            return false;
        }
        DebugLog.LogD("pause start fade out");
        m25444D();
        this.f23839f = 3;
        return true;
    }

    /* renamed from: t */
    public final void m25452t() throws Exception {
        b bVar = this.f23837d;
        if (this.f23834a == null || !(bVar == null || bVar.m25456a() == this.f23841h)) {
            DebugLog.LogD("PcmPlayer", "prepAudioPlayer || audiotrack is null or stream type is change.");
            m25446e();
            if (bVar != null) {
                bVar.m25457a(this.f23841h);
            }
        }
    }

    /* renamed from: v */
    public void m25453v() {
        synchronized (this.f23845l) {
            try {
                AudioTrack audioTrack = this.f23834a;
                if (audioTrack != null) {
                    if (audioTrack.getPlayState() == 3) {
                        this.f23834a.stop();
                    }
                    this.f23834a.release();
                    this.f23834a = null;
                }
                DebugLog.LogD("PcmPlayer", "mAudioTrack released");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: z */
    public void m25455z() {
        DebugLog.LogD("fading set silence");
        synchronized (this.f23846m) {
            try {
                if (Math.abs(0.0f - this.f23856w) < 0.1f) {
                    this.f23855v = 0.0f;
                    this.f23858y = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        AudioTrack audioTrack = this.f23834a;
        float f10 = this.f23855v;
        audioTrack.setStereoVolume(f10, f10);
    }

    public C7762a(Context context) {
        this.f23834a = null;
        this.f23835b = null;
        this.f23836c = null;
        this.f23837d = null;
        this.f23838e = null;
        this.f23839f = 0;
        this.f23840g = true;
        this.f23841h = 3;
        this.f23843j = false;
        this.f23844k = false;
        this.f23845l = new Object();
        this.f23846m = this;
        this.f23847n = 2;
        this.f23848o = 500;
        this.f23849p = 50;
        this.f23850q = 1600;
        this.f23851r = 1.0f;
        this.f23852s = 0.0f;
        this.f23853t = 0.1f;
        this.f23854u = 16000;
        this.f23855v = 0.0f;
        this.f23856w = 1.0f;
        this.f23857x = 0.1f;
        this.f23858y = false;
        this.f23859z = false;
        this.f23828A = false;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f23829B = reentrantLock;
        this.f23830C = reentrantLock.newCondition();
        this.f23831D = new c();
        this.f23832E = 0;
        this.f23833F = new a(Looper.getMainLooper());
        this.f23836c = context;
    }
}
