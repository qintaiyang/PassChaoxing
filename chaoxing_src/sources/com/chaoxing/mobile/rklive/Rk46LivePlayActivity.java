package com.chaoxing.mobile.rklive;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.activity.C0264s;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.live.C16622e;
import com.chaoxing.mobile.live.InterfaceC16627f;
import com.chaoxing.mobile.rklive.RkDragContainer;
import com.chaoxing.mobile.rklive.RkPlayOperationLayout;
import com.chaoxing.mobile.rklive.RkToastLayout;
import com.chaoxing.mobile.study.home.mainpage.viewmodel.C22350b;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.ksyun.media.player.IMediaPlayer;
import com.ksyun.media.player.KSYMediaPlayer;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import de.C32518b;
import de.C32535s;
import java.io.IOException;
import java.net.URL;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONObject;
import p010a9.C0112b;
import p045b9.C2929l;
import p045b9.InterfaceC2930m;
import p1063wv.C41243d;
import p20.C38875b;
import p20.C38876c;
import p517di.C32600h;
import p603gj.InterfaceC33361a;
import p664iw.C34979o;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class Rk46LivePlayActivity extends RkBaseLiveActivity implements InterfaceC2930m, InterfaceC21719i, RkPlayOperationLayout.InterfaceC21678e, RkToastLayout.InterfaceC21691a {

    /* renamed from: A */
    public int f79735A;

    /* renamed from: G */
    public C38876c f79741G;

    /* renamed from: k */
    public RelativeLayout f79746k;

    /* renamed from: l */
    public RelativeLayout f79747l;

    /* renamed from: m */
    public ProgressBar f79748m;

    /* renamed from: n */
    public RkPlayOperationLayout f79749n;

    /* renamed from: o */
    public RkToastLayout f79750o;

    /* renamed from: p */
    public TextureView f79751p;

    /* renamed from: q */
    public SurfaceTexture f79752q;

    /* renamed from: r */
    public Surface f79753r;

    /* renamed from: s */
    public RelativeLayout f79754s;

    /* renamed from: t */
    public WebView f79755t;

    /* renamed from: u */
    public RkDragContainer f79756u;

    /* renamed from: v */
    public WebView f79757v;

    /* renamed from: w */
    public RkParams f79758w;

    /* renamed from: x */
    public Rk46LiveParams f79759x;

    /* renamed from: y */
    public String f79760y;

    /* renamed from: z */
    public int f79761z;

    /* renamed from: j */
    public int f79745j = 600;

    /* renamed from: B */
    public final InterfaceC16627f f79736B = new C21606k(this, null);

    /* renamed from: C */
    public final C21743q f79737C = new C21743q();

    /* renamed from: D */
    public final Handler f79738D = new Handler();

    /* renamed from: E */
    public final Handler f79739E = new Handler();

    /* renamed from: F */
    public RkWindowStyle f79740F = RkWindowStyle.NORMAL;

    /* renamed from: H */
    public Rect f79742H = new Rect();

    /* renamed from: I */
    public final Runnable f79743I = new RunnableC21603h();

    /* renamed from: J */
    public boolean f79744J = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LivePlayActivity$a */
    public class RunnableC21596a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$show;

        public RunnableC21596a(final boolean val$show) {
            this.val$show = val$show;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.val$show) {
                if (Rk46LivePlayActivity.this.f79755t != null) {
                    WebView webView = Rk46LivePlayActivity.this.f79755t;
                    String str = "javascript:viewShowStatusChange('1')";
                    if (!C0264s.m968a(webView)) {
                        webView.loadUrl(str);
                    } else {
                        NBSWebLoadInstrument.loadUrl((View) webView, str);
                    }
                }
                Rk46LivePlayActivity.this.f79756u.setVisibility(0);
            } else {
                if (Rk46LivePlayActivity.this.f79755t != null) {
                    WebView webView2 = Rk46LivePlayActivity.this.f79755t;
                    String str2 = "javascript:viewShowStatusChange('0')";
                    if (!C0264s.m968a(webView2)) {
                        webView2.loadUrl(str2);
                    } else {
                        NBSWebLoadInstrument.loadUrl((View) webView2, str2);
                    }
                }
                Rk46LivePlayActivity.this.f79756u.setVisibility(8);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LivePlayActivity$b */
    public class C21597b implements Observer<InterfaceC2930m.a> {
        public C21597b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable InterfaceC2930m.a insets) {
            Rk46LivePlayActivity.this.f79742H.set(insets.f2962a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LivePlayActivity$c */
    public class C21598c extends C34979o {
        public C21598c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            if (Rk46LivePlayActivity.this.f79755t != null) {
                WebView webView = Rk46LivePlayActivity.this.f79755t;
                if (!C0264s.m968a(webView)) {
                    webView.loadUrl("javascript:shareWhiteboard()");
                } else {
                    NBSWebLoadInstrument.loadUrl((View) webView, "javascript:shareWhiteboard()");
                }
            }
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            if (!C0112b.m563d() && !C0112b.m561b()) {
                handler.cancel();
            } else {
                handler.proceed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LivePlayActivity$d */
    public class RunnableC21599d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21599d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Rk46LivePlayActivity.this.f79756u.m85614b(Rk46LivePlayActivity.this.f79761z - Rk46LivePlayActivity.this.f79756u.getWidth(), Rk46LivePlayActivity.this.f79745j, 0, ((Rk46LivePlayActivity.this.f79735A - Rk46LivePlayActivity.this.f79742H.top) - Rk46LivePlayActivity.this.f79745j) - Rk46LivePlayActivity.this.f79756u.getHeight());
            Rk46LivePlayActivity.this.f79756u.setVisibility(4);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LivePlayActivity$e */
    public class C21600e extends C34979o {
        public C21600e() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            handler.proceed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LivePlayActivity$f */
    public class TextureViewSurfaceTextureListenerC21601f implements TextureView.SurfaceTextureListener {
        public TextureViewSurfaceTextureListenerC21601f() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int width, int height) {
            Rk46LivePlayActivity.this.f79752q = surfaceTexture;
            if (Rk46LivePlayActivity.this.f79753r == null) {
                Rk46LivePlayActivity.this.f79753r = new Surface(Rk46LivePlayActivity.this.f79752q);
                if (C16622e.m64612a().m64623j()) {
                    C16622e.m64612a().m64615b().setSurface(Rk46LivePlayActivity.this.f79753r);
                }
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            if (C16622e.m64612a().m64623j()) {
                C16622e.m64612a().m64615b().setSurface(null);
            }
            if (Rk46LivePlayActivity.this.f79753r != null) {
                Rk46LivePlayActivity.this.f79753r.release();
                Rk46LivePlayActivity.this.f79753r = null;
            }
            Rk46LivePlayActivity.this.f79752q = null;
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
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LivePlayActivity$g */
    public class C21602g implements RkDragContainer.InterfaceC21634a {
        public C21602g() {
        }

        @Override // com.chaoxing.mobile.rklive.RkDragContainer.InterfaceC21634a
        /* renamed from: a */
        public void mo85480a() throws Resources.NotFoundException {
            Rk46LivePlayActivity.this.m85444R5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LivePlayActivity$h */
    public class RunnableC21603h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21603h() {
        }

        @Override // java.lang.Runnable
        public void run() throws NoSuchAlgorithmException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Rk46LivePlayActivity.this.m85464g6();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LivePlayActivity$i */
    public class C21604i implements Observer<C32518b<String>> {
        public C21604i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) throws IllegalStateException {
            if (stringApiResponse.m132376g()) {
                Rk46LivePlayActivity.this.m85466i6(stringApiResponse.f125855c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LivePlayActivity$j */
    public class RunnableC21605j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$str;

        public RunnableC21605j(final String val$str) {
            this.val$str = val$str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (Rk46LivePlayActivity.this.f79757v != null) {
                WebView webView = Rk46LivePlayActivity.this.f79757v;
                String str = "javascript:onMsgRecive('" + this.val$str + "')";
                if (!C0264s.m968a(webView)) {
                    webView.loadUrl(str);
                } else {
                    NBSWebLoadInstrument.loadUrl((View) webView, str);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LivePlayActivity$k */
    public class C21606k implements InterfaceC16627f {
        public C21606k() {
        }

        public /* synthetic */ C21606k(Rk46LivePlayActivity rk46LivePlayActivity, C21597b c21597b) {
            this();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: o */
        public void mo63951o(int errorCode, int extra) throws IllegalStateException, SecurityException, IllegalArgumentException {
            if (errorCode != -10002 && errorCode != -10004) {
                Rk46LivePlayActivity.this.m85472p6();
                return;
            }
            Rk46LivePlayActivity.this.f79750o.m85972c(Rk46LivePlayActivity.this.getResources().getString(C8207R.string.cc_connect_error) + errorCode).m85973d(C8207R.string.cc_reload);
            Rk46LivePlayActivity.this.f79750o.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        public void onPrepared() throws IllegalStateException {
            Rk46LivePlayActivity.this.f79748m.setVisibility(8);
            if (C16622e.m64612a().m64623j()) {
                C16622e.m64612a().m64613A(C16622e.m64612a().m64615b().getVideoWidth());
                C16622e.m64612a().m64639z(C16622e.m64612a().m64615b().getVideoHeight());
                C6335d.m22919d().mo22905d(C21707e.f80136a, "Video Width : " + C16622e.m64612a().m64618e() + " Height : " + C16622e.m64612a().m64617d());
                C16622e.m64612a().m64615b().setVideoScalingMode(2);
                if (Rk46LivePlayActivity.this.f79744J) {
                    C16622e.m64612a().m64615b().start();
                } else if (C16622e.m64612a().m64625l()) {
                    C16622e.m64612a().m64615b().pause();
                }
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        public void onVideoSizeChanged(IMediaPlayer mp2, int width, int height, int sarNum, int sarDen) {
            if (width <= 0 || height <= 0) {
                return;
            }
            if (width == C16622e.m64612a().m64618e() && height == C16622e.m64612a().m64617d()) {
                return;
            }
            C16622e.m64612a().m64613A(mp2.getVideoWidth());
            C16622e.m64612a().m64639z(mp2.getVideoHeight());
            if (C16622e.m64612a().m64623j()) {
                C16622e.m64612a().m64615b().setVideoScalingMode(2);
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: q */
        public void mo63953q() {
            Rk46LivePlayActivity.this.f79748m.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: r */
        public void mo63954r() {
            Rk46LivePlayActivity.this.f79748m.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: p */
        public void mo63952p() {
            if (C16622e.m64612a().m64625l()) {
                Rk46LivePlayActivity.this.f79748m.setVisibility(0);
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: s */
        public void mo63955s() {
            if (C16622e.m64612a().m64625l()) {
                Rk46LivePlayActivity.this.f79748m.setVisibility(8);
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: n */
        public void mo63950n() {
        }
    }

    @Override // com.chaoxing.mobile.rklive.RkPlayOperationLayout.InterfaceC21678e
    /* renamed from: I2 */
    public boolean mo85438I2(String msg) {
        return false;
    }

    @Override // com.chaoxing.mobile.rklive.RkToastLayout.InterfaceC21691a
    /* renamed from: S2 */
    public void mo85445S2(int operationAction) throws IllegalStateException, Resources.NotFoundException, NoSuchAlgorithmException {
        if (2 == operationAction) {
            this.f79744J = true;
            m85473q6();
        } else if (1 == operationAction) {
            this.f79744J = true;
            m85426o6();
        } else if (3 == operationAction) {
            m85420P5();
        }
        this.f79750o.setVisibility(8);
        this.f79749n.setVisibility(0);
    }

    /* renamed from: L5 */
    private void m85419L5() {
        this.f79741G.m158744r("android.permission.CAMERA").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.rklive.a
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                Rk46LivePlayActivity.m85425n5(this.f80123a, (C38875b) obj);
            }
        });
    }

    /* renamed from: U5 */
    private String m85421U5() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uid", AccountManager.m97946E().m97969F().getUid());
            jSONObject.put("name", AccountManager.m97946E().m97969F().getName());
            jSONObject.put("avatar", AccountManager.m97946E().m97969F().getPic());
            return Base64.encodeToString(jSONObject.toString().getBytes("utf-8"), 0);
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: c6 */
    private void m85423c6() {
        this.f79737C.m86064h(this, getWeakHandler());
        this.f79749n.setOnRkPlayOperationListener(this);
        this.f79750o.setOnRkToastListener(this);
        this.f79751p.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC21601f());
        this.f79756u.setOnDragClickListener(new C21602g());
    }

    private void initView() {
        this.f79746k = (RelativeLayout) findViewById(C8207R.id.rlo_doc);
        this.f79747l = (RelativeLayout) findViewById(C8207R.id.doc_container);
        m85453Y5();
        ProgressBar progressBar = (ProgressBar) findViewById(C8207R.id.pb_loading);
        this.f79748m = progressBar;
        progressBar.setVisibility(8);
        RkPlayOperationLayout rkPlayOperationLayout = (RkPlayOperationLayout) findViewById(C8207R.id.operation_layout);
        this.f79749n = rkPlayOperationLayout;
        rkPlayOperationLayout.setVisibility(0);
        this.f79749n.m85900z(this.f79759x.getTopic()).m85877G(true).m85876F(true);
        RkToastLayout rkToastLayout = (RkToastLayout) findViewById(C8207R.id.toast_layout);
        this.f79750o = rkToastLayout;
        rkToastLayout.setVisibility(8);
        m85451X5();
        m85454Z5();
    }

    /* renamed from: k6 */
    private void m85424k6() throws IllegalStateException {
        if (C26117w.m106867s(this.f79759x.getPull_rtmp()) || !C16622e.m64612a().m64623j()) {
            return;
        }
        C16622e.m64612a().m64631r(this.f79759x.getPull_rtmp());
        C16622e.m64612a().m64615b().prepareAsync();
        C16622e.m64612a().m64637x(true);
    }

    @Override // com.chaoxing.mobile.rklive.InterfaceC21719i
    /* renamed from: H0 */
    public void mo85437H0(boolean show) {
        runOnUiThread(new RunnableC21596a(show));
    }

    @Override // com.chaoxing.mobile.rklive.RkPlayOperationLayout.InterfaceC21678e
    /* renamed from: O */
    public void mo85442O(boolean isPlaying) throws IllegalStateException {
        if (isPlaying) {
            if (C16622e.m64612a().m64615b() != null) {
                C16622e.m64612a().m64615b().start();
            }
        } else if (C16622e.m64612a().m64615b() != null) {
            C16622e.m64612a().m64615b().pause();
        }
    }

    /* renamed from: O5 */
    public final void m85443O5() {
        this.f79739E.removeCallbacksAndMessages(null);
    }

    /* renamed from: R5 */
    public final void m85444R5() throws Resources.NotFoundException {
        if (this.f79747l.getChildAt(0) instanceof WebView) {
            this.f79747l.removeViewAt(0);
            this.f79756u.getBgContainer().removeViewAt(0);
            this.f79747l.addView(this.f79751p);
            this.f79756u.getBgContainer().addView(this.f79757v);
            mo85437H0(true);
            this.f79749n.m85881K(true);
            return;
        }
        this.f79747l.removeViewAt(0);
        this.f79756u.getBgContainer().removeViewAt(0);
        this.f79747l.addView(this.f79757v);
        this.f79756u.getBgContainer().addView(this.f79751p);
        mo85437H0(true);
        this.f79749n.m85881K(true);
    }

    /* renamed from: T5 */
    public final String m85446T5(String url) {
        try {
            return "http://" + new URL(url).getHost() + "/js/share.html";
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: V5 */
    public final String m85447V5(String response) {
        try {
            return ((Rk46LiveStatus) C41243d.m166798a().m107935r(new JSONObject(response).optString("data"), Rk46LiveStatus.class)).getState();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "-1";
        }
    }

    /* renamed from: W5 */
    public final String m85448W5() {
        String viewer_url = this.f79759x.getViewer_url();
        if (C26117w.m106865q(viewer_url)) {
            return "";
        }
        try {
            String query = new URL(viewer_url).getQuery();
            if (C26117w.m106865q(query)) {
                return viewer_url + "?info=" + m85421U5();
            }
            StringBuilder sb2 = new StringBuilder();
            boolean z11 = false;
            for (String str : query.split("&")) {
                if (str.indexOf("info=") == 0) {
                    sb2.append("info=");
                    sb2.append(m85421U5());
                    sb2.append("&");
                    z11 = true;
                } else {
                    sb2.append(str);
                    sb2.append("&");
                }
            }
            if (z11) {
                return viewer_url.split("\\?")[0] + "?" + sb2.substring(0, sb2.length() - 1);
            }
            return viewer_url + "&info=" + m85421U5();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    @Override // com.chaoxing.mobile.rklive.RkPlayOperationLayout.InterfaceC21678e
    /* renamed from: X */
    public void mo85449X() throws Resources.NotFoundException {
        if (this.f79747l.getChildAt(0) instanceof WebView) {
            this.f79747l.removeViewAt(0);
            this.f79756u.getBgContainer().removeViewAt(0);
            this.f79747l.addView(this.f79751p);
            this.f79756u.getBgContainer().addView(this.f79757v);
            mo85437H0(false);
            this.f79749n.m85881K(true);
            return;
        }
        this.f79747l.removeViewAt(0);
        this.f79756u.getBgContainer().removeViewAt(0);
        this.f79747l.addView(this.f79757v);
        this.f79756u.getBgContainer().addView(this.f79751p);
        mo85437H0(true);
        this.f79749n.m85881K(true);
    }

    /* renamed from: X5 */
    public final void m85451X5() {
        this.f79754s = (RelativeLayout) findViewById(C8207R.id.chat_container);
        WebView webView = new WebView(getApplicationContext());
        this.f79755t = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f79755t.getSettings().setSavePassword(false);
        this.f79755t.getSettings().setAllowFileAccessFromFileURLs(false);
        this.f79755t.getSettings().setUserAgentString(C32600h.m132534a(this.f79755t.getSettings().getUserAgentString() + C32600h.m132537d()));
        this.f79755t.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        this.f79755t.getSettings().setDomStorageEnabled(true);
        this.f79755t.getSettings().setUseWideViewPort(true);
        this.f79755t.getSettings().setSavePassword(false);
        this.f79755t.getSettings().setMixedContentMode(0);
        WebView webView2 = this.f79755t;
        C21598c c21598c = new C21598c();
        if (C0264s.m968a(webView2)) {
            NBSWebLoadInstrument.setWebViewClient(webView2, c21598c);
        } else {
            webView2.setWebViewClient(c21598c);
        }
        this.f79755t.addJavascriptInterface(this.f79737C, "bridge");
        WebView webView3 = this.f79755t;
        String str = this.f79760y;
        if (C0264s.m968a(webView3)) {
            NBSWebLoadInstrument.loadUrl((View) webView3, str);
        } else {
            webView3.loadUrl(str);
        }
        this.f79755t.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f79754s.addView(this.f79755t);
    }

    @Override // com.chaoxing.mobile.rklive.InterfaceC21719i
    /* renamed from: Y1 */
    public void mo85452Y1(String str) {
        runOnUiThread(new RunnableC21605j(str));
    }

    /* renamed from: Y5 */
    public final void m85453Y5() {
        this.f79751p = new TextureView(this);
        this.f79747l.addView(this.f79751p, new RelativeLayout.LayoutParams(-1, -1));
        this.f79746k.setLayoutParams(new RelativeLayout.LayoutParams(-1, this.f79745j));
    }

    /* renamed from: Z5 */
    public final void m85454Z5() {
        this.f79756u = (RkDragContainer) findViewById(C8207R.id.video_container);
        m85456b6();
        this.f79756u.getBgContainer().addView(this.f79757v);
        this.f79756u.setVisibility(4);
        this.f79738D.postDelayed(new RunnableC21599d(), 300L);
    }

    @Override // com.chaoxing.mobile.rklive.RkPlayOperationLayout.InterfaceC21678e
    /* renamed from: b0 */
    public void mo85455b0(boolean isVideoVisible) {
        if (this.f79747l.getChildAt(0) instanceof WebView) {
            mo85437H0(true);
            this.f79756u.setVisibility(isVideoVisible ? 0 : 8);
            return;
        }
        this.f79747l.removeViewAt(0);
        this.f79756u.getBgContainer().removeViewAt(0);
        this.f79747l.addView(this.f79757v);
        this.f79756u.getBgContainer().addView(this.f79751p);
        mo85437H0(true);
        this.f79756u.setVisibility(isVideoVisible ? 0 : 8);
    }

    /* renamed from: b6 */
    public final void m85456b6() {
        WebView webView = new WebView(getApplicationContext());
        this.f79757v = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.f79757v.getSettings().setSafeBrowsingEnabled(false);
        }
        this.f79757v.getSettings().setAllowFileAccessFromFileURLs(false);
        this.f79757v.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        this.f79757v.getSettings().setUserAgentString(C32600h.m132534a(this.f79757v.getSettings().getUserAgentString() + C32600h.m132537d()));
        this.f79757v.getSettings().setUseWideViewPort(true);
        this.f79757v.getSettings().setMixedContentMode(0);
        WebView webView2 = this.f79757v;
        C21600e c21600e = new C21600e();
        if (C0264s.m968a(webView2)) {
            NBSWebLoadInstrument.setWebViewClient(webView2, c21600e);
        } else {
            webView2.setWebViewClient(c21600e);
        }
        this.f79757v.addJavascriptInterface(this.f79737C, "bridge");
        WebView webView3 = this.f79757v;
        String strM85446T5 = m85446T5(this.f79760y);
        if (C0264s.m968a(webView3)) {
            NBSWebLoadInstrument.loadUrl((View) webView3, strM85446T5);
        } else {
            webView3.loadUrl(strM85446T5);
        }
    }

    /* renamed from: g6 */
    public final void m85464g6() throws NoSuchAlgorithmException {
        if (this.f79759x == null) {
            return;
        }
        this.f79739E.removeCallbacksAndMessages(null);
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String fid = AccountManager.m97946E().m97969F().getFid();
        String str = new SimpleDateFormat("yyyyMMddHH").format(new Date());
        ((InterfaceC33361a) C32535s.m132431c("https://ke.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135218o(this.f79759x.getCourseId(), this.f79759x.getRoomid(), this.f79759x.getSub_roomid(), puid, fid, str, "v2", C26104j.m106658d("&courseId=" + this.f79759x.getCourseId() + "&fid=" + fid + "&liveId=" + this.f79759x.getSub_roomid() + "&puid=" + puid + "&roomId=" + this.f79759x.getRoomid() + "&time=" + str + "&version=v2" + C22350b.f82408b)).observe(this, new C21604i());
    }

    @Override // com.chaoxing.mobile.rklive.RkPlayOperationLayout.InterfaceC21678e
    /* renamed from: j0 */
    public void mo85467j0() {
        new ViewOnClickListenerC21751s1(this, this.f79758w.getShareParams()).m86081l();
    }

    /* renamed from: m6 */
    public final void m85470m6() {
        WebView webView = this.f79755t;
        if (webView != null) {
            if (C0264s.m968a(webView)) {
                NBSWebLoadInstrument.loadDataWithBaseURL((View) webView, (String) null, "", "text/html", "utf-8", (String) null);
            } else {
                webView.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
            }
            this.f79755t.clearHistory();
            ViewParent parent = this.f79755t.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(this.f79755t);
            }
            this.f79755t.destroy();
            this.f79755t = null;
        }
    }

    /* renamed from: n6 */
    public final void m85471n6() {
        WebView webView = this.f79757v;
        if (webView != null) {
            if (C0264s.m968a(webView)) {
                NBSWebLoadInstrument.loadDataWithBaseURL((View) webView, (String) null, "", "text/html", "utf-8", (String) null);
            } else {
                webView.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
            }
            this.f79757v.clearHistory();
            ViewParent parent = this.f79757v.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(this.f79757v);
            }
            this.f79757v.destroy();
            this.f79757v = null;
        }
    }

    @Override // com.chaoxing.mobile.rklive.RkPlayOperationLayout.InterfaceC21678e
    public void onBack() throws IllegalStateException {
        if (this.f79740F == RkWindowStyle.NORMAL) {
            m85428r6();
            finish();
        } else if (this.f79821f.m85567m()) {
            this.f79821f.m85564j();
        } else {
            this.f79821f.m85563a();
        }
    }

    /* renamed from: s6 */
    public final void m85474s6() throws Resources.NotFoundException {
        this.f79740F = RkWindowStyle.LARGE;
        int i11 = this.f79735A;
        int i12 = this.f79761z;
        if (this.f79747l.getChildAt(0) instanceof WebView) {
            this.f79746k.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            mo85437H0(true);
            this.f79756u.m85614b((int) ((i11 - r2.getWidth()) - C6514d.m23592a(this, 20.0f)), (int) (((i12 - this.f79742H.top) - this.f79756u.getHeight()) - C6514d.m23592a(this, 50.0f)), (int) C6514d.m23592a(this, 20.0f), (int) C6514d.m23592a(this, 50.0f));
            this.f79754s.setVisibility(8);
        } else {
            if (this.f79747l.getChildCount() <= 0 || this.f79756u.getBgContainer().getChildCount() <= 0) {
                return;
            }
            this.f79747l.removeViewAt(0);
            this.f79756u.getBgContainer().removeViewAt(0);
            this.f79747l.addView(this.f79757v);
            this.f79756u.getBgContainer().addView(this.f79751p);
            this.f79746k.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            mo85437H0(true);
            this.f79756u.m85614b((int) ((i11 - r2.getWidth()) - C6514d.m23592a(this, 20.0f)), (int) (((i12 - this.f79742H.top) - this.f79756u.getHeight()) - C6514d.m23592a(this, 50.0f)), (int) C6514d.m23592a(this, 20.0f), (int) C6514d.m23592a(this, 50.0f));
            this.f79754s.setVisibility(8);
        }
        this.f79749n.m85871A(false).m85873C(false).m85875E(false).m85878H(false).m85877G(false).m85876F(true).m85881K(true);
    }

    /* renamed from: t6 */
    public final void m85475t6() throws Resources.NotFoundException {
        this.f79740F = RkWindowStyle.NORMAL;
        int i11 = this.f79761z;
        int i12 = this.f79735A;
        if (!(this.f79747l.getChildAt(0) instanceof WebView)) {
            this.f79746k.setLayoutParams(new RelativeLayout.LayoutParams(-1, this.f79745j));
            mo85437H0(false);
            this.f79754s.setVisibility(0);
            RkDragContainer rkDragContainer = this.f79756u;
            int width = i11 - rkDragContainer.getWidth();
            int i13 = this.f79745j;
            rkDragContainer.m85614b(width, i13, 0, ((i12 - this.f79742H.top) - i13) - this.f79756u.getHeight());
        } else {
            if (this.f79747l.getChildCount() <= 0 || this.f79756u.getBgContainer().getChildCount() <= 0) {
                return;
            }
            this.f79747l.removeViewAt(0);
            this.f79756u.getBgContainer().removeViewAt(0);
            this.f79747l.addView(this.f79751p);
            this.f79756u.getBgContainer().addView(this.f79757v);
            this.f79746k.setLayoutParams(new RelativeLayout.LayoutParams(-1, this.f79745j));
            mo85437H0(false);
            this.f79754s.setVisibility(0);
            RkDragContainer rkDragContainer2 = this.f79756u;
            int width2 = i11 - rkDragContainer2.getWidth();
            int i14 = this.f79745j;
            rkDragContainer2.m85614b(width2, i14, 0, ((i12 - this.f79742H.top) - i14) - this.f79756u.getHeight());
        }
        this.f79749n.m85871A(false).m85873C(false).m85875E(false).m85878H(true).m85877G(true).m85876F(true).m85881K(true);
    }

    @Override // com.chaoxing.mobile.rklive.RkPlayOperationLayout.InterfaceC21678e
    /* renamed from: w */
    public void mo85476w() {
        this.f79821f.m85565k();
    }

    /* renamed from: P5 */
    private void m85420P5() throws IllegalStateException {
        m85428r6();
        finish();
    }

    /* renamed from: a6 */
    private void m85422a6() {
        this.f79758w = (RkParams) getIntent().getParcelableExtra(RkBaseLiveActivity.f79813g);
        this.f79759x = (Rk46LiveParams) getIntent().getParcelableExtra(RkBaseLiveActivity.f79814h);
        this.f79760y = m85448W5();
        this.f79741G = new C38876c(this);
        m85459d6();
    }

    private void init() {
        m85422a6();
        initView();
        m85423c6();
        m85461e6();
        m85419L5();
    }

    /* renamed from: n5 */
    public static /* synthetic */ void m85425n5(Rk46LivePlayActivity rk46LivePlayActivity, C38875b c38875b) {
        rk46LivePlayActivity.getClass();
        if (!c38875b.f141759b) {
            C6518a.m23605j(rk46LivePlayActivity, C8207R.string.public_permission_camera).m23623s();
        }
    }

    /* renamed from: o6 */
    private void m85426o6() throws IllegalStateException {
        if (C16622e.m64612a().m64623j()) {
            C16622e.m64612a().m64615b().reload(C16622e.m64612a().m64615b().getDataSource(), false, KSYMediaPlayer.KSYReloadMode.KSY_RELOAD_MODE_ACCURATE);
        }
    }

    /* renamed from: r6 */
    private void m85428r6() throws IllegalStateException {
        if (!C16622e.m64612a().m64625l()) {
            return;
        }
        if (C16622e.m64612a().m64623j()) {
            C16622e.m64612a().m64615b().stop();
        }
        C16622e.m64612a().m64637x(false);
    }

    private void setSystemUI() {
        mo4116Z1(getWindow().getDecorView());
        mo4115L0().observe(this, new C21597b());
    }

    @Override // com.chaoxing.mobile.rklive.RkToastLayout.InterfaceC21691a
    /* renamed from: K3 */
    public void mo85440K3() throws IllegalStateException {
        m85420P5();
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: L0 */
    public /* synthetic */ LiveData mo4115L0() {
        return C2929l.m4112a(this);
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: Z1 */
    public /* synthetic */ void mo4116Z1(View view) {
        C2929l.m4113b(this, view);
    }

    /* renamed from: d6 */
    public final void m85459d6() {
        this.f79761z = C6515e.m23596a(this).getWidth();
        this.f79735A = C6515e.m23596a(this).getHeight();
        this.f79745j = (int) ((this.f79761z * 9.0f) / 16.0f);
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity
    /* renamed from: e5 */
    public void mo85460e5() throws Resources.NotFoundException {
        super.mo85460e5();
        if (this.f79740F == RkWindowStyle.LARGE) {
            return;
        }
        m85474s6();
    }

    /* renamed from: e6 */
    public final void m85461e6() {
        C16622e.m64612a().m64619f(this);
        C16622e.m64612a().m64627n(this.f79736B);
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity
    /* renamed from: f5 */
    public void mo85462f5(boolean isConnected, boolean isMobileNetwork) throws IllegalStateException, Resources.NotFoundException, NoSuchAlgorithmException {
        super.mo85462f5(isConnected, isMobileNetwork);
        if (!isConnected) {
            this.f79749n.setVisibility(8);
            this.f79750o.m85971b(C8207R.string.cc_no_network).m85973d(C8207R.string.cc_reload);
            this.f79750o.setVisibility(0);
            this.f79744J = false;
            m85468j6();
            return;
        }
        if (isMobileNetwork) {
            this.f79749n.setVisibility(8);
            this.f79750o.m85971b(C8207R.string.cc_is_wifi).m85973d(C8207R.string.cc_go_on);
            this.f79750o.setVisibility(0);
            this.f79744J = false;
            m85468j6();
            return;
        }
        this.f79749n.setVisibility(0);
        this.f79750o.setVisibility(8);
        this.f79744J = true;
        m85473q6();
        m85426o6();
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity
    /* renamed from: g5 */
    public void mo85463g5() throws Resources.NotFoundException {
        super.mo85463g5();
        if (this.f79740F == RkWindowStyle.NORMAL) {
            return;
        }
        m85475t6();
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public int getBaseStatusBarColor() {
        return getResources().getColor(C8207R.color.black);
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity
    /* renamed from: h5 */
    public void mo85465h5() throws Resources.NotFoundException {
        super.mo85465h5();
        if (this.f79740F == RkWindowStyle.LARGE) {
            return;
        }
        m85474s6();
    }

    /* renamed from: i6 */
    public final void m85466i6(String response) throws IllegalStateException {
        if (!C26119y.m106919e0(this)) {
            String strM85447V5 = m85447V5(response);
            if ("0".equals(strM85447V5)) {
                this.f79748m.setVisibility(8);
                this.f79750o.m85971b(C8207R.string.ys_live_not_start).m85973d(C8207R.string.comment_closed);
                m85428r6();
            } else if ("1".equals(strM85447V5)) {
                if (!C16622e.m64612a().m64625l()) {
                    this.f79748m.setVisibility(0);
                    m85424k6();
                    this.f79748m.setVisibility(8);
                }
            } else if ("3".equals(strM85447V5)) {
                this.f79748m.setVisibility(8);
                this.f79750o.m85971b(C8207R.string.ys_live_finish).m85973d(C8207R.string.comment_closed);
                this.f79750o.setVisibility(0);
                this.f79756u.setShadeVisible(true);
                m85428r6();
            }
            if (!"3".equals(strM85447V5)) {
                this.f79739E.removeCallbacksAndMessages(null);
                this.f79739E.postDelayed(this.f79743I, 10000L);
            }
        }
    }

    /* renamed from: j6 */
    public final void m85468j6() throws IllegalStateException, Resources.NotFoundException {
        if (C16622e.m64612a().m64623j() && C16622e.m64612a().m64625l()) {
            C16622e.m64612a().m64615b().pause();
            C16622e.m64612a().m64636w(true);
        }
        this.f79749n.m85879I(false);
        m85443O5();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() throws IllegalStateException {
        onBack();
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        getWindow().addFlags(128);
        setContentView(C8207R.layout.activity_rk_play);
        init();
        setSystemUI();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity, com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m85470m6();
        m85471n6();
        this.f79738D.removeCallbacksAndMessages(null);
        m85443O5();
        C16622e.m64612a().m64614B(this.f79736B);
        C16622e.m64612a().m64638y(true);
        if (C16622e.m64612a().m64626m()) {
            C16622e.m64612a().m64628o();
        }
        getWindow().clearFlags(128);
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() throws IllegalStateException, Resources.NotFoundException {
        super.onPause();
        m85468j6();
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity, android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalStateException, Resources.NotFoundException, NoSuchAlgorithmException {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        m85473q6();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: p6 */
    public final void m85472p6() throws IllegalStateException, SecurityException, IllegalArgumentException {
        try {
            if (C16622e.m64612a().m64623j()) {
                C16622e.m64612a().m64615b().softReset();
                C16622e.m64612a().m64615b().setDataSource(C16622e.m64612a().m64615b().getDataSource());
                C16622e.m64612a().m64615b().prepareAsync();
                if (this.f79753r != null) {
                    C16622e.m64612a().m64615b().setSurface(this.f79753r);
                }
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: q6 */
    public final void m85473q6() throws IllegalStateException, Resources.NotFoundException, NoSuchAlgorithmException {
        if (C16622e.m64612a().m64623j() && C16622e.m64612a().m64625l()) {
            C16622e.m64612a().m64615b().start();
            C16622e.m64612a().m64636w(false);
        }
        this.f79749n.m85879I(true);
        m85464g6();
    }

    @Override // com.chaoxing.mobile.rklive.InterfaceC21719i
    /* renamed from: L2 */
    public void mo85441L2(boolean isPushOk) {
    }

    @Override // com.chaoxing.mobile.rklive.InterfaceC21719i
    /* renamed from: X2 */
    public void mo85450X2(String str) {
    }

    @Override // com.chaoxing.mobile.rklive.RkPlayOperationLayout.InterfaceC21678e
    /* renamed from: c0 */
    public void mo85457c0(boolean isDanmakuOn) {
    }

    @Override // com.chaoxing.mobile.rklive.RkPlayOperationLayout.InterfaceC21678e
    /* renamed from: c4 */
    public void mo85458c4(String msg) {
    }

    @Override // com.chaoxing.mobile.rklive.RkPlayOperationLayout.InterfaceC21678e
    /* renamed from: m0 */
    public void mo85469m0(boolean isVisible) {
    }

    @Override // com.chaoxing.mobile.rklive.InterfaceC21719i
    /* renamed from: w3 */
    public void mo85477w3(String jsonInfo) {
    }

    @Override // com.chaoxing.mobile.rklive.InterfaceC21719i
    /* renamed from: w4 */
    public void mo85478w4(int status) {
    }

    @Override // com.chaoxing.mobile.rklive.InterfaceC21719i
    /* renamed from: I3 */
    public void mo85439I3() {
    }
}
