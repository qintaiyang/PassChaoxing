package com.chaoxing.mobile.live;

import android.content.Context;
import android.content.SharedPreferences;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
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
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.live.C16737x1;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import ie.C33967m;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import p603gj.InterfaceC33361a;
import p629hj.C33646i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveStreamerFloatView extends RelativeLayout implements LifecycleOwner {

    /* renamed from: E */
    public static final String f59183E = "sp_key_camera_status_";

    /* renamed from: F */
    public static final String f59184F = "sp_name_live";

    /* renamed from: G */
    public static final int f59185G = 3856;

    /* renamed from: H */
    public static final int f59186H = 0;

    /* renamed from: I */
    public static final int f59187I = 1;

    /* renamed from: J */
    public static final int f59188J = 0;

    /* renamed from: K */
    public static final int f59189K = 1;

    /* renamed from: A */
    public LifecycleRegistry f59190A;

    /* renamed from: B */
    public final Runnable f59191B;

    /* renamed from: C */
    public final View.OnClickListener f59192C;

    /* renamed from: D */
    public final C16737x1.f f59193D;

    /* renamed from: a */
    public View f59194a;

    /* renamed from: b */
    public GLSurfaceView f59195b;

    /* renamed from: c */
    public ProgressBar f59196c;

    /* renamed from: d */
    public View f59197d;

    /* renamed from: e */
    public ProgressBar f59198e;

    /* renamed from: f */
    public TextView f59199f;

    /* renamed from: g */
    public TextView f59200g;

    /* renamed from: h */
    public LiveParams f59201h;

    /* renamed from: i */
    public String f59202i;

    /* renamed from: j */
    public C16737x1 f59203j;

    /* renamed from: k */
    public SharedPreferences f59204k;

    /* renamed from: l */
    public String f59205l;

    /* renamed from: m */
    public WindowManager.LayoutParams f59206m;

    /* renamed from: n */
    public WindowManager f59207n;

    /* renamed from: o */
    public float f59208o;

    /* renamed from: p */
    public float f59209p;

    /* renamed from: q */
    public float f59210q;

    /* renamed from: r */
    public float f59211r;

    /* renamed from: s */
    public float f59212s;

    /* renamed from: t */
    public float f59213t;

    /* renamed from: u */
    public float f59214u;

    /* renamed from: v */
    public float f59215v;

    /* renamed from: w */
    public boolean f59216w;

    /* renamed from: x */
    public final InterfaceC16642i f59217x;

    /* renamed from: y */
    public final Handler f59218y;

    /* renamed from: z */
    public final Handler f59219z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveStreamerFloatView$a */
    public class C16580a implements Observer<C32518b<String>> {
        public C16580a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) {
            if (stringApiResponse.m132376g()) {
                try {
                    String strOptString = new JSONObject(stringApiResponse.f125855c).optString("livestatus");
                    if (!C26117w.m106865q(strOptString)) {
                        LiveStreamerFloatView liveStreamerFloatView = LiveStreamerFloatView.this;
                        liveStreamerFloatView.m64471u(liveStreamerFloatView.f59201h.getStreamName(), Integer.parseInt(strOptString));
                        return;
                    } else {
                        LiveStreamerFloatView liveStreamerFloatView2 = LiveStreamerFloatView.this;
                        liveStreamerFloatView2.m64471u(liveStreamerFloatView2.f59201h.getStreamName(), 3856);
                        return;
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                    return;
                }
            }
            if (stringApiResponse.m132373d()) {
                LiveStreamerFloatView liveStreamerFloatView3 = LiveStreamerFloatView.this;
                liveStreamerFloatView3.m64471u(liveStreamerFloatView3.f59201h.getStreamName(), 3856);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveStreamerFloatView$b */
    public class RunnableC16581b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16581b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveStreamerFloatView.this.m64450C();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveStreamerFloatView$c */
    public class ViewOnClickListenerC16582c implements View.OnClickListener {
        public ViewOnClickListenerC16582c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (LiveStreamerFloatView.this.f59203j != null) {
                C16637h.m64677b().m64705z(true);
                LiveStreamerFloatView.this.f59203j.m64917e(-1, LiveStreamerFloatView.this.f59193D);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveStreamerFloatView$d */
    public class C16583d implements C16737x1.f {
        public C16583d() {
        }

        @Override // com.chaoxing.mobile.live.C16737x1.f
        /* renamed from: a */
        public void mo64439a() {
            LiveStreamerFloatView.this.f59219z.removeCallbacksAndMessages(null);
            LiveStreamerFloatView.this.f59218y.removeCallbacksAndMessages(null);
            LiveStreamerFloatView.this.m64482I();
            C16689r1.m64772d(false);
            C16689r1.m64769a();
            LiveStreamerFloatView.this.f59207n.removeView(LiveStreamerFloatView.this.f59194a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveStreamerFloatView$e */
    public class RunnableC16584e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16584e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (CommonUtils.isFastClick(1000L)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C16651j3.m64726t(LiveStreamerFloatView.this.getContext(), new Gson().m107913D(LiveStreamerFloatView.this.f59201h), LiveStreamerFloatView.this.f59202i, true, true, false);
            LiveStreamerFloatView.this.f59219z.removeCallbacksAndMessages(null);
            LiveStreamerFloatView.this.f59207n.removeView(LiveStreamerFloatView.this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveStreamerFloatView$f */
    public class C16585f implements InterfaceC16642i {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.live.LiveStreamerFloatView$f$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LiveStreamerFloatView.this.m64479F();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.live.LiveStreamerFloatView$f$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LiveStreamerFloatView.this.m64481H();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C16585f() {
        }

        public /* synthetic */ C16585f(LiveStreamerFloatView liveStreamerFloatView, C16580a c16580a) {
            this();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16642i
        /* renamed from: b */
        public void mo64445b() {
            LiveStreamerFloatView.this.f59196c.setVisibility(8);
            LiveStreamerFloatView.this.m64484s(1, null);
            LiveStreamerFloatView.this.m64479F();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16642i
        /* renamed from: c */
        public void mo64446c(int errorType, String message) {
            LiveStreamerFloatView.this.m64476A();
            if (C26117w.m106865q(message)) {
                message = "[" + errorType + "] 推流失败";
            }
            LiveStreamerFloatView.this.m64484s(0, message);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16642i
        /* renamed from: e */
        public void mo64448e() {
            LiveStreamerFloatView.this.m64476A();
            LiveStreamerFloatView.this.f59219z.postDelayed(new b(), 3000L);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16642i
        /* renamed from: a */
        public void mo64444a() {
            if (!C16637h.m64677b().m64695p() && LiveStreamerFloatView.this.f59216w) {
                LiveStreamerFloatView.this.m64478E();
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16642i
        /* renamed from: d */
        public void mo64447d() {
            if (C16637h.m64677b().m64682c() != null) {
                C16637h.m64677b().m64682c().stopCameraPreview();
            }
            LiveStreamerFloatView.this.f59219z.postDelayed(new a(), 5000L);
        }
    }

    public LiveStreamerFloatView(Context context) {
        super(context);
        this.f59194a = this;
        this.f59214u = 0.0f;
        this.f59215v = 0.0f;
        this.f59217x = new C16585f(this, null);
        this.f59218y = new Handler();
        this.f59219z = new Handler();
        this.f59191B = new RunnableC16581b();
        this.f59192C = new ViewOnClickListenerC16582c();
        this.f59193D = new C16583d();
        m64473w();
    }

    /* renamed from: B */
    private boolean m64449B(LiveParams params) {
        return params != null && C26117w.m106852d(m64470t(params), this.f59205l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C */
    public void m64450C() {
        if (this.f59201h == null) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135217n(this.f59201h.getStreamName(), this.f59201h.getVdoid()).observe(this, new C16580a());
    }

    /* renamed from: K */
    private void m64451K() {
        if (this.f59206m != null) {
            this.f59214u = this.f59207n.getDefaultDisplay().getWidth() - getWidth();
            float height = this.f59207n.getDefaultDisplay().getHeight() - getHeight();
            this.f59215v = height;
            float f11 = this.f59210q - this.f59208o;
            float f12 = this.f59211r - this.f59209p;
            WindowManager.LayoutParams layoutParams = this.f59206m;
            layoutParams.gravity = 51;
            if (f11 < 0.0f) {
                f11 = 0.0f;
            }
            if (f12 < 0.0f) {
                f12 = 0.0f;
            }
            float f13 = this.f59214u;
            if (f11 > f13) {
                f11 = f13;
            }
            if (f12 <= height) {
                height = f12;
            }
            layoutParams.x = (int) f11;
            layoutParams.y = (int) height;
            this.f59207n.updateViewLayout(this, layoutParams);
        }
    }

    private SharedPreferences getSharedPreferences() {
        if (this.f59204k == null) {
            this.f59204k = getContext().getSharedPreferences("sp_name_live", 0);
        }
        return this.f59204k;
    }

    private String getSpKeyCameraStatus() {
        return "sp_key_camera_status_" + this.f59205l;
    }

    /* renamed from: t */
    private String m64470t(LiveParams params) {
        if (params == null) {
            return null;
        }
        return params.getPuid() + "";
    }

    /* renamed from: v */
    private void m64472v() {
        this.f59197d.setVisibility(8);
        this.f59198e.setVisibility(8);
    }

    /* renamed from: x */
    private void m64474x() {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f59190A = lifecycleRegistry;
        lifecycleRegistry.markState(Lifecycle.State.RESUMED);
        this.f59205l = AccountManager.m97946E().m97969F().getPuid();
        this.f59207n = (WindowManager) getContext().getSystemService("window");
    }

    /* renamed from: A */
    public final void m64476A() {
        this.f59196c.setVisibility(0);
        if (C16637h.m64677b().m64682c() != null) {
            C16637h.m64677b().m64682c().stopCameraPreview();
            C16637h.m64677b().m64682c().stopStream();
        }
    }

    /* renamed from: D */
    public void m64477D(LiveParams liveParams, String subTitle) throws LiveException {
        if (liveParams == null) {
            C6518a.m23605j(getContext(), C8207R.string.live_params_empty).m23623s();
        }
        this.f59201h = liveParams;
        this.f59202i = subTitle;
        this.f59203j = new C16737x1(getContext(), this.f59201h);
        m64450C();
    }

    /* renamed from: G */
    public final void m64480G() {
        this.f59219z.postDelayed(new RunnableC16584e(), 400L);
        this.f59218y.removeCallbacksAndMessages(null);
        C16637h.m64677b().m64680C(this.f59217x);
        C16689r1.m64772d(false);
        C16689r1.m64769a();
        setKeepScreenOn(false);
    }

    /* renamed from: J */
    public final void m64483J(boolean visibility, boolean loading, boolean showMessage, String message, boolean showOperate, View.OnClickListener listener) {
        if (!visibility) {
            this.f59197d.setVisibility(8);
            return;
        }
        if (loading) {
            this.f59198e.setVisibility(0);
        } else {
            this.f59198e.setVisibility(8);
        }
        if (showMessage) {
            this.f59199f.setText(message);
            this.f59199f.setVisibility(0);
        } else {
            this.f59199f.setVisibility(8);
        }
        if (showOperate) {
            this.f59200g.setOnClickListener(listener);
            this.f59200g.setVisibility(0);
        } else {
            this.f59200g.setVisibility(8);
        }
        this.f59197d.setVisibility(0);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f59190A;
    }

    /* renamed from: s */
    public final void m64484s(int status, String message) {
        if (status == 0) {
            m64483J(true, false, true, message, true, this.f59192C);
        } else if (status == 1) {
            m64472v();
        }
    }

    public void setParams(WindowManager.LayoutParams layoutParams) {
        this.f59206m = layoutParams;
    }

    private int getCameraStatus() {
        return getSharedPreferences().getInt(getSpKeyCameraStatus(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m64471u(String liveId, int status) {
        LiveParams liveParams;
        LiveStreamerFloatView liveStreamerFloatView;
        if (!C26119y.m106919e0(getContext()) && (liveParams = this.f59201h) != null && C26117w.m106852d(liveId, liveParams.getStreamName())) {
            if (status != 3856) {
                if (m64449B(this.f59201h)) {
                    if (status == 4) {
                        m64476A();
                        liveStreamerFloatView = this;
                        liveStreamerFloatView.m64483J(true, false, true, getResources().getString(C8207R.string.live_finish), true, this.f59192C);
                    } else {
                        liveStreamerFloatView = this;
                        if (!C16637h.m64677b().m64695p() && status != 1) {
                            liveStreamerFloatView.f59216w = true;
                            m64478E();
                        }
                    }
                }
            } else {
                liveStreamerFloatView = this;
            }
            if (status != 4) {
                liveStreamerFloatView.f59218y.removeCallbacksAndMessages(null);
                liveStreamerFloatView.f59218y.postDelayed(liveStreamerFloatView.f59191B, 5000L);
            }
        }
    }

    /* renamed from: w */
    private void m64473w() {
        m64474x();
        m64475z();
        m64485y();
        C16689r1.m64772d(true);
        C16689r1.m64773e(0);
    }

    /* renamed from: z */
    private void m64475z() {
        View.inflate(getContext(), C8207R.layout.view_livestreamer_float, this);
        GLSurfaceView gLSurfaceView = (GLSurfaceView) findViewById(C8207R.id.sv_previewer);
        this.f59195b = gLSurfaceView;
        gLSurfaceView.setZOrderMediaOverlay(true);
        ProgressBar progressBar = (ProgressBar) findViewById(C8207R.id.pb_push_loading);
        this.f59196c = progressBar;
        progressBar.setVisibility(8);
        View viewFindViewById = findViewById(C8207R.id.status_panel);
        this.f59197d = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f59198e = (ProgressBar) findViewById(C8207R.id.pb_loading);
        this.f59199f = (TextView) findViewById(C8207R.id.tv_status);
        this.f59200g = (TextView) findViewById(C8207R.id.btn_status_operate);
    }

    /* renamed from: E */
    public final void m64478E() {
        if (C16637h.m64677b().m64690k()) {
            if (!C16637h.m64677b().m64695p()) {
                m64481H();
                return;
            }
            return;
        }
        m64479F();
    }

    /* renamed from: F */
    public final void m64479F() {
        int cameraStatus = getCameraStatus();
        if (C16637h.m64677b().m64682c() != null) {
            C16637h.m64677b().m64682c().startCameraPreview(cameraStatus);
        }
    }

    /* renamed from: H */
    public final void m64481H() {
        m64479F();
        if (C16637h.m64677b().m64682c() != null) {
            C16637h.m64677b().m64682c().setUrl(this.f59201h.getPushUrl());
            C16637h.m64677b().m64682c().startStream();
            C16637h.m64677b().m64679B(true);
            C16621d3.m64611e(true);
            EventBus.getDefault().post(new C33646i());
        }
    }

    /* renamed from: I */
    public final void m64482I() {
        if (C16637h.m64677b().m64682c() != null) {
            C16637h.m64677b().m64682c().stopCameraPreview();
            C16637h.m64677b().m64682c().stopStream();
            C16637h.m64677b().m64679B(false);
            C16637h.m64677b().m64680C(this.f59217x);
            if (C16637h.m64677b().m64694o()) {
                C16637h.m64677b().m64698s();
            }
        }
        C16621d3.m64611e(false);
        setKeepScreenOn(false);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        this.f59210q = event.getRawX();
        this.f59211r = event.getRawY();
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    m64451K();
                }
            } else {
                this.f59208o = 0.0f;
                this.f59209p = 0.0f;
                if (Math.abs(this.f59210q - this.f59212s) < 3.0f && Math.abs(this.f59211r - this.f59213t) < 3.0f) {
                    m64480G();
                }
            }
        } else {
            this.f59212s = event.getRawX();
            this.f59213t = event.getRawY();
            this.f59208o = event.getX();
            this.f59209p = event.getY();
        }
        return true;
    }

    /* renamed from: y */
    public final void m64485y() {
        C16637h.m64677b().m64687h(getContext(), C33967m.m137204k(getContext(), C16669n1.f59436b, C16669n1.f59437c + AccountManager.m97946E().m97969F().getPuid(), 2));
        C16637h.m64677b().m64682c().setDisplayPreview(this.f59195b);
        C16637h.m64677b().m64697r(this.f59217x);
    }

    public LiveStreamerFloatView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f59194a = this;
        this.f59214u = 0.0f;
        this.f59215v = 0.0f;
        this.f59217x = new C16585f(this, null);
        this.f59218y = new Handler();
        this.f59219z = new Handler();
        this.f59191B = new RunnableC16581b();
        this.f59192C = new ViewOnClickListenerC16582c();
        this.f59193D = new C16583d();
        m64473w();
    }

    public LiveStreamerFloatView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f59194a = this;
        this.f59214u = 0.0f;
        this.f59215v = 0.0f;
        this.f59217x = new C16585f(this, null);
        this.f59218y = new Handler();
        this.f59219z = new Handler();
        this.f59191B = new RunnableC16581b();
        this.f59192C = new ViewOnClickListenerC16582c();
        this.f59193D = new C16583d();
        m64473w();
    }
}
