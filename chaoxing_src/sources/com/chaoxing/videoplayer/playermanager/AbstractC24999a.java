package com.chaoxing.videoplayer.playermanager;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import com.chaoxing.videoplayer.base.InterfaceC24967a;
import com.chaoxing.videoplayer.cache2.VideoCache;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import p791nt.InterfaceC38009b;
import p838ot.C38832a;
import p838ot.InterfaceC38833b;
import tt.C40350a;
import tt.C40352c;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import yt.C41764b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.videoplayer.playermanager.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC24999a implements IMediaPlayer.OnPreparedListener, IMediaPlayer.OnCompletionListener, IMediaPlayer.OnBufferingUpdateListener, IMediaPlayer.OnSeekCompleteListener, IMediaPlayer.OnErrorListener, IMediaPlayer.OnVideoSizeChangedListener, IMediaPlayer.OnInfoListener, InterfaceC24967a, InterfaceC38833b.a {

    /* renamed from: s */
    public static String f95321s = "GSYVideoBaseManager";

    /* renamed from: t */
    public static final int f95322t = 0;

    /* renamed from: u */
    public static final int f95323u = 1;

    /* renamed from: v */
    public static final int f95324v = 2;

    /* renamed from: w */
    public static final int f95325w = 3;

    /* renamed from: x */
    public static final int f95326x = -192;

    /* renamed from: a */
    public Context f95327a;

    /* renamed from: b */
    public i f95328b;

    /* renamed from: c */
    public Handler f95329c;

    /* renamed from: d */
    public WeakReference<InterfaceC38009b> f95330d;

    /* renamed from: e */
    public WeakReference<InterfaceC38009b> f95331e;

    /* renamed from: f */
    public List<C40352c> f95332f;

    /* renamed from: h */
    public InterfaceC25000b f95334h;

    /* renamed from: i */
    public InterfaceC38833b f95335i;

    /* renamed from: l */
    public int f95338l;

    /* renamed from: n */
    public int f95340n;

    /* renamed from: q */
    public boolean f95343q;

    /* renamed from: g */
    public String f95333g = "";

    /* renamed from: j */
    public int f95336j = 0;

    /* renamed from: k */
    public int f95337k = 0;

    /* renamed from: m */
    public int f95339m = -22;

    /* renamed from: o */
    public int f95341o = 8000;

    /* renamed from: p */
    public boolean f95342p = false;

    /* renamed from: r */
    public Runnable f95344r = new h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.playermanager.a$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC24999a.this.m102539E();
            if (AbstractC24999a.this.mo102359x() != null) {
                AbstractC24999a.this.mo102359x().onPrepared();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.playermanager.a$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC24999a.this.m102539E();
            if (AbstractC24999a.this.mo102359x() != null) {
                AbstractC24999a.this.mo102359x().mo81231d();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.playermanager.a$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$percent;

        public c(final int val$percent) {
            this.val$percent = val$percent;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (AbstractC24999a.this.mo102359x() != null) {
                int i11 = this.val$percent;
                AbstractC24999a abstractC24999a = AbstractC24999a.this;
                if (i11 > abstractC24999a.f95340n) {
                    abstractC24999a.mo102359x().mo102279l(this.val$percent);
                } else {
                    abstractC24999a.mo102359x().mo102279l(AbstractC24999a.this.f95340n);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.playermanager.a$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC24999a.this.m102539E();
            if (AbstractC24999a.this.mo102359x() != null) {
                AbstractC24999a.this.mo102359x().mo81234i();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.playermanager.a$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$extra;
        final /* synthetic */ int val$what;

        public e(final int val$what, final int val$extra) {
            this.val$what = val$what;
            this.val$extra = val$extra;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC24999a.this.m102539E();
            if (AbstractC24999a.this.mo102359x() != null) {
                AbstractC24999a.this.mo102359x().mo102284o(this.val$what, this.val$extra);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.playermanager.a$f */
    public class f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$extra;
        final /* synthetic */ int val$what;

        public f(final int val$what, final int val$extra) {
            this.val$what = val$what;
            this.val$extra = val$extra;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC24999a abstractC24999a = AbstractC24999a.this;
            if (abstractC24999a.f95343q) {
                int i11 = this.val$what;
                if (i11 == 701) {
                    abstractC24999a.m102560Z();
                } else if (i11 == 702) {
                    abstractC24999a.m102539E();
                }
            }
            if (AbstractC24999a.this.mo102359x() != null) {
                AbstractC24999a.this.mo102359x().mo102235b(this.val$what, this.val$extra);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.playermanager.a$g */
    public class g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (AbstractC24999a.this.mo102359x() != null) {
                AbstractC24999a.this.mo102359x().mo102329p();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.playermanager.a$h */
    public class h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (AbstractC24999a.this.f95330d != null) {
                C41764b.m168900e("time out for error listener");
                AbstractC24999a.this.mo102359x().mo102284o(AbstractC24999a.f95326x, AbstractC24999a.f95326x);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.playermanager.a$i */
    public class i extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public i(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(msg);
            int i11 = msg.what;
            if (i11 == 0) {
                AbstractC24999a.this.m102551Q(msg);
            } else if (i11 != 2) {
                if (i11 == 3) {
                    AbstractC24999a.this.m102554T(msg);
                }
            } else {
                InterfaceC25000b interfaceC25000b = AbstractC24999a.this.f95334h;
                if (interfaceC25000b != null) {
                    interfaceC25000b.release();
                }
                InterfaceC38833b interfaceC38833b = AbstractC24999a.this.f95335i;
                if (interfaceC38833b != null) {
                    interfaceC38833b.release();
                }
                AbstractC24999a abstractC24999a = AbstractC24999a.this;
                abstractC24999a.f95340n = 0;
                abstractC24999a.m102556V(false);
                AbstractC24999a.this.m102539E();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: B */
    public void mo102335B(String url, Map<String, String> mapHeadData, boolean loop, float speed, VideoCache videoCache) {
        mo102351p(url, mapHeadData, loop, speed, videoCache, null);
    }

    /* renamed from: Q */
    public final void m102551Q(Message msg) {
        try {
            this.f95336j = 0;
            this.f95337k = 0;
            InterfaceC25000b interfaceC25000b = this.f95334h;
            if (interfaceC25000b != null) {
                interfaceC25000b.release();
            }
            this.f95334h = m102547M();
            InterfaceC38833b interfaceC38833bM102543I = m102543I();
            this.f95335i = interfaceC38833bM102543I;
            if (interfaceC38833bM102543I != null) {
                interfaceC38833bM102543I.mo158610f(this);
            }
            this.f95334h.mo102569i(this.f95327a, msg, this.f95332f, this.f95335i);
            m102556V(this.f95342p);
            IMediaPlayer iMediaPlayerMo102561a = this.f95334h.mo102561a();
            iMediaPlayerMo102561a.setOnCompletionListener(this);
            iMediaPlayerMo102561a.setOnBufferingUpdateListener(this);
            iMediaPlayerMo102561a.setScreenOnWhilePlaying(true);
            iMediaPlayerMo102561a.setOnPreparedListener(this);
            iMediaPlayerMo102561a.setOnSeekCompleteListener(this);
            iMediaPlayerMo102561a.setOnErrorListener(this);
            iMediaPlayerMo102561a.setOnInfoListener(this);
            iMediaPlayerMo102561a.setOnVideoSizeChangedListener(this);
            iMediaPlayerMo102561a.prepareAsync();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: A */
    public void mo102334A(int lastState) {
        this.f95338l = lastState;
    }

    /* renamed from: E */
    public void m102539E() {
        C41764b.m168900e("cancelTimeOutBuffer");
        if (this.f95343q) {
            this.f95329c.removeCallbacks(this.f95344r);
        }
    }

    /* renamed from: F */
    public void m102540F(Context context) {
        InterfaceC38833b interfaceC38833b = this.f95335i;
        if (interfaceC38833b != null) {
            interfaceC38833b.mo158607c(context);
        } else if (m102543I() != null) {
            m102543I().mo158607c(context);
        }
    }

    /* renamed from: G */
    public void m102541G(Context context, VideoCache videoCache) {
        InterfaceC38833b interfaceC38833b = this.f95335i;
        if (interfaceC38833b != null) {
            interfaceC38833b.mo158611g(context, videoCache);
        } else if (m102543I() != null) {
            m102543I().mo158611g(context, videoCache);
        }
    }

    /* renamed from: J */
    public InterfaceC38833b m102544J() {
        return this.f95335i;
    }

    /* renamed from: K */
    public InterfaceC25000b m102545K() {
        return this.f95334h;
    }

    /* renamed from: L */
    public List<C40352c> m102546L() {
        return this.f95332f;
    }

    /* renamed from: N */
    public int m102548N() {
        return this.f95341o;
    }

    /* renamed from: O */
    public void m102549O() {
        this.f95328b = new i(Looper.getMainLooper());
        this.f95329c = new Handler();
    }

    /* renamed from: R */
    public boolean m102552R() {
        return this.f95342p;
    }

    /* renamed from: S */
    public boolean m102553S() {
        return this.f95343q;
    }

    /* renamed from: T */
    public final void m102554T(Message msg) {
        InterfaceC25000b interfaceC25000b;
        if (msg.obj == null || (interfaceC25000b = this.f95334h) == null) {
            return;
        }
        interfaceC25000b.releaseSurface();
    }

    /* renamed from: U */
    public void m102555U(Message message) {
        this.f95328b.sendMessage(message);
    }

    /* renamed from: V */
    public void m102556V(boolean needMute) {
        this.f95342p = needMute;
        InterfaceC25000b interfaceC25000b = this.f95334h;
        if (interfaceC25000b != null) {
            interfaceC25000b.mo102567g(needMute);
        }
    }

    /* renamed from: W */
    public void m102557W(List<C40352c> optionModelList) {
        this.f95332f = optionModelList;
    }

    /* renamed from: X */
    public void m102558X(int timeOut, boolean needTimeOutOther) {
        this.f95341o = timeOut;
        this.f95343q = needTimeOutOther;
    }

    /* renamed from: Y */
    public final void m102559Y(Message msg) {
        InterfaceC25000b interfaceC25000b = this.f95334h;
        if (interfaceC25000b != null) {
            interfaceC25000b.mo102564d(msg);
        }
    }

    /* renamed from: Z */
    public void m102560Z() {
        C41764b.m168900e("startTimeOutBuffer");
        this.f95329c.postDelayed(this.f95344r, this.f95341o);
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: b */
    public void mo102337b(float speed, boolean soundTouch) {
        InterfaceC25000b interfaceC25000b = this.f95334h;
        if (interfaceC25000b != null) {
            interfaceC25000b.mo102562b(speed, soundTouch);
        }
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: c */
    public void mo102338c(float speed, boolean soundTouch) {
        InterfaceC25000b interfaceC25000b = this.f95334h;
        if (interfaceC25000b != null) {
            interfaceC25000b.mo102563c(speed, soundTouch);
        }
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: e */
    public long mo102340e() {
        InterfaceC25000b interfaceC25000b = this.f95334h;
        if (interfaceC25000b != null) {
            return interfaceC25000b.mo102565e();
        }
        return 0L;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: f */
    public int mo102341f() {
        InterfaceC25000b interfaceC25000b = this.f95334h;
        if (interfaceC25000b != null) {
            return interfaceC25000b.mo102566f();
        }
        return 0;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    public long getCurrentPosition() {
        InterfaceC25000b interfaceC25000b = this.f95334h;
        if (interfaceC25000b != null) {
            return interfaceC25000b.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    public int getCurrentVideoHeight() {
        return this.f95337k;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    public int getCurrentVideoWidth() {
        return this.f95336j;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    public long getDuration() {
        InterfaceC25000b interfaceC25000b = this.f95334h;
        if (interfaceC25000b != null) {
            return interfaceC25000b.getDuration();
        }
        return 0L;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    public int getPlayPosition() {
        return this.f95339m;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    public int getVideoHeight() {
        InterfaceC25000b interfaceC25000b = this.f95334h;
        if (interfaceC25000b != null) {
            return interfaceC25000b.getVideoHeight();
        }
        return 0;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    public int getVideoSarDen() {
        InterfaceC25000b interfaceC25000b = this.f95334h;
        if (interfaceC25000b != null) {
            return interfaceC25000b.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    public int getVideoSarNum() {
        InterfaceC25000b interfaceC25000b = this.f95334h;
        if (interfaceC25000b != null) {
            return interfaceC25000b.getVideoSarNum();
        }
        return 0;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    public int getVideoWidth() {
        InterfaceC25000b interfaceC25000b = this.f95334h;
        if (interfaceC25000b != null) {
            return interfaceC25000b.getVideoWidth();
        }
        return 0;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: h */
    public boolean mo102343h() {
        InterfaceC25000b interfaceC25000b = this.f95334h;
        if (interfaceC25000b != null) {
            return interfaceC25000b.mo102568h();
        }
        return false;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: i */
    public void mo102344i(String playTag) {
        this.f95333g = playTag;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    public boolean isPlaying() {
        InterfaceC25000b interfaceC25000b = this.f95334h;
        if (interfaceC25000b != null) {
            return interfaceC25000b.isPlaying();
        }
        return false;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: j */
    public int mo102345j() {
        return this.f95338l;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: k */
    public InterfaceC38009b mo102346k() {
        WeakReference<InterfaceC38009b> weakReference = this.f95331e;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: m */
    public int mo102348m() {
        return 10001;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: n */
    public void mo102349n(int currentVideoHeight) {
        this.f95337k = currentVideoHeight;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: o */
    public InterfaceC25000b mo102350o() {
        return this.f95334h;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(IMediaPlayer mp2, final int percent) {
        this.f95329c.post(new c(percent));
    }

    @Override // p838ot.InterfaceC38833b.a
    public void onCacheAvailable(File cacheFile, String url, int percentsAvailable) {
        this.f95340n = percentsAvailable;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
    public void onCompletion(IMediaPlayer mp2) {
        this.f95329c.post(new b());
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
    public boolean onError(IMediaPlayer mp2, final int what, final int extra) {
        this.f95329c.post(new e(what, extra));
        return true;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
    public boolean onInfo(IMediaPlayer mp2, final int what, final int extra) {
        this.f95329c.post(new f(what, extra));
        return false;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
    public void onPrepared(IMediaPlayer mp2) {
        this.f95329c.post(new a());
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(IMediaPlayer mp2) {
        this.f95329c.post(new d());
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    public void pause() {
        InterfaceC25000b interfaceC25000b = this.f95334h;
        if (interfaceC25000b != null) {
            interfaceC25000b.pause();
        }
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: q */
    public void mo102352q(InterfaceC38009b listener) {
        if (listener == null) {
            this.f95330d = null;
        } else {
            this.f95330d = new WeakReference<>(listener);
        }
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: r */
    public void mo102353r(InterfaceC38009b lastListener) {
        if (lastListener == null) {
            this.f95331e = null;
        } else {
            this.f95331e = new WeakReference<>(lastListener);
        }
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: s */
    public void mo102354s(Surface holder) {
        Message message = new Message();
        message.what = 1;
        message.obj = holder;
        m102559Y(message);
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    public void seekTo(long time) {
        InterfaceC25000b interfaceC25000b = this.f95334h;
        if (interfaceC25000b != null) {
            interfaceC25000b.seekTo(time);
        }
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    public void start() {
        InterfaceC25000b interfaceC25000b = this.f95334h;
        if (interfaceC25000b != null) {
            interfaceC25000b.start();
        }
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    public void stop() {
        InterfaceC25000b interfaceC25000b = this.f95334h;
        if (interfaceC25000b != null) {
            interfaceC25000b.stop();
        }
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: t */
    public void mo102355t(int currentVideoWidth) {
        this.f95336j = currentVideoWidth;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: u */
    public String mo102356u() {
        return this.f95333g;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: v */
    public void mo102357v(Surface holder) {
        Message message = new Message();
        message.what = 3;
        message.obj = holder;
        m102555U(message);
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: w */
    public void mo102358w(int playPosition) {
        this.f95339m = playPosition;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: x */
    public InterfaceC38009b mo102359x() {
        WeakReference<InterfaceC38009b> weakReference = this.f95330d;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: y */
    public void mo102360y() {
        Message message = new Message();
        message.what = 2;
        m102555U(message);
        this.f95333g = "";
        this.f95339m = -22;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: z */
    public boolean mo102361z() {
        InterfaceC38833b interfaceC38833b = this.f95335i;
        return interfaceC38833b != null && interfaceC38833b.mo158606b();
    }

    /* renamed from: H */
    public void m102542H(Context context) {
        this.f95327a = context.getApplicationContext();
    }

    /* renamed from: I */
    public InterfaceC38833b m102543I() {
        return C38832a.m158603a();
    }

    /* renamed from: M */
    public InterfaceC25000b m102547M() {
        return C25002d.m102578a();
    }

    /* renamed from: P */
    public void m102550P(Context context) {
        this.f95327a = context.getApplicationContext();
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: a */
    public void mo102336a(Context context, VideoCache videoCache) {
        m102543I().mo158605a(context, videoCache);
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: d */
    public boolean mo102339d(Context context, VideoCache videoCache) {
        if (m102543I() != null) {
            return m102543I().mo158608d(context, videoCache);
        }
        return false;
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: g */
    public void mo102342g(Context context, VideoCache videoCache) {
        m102541G(context, videoCache);
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: l */
    public void mo102347l(boolean needMute) {
        m102556V(needMute);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(IMediaPlayer mp2, int width, int height, int sar_num, int sar_den) {
        this.f95336j = mp2.getVideoWidth();
        this.f95337k = mp2.getVideoHeight();
        this.f95329c.post(new g());
    }

    @Override // com.chaoxing.videoplayer.base.InterfaceC24967a
    /* renamed from: p */
    public void mo102351p(final String url, final Map<String, String> mapHeadData, boolean loop, float speed, VideoCache videoCache, String overrideExtension) {
        if (!TextUtils.isEmpty(url)) {
            Message message = new Message();
            message.what = 0;
            message.obj = new C40350a(url, mapHeadData, loop, speed, videoCache, overrideExtension);
            m102555U(message);
            if (this.f95343q) {
                m102560Z();
            }
        }
    }
}
