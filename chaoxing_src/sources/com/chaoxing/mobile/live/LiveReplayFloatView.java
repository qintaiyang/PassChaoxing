package com.chaoxing.mobile.live;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.google.gson.Gson;
import com.ksyun.media.player.IMediaPlayer;
import com.ksyun.media.player.KSYMediaPlayer;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import p603gj.InterfaceC33361a;
import p879qb.C39268c;
import p963tb.C40267b;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveReplayFloatView extends RelativeLayout implements LifecycleOwner {

    /* renamed from: a */
    public View f59009a;

    /* renamed from: b */
    public TextureView f59010b;

    /* renamed from: c */
    public Surface f59011c;

    /* renamed from: d */
    public ProgressBar f59012d;

    /* renamed from: e */
    public Button f59013e;

    /* renamed from: f */
    public LiveParams f59014f;

    /* renamed from: g */
    public String f59015g;

    /* renamed from: h */
    public Handler f59016h;

    /* renamed from: i */
    public Handler f59017i;

    /* renamed from: j */
    public Handler f59018j;

    /* renamed from: k */
    public WindowManager.LayoutParams f59019k;

    /* renamed from: l */
    public WindowManager f59020l;

    /* renamed from: m */
    public float f59021m;

    /* renamed from: n */
    public float f59022n;

    /* renamed from: o */
    public float f59023o;

    /* renamed from: p */
    public float f59024p;

    /* renamed from: q */
    public float f59025q;

    /* renamed from: r */
    public float f59026r;

    /* renamed from: s */
    public float f59027s;

    /* renamed from: t */
    public float f59028t;

    /* renamed from: u */
    public InterfaceC16627f f59029u;

    /* renamed from: v */
    public LifecycleRegistry f59030v;

    /* renamed from: w */
    public TextureView.SurfaceTextureListener f59031w;

    /* renamed from: x */
    public boolean f59032x;

    /* renamed from: y */
    public Runnable f59033y;

    /* renamed from: z */
    public Runnable f59034z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveReplayFloatView$a */
    public class ViewOnClickListenerC16538a implements View.OnClickListener {
        public ViewOnClickListenerC16538a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws IllegalStateException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            LiveReplayFloatView.this.m64196G();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplayFloatView$b */
    public class TextureViewSurfaceTextureListenerC16539b implements TextureView.SurfaceTextureListener {
        public TextureViewSurfaceTextureListenerC16539b() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
            if (LiveReplayFloatView.this.f59011c == null) {
                LiveReplayFloatView.this.f59011c = new Surface(surfaceTexture);
            }
            if (C16632g.m64641a().m64656k()) {
                C16632g.m64641a().m64647b().setSurface(LiveReplayFloatView.this.f59011c);
                C16632g.m64641a().m64647b().setVideoScalingMode(2);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            if (LiveReplayFloatView.this.f59011c == null) {
                return false;
            }
            LiveReplayFloatView.this.f59011c.release();
            LiveReplayFloatView.this.f59011c = null;
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
            if (C16632g.m64641a().m64656k() && C16632g.m64641a().m64647b().isPlaying()) {
                C16632g.m64641a().m64647b().setVideoScalingMode(2);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplayFloatView$c */
    public class C16540c implements Observer<C32518b<String>> {
        public C16540c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) {
            if (stringApiResponse.m132376g()) {
                C16632g.m64641a().m64666u(false);
                LiveReplayFloatView.this.f59016h.removeCallbacksAndMessages(null);
                LiveReplayFloatView.this.f59016h.postDelayed(LiveReplayFloatView.this.f59033y, 30000L);
            } else if (stringApiResponse.m132373d()) {
                LiveReplayFloatView.this.f59016h.removeCallbacksAndMessages(null);
                LiveReplayFloatView.this.f59016h.postDelayed(LiveReplayFloatView.this.f59033y, 30000L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveReplayFloatView$d */
    public class RunnableC16541d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16541d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveReplayFloatView.this.m64223C();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveReplayFloatView$e */
    public class RunnableC16542e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16542e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C16632g.m64641a().m64657l()) {
                LiveReplayFloatView.this.m64217t();
            } else {
                try {
                    if (C16632g.m64641a().m64656k()) {
                        C16632g.m64641a().m64647b().softReset();
                        C16632g.m64641a().m64664s(C16632g.m64641a().m64647b().getDataSource());
                        C16632g.m64641a().m64647b().prepareAsync();
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplayFloatView$f */
    public class C16543f implements InterfaceC39534f<ResponseBody> {
        public C16543f() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseBody> apiResponse, Throwable t11) {
            C16632g.m64641a().m64668w(false);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseBody> call, C39533e0<ResponseBody> response) {
            if (response.m160417g()) {
                EventBus.getDefault().post(new C39268c(LiveReplayFloatView.this.f59014f));
            } else {
                C16632g.m64641a().m64668w(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveReplayFloatView$g */
    public class RunnableC16544g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16544g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (CommonUtils.isFastClick(1000L)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            try {
                C16651j3.m64719m(LiveReplayFloatView.this.getContext(), new Gson().m107913D(LiveReplayFloatView.this.f59014f), LiveReplayFloatView.this.f59015g, true, true, false);
                LiveReplayFloatView.this.f59018j.removeCallbacksAndMessages(null);
                LiveReplayFloatView.this.f59020l.removeView(LiveReplayFloatView.this);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveReplayFloatView$h */
    public class C16545h implements InterfaceC16627f {
        public C16545h() {
        }

        public /* synthetic */ C16545h(LiveReplayFloatView liveReplayFloatView, ViewOnClickListenerC16538a viewOnClickListenerC16538a) {
            this();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: o */
        public void mo63951o(int errorCode, int extra) {
            LiveReplayFloatView.this.m64192A();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        public void onPrepared() throws IllegalStateException {
            LiveReplayFloatView.this.m64217t();
            if (C16632g.m64641a().m64656k()) {
                C16632g.m64641a().m64645D(C16632g.m64641a().m64647b().getVideoWidth());
                C16632g.m64641a().m64644C(C16632g.m64641a().m64647b().getVideoHeight());
                C16632g.m64641a().m64647b().setVideoScalingMode(2);
                C16632g.m64641a().m64647b().start();
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        public void onVideoSizeChanged(IMediaPlayer mp2, int width, int height, int sarNum, int sarDen) {
            if (width <= 0 || height <= 0) {
                return;
            }
            if (width == C16632g.m64641a().m64650e() && height == C16632g.m64641a().m64649d()) {
                return;
            }
            C16632g.m64641a().m64645D(mp2.getVideoWidth());
            C16632g.m64641a().m64644C(mp2.getVideoHeight());
            float fM64650e = C16632g.m64641a().m64650e() / C16632g.m64641a().m64649d();
            float fM23592a = C6514d.m23592a(LiveReplayFloatView.this.getContext(), 115.0f);
            if (fM64650e > 1.0f) {
                LiveReplayFloatView.this.f59019k.width = (int) (fM64650e * fM23592a);
                LiveReplayFloatView.this.f59019k.height = (int) fM23592a;
            } else {
                LiveReplayFloatView.this.f59019k.width = (int) fM23592a;
                LiveReplayFloatView.this.f59019k.height = (int) (fM23592a / fM64650e);
            }
            LiveReplayFloatView.this.f59020l.updateViewLayout(LiveReplayFloatView.this.f59009a, LiveReplayFloatView.this.f59019k);
            if (C16632g.m64641a().m64656k()) {
                C16632g.m64641a().m64647b().setVideoScalingMode(2);
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: p */
        public void mo63952p() throws IllegalStateException {
            LiveReplayFloatView.this.m64194D();
            if (C16632g.m64641a().m64656k()) {
                C16632g.m64641a().m64647b().reload(C16632g.m64641a().m64647b().getDataSource(), false, KSYMediaPlayer.KSYReloadMode.KSY_RELOAD_MODE_ACCURATE);
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: q */
        public void mo63953q() {
            LiveReplayFloatView.this.m64194D();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: r */
        public void mo63954r() {
            LiveReplayFloatView.this.m64217t();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: s */
        public void mo63955s() {
            LiveReplayFloatView.this.m64217t();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: n */
        public void mo63950n() throws IllegalStateException {
            boolean zM64658m = C16632g.m64641a().m64658m();
            LiveReplayFloatView.this.m64195F();
            LiveReplayFloatView.this.m64222y();
            if (!zM64658m) {
                C16632g.m64641a().m64669x(true);
                LiveReplayFloatView.this.m64192A();
            }
        }
    }

    public LiveReplayFloatView(Context context) {
        super(context);
        this.f59016h = new Handler();
        this.f59017i = new Handler();
        this.f59018j = new Handler();
        this.f59027s = 0.0f;
        this.f59028t = 0.0f;
        this.f59029u = new C16545h(this, null);
        this.f59031w = new TextureViewSurfaceTextureListenerC16539b();
        this.f59033y = new RunnableC16541d();
        this.f59034z = new RunnableC16542e();
        m64218u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public void m64192A() {
        this.f59018j.removeCallbacksAndMessages(this.f59034z);
        if (C16632g.m64641a().m64657l()) {
            m64194D();
            this.f59018j.postDelayed(this.f59034z, 3000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B */
    public void m64193B() {
        if (this.f59014f != null && this.f59032x && C16632g.m64641a().m64656k()) {
            long currentPosition = C16632g.m64641a().m64647b().getCurrentPosition();
            final boolean z11 = currentPosition >= C16632g.m64641a().m64647b().getDuration();
            ((InterfaceC33361a) C32535s.m132431c("https://zhibo.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135206c(this.f59014f.getLiveId(), this.f59014f.getStreamName(), this.f59014f.getVdoid(), !z11 ? (long) Math.floor(currentPosition / 1000.0d) : 0L, this.f59032x ? 1 : 0).observe(this, new Observer() { // from class: com.chaoxing.mobile.live.u2
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    LiveReplayFloatView.m64198a(this.f59510a, z11, (C32518b) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public void m64194D() {
        this.f59012d.setVisibility(0);
    }

    /* renamed from: H */
    private void m64197H() {
        if (this.f59019k != null) {
            this.f59027s = this.f59020l.getDefaultDisplay().getWidth() - getWidth();
            float height = this.f59020l.getDefaultDisplay().getHeight() - getHeight();
            this.f59028t = height;
            float f11 = this.f59023o - this.f59021m;
            float f12 = this.f59024p - this.f59022n;
            WindowManager.LayoutParams layoutParams = this.f59019k;
            layoutParams.gravity = 51;
            if (f11 < 0.0f) {
                f11 = 0.0f;
            }
            if (f12 < 0.0f) {
                f12 = 0.0f;
            }
            float f13 = this.f59027s;
            if (f11 > f13) {
                f11 = f13;
            }
            if (f12 <= height) {
                height = f12;
            }
            layoutParams.x = (int) f11;
            layoutParams.y = (int) height;
            this.f59020l.updateViewLayout(this, layoutParams);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m64198a(final LiveReplayFloatView liveReplayFloatView, boolean z11, C32518b c32518b) {
        if (c32518b != null) {
            liveReplayFloatView.getClass();
            if (!c32518b.m132376g() && !c32518b.m132373d()) {
                return;
            }
        }
        liveReplayFloatView.f59017i.removeCallbacksAndMessages(null);
        if (z11) {
            return;
        }
        liveReplayFloatView.f59017i.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.live.v2
            @Override // java.lang.Runnable
            public final void run() {
                this.f59523a.m64193B();
            }
        }, 30000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m64217t() {
        this.f59012d.setVisibility(8);
    }

    /* renamed from: u */
    private void m64218u() {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f59030v = lifecycleRegistry;
        lifecycleRegistry.markState(Lifecycle.State.RESUMED);
        m64221x();
        m64220w();
        C16689r1.m64772d(true);
        C16689r1.m64773e(2);
    }

    /* renamed from: v */
    private void m64219v() {
        String funconfig = this.f59014f.getFunconfig();
        if (C26117w.m106865q(funconfig)) {
            return;
        }
        try {
            this.f59032x = Boolean.parseBoolean(new JSONObject(funconfig).optString("isjob", "false"));
        } catch (NumberFormatException | JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: C */
    public final void m64223C() {
        if (this.f59016h == null || this.f59014f == null || AccountManager.m97946E().m98012c0()) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135225v(this.f59014f.getStreamName(), this.f59014f.getVdoid(), AccountManager.m97946E().m97969F().getPuid(), C26117w.m106867s(AccountManager.m97946E().m97969F().getPic()) ? "" : AccountManager.m97946E().m97969F().getPic(), C26117w.m106867s(AccountManager.m97946E().m97969F().getName()) ? "" : AccountManager.m97946E().m97969F().getName(), C16632g.m64641a().m64653h() ? "0" : "1", C26117w.m106867s(this.f59014f.getCourseId()) ? "" : this.f59014f.getCourseId(), C26117w.m106867s(this.f59014f.getFunconfig()) ? "" : this.f59014f.getFunconfig()).observe(this, new C16540c());
    }

    /* renamed from: E */
    public final void m64224E() {
        this.f59018j.postDelayed(new RunnableC16544g(), 400L);
        this.f59016h.removeCallbacksAndMessages(null);
        C16632g.m64641a().m64646E(this.f59029u);
        C16689r1.m64772d(false);
        C16689r1.m64769a();
        setKeepScreenOn(false);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f59030v;
    }

    public void setParams(WindowManager.LayoutParams layoutParams) {
        this.f59019k = layoutParams;
    }

    /* renamed from: z */
    public void m64225z(LiveParams liveParams, String subTitle) throws LiveException {
        if (liveParams == null) {
            C6518a.m23605j(getContext(), C8207R.string.live_params_empty).m23623s();
        }
        this.f59014f = liveParams;
        this.f59015g = subTitle;
        m64219v();
        m64223C();
        m64193B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F */
    public void m64195F() throws IllegalStateException {
        C16632g.m64641a().m64670y(false);
        if (!C16632g.m64641a().m64657l()) {
            return;
        }
        if (C16632g.m64641a().m64656k()) {
            C16632g.m64641a().m64647b().stop();
        }
        setKeepScreenOn(false);
        C16632g.m64641a().m64669x(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G */
    public void m64196G() throws IllegalStateException {
        if (C16632g.m64641a().m64656k()) {
            C16604a4.m64563d(getContext(), this.f59014f.getLiveId(), C16632g.m64641a().m64647b().getCurrentPosition());
        }
        m64195F();
        this.f59018j.removeCallbacksAndMessages(null);
        this.f59016h.removeCallbacksAndMessages(null);
        this.f59017i.removeCallbacksAndMessages(null);
        C16632g.m64641a().m64646E(this.f59029u);
        C16632g.m64641a().m64642A(true);
        if (C16632g.m64641a().m64660o()) {
            C16632g.m64641a().m64662q();
        }
        C16689r1.m64772d(false);
        C16689r1.m64769a();
        C16612c.m64598e(getContext());
        this.f59020l.removeView(this);
    }

    /* renamed from: w */
    private void m64220w() {
        C16632g.m64641a().m64651f(getContext());
        C16632g.m64641a().m64661p(this.f59029u);
    }

    /* renamed from: x */
    private void m64221x() {
        this.f59020l = (WindowManager) getContext().getSystemService("window");
        this.f59009a = View.inflate(getContext(), C8207R.layout.view_livereplay_float, this);
        this.f59010b = (TextureView) findViewById(C8207R.id.sv_player);
        this.f59012d = (ProgressBar) findViewById(C8207R.id.pb_pull_loading);
        m64217t();
        Button button = (Button) findViewById(C8207R.id.close_btn);
        this.f59013e = button;
        button.setOnClickListener(new ViewOnClickListenerC16538a());
        this.f59010b.setSurfaceTextureListener(this.f59031w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public void m64222y() {
        LiveParams liveParams;
        if (!C16632g.m64641a().m64655j() && this.f59032x && (liveParams = this.f59014f) != null) {
            String funconfig = liveParams.getFunconfig();
            if (!C26117w.m106865q(funconfig)) {
                try {
                    String strOptString = new JSONObject(funconfig).optString("jobFinishedUrl");
                    if (!C26117w.m106865q(strOptString)) {
                        ((InterfaceC33361a) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC33361a.class)).m135222s(strOptString).mo160392i(new C16543f());
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
            C16632g.m64641a().m64668w(true);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        this.f59023o = event.getRawX();
        this.f59024p = event.getRawY();
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    m64197H();
                }
            } else {
                this.f59021m = 0.0f;
                this.f59022n = 0.0f;
                if (Math.abs(this.f59023o - this.f59025q) < 3.0f && Math.abs(this.f59024p - this.f59026r) < 3.0f) {
                    m64224E();
                }
            }
        } else {
            this.f59025q = event.getRawX();
            this.f59026r = event.getRawY();
            this.f59021m = event.getX();
            this.f59022n = event.getY();
        }
        return true;
    }

    public LiveReplayFloatView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f59016h = new Handler();
        this.f59017i = new Handler();
        this.f59018j = new Handler();
        this.f59027s = 0.0f;
        this.f59028t = 0.0f;
        this.f59029u = new C16545h(this, null);
        this.f59031w = new TextureViewSurfaceTextureListenerC16539b();
        this.f59033y = new RunnableC16541d();
        this.f59034z = new RunnableC16542e();
        m64218u();
    }

    public LiveReplayFloatView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f59016h = new Handler();
        this.f59017i = new Handler();
        this.f59018j = new Handler();
        this.f59027s = 0.0f;
        this.f59028t = 0.0f;
        this.f59029u = new C16545h(this, null);
        this.f59031w = new TextureViewSurfaceTextureListenerC16539b();
        this.f59033y = new RunnableC16541d();
        this.f59034z = new RunnableC16542e();
        m64218u();
    }
}
