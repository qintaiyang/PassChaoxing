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
/* renamed from: com.chaoxing.mobile.live.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16632g implements IMediaPlayer.OnBufferingUpdateListener, IMediaPlayer.OnPreparedListener, IMediaPlayer.OnCompletionListener, IMediaPlayer.OnInfoListener, IMediaPlayer.OnVideoSizeChangedListener, IMediaPlayer.OnErrorListener, IMediaPlayer.OnSeekCompleteListener {

    /* renamed from: a */
    public KSYMediaPlayer f59353a;

    /* renamed from: b */
    public final AtomicBoolean f59354b;

    /* renamed from: c */
    public final AtomicBoolean f59355c;

    /* renamed from: d */
    public final AtomicBoolean f59356d;

    /* renamed from: e */
    public final AtomicBoolean f59357e;

    /* renamed from: f */
    public final AtomicBoolean f59358f;

    /* renamed from: g */
    public final AtomicInteger f59359g;

    /* renamed from: h */
    public final AtomicInteger f59360h;

    /* renamed from: i */
    public final AtomicBoolean f59361i;

    /* renamed from: j */
    public final AtomicBoolean f59362j;

    /* renamed from: k */
    public final AtomicBoolean f59363k;

    /* renamed from: l */
    public final StringBuffer f59364l;

    /* renamed from: m */
    public final Set<InterfaceC16627f> f59365m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.g$b */
    public static class b {

        /* renamed from: a */
        public static final C16632g f59366a = new C16632g();
    }

    public C16632g() {
        this.f59354b = new AtomicBoolean();
        this.f59355c = new AtomicBoolean();
        this.f59356d = new AtomicBoolean();
        this.f59357e = new AtomicBoolean(true);
        this.f59358f = new AtomicBoolean();
        this.f59359g = new AtomicInteger();
        this.f59360h = new AtomicInteger();
        this.f59361i = new AtomicBoolean(true);
        this.f59362j = new AtomicBoolean(false);
        this.f59363k = new AtomicBoolean(false);
        this.f59364l = new StringBuffer("1");
        this.f59365m = new CopyOnWriteArraySet();
    }

    /* renamed from: A */
    public void m64642A(boolean released) {
        this.f59356d.set(released);
    }

    /* renamed from: B */
    public void m64643B(String speed) {
        this.f59364l.setLength(0);
        this.f59364l.append(speed);
    }

    /* renamed from: C */
    public void m64644C(int videoHeight) {
        this.f59360h.set(videoHeight);
    }

    /* renamed from: D */
    public void m64645D(int videoWidth) {
        this.f59359g.set(videoWidth);
    }

    /* renamed from: E */
    public void m64646E(InterfaceC16627f o11) {
        this.f59365m.remove(o11);
    }

    /* renamed from: b */
    public KSYMediaPlayer m64647b() {
        return this.f59353a;
    }

    /* renamed from: c */
    public String m64648c() {
        return this.f59364l.toString();
    }

    /* renamed from: d */
    public int m64649d() {
        return this.f59360h.get();
    }

    /* renamed from: e */
    public int m64650e() {
        return this.f59359g.get();
    }

    /* renamed from: f */
    public void m64651f(Context context) {
        if (this.f59353a == null) {
            KSYMediaPlayer kSYMediaPlayerBuild = new KSYMediaPlayer.Builder(context.getApplicationContext()).build();
            this.f59353a = kSYMediaPlayerBuild;
            kSYMediaPlayerBuild.setOnBufferingUpdateListener(this);
            this.f59353a.setOnPreparedListener(this);
            this.f59353a.setOnCompletionListener(this);
            this.f59353a.setOnInfoListener(this);
            this.f59353a.setOnVideoSizeChangedListener(this);
            this.f59353a.setOnErrorListener(this);
            this.f59353a.setOnSeekCompleteListener(this);
            this.f59353a.setScreenOnWhilePlaying(true);
            this.f59353a.setBufferTimeMax(3.0f);
            this.f59353a.setTimeout(30, 50);
        }
    }

    /* renamed from: g */
    public boolean m64652g() {
        return this.f59361i.get();
    }

    /* renamed from: h */
    public boolean m64653h() {
        return this.f59357e.get();
    }

    /* renamed from: i */
    public boolean m64654i() {
        return this.f59358f.get();
    }

    /* renamed from: j */
    public boolean m64655j() {
        return this.f59362j.get();
    }

    /* renamed from: k */
    public boolean m64656k() {
        return this.f59353a != null;
    }

    /* renamed from: l */
    public boolean m64657l() {
        return this.f59354b.get();
    }

    /* renamed from: m */
    public boolean m64658m() {
        return this.f59355c.get();
    }

    /* renamed from: n */
    public boolean m64659n() {
        return this.f59363k.get();
    }

    /* renamed from: o */
    public boolean m64660o() {
        return this.f59356d.get();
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
        Iterator<InterfaceC16627f> it = this.f59365m.iterator();
        while (it.hasNext()) {
            it.next().mo63951o(what, extra);
        }
        return false;
    }

    @Override // com.ksyun.media.player.IMediaPlayer.OnInfoListener
    public boolean onInfo(IMediaPlayer iMediaPlayer, int i11, int i12) {
        if (i11 == 701) {
            C6335d.m22919d().mo22905d(C16669n1.f59435a, "Buffering Start.");
            Iterator<InterfaceC16627f> it = this.f59365m.iterator();
            while (it.hasNext()) {
                it.next().mo63953q();
            }
        } else if (i11 == 702) {
            C6335d.m22919d().mo22905d(C16669n1.f59435a, "Buffering End.");
            Iterator<InterfaceC16627f> it2 = this.f59365m.iterator();
            while (it2.hasNext()) {
                it2.next().mo63955s();
            }
        } else if (i11 == 40020) {
            C6335d.m22919d().mo22905d(C16669n1.f59435a, "reload video");
            Iterator<InterfaceC16627f> it3 = this.f59365m.iterator();
            while (it3.hasNext()) {
                it3.next().mo63952p();
            }
        } else if (i11 == 50001) {
            C6335d.m22919d().mo22905d(C16669n1.f59435a, "Succeed to reload video.");
            Iterator<InterfaceC16627f> it4 = this.f59365m.iterator();
            while (it4.hasNext()) {
                it4.next().mo63954r();
            }
            return false;
        }
        return false;
    }

    @Override // com.ksyun.media.player.IMediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(IMediaPlayer mp2, int width, int height, int sarNum, int sarDen) {
        Iterator<InterfaceC16627f> it = this.f59365m.iterator();
        while (it.hasNext()) {
            it.next().onVideoSizeChanged(mp2, width, height, sarNum, sarDen);
        }
    }

    /* renamed from: p */
    public void m64661p(InterfaceC16627f o11) {
        this.f59365m.add(o11);
    }

    /* renamed from: q */
    public void m64662q() {
        this.f59354b.set(false);
        this.f59355c.set(false);
        this.f59356d.set(false);
        this.f59358f.set(false);
        this.f59357e.set(true);
        this.f59361i.set(true);
        this.f59362j.set(false);
        this.f59363k.set(false);
        KSYMediaPlayer kSYMediaPlayer = this.f59353a;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.release();
            this.f59353a = null;
        }
    }

    /* renamed from: r */
    public void m64663r(boolean isDanmakuing) {
        this.f59361i.set(isDanmakuing);
    }

    /* renamed from: s */
    public void m64664s(String source) {
        HashMap map = new HashMap(2);
        map.put("User-Agent", C26107m.f100226a);
        map.put(HttpHeaders.ACCEPT_LANGUAGE, C32522f.m132397d());
        m64665t(source, map);
    }

    /* renamed from: t */
    public void m64665t(String source, Map<String, String> header) {
        try {
            KSYMediaPlayer kSYMediaPlayer = this.f59353a;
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

    /* renamed from: u */
    public void m64666u(boolean val) {
        this.f59357e.set(val);
    }

    /* renamed from: v */
    public void m64667v(boolean forcePaused) {
        this.f59358f.set(forcePaused);
    }

    /* renamed from: w */
    public void m64668w(boolean isLiveComplete) {
        this.f59362j.set(isLiveComplete);
    }

    /* renamed from: x */
    public void m64669x(boolean playing) {
        this.f59354b.set(playing);
    }

    /* renamed from: y */
    public void m64670y(boolean prepared) {
        this.f59355c.set(prepared);
    }

    /* renamed from: z */
    public void m64671z(boolean pulling) {
        this.f59363k.set(pulling);
    }

    /* renamed from: a */
    public static C16632g m64641a() {
        return b.f59366a;
    }

    @Override // com.ksyun.media.player.IMediaPlayer.OnCompletionListener
    public void onCompletion(IMediaPlayer iMediaPlayer) {
        C6335d.m22919d().mo22909i(C16669n1.f59435a, "onCompletion()");
        Iterator<InterfaceC16627f> it = this.f59365m.iterator();
        while (it.hasNext()) {
            it.next().mo63950n();
        }
    }

    @Override // com.ksyun.media.player.IMediaPlayer.OnPreparedListener
    public void onPrepared(IMediaPlayer iMediaPlayer) {
        C6335d.m22919d().mo22905d(C16669n1.f59435a, "onPrepared()");
        Iterator<InterfaceC16627f> it = this.f59365m.iterator();
        while (it.hasNext()) {
            it.next().onPrepared();
        }
    }

    @Override // com.ksyun.media.player.IMediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(IMediaPlayer iMediaPlayer) {
        C6335d.m22919d().mo22905d(C16669n1.f59435a, "onSeekComplete()");
    }

    @Override // com.ksyun.media.player.IMediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i11) {
    }
}
