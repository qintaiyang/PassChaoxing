package com.chaoxing.video.player;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.view.SurfaceHolder;
import com.chaoxing.library.app.C8104e;
import com.fanzhou.util.C26107m;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32522f;
import java.io.IOException;
import java.util.HashMap;
import org.apache.http.HttpHeaders;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.video.player.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24941k implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener {

    /* renamed from: i */
    public static final String f95016i = "k";

    /* renamed from: j */
    public static final int f95017j = 1;

    /* renamed from: k */
    public static final int f95018k = 2;

    /* renamed from: l */
    public static final int f95019l = 3;

    /* renamed from: m */
    public static final int f95020m = 1;

    /* renamed from: n */
    public static final int f95021n = 2;

    /* renamed from: d */
    public SurfaceHolder f95025d;

    /* renamed from: e */
    public int f95026e;

    /* renamed from: g */
    public b f95028g;

    /* renamed from: a */
    public int f95022a = 2;

    /* renamed from: b */
    public int f95023b = 3;

    /* renamed from: f */
    public boolean f95027f = false;

    /* renamed from: c */
    public MediaPlayer f95024c = new MediaPlayer();

    /* renamed from: h */
    public a f95029h = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.video.player.k$a */
    public class a extends Handler {
        public static final int SHOW_PROGRESS = 1;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 1) {
                int iM102138d = C24941k.this.m102138d();
                if (C24941k.this.f95028g != null) {
                    C24941k.this.f95028g.mo101936y(iM102138d);
                }
                sendMessageDelayed(obtainMessage(1), 100L);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.k$b */
    public interface b {
        /* renamed from: J */
        void mo101920J(int currentPosition);

        /* renamed from: l */
        void mo101934l(int percent);

        /* renamed from: n */
        void mo101935n();

        void onError();

        void onPrepared();

        /* renamed from: y */
        void mo101936y(int progress);
    }

    /* renamed from: c */
    public final void m102137c() {
        this.f95027f = false;
    }

    /* renamed from: d */
    public int m102138d() {
        try {
            MediaPlayer mediaPlayer = this.f95024c;
            if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
                return 0;
            }
            return this.f95024c.getCurrentPosition();
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mp2) {
        this.f95023b = 1;
    }

    /* renamed from: b */
    public final boolean m102136b() {
        return this.f95027f;
    }

    /* renamed from: e */
    public int m102139e() {
        return this.f95022a;
    }

    /* renamed from: f */
    public int m102140f() {
        return this.f95023b;
    }

    /* renamed from: g */
    public int m102141g() {
        return this.f95026e;
    }

    /* renamed from: h */
    public boolean m102142h() {
        return this.f95023b == 2;
    }

    /* renamed from: i */
    public boolean m102143i() {
        return this.f95023b == 1;
    }

    /* renamed from: k */
    public void m102145k() throws IllegalStateException {
        try {
            MediaPlayer mediaPlayer = this.f95024c;
            if (mediaPlayer != null) {
                mediaPlayer.start();
                this.f95023b = 1;
                m102153s();
                m102152r();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: l */
    public final void m102146l() throws IllegalStateException {
        try {
            this.f95024c.start();
            m102152r();
            this.f95023b = 1;
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: m */
    public final void m102147m() {
        this.f95029h.removeMessages(1);
    }

    /* renamed from: o */
    public void m102149o(int position) throws IllegalStateException {
        MediaPlayer mediaPlayer = this.f95024c;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.seekTo(position);
            } catch (IllegalStateException e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mp2, int percent) {
        b bVar = this.f95028g;
        if (bVar != null) {
            bVar.mo101934l(percent);
        }
    }

    /* renamed from: p */
    public void m102150p(int mediaType) {
        this.f95022a = mediaType;
    }

    /* renamed from: q */
    public void m102151q(b playerListener) {
        this.f95028g = playerListener;
    }

    /* renamed from: r */
    public final void m102152r() {
        this.f95029h.sendMessage(this.f95029h.obtainMessage(1));
    }

    /* renamed from: s */
    public final void m102153s() {
        if (this.f95022a == 2) {
            this.f95024c.setScreenOnWhilePlaying(true);
        } else {
            this.f95024c.setScreenOnWhilePlaying(false);
        }
    }

    /* renamed from: t */
    public void m102154t(SurfaceHolder holder) {
        this.f95025d = holder;
        MediaPlayer mediaPlayer = this.f95024c;
        if (mediaPlayer != null) {
            mediaPlayer.setDisplay(holder);
        }
    }

    /* renamed from: u */
    public void m102155u(String path) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.f95024c.reset();
        this.f95024c.setDisplay(this.f95025d);
        this.f95024c.setOnBufferingUpdateListener(this);
        this.f95024c.setOnCompletionListener(this);
        this.f95024c.setOnErrorListener(this);
        this.f95024c.setOnPreparedListener(this);
        this.f95024c.setOnSeekCompleteListener(this);
        m102153s();
        try {
            HashMap map = new HashMap();
            map.put("User-Agent", C26107m.f100226a);
            map.put(HttpHeaders.ACCEPT_LANGUAGE, C32522f.m132397d());
            this.f95024c.setDataSource(C8104e.m30969l().m30979m(), Uri.parse(path), map);
            this.f95024c.prepareAsync();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C24941k(Context context) {
    }

    /* renamed from: j */
    public void m102144j() throws IllegalStateException {
        try {
            m102147m();
            b bVar = this.f95028g;
            if (bVar != null) {
                bVar.mo101920J(m102138d());
            }
            MediaPlayer mediaPlayer = this.f95024c;
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                this.f95024c.pause();
                this.f95023b = 2;
                m102153s();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: n */
    public void m102148n() {
        m102147m();
        MediaPlayer mediaPlayer = this.f95024c;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
        }
        m102137c();
        this.f95023b = 3;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mp2) {
        m102147m();
        b bVar = this.f95028g;
        if (bVar != null) {
            bVar.mo101935n();
        }
        this.f95023b = 3;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mp2, int what, int extra) {
        m102147m();
        b bVar = this.f95028g;
        if (bVar != null) {
            bVar.onError();
            return true;
        }
        return true;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mp2) throws IllegalStateException {
        try {
            int duration = mp2.getDuration();
            this.f95026e = duration;
            if (duration != 0) {
                this.f95027f = true;
                b bVar = this.f95028g;
                if (bVar != null) {
                    bVar.onPrepared();
                }
                if (m102136b()) {
                    m102146l();
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: v */
    public void m102156v() {
        m102147m();
        MediaPlayer mediaPlayer = this.f95024c;
        if (mediaPlayer != null) {
            mediaPlayer.setScreenOnWhilePlaying(false);
            this.f95024c.setOnBufferingUpdateListener(null);
            this.f95024c.setOnCompletionListener(null);
            this.f95024c.setOnErrorListener(null);
            this.f95024c.setOnPreparedListener(null);
            this.f95024c.setOnSeekCompleteListener(null);
            this.f95024c.release();
        }
        m102137c();
        this.f95023b = 3;
    }
}
