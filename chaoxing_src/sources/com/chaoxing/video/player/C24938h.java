package com.chaoxing.video.player;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import android.view.SurfaceHolder;
import com.chaoxing.android.log.C6335d;
import com.ksyun.media.player.p329d.C28264d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.LinkedList;
import p584ft.C33144d;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.video.player.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24938h {

    /* renamed from: p */
    public static final String f94977p = "h";

    /* renamed from: q */
    public static final int f94978q = 1;

    /* renamed from: r */
    public static final int f94979r = 2;

    /* renamed from: s */
    public static final int f94980s = 3;

    /* renamed from: t */
    public static final int f94981t = 4;

    /* renamed from: u */
    public static final int f94982u = 5;

    /* renamed from: v */
    public static final int f94983v = 6;

    /* renamed from: w */
    public static final int f94984w = 1;

    /* renamed from: x */
    public static final int f94985x = 2;

    /* renamed from: y */
    public static final String f94986y = "h";

    /* renamed from: b */
    public IjkMediaPlayer f94988b;

    /* renamed from: c */
    public f f94989c;

    /* renamed from: d */
    public SurfaceHolder f94990d;

    /* renamed from: f */
    public d f94992f;

    /* renamed from: g */
    public PowerManager.WakeLock f94993g;

    /* renamed from: h */
    public WifiManager.WifiLock f94994h;

    /* renamed from: j */
    public int f94996j;

    /* renamed from: k */
    public int f94997k;

    /* renamed from: l */
    public int f94998l;

    /* renamed from: o */
    public g f95001o;

    /* renamed from: a */
    public int f94987a = 2;

    /* renamed from: e */
    public final LinkedList<b> f94991e = new LinkedList<>();

    /* renamed from: i */
    public int f94995i = 4;

    /* renamed from: n */
    public boolean f95000n = false;

    /* renamed from: m */
    public e f94999m = new e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.h$b */
    public static final class b {

        /* renamed from: a */
        public int f95002a;

        /* renamed from: b */
        public Context f95003b;

        /* renamed from: c */
        public String f95004c;

        /* renamed from: d */
        public boolean f95005d;

        /* renamed from: e */
        public int f95006e;

        /* renamed from: f */
        public int f95007f;

        public b() {
        }

        public String toString() {
            return "{ code=" + this.f95002a + " looping=" + this.f95005d + " stream=" + this.f95006e + " path=" + this.f95004c + " }";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.h$c */
    public class c implements IMediaPlayer.OnBufferingUpdateListener, IMediaPlayer.OnCompletionListener, IMediaPlayer.OnErrorListener, IMediaPlayer.OnInfoListener, IMediaPlayer.OnSeekCompleteListener, IMediaPlayer.OnPreparedListener {

        /* renamed from: a */
        public boolean f95008a = false;

        public c() {
        }

        /* renamed from: a */
        public boolean m102120a() {
            return this.f95008a;
        }

        /* renamed from: b */
        public void m102121b(boolean stoped) {
            this.f95008a = stoped;
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int percent) {
            C24938h.this.f94999m.obtainMessage(3, percent, 0).sendToTarget();
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
        public void onPrepared(IMediaPlayer iMediaPlayer) throws IllegalStateException {
            if (this.f95008a) {
                C24938h.this.f94988b.stop();
                return;
            }
            C6335d.m22919d().mo22909i(C24938h.f94977p, C28264d.f106601aq);
            try {
                C24938h c24938h = C24938h.this;
                c24938h.f94998l = c24938h.f94988b.getVideoHeight();
                C24938h c24938h2 = C24938h.this;
                c24938h2.f94997k = c24938h2.f94988b.getVideoWidth();
                C24938h c24938h3 = C24938h.this;
                c24938h3.f94996j = (int) c24938h3.f94988b.getDuration();
                C6335d.m22919d().mo22909i(C24938h.f94977p, "onPrepared videoLength = " + C24938h.this.f94996j + " videoHeight = " + C24938h.this.f94998l + " videoWidth = " + C24938h.this.f94997k);
                if (C24938h.this.f94996j == 0) {
                    C24938h.this.f94999m.sendEmptyMessage(1);
                } else {
                    C24938h.this.f94999m.sendEmptyMessage(5);
                    C24938h.this.m102105L(0);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                C24938h.this.f94999m.sendEmptyMessage(1);
            }
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
        public void onCompletion(IMediaPlayer iMediaPlayer) {
            C6335d.m22919d().mo22909i(C24938h.f94977p, "onCompletion");
            C24938h.this.f94999m.sendEmptyMessage(2);
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
        public boolean onError(IMediaPlayer iMediaPlayer, int i11, int i12) {
            C6335d.m22919d().mo22907e(C24938h.f94977p, "onError what=" + i11 + " , extra=");
            C24938h.this.f94999m.sendEmptyMessage(1);
            return true;
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
        public boolean onInfo(IMediaPlayer iMediaPlayer, int what, int extra) {
            C6335d.m22919d().mo22909i(C24938h.f94977p, "onInfo what=" + what + ", extra=" + extra);
            C24938h.this.f94999m.obtainMessage(6, what, 0).sendToTarget();
            return true;
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(IMediaPlayer iMediaPlayer) {
            C6335d.m22919d().mo22909i(C24938h.f94977p, "onSeekComplete--------------");
            C24938h.this.m102107N(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.h$d */
    public class d extends Thread {
        public d() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IllegalStateException {
            b bVar;
            while (true) {
                C6335d.m22919d().mo22909i(C24938h.f94977p, "playThread running mCmdQueue.size = " + C24938h.this.f94991e.size());
                synchronized (C24938h.this.f94991e) {
                    try {
                        if (!C24938h.this.f94991e.isEmpty()) {
                            bVar = (b) C24938h.this.f94991e.removeFirst();
                        } else {
                            bVar = null;
                        }
                    } finally {
                    }
                }
                if (bVar == null) {
                    return;
                }
                C6335d.m22919d().mo22909i(C24938h.f94977p, "playThread running cmd.code " + bVar.f95002a);
                switch (bVar.f95002a) {
                    case 1:
                        C24938h.this.m102111R(bVar);
                        break;
                    case 2:
                        if (C24938h.this.f94988b != null) {
                            C24938h.this.f94988b.start();
                            C24938h.this.m102106M();
                            C24938h.this.m102113t();
                            break;
                        }
                        break;
                    case 3:
                        if (C24938h.this.f94988b != null && C24938h.this.f94988b.isPlaying()) {
                            C24938h.this.m102106M();
                            C24938h.this.f94988b.pause();
                            C24938h.this.m102100G();
                            break;
                        }
                        break;
                    case 4:
                        C24938h.this.m102099F();
                        if (C24938h.this.f94988b != null) {
                            C24938h.this.f94988b.stop();
                            C24938h.this.f94988b.setScreenOnWhilePlaying(false);
                            C24938h.this.f94988b.setOnBufferingUpdateListener(null);
                            C24938h.this.f94988b.setOnCompletionListener(null);
                            C24938h.this.f94988b.setOnErrorListener(null);
                            C24938h.this.f94988b.setOnPreparedListener(null);
                            C24938h.this.f94988b.setOnSeekCompleteListener(null);
                            C24938h.this.f94988b.setOnInfoListener(null);
                            C24938h.this.f94988b.release();
                            C24938h.this.m102100G();
                            C24938h.this.f94988b = null;
                            break;
                        }
                        break;
                    case 5:
                        if (C24938h.this.f94988b != null) {
                            C24938h.this.f94988b.seekTo(bVar.f95007f);
                            int currentPosition = (int) C24938h.this.f94988b.getCurrentPosition();
                            C6335d.m22919d().mo22909i(C24938h.f94986y, "SEEK progress=" + currentPosition + " position = " + bVar.f95007f + C33144d.f127409i + C24938h.this.f94988b);
                            break;
                        }
                        break;
                    case 6:
                        C24938h.this.m102099F();
                        if (C24938h.this.f94988b != null) {
                            C24938h.this.f94988b.reset();
                            C24938h.this.m102106M();
                            C24938h.this.m102100G();
                            break;
                        }
                        break;
                }
                synchronized (C24938h.this.f94991e) {
                    try {
                        if (C24938h.this.f94991e.size() == 0) {
                            C24938h.this.f94992f = null;
                            return;
                        }
                    } finally {
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.video.player.h$e */
    public class e extends Handler {
        public static final int BUFFER_UPDATE = 3;
        public static final int COMPLETION = 2;
        public static final int ERROR = 1;
        public static final int ONINFO = 6;
        public static final int PREPARED = 5;
        public static final int PROGRESS = 4;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public e() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            switch (msg.what) {
                case 1:
                    if (C24938h.this.f94989c != null) {
                        C24938h.this.f94989c.onError();
                        break;
                    }
                    break;
                case 2:
                    if (C24938h.this.f94989c != null) {
                        C24938h.this.f94989c.m102123n();
                        break;
                    }
                    break;
                case 3:
                    if (C24938h.this.f94989c != null) {
                        C24938h.this.f94989c.m102122l(msg.arg1);
                        break;
                    }
                    break;
                case 4:
                    if (C24938h.this.f94989c != null) {
                        C24938h.this.f94989c.m102124y(msg.arg1);
                        removeMessages(4);
                        break;
                    }
                    break;
                case 5:
                    if (C24938h.this.f94989c != null) {
                        C24938h.this.f94989c.onPrepared();
                        break;
                    }
                    break;
                case 6:
                    if (C24938h.this.f94989c != null) {
                        C24938h.this.f94989c.m102125z(msg.arg1);
                        break;
                    }
                    break;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.h$f */
    public interface f {
        /* renamed from: l */
        void m102122l(int percent);

        /* renamed from: n */
        void m102123n();

        void onError();

        void onPrepared();

        /* renamed from: y */
        void m102124y(int progress);

        /* renamed from: z */
        void m102125z(int what);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.video.player.h$g */
    public final class g implements Runnable {
        public transient NBSRunnableInspect nbsHandler;
        private boolean stoped;
        final /* synthetic */ C24938h this$0;

        private g(final C24938h this$0) {
            this.nbsHandler = new NBSRunnableInspect();
            this.this$0 = this$0;
            this.stoped = false;
        }

        public void setStoped() {
            this.stoped = true;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ g(C24938h c24938h, a aVar) {
            this(c24938h);
            this.nbsHandler = new NBSRunnableInspect();
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.this$0.f94988b != null && this.this$0.f94989c != null && !this.stoped) {
                try {
                    this.this$0.f94999m.obtainMessage(4, (int) this.this$0.f94988b.getCurrentPosition(), 0).sendToTarget();
                    this.this$0.f94999m.postDelayed(this, 100L);
                } catch (Exception e11) {
                    e11.printStackTrace();
                    this.this$0.f94999m.sendEmptyMessage(1);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: A */
    public boolean m102094A() {
        return this.f94995i == 3;
    }

    /* renamed from: B */
    public boolean m102095B() {
        return this.f94995i == 2;
    }

    /* renamed from: C */
    public boolean m102096C() {
        return this.f95000n;
    }

    /* renamed from: G */
    public final void m102100G() {
        PowerManager.WakeLock wakeLock = this.f94993g;
        if (wakeLock != null && wakeLock.isHeld()) {
            this.f94993g.release();
        }
        WifiManager.WifiLock wifiLock = this.f94994h;
        if (wifiLock == null || !wifiLock.isHeld()) {
            return;
        }
        this.f94994h.release();
    }

    /* renamed from: J */
    public void m102103J(int mediaType) {
        this.f94987a = mediaType;
    }

    /* renamed from: K */
    public void m102104K(f playerListener) {
        this.f94989c = playerListener;
    }

    /* renamed from: M */
    public final void m102106M() {
        if (this.f94987a == 2) {
            this.f94988b.setScreenOnWhilePlaying(true);
        } else {
            this.f94988b.setScreenOnWhilePlaying(false);
        }
    }

    /* renamed from: O */
    public void m102108O(SurfaceHolder holder) {
        this.f94990d = holder;
        IjkMediaPlayer ijkMediaPlayer = this.f94988b;
        if (ijkMediaPlayer != null) {
            try {
                ijkMediaPlayer.setDisplay(holder);
                this.f94988b.setScreenOnWhilePlaying(holder != null);
            } catch (IllegalStateException e11) {
                e11.printStackTrace();
                this.f94999m.sendEmptyMessage(1);
            }
        }
    }

    /* renamed from: P */
    public void m102109P(Context context) {
        if (this.f94993g == null && this.f94992f == null) {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            String str = f94977p;
            this.f94993g = powerManager.newWakeLock(10, str);
            this.f94994h = ((WifiManager) context.getSystemService("wifi")).createWifiLock(1, str);
            return;
        }
        throw new RuntimeException("assertion failed mWakeLock=" + this.f94993g + " mThread=" + this.f94992f);
    }

    /* renamed from: t */
    public final void m102113t() {
        PowerManager.WakeLock wakeLock = this.f94993g;
        if (wakeLock != null) {
            wakeLock.acquire();
        }
        WifiManager.WifiLock wifiLock = this.f94994h;
        if (wifiLock != null) {
            wifiLock.acquire();
        }
    }

    /* renamed from: u */
    public final void m102114u(b cmd) {
        if (!this.f94991e.isEmpty()) {
            if (cmd.f95002a == this.f94991e.getLast().f95002a) {
                return;
            }
        }
        this.f94991e.add(cmd);
        if (this.f94992f == null) {
            d dVar = new d();
            this.f94992f = dVar;
            dVar.setPriority(10);
            this.f94992f.start();
        }
    }

    /* renamed from: v */
    public int m102115v() {
        return this.f94987a;
    }

    /* renamed from: w */
    public f m102116w() {
        return this.f94989c;
    }

    /* renamed from: x */
    public int m102117x() {
        return this.f94998l;
    }

    /* renamed from: y */
    public int m102118y() {
        return this.f94996j;
    }

    /* renamed from: z */
    public int m102119z() {
        return this.f94997k;
    }

    public C24938h(Context context) {
    }

    /* renamed from: D */
    public void m102097D() {
        C6335d.m22919d().mo22909i(f94977p, "pause-----------------");
        b bVar = new b();
        bVar.f95002a = 3;
        synchronized (this.f94991e) {
            m102114u(bVar);
            this.f94995i = 3;
        }
    }

    /* renamed from: E */
    public void m102098E() {
        C6335d.m22919d().mo22909i(f94977p, "play------------------");
        b bVar = new b();
        bVar.f95002a = 2;
        synchronized (this.f94991e) {
            m102114u(bVar);
            this.f94995i = 2;
        }
    }

    /* renamed from: F */
    public final void m102099F() {
        C6335d.m22919d().mo22909i(f94977p, "releaseProgressTimer");
        g gVar = this.f95001o;
        if (gVar != null) {
            gVar.setStoped();
        }
    }

    /* renamed from: H */
    public void m102101H() {
        C6335d.m22919d().mo22909i(f94977p, "reset-----------------");
        b bVar = new b();
        bVar.f95002a = 6;
        synchronized (this.f94991e) {
            m102114u(bVar);
            this.f94995i = 4;
        }
    }

    /* renamed from: I */
    public void m102102I(int position) {
        C6335d.m22919d().mo22909i(f94977p, "seekTo------------------");
        IjkMediaPlayer ijkMediaPlayer = this.f94988b;
        if (ijkMediaPlayer != null) {
            try {
                ijkMediaPlayer.seekTo(position);
            } catch (IllegalStateException e11) {
                e11.printStackTrace();
                this.f94999m.sendEmptyMessage(1);
            }
        }
    }

    /* renamed from: L */
    public final void m102105L(int delay) {
        m102099F();
        C6335d.m22919d().mo22909i(f94977p, "setProgressTimer");
        g gVar = new g(this, null);
        this.f95001o = gVar;
        if (delay > 0) {
            this.f94999m.postDelayed(gVar, delay);
        } else {
            this.f94999m.post(gVar);
        }
    }

    /* renamed from: N */
    public void m102107N(boolean seeking) {
        C6335d.m22919d().mo22909i(f94977p, "setSeeking---------" + seeking);
        this.f95000n = seeking;
        if (seeking) {
            m102099F();
        } else {
            m102105L(1000);
        }
    }

    /* renamed from: Q */
    public void m102110Q(Context context, String path, boolean looping, int stream) {
        C6335d.m22919d().mo22909i(f94977p, "start-----------------");
        b bVar = new b();
        bVar.f95002a = 1;
        bVar.f95003b = context;
        bVar.f95004c = path;
        bVar.f95005d = looping;
        bVar.f95006e = stream;
        synchronized (this.f94991e) {
            m102114u(bVar);
            this.f94995i = 1;
        }
    }

    /* renamed from: R */
    public final void m102111R(b cmd) {
        boolean z11;
        C6335d.m22919d().mo22909i(f94977p, "startVideo");
        IjkMediaPlayer ijkMediaPlayer = new IjkMediaPlayer();
        ijkMediaPlayer.setDisplay(this.f94990d);
        if (this.f94990d != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        ijkMediaPlayer.setScreenOnWhilePlaying(z11);
        c cVar = new c();
        ijkMediaPlayer.setOnBufferingUpdateListener(cVar);
        ijkMediaPlayer.setOnCompletionListener(cVar);
        ijkMediaPlayer.setOnErrorListener(cVar);
        ijkMediaPlayer.setOnPreparedListener(cVar);
        ijkMediaPlayer.setOnSeekCompleteListener(cVar);
        ijkMediaPlayer.setOnInfoListener(cVar);
        if (this.f94987a == 2) {
            ijkMediaPlayer.setScreenOnWhilePlaying(true);
        }
        try {
            IjkMediaPlayer ijkMediaPlayer2 = this.f94988b;
            if (ijkMediaPlayer2 != null) {
                ijkMediaPlayer2.release();
            }
            this.f94988b = ijkMediaPlayer;
            this.f94995i = 2;
            ijkMediaPlayer.setDataSource(cmd.f95004c);
            ijkMediaPlayer.prepareAsync();
            ijkMediaPlayer.start();
            m102113t();
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f94986y, "startVideo [" + cmd.f95004c + "] error:", e11);
        }
    }

    /* renamed from: S */
    public void m102112S() {
        C6335d.m22919d().mo22909i(f94977p, "stop");
        synchronized (this.f94991e) {
            try {
                this.f94991e.clear();
                if (this.f94995i != 4) {
                    b bVar = new b();
                    bVar.f95002a = 4;
                    m102114u(bVar);
                    this.f94995i = 4;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
