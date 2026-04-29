package com.chaoxing.mobile.live;

import android.content.Context;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.util.C26107m;
import com.ksyun.media.player.IMediaPlayer;
import com.ksyun.media.player.KSYMediaPlayer;
import de.C32522f;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.http.HttpHeaders;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16622e implements IMediaPlayer.OnBufferingUpdateListener, IMediaPlayer.OnPreparedListener, IMediaPlayer.OnCompletionListener, IMediaPlayer.OnInfoListener, IMediaPlayer.OnVideoSizeChangedListener, IMediaPlayer.OnErrorListener, IMediaPlayer.OnSeekCompleteListener {

    /* renamed from: a */
    public LivePlayerFloatView f59333a;

    /* renamed from: b */
    public KSYMediaPlayer f59334b;

    /* renamed from: c */
    public final AtomicBoolean f59335c;

    /* renamed from: d */
    public final AtomicBoolean f59336d;

    /* renamed from: e */
    public final AtomicBoolean f59337e;

    /* renamed from: f */
    public final AtomicBoolean f59338f;

    /* renamed from: g */
    public final AtomicInteger f59339g;

    /* renamed from: h */
    public final AtomicInteger f59340h;

    /* renamed from: i */
    public final AtomicBoolean f59341i;

    /* renamed from: j */
    public final AtomicBoolean f59342j;

    /* renamed from: k */
    public final Set<InterfaceC16627f> f59343k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.e$b */
    public static class b {

        /* renamed from: a */
        public static final C16622e f59344a = new C16622e();
    }

    public C16622e() {
        this.f59335c = new AtomicBoolean();
        this.f59336d = new AtomicBoolean();
        this.f59337e = new AtomicBoolean();
        this.f59338f = new AtomicBoolean(true);
        this.f59339g = new AtomicInteger();
        this.f59340h = new AtomicInteger();
        this.f59341i = new AtomicBoolean(true);
        this.f59342j = new AtomicBoolean(false);
        this.f59343k = new CopyOnWriteArraySet();
    }

    /* renamed from: A */
    public void m64613A(int videoWidth) {
        this.f59339g.set(videoWidth);
    }

    /* renamed from: B */
    public void m64614B(InterfaceC16627f o11) {
        this.f59343k.remove(o11);
    }

    /* renamed from: b */
    public KSYMediaPlayer m64615b() {
        return this.f59334b;
    }

    /* renamed from: c */
    public LivePlayerFloatView m64616c() {
        return this.f59333a;
    }

    /* renamed from: d */
    public int m64617d() {
        return this.f59340h.get();
    }

    /* renamed from: e */
    public int m64618e() {
        return this.f59339g.get();
    }

    /* renamed from: f */
    public void m64619f(Context context) {
        if (this.f59334b == null) {
            KSYMediaPlayer kSYMediaPlayerBuild = new KSYMediaPlayer.Builder(context.getApplicationContext()).build();
            this.f59334b = kSYMediaPlayerBuild;
            kSYMediaPlayerBuild.setOnBufferingUpdateListener(this);
            this.f59334b.setOnPreparedListener(this);
            this.f59334b.setOnCompletionListener(this);
            this.f59334b.setOnInfoListener(this);
            this.f59334b.setOnVideoSizeChangedListener(this);
            this.f59334b.setOnErrorListener(this);
            this.f59334b.setOnSeekCompleteListener(this);
            this.f59334b.setScreenOnWhilePlaying(true);
            this.f59334b.setBufferTimeMax(3.0f);
            this.f59334b.setTimeout(30, 50);
        }
    }

    /* renamed from: g */
    public boolean m64620g() {
        return this.f59341i.get();
    }

    /* renamed from: h */
    public boolean m64621h() {
        return this.f59338f.get();
    }

    /* renamed from: i */
    public boolean m64622i() {
        return this.f59342j.get();
    }

    /* renamed from: j */
    public boolean m64623j() {
        return this.f59334b != null;
    }

    /* renamed from: k */
    public boolean m64624k() {
        return this.f59336d.get();
    }

    /* renamed from: l */
    public boolean m64625l() {
        return this.f59335c.get();
    }

    /* renamed from: m */
    public boolean m64626m() {
        return this.f59337e.get();
    }

    /* renamed from: n */
    public void m64627n(InterfaceC16627f o11) {
        this.f59343k.add(o11);
    }

    @Override // com.ksyun.media.player.IMediaPlayer.OnErrorListener
    public boolean onError(IMediaPlayer iMediaPlayer, int what, int extra) {
        if (what == -1004) {
            C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "网络连接超时" + what + ",extra:" + extra);
        } else if (what != 1) {
            C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "OnErrorListener, Error:" + what + ",extra:" + extra);
        } else {
            C6335d.m22919d().m23008u().mo22907e(C16669n1.f59435a, "OnErrorListener, Error Unknown:" + what + ",extra:" + extra);
        }
        Iterator<InterfaceC16627f> it = this.f59343k.iterator();
        while (it.hasNext()) {
            it.next().mo63951o(what, extra);
        }
        return false;
    }

    @Override // com.ksyun.media.player.IMediaPlayer.OnInfoListener
    public boolean onInfo(IMediaPlayer iMediaPlayer, int i11, int i12) throws IllegalStateException {
        if (i11 == 701) {
            C6335d.m22919d().mo22905d(C16669n1.f59435a, "Buffering Start.");
            Iterator<InterfaceC16627f> it = this.f59343k.iterator();
            while (it.hasNext()) {
                it.next().mo63953q();
            }
        } else if (i11 == 702) {
            C6335d.m22919d().mo22905d(C16669n1.f59435a, "Buffering End.");
            Iterator<InterfaceC16627f> it2 = this.f59343k.iterator();
            while (it2.hasNext()) {
                it2.next().mo63955s();
            }
        } else if (i11 == 40020) {
            C6335d.m22919d().mo22905d(C16669n1.f59435a, "reload video");
            KSYMediaPlayer kSYMediaPlayer = this.f59334b;
            if (kSYMediaPlayer != null) {
                kSYMediaPlayer.reload(kSYMediaPlayer.getDataSource(), false, KSYMediaPlayer.KSYReloadMode.KSY_RELOAD_MODE_ACCURATE);
            }
            Iterator<InterfaceC16627f> it3 = this.f59343k.iterator();
            while (it3.hasNext()) {
                it3.next().mo63952p();
            }
        } else if (i11 == 50001) {
            C6335d.m22919d().mo22905d(C16669n1.f59435a, "Succeed to reload video.");
            Iterator<InterfaceC16627f> it4 = this.f59343k.iterator();
            while (it4.hasNext()) {
                it4.next().mo63954r();
            }
            return false;
        }
        return false;
    }

    /* renamed from: p */
    public void m64629p() {
        this.f59335c.set(false);
        this.f59336d.set(false);
        this.f59337e.set(false);
        this.f59338f.set(true);
        this.f59341i.set(true);
        this.f59342j.set(false);
    }

    /* renamed from: q */
    public void m64630q(boolean val) {
        this.f59341i.set(val);
    }

    /* renamed from: r */
    public void m64631r(String source) {
        HashMap map = new HashMap(2);
        map.put("User-Agent", C26107m.f100226a);
        map.put(HttpHeaders.ACCEPT_LANGUAGE, C32522f.m132397d());
        m64632s(source, map);
    }

    /* renamed from: s */
    public void m64632s(String source, Map<String, String> header) {
        try {
            KSYMediaPlayer kSYMediaPlayer = this.f59334b;
            if (kSYMediaPlayer != null) {
                if (header == null) {
                    kSYMediaPlayer.setDataSource(source);
                } else {
                    kSYMediaPlayer.setDataSource(source, header);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: t */
    public void m64633t(boolean firstSendStatus) {
        this.f59338f.set(firstSendStatus);
    }

    /* renamed from: u */
    public void m64634u(boolean isLiveComplete) {
        this.f59342j.set(isLiveComplete);
    }

    /* renamed from: v */
    public void m64635v(LivePlayerFloatView livePlayerFloatView) {
        this.f59333a = livePlayerFloatView;
    }

    /* renamed from: w */
    public void m64636w(boolean paused) {
        this.f59336d.set(paused);
    }

    /* renamed from: x */
    public void m64637x(boolean playing) {
        this.f59335c.set(playing);
    }

    /* renamed from: y */
    public void m64638y(boolean released) {
        this.f59337e.set(released);
    }

    /* renamed from: z */
    public void m64639z(int videoHeight) {
        this.f59340h.set(videoHeight);
    }

    /* renamed from: a */
    public static C16622e m64612a() {
        return b.f59344a;
    }

    /* renamed from: o */
    public void m64628o() {
        m64629p();
        KSYMediaPlayer kSYMediaPlayer = this.f59334b;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.release();
            this.f59334b = null;
        }
        if (this.f59333a != null) {
            this.f59333a = null;
        }
    }

    @Override // com.ksyun.media.player.IMediaPlayer.OnCompletionListener
    public void onCompletion(IMediaPlayer iMediaPlayer) {
        C6335d.m22919d().mo22909i(C16669n1.f59435a, "onCompletion()");
        Iterator<InterfaceC16627f> it = this.f59343k.iterator();
        while (it.hasNext()) {
            it.next().mo63950n();
        }
    }

    @Override // com.ksyun.media.player.IMediaPlayer.OnPreparedListener
    public void onPrepared(IMediaPlayer iMediaPlayer) {
        C6335d.m22919d().mo22905d(C16669n1.f59435a, "onPrepared()");
        Iterator<InterfaceC16627f> it = this.f59343k.iterator();
        while (it.hasNext()) {
            it.next().onPrepared();
        }
    }

    @Override // com.ksyun.media.player.IMediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(IMediaPlayer iMediaPlayer) {
        C6335d.m22919d().mo22905d(C16669n1.f59435a, "onSeekComplete()");
    }

    @Override // com.ksyun.media.player.IMediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(IMediaPlayer mp2, int width, int height, int sarNum, int sarDen) {
        C6335d.m22919d().mo22905d(C16669n1.f59435a, "onVideoSizeChanged()");
        Iterator<InterfaceC16627f> it = this.f59343k.iterator();
        while (it.hasNext()) {
            it.next().onVideoSizeChanged(mp2, width, height, sarNum, sarDen);
        }
    }

    @Override // com.ksyun.media.player.IMediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i11) {
    }
}
