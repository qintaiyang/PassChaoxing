package com.chaoxing.video.player;

import android.content.Context;
import android.os.Handler;
import android.view.SurfaceHolder;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.util.C26107m;
import com.ksyun.media.player.p329d.C28264d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32522f;
import java.util.HashMap;
import org.apache.http.HttpHeaders;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.video.player.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24942l implements IMediaPlayer.OnBufferingUpdateListener, IMediaPlayer.OnCompletionListener, IMediaPlayer.OnErrorListener, IMediaPlayer.OnInfoListener, IMediaPlayer.OnSeekCompleteListener, IMediaPlayer.OnVideoSizeChangedListener, IMediaPlayer.OnPreparedListener {

    /* renamed from: o */
    public static final String f95030o = "l";

    /* renamed from: p */
    public static final int f95031p = 1;

    /* renamed from: q */
    public static final int f95032q = 2;

    /* renamed from: r */
    public static final int f95033r = 3;

    /* renamed from: s */
    public static final int f95034s = 1;

    /* renamed from: t */
    public static final int f95035t = 2;

    /* renamed from: d */
    public SurfaceHolder f95039d;

    /* renamed from: e */
    public int f95040e;

    /* renamed from: f */
    public int f95041f;

    /* renamed from: g */
    public int f95042g;

    /* renamed from: j */
    public b f95045j;

    /* renamed from: l */
    public Context f95047l;

    /* renamed from: a */
    public int f95036a = 2;

    /* renamed from: b */
    public int f95037b = 3;

    /* renamed from: h */
    public boolean f95043h = false;

    /* renamed from: i */
    public boolean f95044i = false;

    /* renamed from: m */
    public boolean f95048m = false;

    /* renamed from: n */
    public Runnable f95049n = new a();

    /* renamed from: c */
    public IjkMediaPlayer f95038c = new IjkMediaPlayer();

    /* renamed from: k */
    public Handler f95046k = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.video.player.l$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C24942l.this.f95048m) {
                C24942l.this.m102159A();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.l$b */
    public interface b {
        /* renamed from: I1 */
        void mo101842I1(String text);

        /* renamed from: J */
        void mo101843J(int currentPosition);

        /* renamed from: a3 */
        void mo101846a3(int what);

        /* renamed from: l */
        void mo101849l(int percent);

        /* renamed from: n */
        void mo101850n();

        void onError();

        void onPrepared();

        /* renamed from: y */
        void mo101851y(int progress);
    }

    /* renamed from: d */
    public final void m102161d() {
        this.f95041f = 0;
        this.f95042g = 0;
        this.f95044i = false;
        this.f95043h = false;
    }

    /* renamed from: e */
    public int m102162e() {
        try {
            IjkMediaPlayer ijkMediaPlayer = this.f95038c;
            if (ijkMediaPlayer == null || !ijkMediaPlayer.isPlaying()) {
                return 0;
            }
            return (int) this.f95038c.getCurrentPosition();
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: q */
    public final void m102174q() {
        this.f95048m = true;
        this.f95046k.removeCallbacksAndMessages(null);
    }

    /* renamed from: A */
    public final void m102159A() {
        this.f95046k.postDelayed(this.f95049n, 1000L);
        int iM102162e = m102162e();
        b bVar = this.f95045j;
        if (bVar != null) {
            bVar.mo101851y(iM102162e);
        }
    }

    /* renamed from: c */
    public final boolean m102160c() {
        return this.f95044i && this.f95043h;
    }

    /* renamed from: f */
    public IjkMediaPlayer m102163f() {
        return this.f95038c;
    }

    /* renamed from: g */
    public int m102164g() {
        return this.f95036a;
    }

    /* renamed from: h */
    public int m102165h() {
        return this.f95037b;
    }

    /* renamed from: i */
    public int m102166i() {
        return this.f95042g;
    }

    /* renamed from: j */
    public int m102167j() {
        return this.f95040e;
    }

    /* renamed from: k */
    public int m102168k() {
        return this.f95041f;
    }

    /* renamed from: l */
    public boolean m102169l() {
        return this.f95037b == 2;
    }

    /* renamed from: m */
    public boolean m102170m() {
        return this.f95037b == 1;
    }

    /* renamed from: o */
    public void m102172o() {
        IjkMediaPlayer ijkMediaPlayer = this.f95038c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.start();
            this.f95037b = 1;
            m102180w();
            m102179v();
            C6335d.m22919d().mo22905d("tag", "play");
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int percent) {
        b bVar = this.f95045j;
        if (bVar != null) {
            bVar.mo101849l(percent);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
    public boolean onInfo(IMediaPlayer iMediaPlayer, int i11, int i12) {
        b bVar = this.f95045j;
        if (bVar == null) {
            return false;
        }
        bVar.mo101846a3(i11);
        return true;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int width, int height, int i22, int i32) throws IllegalStateException {
        if (width != 0 && height != 0) {
            this.f95043h = true;
            this.f95041f = width;
            this.f95042g = height;
            if (m102160c() && !m102169l()) {
                m102173p();
            }
            C6335d.m22919d().mo22909i(f95030o, "onVideoSizeChanged");
            return;
        }
        C6335d.m22919d().mo22907e(f95030o, "invalid video width(" + width + ") or height(" + height + ")");
    }

    /* renamed from: p */
    public final void m102173p() throws IllegalStateException {
        this.f95038c.start();
        m102179v();
        this.f95037b = 1;
        C6335d.m22919d().mo22905d("tag", "play2");
    }

    /* renamed from: s */
    public void m102176s(int position) {
        IjkMediaPlayer ijkMediaPlayer = this.f95038c;
        if (ijkMediaPlayer != null) {
            try {
                ijkMediaPlayer.seekTo(position);
            } catch (IllegalStateException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: t */
    public void m102177t(int mediaType) {
        this.f95036a = mediaType;
    }

    /* renamed from: u */
    public void m102178u(b playerListener) {
        this.f95045j = playerListener;
    }

    /* renamed from: v */
    public final void m102179v() {
        this.f95046k.postDelayed(this.f95049n, 1000L);
        this.f95048m = false;
    }

    /* renamed from: w */
    public final void m102180w() {
        if (this.f95036a == 2) {
            this.f95038c.setScreenOnWhilePlaying(true);
        } else {
            this.f95038c.setScreenOnWhilePlaying(false);
        }
    }

    /* renamed from: x */
    public void m102181x(SurfaceHolder holder) {
        try {
            this.f95039d = holder;
            IjkMediaPlayer ijkMediaPlayer = this.f95038c;
            if (ijkMediaPlayer != null) {
                ijkMediaPlayer.setDisplay(holder);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: y */
    public void m102182y(String path) {
        try {
            this.f95038c.reset();
            this.f95038c.setDisplay(this.f95039d);
            this.f95038c.setOnBufferingUpdateListener(this);
            this.f95038c.setOnCompletionListener(this);
            this.f95038c.setOnErrorListener(this);
            this.f95038c.setOnPreparedListener(this);
            this.f95038c.setOnSeekCompleteListener(this);
            this.f95038c.setOnVideoSizeChangedListener(this);
            this.f95038c.setWakeMode(this.f95047l.getApplicationContext(), 1);
            this.f95038c.setOnInfoListener(this);
            m102180w();
            HashMap map = new HashMap();
            map.put("User-Agent", C26107m.f100226a);
            map.put(HttpHeaders.ACCEPT_LANGUAGE, C32522f.m132397d());
            this.f95038c.setDataSource(path, map);
            this.f95038c.prepareAsync();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        C6335d.m22919d().mo22905d("tag", "start");
    }

    public C24942l(Context context) {
        this.f95047l = context;
    }

    /* renamed from: n */
    public void m102171n() {
        m102174q();
        b bVar = this.f95045j;
        if (bVar != null) {
            bVar.mo101843J(m102162e());
        }
        IjkMediaPlayer ijkMediaPlayer = this.f95038c;
        if (ijkMediaPlayer != null && ijkMediaPlayer.isPlaying()) {
            this.f95038c.pause();
            this.f95037b = 2;
            m102180w();
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
    public void onCompletion(IMediaPlayer iMediaPlayer) {
        m102174q();
        b bVar = this.f95045j;
        if (bVar != null) {
            bVar.mo101850n();
        }
        this.f95037b = 3;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
    public boolean onError(IMediaPlayer iMediaPlayer, int i11, int i12) {
        m102174q();
        b bVar = this.f95045j;
        if (bVar != null) {
            bVar.onError();
            return true;
        }
        return true;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
    public void onPrepared(IMediaPlayer iMediaPlayer) throws IllegalStateException {
        try {
            int duration = (int) iMediaPlayer.getDuration();
            this.f95040e = duration;
            if (duration == 0) {
                return;
            }
            this.f95044i = true;
            b bVar = this.f95045j;
            if (bVar != null) {
                bVar.onPrepared();
            }
            if (m102160c() && !m102169l()) {
                m102173p();
            }
            C6335d.m22919d().mo22909i(f95030o, C28264d.f106601aq);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: r */
    public void m102175r() {
        m102174q();
        IjkMediaPlayer ijkMediaPlayer = this.f95038c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.reset();
        }
        m102161d();
        this.f95037b = 3;
    }

    /* renamed from: z */
    public void m102183z() {
        m102174q();
        IjkMediaPlayer ijkMediaPlayer = this.f95038c;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.setScreenOnWhilePlaying(false);
            this.f95038c.setOnBufferingUpdateListener(null);
            this.f95038c.setOnCompletionListener(null);
            this.f95038c.setOnErrorListener(null);
            this.f95038c.setOnPreparedListener(null);
            this.f95038c.setOnSeekCompleteListener(null);
            this.f95038c.setOnInfoListener(null);
            this.f95038c.release();
        }
        m102161d();
        this.f95037b = 3;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(IMediaPlayer iMediaPlayer) {
    }
}
