package com.chaoxing.mobile.live.voicelive;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.live.C16669n1;
import com.ksyun.media.player.IMediaPlayer;
import com.ksyun.media.player.KSYMediaPlayer;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import org.json.JSONException;
import org.json.JSONObject;
import p968ts.C40347a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.voicelive.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16725h implements IMediaPlayer.OnBufferingUpdateListener, IMediaPlayer.OnPreparedListener, IMediaPlayer.OnCompletionListener, IMediaPlayer.OnInfoListener, IMediaPlayer.OnVideoSizeChangedListener, IMediaPlayer.OnErrorListener, IMediaPlayer.OnSeekCompleteListener {

    /* renamed from: g */
    public static final Handler f59559g = new Handler();

    /* renamed from: h */
    public static final Handler f59560h = new Handler();

    /* renamed from: a */
    public Context f59561a;

    /* renamed from: b */
    public KSYMediaPlayer f59562b;

    /* renamed from: c */
    public String f59563c;

    /* renamed from: d */
    public final C40347a.b f59564d;

    /* renamed from: e */
    public final c f59565e;

    /* renamed from: f */
    public final b f59566f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.voicelive.h$a */
    public class a implements C40347a.b {
        public a() {
        }

        @Override // p968ts.C40347a.b
        /* renamed from: a */
        public void mo64884a(String s11) throws IllegalStateException {
            if (C33960f.m137137m(s11)) {
                try {
                    JSONObject jSONObject = new JSONObject(s11);
                    String strOptString = jSONObject.optString("cmd");
                    String strOptString2 = jSONObject.optString("liveId");
                    int iOptInt = jSONObject.getJSONObject("controlConfig").optInt("controlCode");
                    if ("endSyncClassroon".equals(strOptString) && C16725h.this.f59563c != null && C16725h.this.f59563c.equals(strOptString2) && iOptInt == 2) {
                        C16725h.this.m64883m();
                        C16725h.this.m64881k();
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.voicelive.h$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private b() {
        }

        public /* synthetic */ b(C16725h c16725h, a aVar) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalStateException {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C16725h.this.f59562b != null) {
                C16725h.this.f59562b.reload(C16725h.this.f59562b.getDataSource(), false, KSYMediaPlayer.KSYReloadMode.KSY_RELOAD_MODE_ACCURATE);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.voicelive.h$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private c() {
        }

        public /* synthetic */ c(C16725h c16725h, a aVar) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C16725h.this.f59561a != null) {
                C6518a.m23606k(C16725h.this.f59561a, C16725h.this.f59561a.getResources().getString(C8207R.string.vl_play_error)).m23623s();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.voicelive.h$d */
    public static class d {

        /* renamed from: a */
        @SuppressLint({"StaticFieldLeak"})
        public static final C16725h f59568a = new C16725h(null);
    }

    public /* synthetic */ C16725h(a aVar) {
        this();
    }

    public C16725h() {
        this.f59564d = new a();
        a aVar = null;
        this.f59565e = new c(this, aVar);
        this.f59566f = new b(this, aVar);
    }

    /* renamed from: d */
    public String m64875d() {
        return this.f59563c;
    }

    /* renamed from: g */
    public boolean m64877g(String liveId) {
        String str = this.f59563c;
        if (str == null && liveId == null) {
            return true;
        }
        if (str != null) {
            return str.equals(liveId);
        }
        return false;
    }

    /* renamed from: h */
    public void m64878h(boolean isMute) {
        KSYMediaPlayer kSYMediaPlayer = this.f59562b;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setVolume(isMute ? 0.0f : 1.0f, isMute ? 0.0f : 1.0f);
        }
    }

    /* renamed from: i */
    public void m64879i() throws IllegalStateException {
        KSYMediaPlayer kSYMediaPlayer = this.f59562b;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.pause();
        }
    }

    /* renamed from: l */
    public void m64882l() throws IllegalStateException {
        KSYMediaPlayer kSYMediaPlayer = this.f59562b;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.start();
        }
    }

    /* renamed from: m */
    public void m64883m() throws IllegalStateException {
        KSYMediaPlayer kSYMediaPlayer = this.f59562b;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.stop();
        }
    }

    @Override // com.ksyun.media.player.IMediaPlayer.OnErrorListener
    public boolean onError(IMediaPlayer iMediaPlayer, int what, int extra) {
        if (what == -1004) {
            C6335d.m22919d().mo22907e(C16669n1.f59435a, "网络连接超时" + what + ",extra:" + extra);
        } else if (what != 1) {
            C6335d.m22919d().mo22907e(C16669n1.f59435a, "OnErrorListener, Error:" + what + ",extra:" + extra);
        } else {
            C6335d.m22919d().mo22907e(C16669n1.f59435a, "OnErrorListener, Error Unknown:" + what + ",extra:" + extra);
        }
        Handler handler = f59560h;
        handler.removeCallbacksAndMessages(null);
        handler.postDelayed(this.f59565e, 3000L);
        Handler handler2 = f59559g;
        handler2.removeCallbacks(this.f59566f);
        handler2.postDelayed(this.f59566f, 5000L);
        return false;
    }

    @Override // com.ksyun.media.player.IMediaPlayer.OnInfoListener
    public boolean onInfo(IMediaPlayer iMediaPlayer, int i11, int i12) throws IllegalStateException {
        if (i11 == 701) {
            C6335d.m22919d().mo22905d(C16669n1.f59435a, "Buffering Start.");
        } else if (i11 == 702) {
            C6335d.m22919d().mo22905d(C16669n1.f59435a, "Buffering End.");
        } else if (i11 == 40020) {
            C6335d.m22919d().mo22905d(C16669n1.f59435a, "reload video");
            KSYMediaPlayer kSYMediaPlayer = this.f59562b;
            if (kSYMediaPlayer != null) {
                kSYMediaPlayer.reload(kSYMediaPlayer.getDataSource(), false, KSYMediaPlayer.KSYReloadMode.KSY_RELOAD_MODE_ACCURATE);
            }
        } else if (i11 == 50001) {
            C6335d.m22919d().mo22905d(C16669n1.f59435a, "Succeed to reload video.");
            return false;
        }
        return false;
    }

    /* renamed from: e */
    public static C16725h m64874e() {
        return d.f59568a;
    }

    /* renamed from: f */
    public void m64876f(Context context, String liveId) {
        this.f59561a = context.getApplicationContext();
        this.f59563c = liveId;
        if (this.f59562b == null) {
            KSYMediaPlayer kSYMediaPlayerBuild = new KSYMediaPlayer.Builder(context.getApplicationContext()).build();
            this.f59562b = kSYMediaPlayerBuild;
            kSYMediaPlayerBuild.setOnBufferingUpdateListener(this);
            this.f59562b.setOnPreparedListener(this);
            this.f59562b.setOnCompletionListener(this);
            this.f59562b.setOnInfoListener(this);
            this.f59562b.setOnVideoSizeChangedListener(this);
            this.f59562b.setOnErrorListener(this);
            this.f59562b.setOnSeekCompleteListener(this);
            this.f59562b.setScreenOnWhilePlaying(true);
            this.f59562b.setBufferTimeMax(3.0f);
            this.f59562b.setTimeout(20, 30);
        }
        C40347a.m163806c().m163807b(this.f59564d);
    }

    /* renamed from: j */
    public void m64880j(String source) {
        if (!TextUtils.isEmpty(source)) {
            try {
                KSYMediaPlayer kSYMediaPlayer = this.f59562b;
                if (kSYMediaPlayer != null) {
                    kSYMediaPlayer.reset();
                    this.f59562b.setDataSource(source);
                    this.f59562b.prepareAsync();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: k */
    public void m64881k() {
        C40347a.m163806c().m163809e(this.f59564d);
        KSYMediaPlayer kSYMediaPlayer = this.f59562b;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.release();
            this.f59562b = null;
        }
        f59559g.removeCallbacksAndMessages(null);
        f59560h.removeCallbacksAndMessages(null);
        this.f59561a = null;
    }

    @Override // com.ksyun.media.player.IMediaPlayer.OnPreparedListener
    public void onPrepared(IMediaPlayer iMediaPlayer) throws IllegalStateException {
        C6335d.m22919d().mo22905d(C16669n1.f59435a, "onPrepared()");
        KSYMediaPlayer kSYMediaPlayer = this.f59562b;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setVideoScalingMode(2);
            this.f59562b.start();
        }
    }

    @Override // com.ksyun.media.player.IMediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(IMediaPlayer iMediaPlayer) {
        C6335d.m22919d().mo22907e(C16669n1.f59435a, "onSeekComplete()");
    }

    @Override // com.ksyun.media.player.IMediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i11, int i12, int i22, int i32) {
        C6335d.m22919d().mo22905d(C16669n1.f59435a, "onVideoSizeChanged()");
        KSYMediaPlayer kSYMediaPlayer = this.f59562b;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setVideoScalingMode(2);
        }
    }

    @Override // com.ksyun.media.player.IMediaPlayer.OnCompletionListener
    public void onCompletion(IMediaPlayer iMediaPlayer) {
    }

    @Override // com.ksyun.media.player.IMediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i11) {
    }
}
