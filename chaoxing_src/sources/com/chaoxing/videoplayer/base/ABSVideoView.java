package com.chaoxing.videoplayer.base;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.chaoxing.videoplayer.cache2.VideoCache;
import com.ksyun.media.player.IMediaPlayer;
import com.ksyun.media.player.p329d.C28264d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.Map;
import p1168zt.C41985a;
import p791nt.InterfaceC38009b;
import p791nt.InterfaceC38012e;
import p791nt.InterfaceC38013f;
import pt.C39132a;
import pt.C39134c;
import tt.C40353d;
import yt.C41763a;
import yt.C41764b;
import yt.C41767e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class ABSVideoView extends ABSTextureRenderView implements InterfaceC38009b {

    /* renamed from: P */
    public static final int f95180P = 0;

    /* renamed from: Q */
    public static final int f95181Q = 1;

    /* renamed from: R */
    public static final int f95182R = 2;

    /* renamed from: S */
    public static final int f95183S = 3;

    /* renamed from: T */
    public static final int f95184T = 5;

    /* renamed from: U */
    public static final int f95185U = 6;

    /* renamed from: V */
    public static final int f95186V = 7;

    /* renamed from: W */
    public static final int f95187W = 2000;

    /* renamed from: A */
    public boolean f95188A;

    /* renamed from: B */
    public boolean f95189B;

    /* renamed from: C */
    public AudioManager f95190C;

    /* renamed from: D */
    public String f95191D;

    /* renamed from: E */
    public Context f95192E;

    /* renamed from: F */
    public String f95193F;

    /* renamed from: G */
    public String f95194G;

    /* renamed from: H */
    public String f95195H;

    /* renamed from: I */
    public String f95196I;

    /* renamed from: J */
    public String f95197J;

    /* renamed from: K */
    public InterfaceC38013f f95198K;

    /* renamed from: L */
    public Map<String, String> f95199L;

    /* renamed from: M */
    public C41767e f95200M;

    /* renamed from: N */
    public InterfaceC38012e f95201N;

    /* renamed from: O */
    public AudioManager.OnAudioFocusChangeListener f95202O;

    /* renamed from: g */
    public int f95203g;

    /* renamed from: h */
    public int f95204h;

    /* renamed from: i */
    public int f95205i;

    /* renamed from: j */
    public int f95206j;

    /* renamed from: k */
    public int f95207k;

    /* renamed from: l */
    public int f95208l;

    /* renamed from: m */
    public long f95209m;

    /* renamed from: n */
    public long f95210n;

    /* renamed from: o */
    public long f95211o;

    /* renamed from: p */
    public float f95212p;

    /* renamed from: q */
    public CacheConfig f95213q;

    /* renamed from: r */
    public VideoCache f95214r;

    /* renamed from: s */
    public boolean f95215s;

    /* renamed from: t */
    public boolean f95216t;

    /* renamed from: u */
    public boolean f95217u;

    /* renamed from: v */
    public boolean f95218v;

    /* renamed from: w */
    public boolean f95219w;

    /* renamed from: x */
    public boolean f95220x;

    /* renamed from: y */
    public boolean f95221y;

    /* renamed from: z */
    public boolean f95222z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.base.ABSVideoView$a */
    public class C24964a implements AudioManager.OnAudioFocusChangeListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.videoplayer.base.ABSVideoView$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$focusChange;

            public a(final int val$focusChange) {
                this.val$focusChange = val$focusChange;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ABSVideoView.this.m102332z(this.val$focusChange);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C24964a() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
            new Handler(Looper.getMainLooper()).post(new a(focusChange));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.base.ABSVideoView$b */
    public class RunnableC24965b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ long val$currentPosition;

        public RunnableC24965b(final long val$currentPosition) {
            this.val$currentPosition = val$currentPosition;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ABSVideoView.this.setSeekOnStart(this.val$currentPosition);
            ABSVideoView.this.mo102327n0();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.base.ABSVideoView$c */
    public class C24966c implements C41767e.c {
        public C24966c() {
        }

        @Override // yt.C41767e.c
        /* renamed from: a */
        public void mo102333a(String state) {
            if (!ABSVideoView.this.f95196I.equals(state)) {
                C41764b.m168900e("******* change network state ******* " + state);
                ABSVideoView aBSVideoView = ABSVideoView.this;
                aBSVideoView.f95218v = true;
                aBSVideoView.mo102263W(state);
            }
            ABSVideoView.this.f95196I = state;
        }
    }

    public ABSVideoView(@NonNull Context context) {
        super(context);
        this.f95203g = -1;
        this.f95204h = -22;
        this.f95208l = -1;
        this.f95209m = -1L;
        this.f95211o = 0L;
        this.f95212p = 1.0f;
        this.f95215s = false;
        this.f95216t = false;
        this.f95217u = false;
        this.f95218v = false;
        this.f95219w = false;
        this.f95220x = false;
        this.f95221y = false;
        this.f95222z = true;
        this.f95188A = false;
        this.f95189B = true;
        this.f95191D = "";
        this.f95196I = "NORMAL";
        this.f95199L = new HashMap();
        this.f95202O = new C24964a();
        mo81224F(context);
    }

    /* renamed from: A */
    public abstract boolean mo102295A(Context context);

    /* renamed from: W */
    public abstract void mo102263W(String state);

    /* renamed from: X */
    public void m102318X() {
        setStateAndUi(0);
    }

    /* renamed from: b0 */
    public abstract void mo102296b0();

    public abstract InterfaceC24967a getVideoManager();

    public abstract C40353d getVideoSource();

    /* renamed from: h */
    public void mo81232h(boolean forceRelease) {
        setStateAndUi(0);
        this.f95211o = 0L;
        this.f95210n = 0L;
        if (this.f95092c.getChildCount() > 0) {
            this.f95092c.removeAllViews();
        }
        if (!this.f95215s) {
            getVideoManager().mo102352q(null);
            getVideoManager().mo102353r(null);
        }
        getVideoManager().mo102349n(0);
        getVideoManager().mo102355t(0);
        this.f95190C.abandonAudioFocus(this.f95202O);
        ((Activity) getActivityContext()).getWindow().clearFlags(128);
        m102319a0();
        InterfaceC38013f interfaceC38013f = this.f95198K;
        if (interfaceC38013f != null) {
            interfaceC38013f.mo156596j(this.f95193F, this.f95195H, this);
        }
    }

    /* renamed from: h0 */
    public boolean mo102275h0(String url, CacheConfig cacheConfig, String title) {
        return m102323i0(url, cacheConfig, title, true);
    }

    /* renamed from: j */
    public void mo81235j(boolean seek) {
        this.f95221y = false;
        if (this.f95203g == 5) {
            try {
                if (this.f95210n < 0 || getVideoManager() == null) {
                    return;
                }
                if (seek) {
                    getVideoManager().seekTo(this.f95210n);
                }
                getVideoManager().start();
                setStateAndUi(2);
                AudioManager audioManager = this.f95190C;
                if (audioManager != null && !this.f95189B) {
                    audioManager.requestAudioFocus(this.f95202O, 3, 2);
                }
                this.f95210n = 0L;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: n */
    public void mo81239n() {
        mo81235j(true);
    }

    /* renamed from: n0 */
    public abstract void mo102327n0();

    public void setSpeed(float speed) {
        m102321d0(speed, false);
    }

    public abstract void setStateAndUi(int state);

    /* renamed from: z */
    public final void m102332z(int focusChange) {
        if (focusChange == -3) {
            m102317V();
            return;
        }
        if (focusChange == -2) {
            m102316U();
        } else if (focusChange == -1) {
            m102315T();
        } else {
            if (focusChange != 1) {
                return;
            }
            m102314S();
        }
    }

    /* renamed from: C */
    public void m102299C() {
        if (this.f95200M == null) {
            C41767e c41767e = new C41767e(getActivityContext().getApplicationContext(), new C24966c());
            this.f95200M = c41767e;
            this.f95196I = c41767e.m168922b();
        }
    }

    /* renamed from: E */
    public void m102301E(Bitmap bitmap) throws Surface.OutOfResourcesException, IllegalArgumentException {
        try {
            RectF rectF = new RectF(0.0f, 0.0f, this.f95091b.m170025h(), this.f95091b.m170021c());
            Canvas canvasLockCanvas = this.f95090a.lockCanvas(new Rect(0, 0, this.f95091b.m170025h(), this.f95091b.m170021c()));
            if (canvasLockCanvas != null) {
                canvasLockCanvas.drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
                this.f95090a.unlockCanvasAndPost(canvasLockCanvas);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: I */
    public boolean m102304I() {
        return this.f95215s;
    }

    /* renamed from: J */
    public boolean m102305J() {
        int i11 = this.f95203g;
        return (i11 < 0 || i11 == 0 || i11 == 6 || i11 == 7) ? false : true;
    }

    /* renamed from: K */
    public boolean m102306K() {
        return this.f95216t;
    }

    /* renamed from: L */
    public boolean m102307L() {
        return this.f95203g == 5;
    }

    /* renamed from: M */
    public boolean m102308M() {
        return this.f95203g == 2;
    }

    /* renamed from: N */
    public boolean m102309N() {
        return this.f95189B;
    }

    /* renamed from: O */
    public boolean m102310O() {
        return this.f95220x;
    }

    /* renamed from: P */
    public boolean m102311P() {
        return this.f95222z;
    }

    /* renamed from: Q */
    public void m102312Q() {
        C41767e c41767e = this.f95200M;
        if (c41767e != null) {
            c41767e.m168927g();
        }
    }

    /* renamed from: T */
    public void m102315T() {
        if (this.f95189B) {
            mo102296b0();
        } else {
            mo81229a();
            C6335d.m22919d().mo22905d("playerStatus_", "onLossAudio");
        }
    }

    /* renamed from: Z */
    public void mo81228Z() {
        this.f95211o = 0L;
        if (!m102303H() || System.currentTimeMillis() - this.f95211o <= C23470c.f86893b) {
            return;
        }
        mo102296b0();
    }

    /* renamed from: a */
    public void mo81229a() {
        if (this.f95203g == 1) {
            this.f95221y = true;
        }
        try {
            if (getVideoManager() == null || !getVideoManager().isPlaying()) {
                return;
            }
            if (getVideoManager() != null) {
                getVideoManager().pause();
            }
            setStateAndUi(5);
            if (this.f95198K != null) {
                C41764b.m168903h("onVideoPause");
                this.f95198K.mo81122z(this.f95193F, this.f95195H, this);
            }
            this.f95210n = getVideoManager().getCurrentPosition();
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().mo22905d("playerStatus_Exception", "5_videoPause" + e11.getMessage());
        }
    }

    /* renamed from: a0 */
    public void m102319a0() {
        C41767e c41767e = this.f95200M;
        if (c41767e != null) {
            c41767e.m168926f();
            this.f95200M = null;
        }
    }

    /* renamed from: d */
    public void mo81231d() {
        m102320c0(0L);
        setStateAndUi(6);
        this.f95211o = 0L;
        this.f95210n = 0L;
        if (!this.f95215s) {
            getVideoManager().mo102353r(null);
        }
        this.f95190C.abandonAudioFocus(this.f95202O);
        ((Activity) getActivityContext()).getWindow().clearFlags(128);
        m102319a0();
        if (this.f95198K == null || !m102303H()) {
            return;
        }
        C41764b.m168903h("onAutoComplete");
        this.f95198K.mo80637b(this.f95193F, this.f95195H, this);
    }

    /* renamed from: d0 */
    public void m102321d0(float speed, boolean soundTouch) {
        this.f95212p = speed;
        this.f95219w = soundTouch;
        if (getVideoManager() != null) {
            getVideoManager().mo102337b(speed, soundTouch);
        }
    }

    public int getBuffterPoint() {
        return this.f95207k;
    }

    public int getCurrentPositionWhenPlaying() {
        int i11 = this.f95203g;
        int currentPosition = 0;
        if (i11 == 2 || i11 == 5) {
            try {
                currentPosition = (int) getVideoManager().getCurrentPosition();
            } catch (Exception e11) {
                e11.printStackTrace();
                return 0;
            }
        }
        if (currentPosition == 0) {
            long j11 = this.f95210n;
            if (j11 > 0) {
                return (int) j11;
            }
        }
        return currentPosition;
    }

    public int getCurrentState() {
        return this.f95203g;
    }

    public int getLayoutId() {
        return C24946R.layout.video_layout_standard;
    }

    public Map<String, String> getMapHeadData() {
        return this.f95199L;
    }

    public String getOverrideExtension() {
        return this.f95197J;
    }

    public int getPlayPositionTag() {
        return this.f95204h;
    }

    public String getPlayTag() {
        return this.f95191D;
    }

    public long getSeekOnStart() {
        return this.f95209m;
    }

    public float getSpeed() {
        return this.f95212p;
    }

    public VideoCache getVideoCache() {
        return this.f95214r;
    }

    /* renamed from: i */
    public void mo81234i() {
        C41764b.m168903h("onSeekComplete");
    }

    /* renamed from: i0 */
    public boolean m102323i0(String url, CacheConfig cacheConfig, String title, boolean changeState) {
        this.f95213q = cacheConfig;
        this.f95193F = url;
        this.f95214r = C39134c.m159353j(getContext(), getVideoSource(), url, cacheConfig);
        if (m102303H() && System.currentTimeMillis() - this.f95211o < C23470c.f86893b) {
            return false;
        }
        this.f95203g = 0;
        this.f95194G = url;
        this.f95195H = title;
        if (!changeState) {
            return true;
        }
        setStateAndUi(0);
        return true;
    }

    /* renamed from: k0 */
    public void m102325k0() throws Surface.OutOfResourcesException, IllegalArgumentException {
        Surface surface;
        Bitmap bitmap;
        if (this.f95203g != 6 || (surface = this.f95090a) == null || !surface.isValid() || !getVideoManager().mo102343h() || (bitmap = this.f95094e) == null || bitmap.isRecycled()) {
            return;
        }
        m102301E(this.f95094e);
    }

    /* renamed from: l0 */
    public void mo102280l0() {
        if (!this.f95188A) {
            mo102265Y();
        }
        try {
            if (getVideoManager() != null) {
                getVideoManager().start();
            }
            setStateAndUi(2);
            if (getVideoManager() != null && this.f95209m > 0) {
                getVideoManager().seekTo(this.f95209m);
                this.f95209m = 0L;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        m102237q();
        m102299C();
        m102312Q();
        this.f95217u = true;
        if (this.f95221y) {
            mo81229a();
            this.f95221y = false;
        }
    }

    /* renamed from: m0 */
    public void m102326m0() {
        InterfaceC38013f interfaceC38013f = this.f95198K;
        if (interfaceC38013f != null && this.f95203g == 0) {
            C41764b.m168903h("onClickStartIcon");
            this.f95198K.mo80946k(this.f95193F, this.f95195H, this);
        } else if (interfaceC38013f != null) {
            C41764b.m168903h("onClickStartError");
            this.f95198K.mo156600t(this.f95193F, this.f95195H, this);
        }
        mo102265Y();
    }

    /* renamed from: o */
    public void mo102284o(int what, int extra) {
        if (this.f95218v && C41763a.m168875a(getContext())) {
            this.f95218v = false;
            m102313R();
            InterfaceC38013f interfaceC38013f = this.f95198K;
            if (interfaceC38013f != null) {
                interfaceC38013f.mo80639d(this.f95193F, this.f95195H, this, Integer.valueOf(what));
                return;
            }
            return;
        }
        if (what == 38 || what == -38) {
            return;
        }
        setStateAndUi(7);
        if (C41763a.m168875a(getContext())) {
            m102300D();
        }
        InterfaceC38013f interfaceC38013f2 = this.f95198K;
        if (interfaceC38013f2 != null) {
            interfaceC38013f2.mo80639d(this.f95193F, this.f95195H, this, Integer.valueOf(what));
        }
    }

    public void onPrepared() {
        if (this.f95203g != 1) {
            return;
        }
        this.f95188A = true;
        if (this.f95198K != null && m102303H()) {
            C41764b.m168903h(C28264d.f106601aq);
            this.f95198K.mo80640h(this.f95193F, this.f95195H, this);
        }
        if (this.f95222z) {
            mo102280l0();
        } else {
            mo81229a();
        }
    }

    /* renamed from: p0 */
    public void m102330p0() {
        C41767e c41767e = this.f95200M;
        if (c41767e != null) {
            c41767e.m168926f();
        }
    }

    /* renamed from: q0 */
    public void m102331q0() {
        Bitmap bitmap = this.f95093d;
        if ((bitmap == null || bitmap.isRecycled()) && this.f95220x) {
            try {
                m102239s();
            } catch (Exception e11) {
                e11.printStackTrace();
                this.f95093d = null;
            }
        }
    }

    public void setIfCurrentIsFullscreen(boolean ifCurrentIsFullscreen) {
        this.f95215s = ifCurrentIsFullscreen;
    }

    public void setLooping(boolean looping) {
        this.f95216t = looping;
    }

    public void setMapHeadData(Map<String, String> headData) {
        if (headData != null) {
            this.f95199L = headData;
        }
    }

    public void setOverrideExtension(String overrideExtension) {
        this.f95197J = overrideExtension;
    }

    public void setPlayPositionTag(int playPosition) {
        this.f95204h = playPosition;
    }

    public void setPlayTag(String playTag) {
        this.f95191D = playTag;
    }

    public void setPlayerBufferListener(InterfaceC38012e playerBufferListener) {
        this.f95201N = playerBufferListener;
    }

    public void setReleaseWhenLossAudio(boolean releaseWhenLossAudio) {
        this.f95189B = releaseWhenLossAudio;
    }

    public void setSeekOnStart(long seekOnStart) {
        this.f95209m = seekOnStart;
    }

    public void setShowPauseCover(boolean showPauseCover) {
        this.f95220x = showPauseCover;
    }

    public void setStartAfterPrepared(boolean startAfterPrepared) {
        this.f95222z = startAfterPrepared;
    }

    public void setVideoAllCallBack(InterfaceC38013f mVideoAllCallBack) {
        this.f95198K = mVideoAllCallBack;
    }

    public void setVideoPlayTime(long time) {
        this.f95210n = time;
    }

    @Override // com.chaoxing.videoplayer.base.ABSTextureRenderView
    /* renamed from: u */
    public void mo102241u() {
        Bitmap bitmap;
        try {
            if (this.f95203g == 5 || (bitmap = this.f95093d) == null || bitmap.isRecycled() || !this.f95220x) {
                return;
            }
            this.f95093d.recycle();
            this.f95093d = null;
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSTextureRenderView
    /* renamed from: x */
    public void mo102243x() throws Surface.OutOfResourcesException, IllegalArgumentException {
        Surface surface;
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this.f95220x && (surface = this.f95090a) != null && surface.isValid() && getVideoManager().mo102343h()) {
            if (this.f95203g == 5 && (bitmap2 = this.f95093d) != null && !bitmap2.isRecycled()) {
                m102301E(this.f95093d);
            } else {
                if (this.f95203g != 6 || (bitmap = this.f95094e) == null || bitmap.isRecycled()) {
                    return;
                }
                m102301E(this.f95094e);
            }
        }
    }

    /* renamed from: B */
    public void m102298B() {
        if (getVideoManager() != null) {
            getVideoManager().mo102342g(getContext(), this.f95214r);
        }
    }

    /* renamed from: D */
    public void m102300D() {
        m102298B();
        C41764b.m168900e("Link Or mCache Error, Please Try Again " + this.f95193F);
        this.f95194G = this.f95193F;
    }

    /* renamed from: F */
    public void mo81224F(Context context) {
        if (getActivityContext() != null) {
            this.f95192E = getActivityContext();
        } else {
            this.f95192E = context;
        }
        m102302G(this.f95192E);
        this.f95092c = (ViewGroup) findViewById(C24946R.id.surface_container);
        if (isInEditMode()) {
            return;
        }
        this.f95205i = getActivityContext().getResources().getDisplayMetrics().widthPixels;
        this.f95206j = getActivityContext().getResources().getDisplayMetrics().heightPixels;
        this.f95190C = (AudioManager) getActivityContext().getApplicationContext().getSystemService("audio");
    }

    /* renamed from: G */
    public void m102302G(Context context) {
        try {
            View.inflate(context, getLayoutId(), this);
        } catch (InflateException e11) {
            if (!e11.toString().contains("GSYImageCover")) {
                e11.printStackTrace();
            } else {
                C41764b.m168900e("********************\n*****   注意   *************************\n*该版本需要清除布局文件中的GSYImageCover\n****  Attention  ***\n*Please remove GSYImageCover from Layout in this Version\n********************\n");
                e11.printStackTrace();
                throw new InflateException("该版本需要清除布局文件中的GSYImageCover，please remove GSYImageCover from your layout");
            }
        }
    }

    /* renamed from: H */
    public boolean m102303H() {
        if (getVideoManager().mo102359x() != null && getVideoManager().mo102359x() == this) {
            return true;
        }
        return false;
    }

    /* renamed from: R */
    public void m102313R() {
        long currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
        C41764b.m168900e("******* Net State Changed. renew player to connect *******" + currentPositionWhenPlaying);
        getVideoManager().mo102360y();
        postDelayed(new RunnableC24965b(currentPositionWhenPlaying), 500L);
    }

    /* renamed from: U */
    public void m102316U() {
        try {
            mo81229a();
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().mo22905d("playerStatus_", "onLossTransientAudio" + e11.getMessage());
        }
    }

    /* renamed from: Y */
    public void mo102265Y() {
        m102328o0();
    }

    /* renamed from: b */
    public void mo102235b(int what, int extra) {
        int i11;
        C6335d.m22919d().mo22952m("onInfo what: " + what);
        if (what == 701) {
            C6335d.m22919d().mo22952m("onInfo buffering start: " + SystemClock.elapsedRealtime());
        }
        if (what == 702) {
            C6335d.m22919d().mo22952m("onInfo buffering end: " + SystemClock.elapsedRealtime());
        }
        if (what == 701) {
            int i12 = this.f95203g;
            this.f95208l = i12;
            if (this.f95217u && i12 != 1 && i12 > 0) {
                setStateAndUi(3);
            }
            InterfaceC38012e interfaceC38012e = this.f95201N;
            if (interfaceC38012e != null) {
                interfaceC38012e.m156589a();
                return;
            }
            return;
        }
        if (what == 702) {
            int i13 = this.f95208l;
            if (i13 != -1) {
                if (i13 == 3) {
                    this.f95208l = 2;
                }
                if (this.f95217u && (i11 = this.f95203g) != 1 && i11 > 0) {
                    setStateAndUi(this.f95208l);
                }
                this.f95208l = -1;
                InterfaceC38012e interfaceC38012e2 = this.f95201N;
                if (interfaceC38012e2 != null) {
                    interfaceC38012e2.m156590b();
                    return;
                }
                return;
            }
            return;
        }
        if (what == getVideoManager().mo102348m()) {
            this.f95095f = extra;
            C41764b.m168903h("Video Rotate Info " + extra);
            C41985a c41985a = this.f95091b;
            if (c41985a != null) {
                c41985a.m170033p(this.f95095f);
            }
        }
    }

    /* renamed from: c0 */
    public void m102320c0(long position) {
        try {
            if (getVideoManager() != null && position > 0) {
                getVideoManager().seekTo(position);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: f0 */
    public void m102322f0(float speed, boolean soundTouch) {
        m102321d0(speed, soundTouch);
        getVideoManager().mo102338c(speed, soundTouch);
    }

    public Context getActivityContext() {
        return C41763a.m168879e(getContext());
    }

    @Override // yt.C41766d.a
    public int getCurrentVideoHeight() {
        if (getVideoManager() != null) {
            return getVideoManager().getVideoHeight();
        }
        return 0;
    }

    @Override // yt.C41766d.a
    public int getCurrentVideoWidth() {
        if (getVideoManager() != null) {
            return getVideoManager().getVideoWidth();
        }
        return 0;
    }

    public int getDuration() {
        try {
            return (int) getVideoManager().getDuration();
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    public long getNetSpeed() {
        return getVideoManager().mo102340e();
    }

    public String getNetSpeedText() {
        return C41763a.m168885k(getNetSpeed());
    }

    @Override // yt.C41766d.a
    public int getVideoSarDen() {
        if (getVideoManager() != null) {
            return getVideoManager().getVideoSarDen();
        }
        return 0;
    }

    @Override // yt.C41766d.a
    public int getVideoSarNum() {
        if (getVideoManager() != null) {
            return getVideoManager().getVideoSarNum();
        }
        return 0;
    }

    /* renamed from: j0 */
    public boolean m102324j0(String url, CacheConfig cacheConfig, Map<String, String> mapHeadData, String title) {
        if (mo102275h0(url, cacheConfig, title)) {
            Map<String, String> map = this.f95199L;
            if (map != null) {
                map.clear();
            } else {
                this.f95199L = new HashMap();
            }
            if (mapHeadData != null) {
                this.f95199L.putAll(mapHeadData);
                return true;
            }
            return true;
        }
        return false;
    }

    /* renamed from: o0 */
    public void m102328o0() {
        InterfaceC38013f interfaceC38013f;
        if (getVideoManager().mo102359x() != null) {
            getVideoManager().mo102359x().mo81232h(false);
        }
        if (TextUtils.isEmpty(this.f95194G) && (interfaceC38013f = this.f95198K) != null) {
            interfaceC38013f.mo80639d(this.f95194G, this.f95195H, this, Integer.valueOf(IMediaPlayer.MEDIA_ERROR_UNSUPPORT_PROTOCOL));
            return;
        }
        if (this.f95198K != null) {
            C41764b.m168903h("onStartPrepared");
            this.f95198K.mo156597o(this.f95193F, this.f95195H, this);
        }
        getVideoManager().mo102352q(this);
        getVideoManager().mo102344i(this.f95191D);
        getVideoManager().mo102358w(this.f95204h);
        this.f95190C.requestAudioFocus(this.f95202O, 3, 2);
        ((Activity) getActivityContext()).getWindow().addFlags(128);
        this.f95208l = -1;
        this.f95214r = C39134c.m159353j(getContext(), getVideoSource(), this.f95193F, this.f95213q);
        CacheConfig cacheConfig = this.f95213q;
        if (cacheConfig != null && cacheConfig.getCacheMode() == 1) {
            getVideoManager().mo102336a(getContext(), this.f95214r);
            C39132a.m159346a(getContext(), this.f95214r);
        }
        InterfaceC24967a videoManager = getVideoManager();
        String str = this.f95194G;
        Map<String, String> map = this.f95199L;
        if (map == null) {
            map = new HashMap<>();
        }
        videoManager.mo102351p(str, map, this.f95216t, this.f95212p, this.f95214r, this.f95197J);
        setStateAndUi(1);
    }

    @Override // p791nt.InterfaceC38009b
    /* renamed from: p */
    public void mo102329p() {
        C41985a c41985a;
        int currentVideoWidth = getVideoManager().getCurrentVideoWidth();
        int currentVideoHeight = getVideoManager().getCurrentVideoHeight();
        if (currentVideoWidth != 0 && currentVideoHeight != 0 && (c41985a = this.f95091b) != null) {
            c41985a.m170029l();
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSTextureRenderView
    public void setDisplay(Surface surface) {
        getVideoManager().mo102354s(surface);
    }

    @Override // com.chaoxing.videoplayer.base.ABSTextureRenderView
    /* renamed from: v */
    public void mo102242v(Surface surface) {
        getVideoManager().mo102357v(surface);
    }

    /* renamed from: S */
    public void m102314S() {
    }

    /* renamed from: V */
    public void m102317V() {
    }

    public ABSVideoView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f95203g = -1;
        this.f95204h = -22;
        this.f95208l = -1;
        this.f95209m = -1L;
        this.f95211o = 0L;
        this.f95212p = 1.0f;
        this.f95215s = false;
        this.f95216t = false;
        this.f95217u = false;
        this.f95218v = false;
        this.f95219w = false;
        this.f95220x = false;
        this.f95221y = false;
        this.f95222z = true;
        this.f95188A = false;
        this.f95189B = true;
        this.f95191D = "";
        this.f95196I = "NORMAL";
        this.f95199L = new HashMap();
        this.f95202O = new C24964a();
        mo81224F(context);
    }

    public ABSVideoView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f95203g = -1;
        this.f95204h = -22;
        this.f95208l = -1;
        this.f95209m = -1L;
        this.f95211o = 0L;
        this.f95212p = 1.0f;
        this.f95215s = false;
        this.f95216t = false;
        this.f95217u = false;
        this.f95218v = false;
        this.f95219w = false;
        this.f95220x = false;
        this.f95221y = false;
        this.f95222z = true;
        this.f95188A = false;
        this.f95189B = true;
        this.f95191D = "";
        this.f95196I = "NORMAL";
        this.f95199L = new HashMap();
        this.f95202O = new C24964a();
        mo81224F(context);
    }

    public ABSVideoView(Context context, Boolean fullFlag) {
        super(context);
        this.f95203g = -1;
        this.f95204h = -22;
        this.f95208l = -1;
        this.f95209m = -1L;
        this.f95211o = 0L;
        this.f95212p = 1.0f;
        this.f95215s = false;
        this.f95216t = false;
        this.f95217u = false;
        this.f95218v = false;
        this.f95219w = false;
        this.f95220x = false;
        this.f95221y = false;
        this.f95222z = true;
        this.f95188A = false;
        this.f95189B = true;
        this.f95191D = "";
        this.f95196I = "NORMAL";
        this.f95199L = new HashMap();
        this.f95202O = new C24964a();
        this.f95215s = fullFlag.booleanValue();
        mo81224F(context);
    }
}
