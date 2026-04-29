package com.chaoxing.mobile.live;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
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
import com.fanzhou.util.C26119y;
import com.google.gson.Gson;
import com.ksyun.media.player.IMediaPlayer;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import org.json.JSONException;
import org.json.JSONObject;
import p603gj.InterfaceC33361a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LivePlayerFloatView extends RelativeLayout implements LifecycleOwner {

    /* renamed from: H */
    public static final int f58858H = 3856;

    /* renamed from: A */
    public LifecycleRegistry f58859A;

    /* renamed from: B */
    public int f58860B;

    /* renamed from: C */
    public final Runnable f58861C;

    /* renamed from: D */
    public final Runnable f58862D;

    /* renamed from: E */
    public View.OnClickListener f58863E;

    /* renamed from: F */
    public TextureView.SurfaceTextureListener f58864F;

    /* renamed from: G */
    public Runnable f58865G;

    /* renamed from: a */
    public View f58866a;

    /* renamed from: b */
    public TextureView f58867b;

    /* renamed from: c */
    public SurfaceTexture f58868c;

    /* renamed from: d */
    public Surface f58869d;

    /* renamed from: e */
    public ProgressBar f58870e;

    /* renamed from: f */
    public View f58871f;

    /* renamed from: g */
    public ProgressBar f58872g;

    /* renamed from: h */
    public TextView f58873h;

    /* renamed from: i */
    public Button f58874i;

    /* renamed from: j */
    public Button f58875j;

    /* renamed from: k */
    public LiveParams f58876k;

    /* renamed from: l */
    public String f58877l;

    /* renamed from: m */
    public WindowManager.LayoutParams f58878m;

    /* renamed from: n */
    public WindowManager f58879n;

    /* renamed from: o */
    public float f58880o;

    /* renamed from: p */
    public float f58881p;

    /* renamed from: q */
    public float f58882q;

    /* renamed from: r */
    public float f58883r;

    /* renamed from: s */
    public float f58884s;

    /* renamed from: t */
    public float f58885t;

    /* renamed from: u */
    public float f58886u;

    /* renamed from: v */
    public float f58887v;

    /* renamed from: w */
    public final InterfaceC16627f f58888w;

    /* renamed from: x */
    public final Handler f58889x;

    /* renamed from: y */
    public final Handler f58890y;

    /* renamed from: z */
    public final Handler f58891z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LivePlayerFloatView$a */
    public class RunnableC16500a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16500a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (CommonUtils.isFastClick(1000L)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C16651j3.m64726t(LivePlayerFloatView.this.getContext(), new Gson().m107913D(LivePlayerFloatView.this.f58876k), LivePlayerFloatView.this.f58877l, true, true, false);
            LivePlayerFloatView.this.f58889x.removeCallbacksAndMessages(null);
            LivePlayerFloatView.this.f58879n.removeView(LivePlayerFloatView.this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LivePlayerFloatView$b */
    public class ViewOnClickListenerC16501b implements View.OnClickListener {
        public ViewOnClickListenerC16501b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws IllegalStateException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C16622e.m64612a().m64638y(true);
            LivePlayerFloatView.this.m63994N();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePlayerFloatView$c */
    public class C16502c implements Observer<C32518b<String>> {
        public C16502c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) throws IllegalStateException {
            if (stringApiResponse.m132376g()) {
                try {
                    String strOptString = new JSONObject(stringApiResponse.f125855c).optString("livestatus");
                    if (!C26117w.m106865q(strOptString)) {
                        LivePlayerFloatView livePlayerFloatView = LivePlayerFloatView.this;
                        livePlayerFloatView.m63982u(livePlayerFloatView.f58876k.getStreamName(), Integer.parseInt(strOptString));
                        return;
                    } else {
                        LivePlayerFloatView livePlayerFloatView2 = LivePlayerFloatView.this;
                        livePlayerFloatView2.m63982u(livePlayerFloatView2.f58876k.getStreamName(), 3856);
                        return;
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                    return;
                }
            }
            if (stringApiResponse.m132373d()) {
                LivePlayerFloatView livePlayerFloatView3 = LivePlayerFloatView.this;
                livePlayerFloatView3.m63982u(livePlayerFloatView3.f58876k.getStreamName(), 3856);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LivePlayerFloatView$d */
    public class RunnableC16503d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16503d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LivePlayerFloatView.this.m63957B();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePlayerFloatView$e */
    public class C16504e implements Observer<C32518b<String>> {
        public C16504e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) {
            if (stringApiResponse.m132376g()) {
                C16622e.m64612a().m64633t(false);
                LivePlayerFloatView.this.f58891z.removeCallbacksAndMessages(null);
                LivePlayerFloatView.this.f58891z.postDelayed(LivePlayerFloatView.this.f58862D, 30000L);
            } else if (stringApiResponse.m132373d()) {
                LivePlayerFloatView.this.f58891z.removeCallbacksAndMessages(null);
                LivePlayerFloatView.this.f58891z.postDelayed(LivePlayerFloatView.this.f58862D, 30000L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LivePlayerFloatView$f */
    public class RunnableC16505f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16505f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LivePlayerFloatView.this.m63960G();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LivePlayerFloatView$g */
    public class ViewOnClickListenerC16506g implements View.OnClickListener {
        public ViewOnClickListenerC16506g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws IllegalStateException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C16622e.m64612a().m64638y(true);
            LivePlayerFloatView.this.m63994N();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePlayerFloatView$h */
    public class C16507h implements Observer<C32518b<String>> {
        public C16507h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePlayerFloatView$i */
    public class TextureViewSurfaceTextureListenerC16508i implements TextureView.SurfaceTextureListener {
        public TextureViewSurfaceTextureListenerC16508i() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int width, int height) {
            LivePlayerFloatView.this.f58868c = surfaceTexture;
            if (LivePlayerFloatView.this.f58869d == null) {
                LivePlayerFloatView.this.f58869d = new Surface(LivePlayerFloatView.this.f58868c);
                if (C16622e.m64612a().m64623j()) {
                    C16622e.m64612a().m64615b().setSurface(LivePlayerFloatView.this.f58869d);
                }
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            if (C16622e.m64612a().m64623j()) {
                C16622e.m64612a().m64615b().setSurface(null);
            }
            if (LivePlayerFloatView.this.f58869d != null) {
                LivePlayerFloatView.this.f58869d.release();
                LivePlayerFloatView.this.f58869d = null;
            }
            LivePlayerFloatView.this.f58868c = null;
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
            if (C16622e.m64612a().m64623j() && C16622e.m64612a().m64615b().isPlaying()) {
                C16622e.m64612a().m64615b().setVideoScalingMode(2);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LivePlayerFloatView$j */
    public class RunnableC16509j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16509j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C16622e.m64612a().m64625l()) {
                LivePlayerFloatView.this.m63997w();
            } else {
                try {
                    if (C16622e.m64612a().m64623j()) {
                        C16622e.m64612a().m64615b().softReset();
                        C16622e.m64612a().m64631r(C16622e.m64612a().m64615b().getDataSource());
                        C16622e.m64612a().m64615b().prepareAsync();
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePlayerFloatView$k */
    public class C16510k implements InterfaceC16627f {
        public C16510k() {
        }

        public /* synthetic */ C16510k(LivePlayerFloatView livePlayerFloatView, ViewOnClickListenerC16501b viewOnClickListenerC16501b) {
            this();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: n */
        public void mo63950n() {
            LivePlayerFloatView.this.m63957B();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: o */
        public void mo63951o(int errorCode, int extra) {
            LivePlayerFloatView.this.m63957B();
            LivePlayerFloatView.this.m63959F();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        public void onPrepared() throws IllegalStateException {
            LivePlayerFloatView.this.m63997w();
            if (C16622e.m64612a().m64623j()) {
                C16622e.m64612a().m64613A(C16622e.m64612a().m64615b().getVideoWidth());
                C16622e.m64612a().m64639z(C16622e.m64612a().m64615b().getVideoHeight());
                C16622e.m64612a().m64615b().setVideoScalingMode(2);
                C16622e.m64612a().m64615b().start();
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: q */
        public void mo63953q() {
            LivePlayerFloatView.this.m63991K();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: r */
        public void mo63954r() {
            LivePlayerFloatView.this.m63997w();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: s */
        public void mo63955s() {
            LivePlayerFloatView.this.m63997w();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        public void onVideoSizeChanged(IMediaPlayer mp2, int width, int height, int sarNum, int sarDen) {
            if (C16622e.m64612a().m64618e() > 0 && C16622e.m64612a().m64617d() > 0) {
                if (width != C16622e.m64612a().m64618e() || height != C16622e.m64612a().m64617d()) {
                    C16622e.m64612a().m64613A(mp2.getVideoWidth());
                    C16622e.m64612a().m64639z(mp2.getVideoHeight());
                    float fM64618e = C16622e.m64612a().m64618e() / C16622e.m64612a().m64617d();
                    float fM23592a = C6514d.m23592a(LivePlayerFloatView.this.getContext(), 115.0f);
                    if (fM64618e > 1.0f) {
                        LivePlayerFloatView.this.f58878m.width = (int) (fM64618e * fM23592a);
                        LivePlayerFloatView.this.f58878m.height = (int) fM23592a;
                    } else {
                        LivePlayerFloatView.this.f58878m.width = (int) fM23592a;
                        LivePlayerFloatView.this.f58878m.height = (int) (fM23592a / fM64618e);
                    }
                    LivePlayerFloatView.this.f58879n.updateViewLayout(LivePlayerFloatView.this.f58866a, LivePlayerFloatView.this.f58878m);
                    if (C16622e.m64612a().m64623j()) {
                        C16622e.m64612a().m64615b().setVideoScalingMode(2);
                    }
                }
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: p */
        public void mo63952p() {
            if (C16622e.m64612a().m64623j()) {
                LivePlayerFloatView.this.m63991K();
            }
        }
    }

    public LivePlayerFloatView(Context context) {
        super(context);
        this.f58886u = 0.0f;
        this.f58887v = 0.0f;
        this.f58888w = new C16510k(this, null);
        this.f58889x = new Handler();
        this.f58890y = new Handler();
        this.f58891z = new Handler();
        this.f58860B = 0;
        this.f58861C = new RunnableC16503d();
        this.f58862D = new RunnableC16505f();
        this.f58863E = new ViewOnClickListenerC16506g();
        this.f58864F = new TextureViewSurfaceTextureListenerC16508i();
        this.f58865G = new RunnableC16509j();
        m63984x();
    }

    /* renamed from: H */
    private void m63961H() {
        m63989I(null);
    }

    /* renamed from: A */
    private boolean m63956A(LiveParams params) {
        return params != null && C26117w.m106852d(m63981t(params), AccountManager.m97946E().m97969F().getPuid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B */
    public void m63957B() {
        if (this.f58876k == null) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135217n(this.f58876k.getStreamName(), this.f58876k.getVdoid()).observe(this, new C16502c());
    }

    /* renamed from: D */
    private void m63958D(String dataSource) {
        if (dataSource != null) {
            try {
                if (dataSource.trim().length() == 0 || !C16622e.m64612a().m64623j()) {
                    return;
                }
                C16622e.m64612a().m64615b().reset();
                C16622e.m64612a().m64631r(dataSource);
                C16622e.m64612a().m64615b().prepareAsync();
                C16622e.m64612a().m64637x(true);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F */
    public void m63959F() {
        this.f58889x.removeCallbacksAndMessages(this.f58865G);
        if (C16622e.m64612a().m64625l()) {
            m63991K();
            this.f58889x.postDelayed(this.f58865G, 3000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G */
    public void m63960G() {
        if (this.f58876k == null || AccountManager.m97946E().m98012c0()) {
            return;
        }
        int i11 = this.f58860B;
        if (i11 != 0 && i11 != 3856) {
            ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135225v(this.f58876k.getStreamName(), this.f58876k.getVdoid(), AccountManager.m97946E().m97969F().getPuid(), C26117w.m106867s(AccountManager.m97946E().m97969F().getPic()) ? "" : AccountManager.m97946E().m97969F().getPic(), C26117w.m106867s(AccountManager.m97946E().m97969F().getName()) ? "" : AccountManager.m97946E().m97969F().getName(), C16622e.m64612a().m64621h() ? "0" : "1", C26117w.m106867s(this.f58876k.getCourseId()) ? "" : this.f58876k.getCourseId(), C26117w.m106867s(this.f58876k.getFunconfig()) ? "" : this.f58876k.getFunconfig()).observe(this, new C16504e());
        } else {
            this.f58891z.removeCallbacksAndMessages(null);
            this.f58891z.postDelayed(this.f58862D, 30000L);
        }
    }

    /* renamed from: t */
    private String m63981t(LiveParams params) {
        if (params == null) {
            return null;
        }
        return params.getPuid() + "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m63982u(String liveId, int status) throws IllegalStateException {
        LiveParams liveParams;
        this.f58860B = status;
        if (C26119y.m106919e0(getContext()) || (liveParams = this.f58876k) == null || !C26117w.m106852d(liveId, liveParams.getStreamName())) {
            return;
        }
        if (status != 3856) {
            if (m63956A(this.f58876k)) {
                return;
            }
            if (status == 0) {
                m63990J(false, getResources().getString(C8207R.string.live_not_start), getResources().getString(C8207R.string.live_close), this.f58863E);
                m63993M();
            } else if (status == 1) {
                if (!C16622e.m64612a().m64625l()) {
                    m63991K();
                    m63988E();
                    m63983v();
                }
            } else if (status == 3) {
                m63990J(true, getResources().getString(C8207R.string.live_interrupting), getResources().getString(C8207R.string.live_close), this.f58863E);
                m63993M();
            } else if (status == 4) {
                m63990J(false, getResources().getString(C8207R.string.live_finish), getResources().getString(C8207R.string.live_close), this.f58863E);
                m63993M();
                m63996P();
            }
        }
        if (status == 1 || status == 4) {
            return;
        }
        this.f58890y.removeCallbacksAndMessages(null);
        this.f58890y.postDelayed(this.f58861C, 5000L);
    }

    /* renamed from: v */
    private void m63983v() {
        this.f58871f.setVisibility(8);
        this.f58872g.setVisibility(8);
    }

    /* renamed from: x */
    private void m63984x() {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f58859A = lifecycleRegistry;
        lifecycleRegistry.markState(Lifecycle.State.RESUMED);
        m63986z();
        m63985y();
        C16689r1.m64772d(true);
        C16689r1.m64773e(1);
    }

    /* renamed from: C */
    public void m63987C(LiveParams liveParams, String subTitle) throws LiveException {
        if (liveParams == null) {
            C6518a.m23605j(getContext(), C8207R.string.live_params_empty).m23623s();
        }
        LiveParams liveParams2 = this.f58876k;
        if (liveParams2 != null && !liveParams2.equals(liveParams)) {
            C16622e.m64612a().m64629p();
            m63961H();
        }
        this.f58876k = liveParams;
        this.f58877l = subTitle;
        m63957B();
        m63960G();
    }

    /* renamed from: E */
    public final void m63988E() {
        m63958D(this.f58876k.getPullUrl().getRtmpPullUrl());
    }

    /* renamed from: I */
    public final void m63989I(String message) {
        this.f58872g.setVisibility(0);
        if (C26117w.m106865q(message)) {
            this.f58873h.setVisibility(8);
        } else {
            this.f58873h.setText(message);
            this.f58873h.setVisibility(0);
        }
        this.f58874i.setVisibility(8);
        this.f58871f.setVisibility(0);
    }

    /* renamed from: J */
    public final void m63990J(boolean loading, String message, String operation, View.OnClickListener listener) {
        if (loading) {
            this.f58872g.setVisibility(0);
        } else {
            this.f58872g.setVisibility(8);
        }
        this.f58873h.setText(message);
        if (C26117w.m106865q(message)) {
            this.f58873h.setVisibility(8);
        } else {
            this.f58873h.setVisibility(0);
        }
        if (!C26117w.m106865q(operation)) {
            this.f58874i.setText(operation);
        }
        this.f58874i.setOnClickListener(listener);
        if (listener != null) {
            this.f58874i.setOnClickListener(listener);
            this.f58874i.setVisibility(0);
        } else {
            this.f58874i.setVisibility(8);
        }
        this.f58871f.setVisibility(0);
    }

    /* renamed from: K */
    public final void m63991K() {
        this.f58870e.setVisibility(0);
    }

    /* renamed from: L */
    public final void m63992L() {
        this.f58889x.postDelayed(new RunnableC16500a(), 400L);
        this.f58890y.removeCallbacksAndMessages(null);
        this.f58891z.removeCallbacksAndMessages(null);
        C16622e.m64612a().m64614B(this.f58888w);
        C16689r1.m64772d(false);
        C16689r1.m64769a();
        C16622e.m64612a().m64635v(null);
        setKeepScreenOn(false);
    }

    /* renamed from: O */
    public final void m63995O() {
        if (this.f58878m != null) {
            this.f58886u = this.f58879n.getDefaultDisplay().getWidth() - getWidth();
            float height = this.f58879n.getDefaultDisplay().getHeight() - getHeight();
            this.f58887v = height;
            float f11 = this.f58882q - this.f58880o;
            float f12 = this.f58883r - this.f58881p;
            WindowManager.LayoutParams layoutParams = this.f58878m;
            layoutParams.gravity = 51;
            if (f11 < 0.0f) {
                f11 = 0.0f;
            }
            if (f12 < 0.0f) {
                f12 = 0.0f;
            }
            float f13 = this.f58886u;
            if (f11 > f13) {
                f11 = f13;
            }
            if (f12 <= height) {
                height = f12;
            }
            layoutParams.x = (int) f11;
            layoutParams.y = (int) height;
            this.f58879n.updateViewLayout(this, layoutParams);
        }
    }

    /* renamed from: P */
    public final void m63996P() {
        if (this.f58876k == null) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132431c("https://zhibo.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135216m(this.f58876k.getStreamName(), this.f58876k.getVdoid()).observe(this, new C16507h());
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f58859A;
    }

    public LiveParams getLiveParams() {
        return this.f58876k;
    }

    public void setParams(WindowManager.LayoutParams layoutParams) {
        this.f58878m = layoutParams;
    }

    /* renamed from: w */
    public final void m63997w() {
        this.f58870e.setVisibility(8);
    }

    /* renamed from: y */
    private void m63985y() {
        C16622e.m64612a().m64635v(this);
        C16622e.m64612a().m64619f(getContext());
        C16622e.m64612a().m64627n(this.f58888w);
    }

    /* renamed from: z */
    private void m63986z() {
        this.f58879n = (WindowManager) getContext().getSystemService("window");
        this.f58866a = LayoutInflater.from(getContext()).inflate(C8207R.layout.view_liveplayer_float, this);
        TextureView textureView = (TextureView) findViewById(C8207R.id.sv_player);
        this.f58867b = textureView;
        textureView.setSurfaceTextureListener(this.f58864F);
        ProgressBar progressBar = (ProgressBar) findViewById(C8207R.id.pb_pull_loading);
        this.f58870e = progressBar;
        progressBar.setVisibility(8);
        this.f58871f = findViewById(C8207R.id.status_panel);
        this.f58872g = (ProgressBar) findViewById(C8207R.id.pb_loading);
        this.f58873h = (TextView) findViewById(C8207R.id.tv_status);
        this.f58874i = (Button) findViewById(C8207R.id.btn_status_operate);
        this.f58871f.setVisibility(8);
        Button button = (Button) findViewById(C8207R.id.close_btn);
        this.f58875j = button;
        button.setOnClickListener(new ViewOnClickListenerC16501b());
    }

    /* renamed from: M */
    public final void m63993M() throws IllegalStateException {
        if (!C16622e.m64612a().m64625l()) {
            return;
        }
        if (C16622e.m64612a().m64623j()) {
            C16622e.m64612a().m64615b().stop();
        }
        C16622e.m64612a().m64637x(false);
    }

    /* renamed from: N */
    public final void m63994N() throws IllegalStateException {
        m63993M();
        m63997w();
        this.f58889x.removeCallbacksAndMessages(null);
        this.f58890y.removeCallbacksAndMessages(null);
        this.f58891z.removeCallbacksAndMessages(null);
        m63996P();
        C16622e.m64612a().m64614B(this.f58888w);
        C16689r1.m64772d(false);
        C16689r1.m64769a();
        C16622e.m64612a().m64635v(null);
        if (C16622e.m64612a().m64626m() && C16622e.m64612a().m64623j()) {
            C16622e.m64612a().m64628o();
        }
        setKeepScreenOn(false);
        C16612c.m64598e(getContext());
        this.f58879n.removeView(this);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        this.f58882q = event.getRawX();
        this.f58883r = event.getRawY();
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    m63995O();
                }
            } else {
                this.f58880o = 0.0f;
                this.f58881p = 0.0f;
                if (Math.abs(this.f58882q - this.f58884s) < 3.0f && Math.abs(this.f58883r - this.f58885t) < 3.0f) {
                    m63992L();
                }
            }
        } else {
            this.f58884s = event.getRawX();
            this.f58885t = event.getRawY();
            this.f58880o = event.getX();
            this.f58881p = event.getY();
        }
        return true;
    }

    public LivePlayerFloatView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f58886u = 0.0f;
        this.f58887v = 0.0f;
        this.f58888w = new C16510k(this, null);
        this.f58889x = new Handler();
        this.f58890y = new Handler();
        this.f58891z = new Handler();
        this.f58860B = 0;
        this.f58861C = new RunnableC16503d();
        this.f58862D = new RunnableC16505f();
        this.f58863E = new ViewOnClickListenerC16506g();
        this.f58864F = new TextureViewSurfaceTextureListenerC16508i();
        this.f58865G = new RunnableC16509j();
        m63984x();
    }

    public LivePlayerFloatView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f58886u = 0.0f;
        this.f58887v = 0.0f;
        this.f58888w = new C16510k(this, null);
        this.f58889x = new Handler();
        this.f58890y = new Handler();
        this.f58891z = new Handler();
        this.f58860B = 0;
        this.f58861C = new RunnableC16503d();
        this.f58862D = new RunnableC16505f();
        this.f58863E = new ViewOnClickListenerC16506g();
        this.f58864F = new TextureViewSurfaceTextureListenerC16508i();
        this.f58865G = new RunnableC16509j();
        m63984x();
    }
}
