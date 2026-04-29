package x743x;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.ksyun.media.streamer.util.audio.PcmPlayer;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import x743x.C41325b;
import z102z.C41832e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x743x.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41324a {

    /* renamed from: A */
    public boolean f150076A;

    /* renamed from: B */
    public ReentrantLock f150077B;

    /* renamed from: C */
    public Condition f150078C;

    /* renamed from: D */
    public AudioManager.OnAudioFocusChangeListener f150079D;

    /* renamed from: E */
    public int f150080E;

    /* renamed from: F */
    public Handler f150081F;

    /* renamed from: a */
    public AudioTrack f150082a;

    /* renamed from: b */
    public C41325b f150083b;

    /* renamed from: c */
    public Context f150084c;

    /* renamed from: d */
    public b f150085d;

    /* renamed from: e */
    public d f150086e;

    /* renamed from: f */
    public volatile int f150087f;

    /* renamed from: g */
    public boolean f150088g;

    /* renamed from: h */
    public int f150089h;

    /* renamed from: i */
    public int f150090i;

    /* renamed from: j */
    public boolean f150091j;

    /* renamed from: k */
    public boolean f150092k;

    /* renamed from: l */
    public Object f150093l;

    /* renamed from: m */
    public Object f150094m;

    /* renamed from: n */
    public final int f150095n;

    /* renamed from: o */
    public final int f150096o;

    /* renamed from: p */
    public final int f150097p;

    /* renamed from: q */
    public int f150098q;

    /* renamed from: r */
    public final float f150099r;

    /* renamed from: s */
    public final float f150100s;

    /* renamed from: t */
    public final float f150101t;

    /* renamed from: u */
    public int f150102u;

    /* renamed from: v */
    public float f150103v;

    /* renamed from: w */
    public float f150104w;

    /* renamed from: x */
    public float f150105x;

    /* renamed from: y */
    public boolean f150106y;

    /* renamed from: z */
    public boolean f150107z;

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
            int i11 = message.what;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 == 4 && C41324a.this.f150086e != null) {
                                C41324a.this.f150086e.mo167222b();
                                C41324a.this.f150086e = null;
                            }
                        } else if (C41324a.this.f150086e != null) {
                            C41324a.this.f150086e.mo167221a(message.arg1, message.arg2, C41324a.this.f150080E);
                        }
                    } else if (C41324a.this.f150086e != null) {
                        C41324a.this.f150086e.mo167220a();
                    }
                } else if (C41324a.this.f150086e != null) {
                    C41324a.this.f150086e.mo167223c();
                }
            } else if (C41324a.this.f150086e != null) {
                C41324a.this.f150086e.onError((SpeechError) message.obj);
                C41324a.this.f150086e = null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x743x.a$b */
    public class b extends Thread {

        /* renamed from: a */
        private int f150109a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: x743x.a$b$a */
        public class a implements AudioTrack.OnPlaybackPositionUpdateListener {
            public a() {
            }

            @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
            public void onMarkerReached(AudioTrack audioTrack) {
                DebugLog.LogI("PcmPlayer onMarkerReached");
                C41324a.this.f150077B.lock();
                try {
                    C41324a.this.f150078C.signalAll();
                } catch (Exception unused) {
                } finally {
                    C41324a.this.f150077B.unlock();
                }
            }

            @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
            public void onPeriodicNotification(AudioTrack audioTrack) {
            }
        }

        private b() {
            this.f150109a = C41324a.this.f150089h;
        }

        /* renamed from: a */
        public int m167218a() {
            return this.f150109a;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ReentrantLock reentrantLock;
            try {
                try {
                    DebugLog.LogD(PcmPlayer.TAG, "start player");
                    DebugLog.LogD(PcmPlayer.TAG, "mAudioFocus= " + C41324a.this.f150088g);
                    if (C41324a.this.f150088g) {
                        C41832e.m169175b(C41324a.this.f150084c, Boolean.valueOf(C41324a.this.f150091j), C41324a.this.f150079D);
                    } else {
                        C41832e.m169175b(C41324a.this.f150084c, Boolean.valueOf(C41324a.this.f150091j), null);
                    }
                    C41324a.this.f150083b.m167224a();
                    synchronized (C41324a.this.f150094m) {
                        try {
                            if (C41324a.this.f150087f != 4 && C41324a.this.f150087f != 3) {
                                C41324a.this.f150087f = 2;
                            }
                        } finally {
                        }
                    }
                    C41324a.this.m167205B();
                } catch (Exception e11) {
                    DebugLog.LogE(e11);
                    Message.obtain(C41324a.this.f150081F, 0, new SpeechError(20011)).sendToTarget();
                    synchronized (C41324a.this.f150094m) {
                        C41324a.this.f150087f = 4;
                        if (C41324a.this.f150082a != null) {
                            C41324a.this.f150082a.release();
                            C41324a.this.f150082a = null;
                        }
                        if (C41324a.this.f150088g) {
                        }
                    }
                }
                while (true) {
                    C41324a.this.m167214t();
                    if (C41324a.this.f150087f == 2 || C41324a.this.f150087f == 1 || C41324a.this.f150106y) {
                        if (C41324a.this.f150083b.m167245v()) {
                            if (C41324a.this.m167209f(1, 2)) {
                                Message.obtain(C41324a.this.f150081F, 2).sendToTarget();
                                DebugLog.LogD("BUFFERING to PLAYING  fading ");
                                C41324a.this.m167205B();
                            }
                            int iM167240q = C41324a.this.f150083b.m167240q();
                            C41325b.a aVarM167239p = C41324a.this.f150083b.m167239p();
                            if (aVarM167239p != null) {
                                C41324a.this.f150080E = aVarM167239p.f150140d;
                                Message.obtain(C41324a.this.f150081F, 3, iM167240q, aVarM167239p.f150139c).sendToTarget();
                            }
                            if (C41324a.this.f150082a.getPlayState() != 3) {
                                C41324a.this.f150082a.play();
                            }
                            if (C41324a.this.f150107z) {
                                if (!C41324a.this.f150083b.m167243t() && !C41324a.this.f150083b.m167229f(C41324a.this.f150102u) && Math.abs(C41324a.this.f150104w - 0.0f) >= 0.1f) {
                                    DebugLog.LogD("no more size  fading ");
                                    C41324a.this.m167206D();
                                } else if (2 == C41324a.this.f150087f && ((C41324a.this.f150083b.m167243t() || C41324a.this.f150083b.m167229f(C41324a.this.f150102u)) && Math.abs(C41324a.this.f150104w - 1.0f) >= 0.1f)) {
                                    DebugLog.LogD("has buffer  fading ");
                                    C41324a.this.m167205B();
                                }
                            }
                            if (C41324a.this.f150106y) {
                                C41324a.this.m167211m();
                            }
                            C41324a.this.f150083b.m167225b(C41324a.this.f150082a, C41324a.this.f150098q);
                        } else if (C41324a.this.f150083b.m167244u()) {
                            DebugLog.LogD("play stoped");
                            int playbackHeadPosition = C41324a.this.f150082a.getPlaybackHeadPosition();
                            int iM167242s = (int) (C41324a.this.f150083b.m167242s() / 2);
                            if (iM167242s > playbackHeadPosition && C41324a.this.f150077B.tryLock()) {
                                C41324a.this.f150082a.setNotificationMarkerPosition(iM167242s);
                                DebugLog.LogI("PcmPlayer setNotificationMarkerPosition");
                                C41324a.this.f150082a.setPlaybackPositionUpdateListener(new a());
                                try {
                                    try {
                                        C41324a.this.f150078C.await(1000L, TimeUnit.MILLISECONDS);
                                        reentrantLock = C41324a.this.f150077B;
                                    } catch (Throwable th2) {
                                        C41324a.this.f150077B.unlock();
                                        throw th2;
                                    }
                                } catch (InterruptedException e12) {
                                    DebugLog.LogI("pcmplayer interrupted");
                                    e12.printStackTrace();
                                    reentrantLock = C41324a.this.f150077B;
                                }
                                reentrantLock.unlock();
                            }
                            synchronized (C41324a.this.f150094m) {
                                try {
                                    DebugLog.LogI("pcmplayer isover stop:" + C41324a.this.f150087f);
                                    if (C41324a.this.f150087f != 4) {
                                        C41324a.this.f150087f = 4;
                                        Message.obtain(C41324a.this.f150081F, 4).sendToTarget();
                                    }
                                    C41324a.this.f150106y = false;
                                } finally {
                                }
                            }
                        } else if (C41324a.this.f150106y) {
                            C41324a.this.f150106y = false;
                        } else {
                            if (C41324a.this.m167209f(2, 1)) {
                                DebugLog.LogD("play onpaused!");
                                Message.obtain(C41324a.this.f150081F, 1).sendToTarget();
                            }
                            Thread.sleep(5L);
                        }
                    } else if (C41324a.this.f150087f == 3) {
                        if (2 != C41324a.this.f150082a.getPlayState()) {
                            C41324a.this.f150082a.pause();
                            DebugLog.LogD("pause done");
                            Message.obtain(C41324a.this.f150081F, 1).sendToTarget();
                            if (C41324a.this.f150106y) {
                                C41324a.this.m167217z();
                            }
                        }
                        Thread.sleep(5L);
                    } else if (4 == C41324a.this.f150087f) {
                        C41324a.this.m167217z();
                        break;
                    }
                    C41324a.this.f150085d = null;
                    DebugLog.LogD(PcmPlayer.TAG, "player stopped");
                }
                if (C41324a.this.f150082a != null) {
                    C41324a.this.f150082a.stop();
                }
                synchronized (C41324a.this.f150094m) {
                    C41324a.this.f150087f = 4;
                }
                if (C41324a.this.f150082a != null) {
                    C41324a.this.f150082a.release();
                    C41324a.this.f150082a = null;
                }
                if (C41324a.this.f150088g) {
                    C41832e.m169176c(C41324a.this.f150084c, Boolean.valueOf(C41324a.this.f150091j), C41324a.this.f150079D);
                } else {
                    C41832e.m169176c(C41324a.this.f150084c, Boolean.valueOf(C41324a.this.f150091j), null);
                }
                C41324a.this.f150085d = null;
                DebugLog.LogD(PcmPlayer.TAG, "player stopped");
            } catch (Throwable th3) {
                synchronized (C41324a.this.f150094m) {
                    C41324a.this.f150087f = 4;
                    if (C41324a.this.f150082a != null) {
                        C41324a.this.f150082a.release();
                        C41324a.this.f150082a = null;
                    }
                    if (C41324a.this.f150088g) {
                        C41832e.m169176c(C41324a.this.f150084c, Boolean.valueOf(C41324a.this.f150091j), C41324a.this.f150079D);
                    } else {
                        C41832e.m169176c(C41324a.this.f150084c, Boolean.valueOf(C41324a.this.f150091j), null);
                    }
                    C41324a.this.f150085d = null;
                    DebugLog.LogD(PcmPlayer.TAG, "player stopped");
                    throw th3;
                }
            }
        }

        /* renamed from: a */
        public void m167219a(int i11) {
            this.f150109a = i11;
        }

        public /* synthetic */ b(C41324a c41324a, c cVar) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x743x.a$c */
    public class c implements AudioManager.OnAudioFocusChangeListener {
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i11) {
            if (i11 == -2 || i11 == -3 || i11 == -1) {
                DebugLog.LogD(PcmPlayer.TAG, "pause start");
                if (C41324a.this.m167213r()) {
                    DebugLog.LogD(PcmPlayer.TAG, "pause success");
                    C41324a.this.f150092k = true;
                    if (C41324a.this.f150086e != null) {
                        C41324a.this.f150086e.mo167223c();
                        return;
                    }
                    return;
                }
                return;
            }
            if (i11 == 1) {
                DebugLog.LogD(PcmPlayer.TAG, "resume start");
                if (C41324a.this.f150092k) {
                    C41324a.this.f150092k = false;
                    if (C41324a.this.m167216w()) {
                        DebugLog.LogD(PcmPlayer.TAG, "resume success");
                        if (C41324a.this.f150086e != null) {
                            C41324a.this.f150086e.mo167220a();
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
        void mo167220a();

        /* renamed from: a */
        void mo167221a(int i11, int i12, int i13);

        /* renamed from: b */
        void mo167222b();

        /* renamed from: c */
        void mo167223c();

        void onError(SpeechError speechError);
    }

    public C41324a(Context context, int i11, boolean z11, boolean z12, boolean z13) {
        this.f150082a = null;
        this.f150083b = null;
        this.f150084c = null;
        this.f150085d = null;
        this.f150086e = null;
        this.f150087f = 0;
        this.f150088g = true;
        this.f150089h = 3;
        this.f150091j = false;
        this.f150092k = false;
        this.f150093l = new Object();
        this.f150094m = this;
        this.f150095n = 2;
        this.f150096o = 500;
        this.f150097p = 50;
        this.f150098q = 1600;
        this.f150099r = 1.0f;
        this.f150100s = 0.0f;
        this.f150101t = 0.1f;
        this.f150102u = 16000;
        this.f150103v = 0.0f;
        this.f150104w = 1.0f;
        this.f150105x = 0.1f;
        this.f150106y = false;
        this.f150107z = false;
        this.f150076A = false;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f150077B = reentrantLock;
        this.f150078C = reentrantLock.newCondition();
        this.f150079D = new c();
        this.f150080E = 0;
        this.f150081F = new a(Looper.getMainLooper());
        this.f150084c = context;
        this.f150089h = i11;
        this.f150091j = z11;
        this.f150076A = z12;
        this.f150107z = z13;
    }

    /* renamed from: w */
    public boolean m167216w() {
        boolean zM167209f = m167209f(3, 2);
        C41832e.m169175b(this.f150084c, Boolean.valueOf(this.f150091j), this.f150079D);
        if (zM167209f) {
            DebugLog.LogD("resume start fade in");
            Message.obtain(this.f150081F, 2).sendToTarget();
            m167205B();
        }
        return zM167209f;
    }

    /* renamed from: B */
    public void m167205B() {
        if (this.f150076A) {
            synchronized (this.f150094m) {
                DebugLog.LogD("start fade in");
                this.f150106y = true;
                this.f150104w = 1.0f;
                this.f150105x = 0.1f;
            }
        }
    }

    /* renamed from: D */
    public void m167206D() {
        if (this.f150076A) {
            synchronized (this.f150094m) {
                DebugLog.LogD("start fade out");
                this.f150106y = true;
                this.f150104w = 0.0f;
                this.f150105x = -0.1f;
            }
        }
    }

    /* renamed from: F */
    public void m167207F() {
        if (4 != this.f150087f) {
            DebugLog.LogD("stop start fade out");
            m167206D();
        }
        synchronized (this.f150094m) {
            this.f150087f = 4;
        }
    }

    /* renamed from: e */
    public final void m167208e() throws Exception {
        DebugLog.LogD(PcmPlayer.TAG, "createAudio start");
        int iM167241r = this.f150083b.m167241r();
        this.f150090i = AudioTrack.getMinBufferSize(iM167241r, 2, 2);
        int i11 = iM167241r / 1000;
        this.f150098q = i11 * 100;
        this.f150102u = i11 * 1000;
        if (this.f150082a != null) {
            m167215v();
        }
        DebugLog.LogD(PcmPlayer.TAG, "createAudio || mStreamType = " + this.f150089h + ", buffer size: " + this.f150090i);
        this.f150082a = new AudioTrack(this.f150089h, iM167241r, 2, 2, this.f150090i * 2, 1);
        this.f150083b.m167236m(this.f150090i * 2);
        int i12 = this.f150090i;
        if (i12 == -2 || i12 == -1) {
            throw new Exception();
        }
        DebugLog.LogD(PcmPlayer.TAG, "createAudio end");
    }

    /* renamed from: f */
    public final boolean m167209f(int i11, int i12) {
        boolean z11;
        synchronized (this.f150094m) {
            try {
                if (i11 == this.f150087f) {
                    this.f150087f = i12;
                    z11 = true;
                } else {
                    z11 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    /* renamed from: j */
    public boolean m167210j(C41325b c41325b, d dVar) {
        boolean z11;
        DebugLog.LogD(PcmPlayer.TAG, "play mPlaytate= " + this.f150087f + ",mAudioFocus= " + this.f150088g);
        synchronized (this.f150094m) {
            try {
                if (this.f150087f == 4 || this.f150087f == 0 || this.f150087f == 3 || this.f150085d == null) {
                    this.f150083b = c41325b;
                    this.f150086e = dVar;
                    b bVar = new b(this, null);
                    this.f150085d = bVar;
                    bVar.start();
                    z11 = true;
                } else {
                    z11 = false;
                }
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: m */
    public void m167211m() {
        if (!this.f150076A) {
            this.f150106y = false;
            return;
        }
        synchronized (this.f150094m) {
            try {
                if (Math.abs(this.f150104w - this.f150103v) < 0.1f) {
                    this.f150103v = this.f150104w;
                    this.f150106y = false;
                    DebugLog.LogD("fading finish");
                } else {
                    this.f150103v += this.f150105x;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        AudioTrack audioTrack = this.f150082a;
        float f11 = this.f150103v;
        audioTrack.setStereoVolume(f11, f11);
    }

    /* renamed from: o */
    public int m167212o() {
        return this.f150087f;
    }

    /* renamed from: r */
    public boolean m167213r() {
        if (this.f150087f == 4 || this.f150087f == 3) {
            return false;
        }
        DebugLog.LogD("pause start fade out");
        m167206D();
        this.f150087f = 3;
        return true;
    }

    /* renamed from: t */
    public final void m167214t() throws Exception {
        b bVar = this.f150085d;
        if (this.f150082a == null || !(bVar == null || bVar.m167218a() == this.f150089h)) {
            DebugLog.LogD(PcmPlayer.TAG, "prepAudioPlayer || audiotrack is null or stream type is change.");
            m167208e();
            if (bVar != null) {
                bVar.m167219a(this.f150089h);
            }
        }
    }

    /* renamed from: v */
    public void m167215v() {
        synchronized (this.f150093l) {
            try {
                AudioTrack audioTrack = this.f150082a;
                if (audioTrack != null) {
                    if (audioTrack.getPlayState() == 3) {
                        this.f150082a.stop();
                    }
                    this.f150082a.release();
                    this.f150082a = null;
                }
                DebugLog.LogD(PcmPlayer.TAG, "mAudioTrack released");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: z */
    public void m167217z() {
        DebugLog.LogD("fading set silence");
        synchronized (this.f150094m) {
            try {
                if (Math.abs(0.0f - this.f150104w) < 0.1f) {
                    this.f150103v = 0.0f;
                    this.f150106y = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        AudioTrack audioTrack = this.f150082a;
        float f11 = this.f150103v;
        audioTrack.setStereoVolume(f11, f11);
    }

    public C41324a(Context context) {
        this.f150082a = null;
        this.f150083b = null;
        this.f150084c = null;
        this.f150085d = null;
        this.f150086e = null;
        this.f150087f = 0;
        this.f150088g = true;
        this.f150089h = 3;
        this.f150091j = false;
        this.f150092k = false;
        this.f150093l = new Object();
        this.f150094m = this;
        this.f150095n = 2;
        this.f150096o = 500;
        this.f150097p = 50;
        this.f150098q = 1600;
        this.f150099r = 1.0f;
        this.f150100s = 0.0f;
        this.f150101t = 0.1f;
        this.f150102u = 16000;
        this.f150103v = 0.0f;
        this.f150104w = 1.0f;
        this.f150105x = 0.1f;
        this.f150106y = false;
        this.f150107z = false;
        this.f150076A = false;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f150077B = reentrantLock;
        this.f150078C = reentrantLock.newCondition();
        this.f150079D = new c();
        this.f150080E = 0;
        this.f150081F = new a(Looper.getMainLooper());
        this.f150084c = context;
    }
}
