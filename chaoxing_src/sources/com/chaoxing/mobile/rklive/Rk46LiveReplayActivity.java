package com.chaoxing.mobile.rklive;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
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
import com.chaoxing.mobile.live.C16632g;
import com.chaoxing.mobile.live.C16669n1;
import com.chaoxing.mobile.live.InterfaceC16627f;
import com.chaoxing.mobile.rklive.RkDragContainer;
import com.chaoxing.mobile.rklive.RkReplayOperationLayout;
import com.chaoxing.mobile.rklive.RkToastLayout;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.ksyun.media.player.IMediaPlayer;
import com.ksyun.media.player.KSYMediaPlayer;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import p010a9.C0112b;
import p045b9.C2929l;
import p045b9.InterfaceC2930m;
import p20.C38875b;
import p20.C38876c;
import p517di.C32600h;
import p664iw.C34979o;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class Rk46LiveReplayActivity extends RkBaseLiveActivity implements InterfaceC2930m, InterfaceC21719i, RkReplayOperationLayout.InterfaceC21683d, RkToastLayout.InterfaceC21691a {

    /* renamed from: R */
    public static final String f79769R = "is_local";

    /* renamed from: S */
    public static final String f79770S = "local_params";

    /* renamed from: T */
    public static final String f79771T = "rk_46_replay";

    /* renamed from: U */
    public static final String f79772U = "rk_sp_key_";

    /* renamed from: A */
    public int f79773A;

    /* renamed from: B */
    public final InterfaceC16627f f79774B;

    /* renamed from: G */
    public boolean f79779G;

    /* renamed from: H */
    public String f79780H;

    /* renamed from: I */
    public String f79781I;

    /* renamed from: J */
    public String f79782J;

    /* renamed from: K */
    public SharedPreferences f79783K;

    /* renamed from: L */
    public long f79784L;

    /* renamed from: M */
    public C38876c f79785M;

    /* renamed from: O */
    public long f79787O;

    /* renamed from: P */
    public final RunnableC21615i f79788P;

    /* renamed from: k */
    public RelativeLayout f79791k;

    /* renamed from: l */
    public RelativeLayout f79792l;

    /* renamed from: m */
    public ProgressBar f79793m;

    /* renamed from: n */
    public RkReplayOperationLayout f79794n;

    /* renamed from: o */
    public RkToastLayout f79795o;

    /* renamed from: p */
    public TextureView f79796p;

    /* renamed from: q */
    public Surface f79797q;

    /* renamed from: r */
    public RelativeLayout f79798r;

    /* renamed from: s */
    public WebView f79799s;

    /* renamed from: t */
    public RkDragContainer f79800t;

    /* renamed from: u */
    public WebView f79801u;

    /* renamed from: v */
    public RkParams f79802v;

    /* renamed from: w */
    public Rk46LiveParams f79803w;

    /* renamed from: x */
    public Rk46LocalParams f79804x;

    /* renamed from: y */
    public String f79805y;

    /* renamed from: z */
    public int f79806z;

    /* renamed from: j */
    public int f79790j = 600;

    /* renamed from: C */
    public final C21743q f79775C = new C21743q();

    /* renamed from: D */
    public final Handler f79776D = new Handler();

    /* renamed from: E */
    public final Handler f79777E = new Handler();

    /* renamed from: F */
    public RkWindowStyle f79778F = RkWindowStyle.NORMAL;

    /* renamed from: N */
    public Rect f79786N = new Rect();

    /* renamed from: Q */
    public boolean f79789Q = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LiveReplayActivity$a */
    public class C21607a implements Observer<InterfaceC2930m.a> {
        public C21607a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable InterfaceC2930m.a insets) {
            Rk46LiveReplayActivity.this.f79786N.set(insets.f2962a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LiveReplayActivity$b */
    public class C21608b extends C34979o {
        public C21608b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            if (Rk46LiveReplayActivity.this.f79799s != null) {
                WebView webView = Rk46LiveReplayActivity.this.f79799s;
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
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LiveReplayActivity$c */
    public class RunnableC21609c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21609c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Rk46LiveReplayActivity.this.f79800t.m85614b(Rk46LiveReplayActivity.this.f79806z - Rk46LiveReplayActivity.this.f79800t.getWidth(), Rk46LiveReplayActivity.this.f79790j, 0, ((Rk46LiveReplayActivity.this.f79773A - Rk46LiveReplayActivity.this.f79786N.top) - Rk46LiveReplayActivity.this.f79790j) - Rk46LiveReplayActivity.this.f79800t.getHeight());
            Rk46LiveReplayActivity.this.f79800t.setVisibility(4);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LiveReplayActivity$d */
    public class C21610d extends C34979o {
        public C21610d() {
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
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LiveReplayActivity$e */
    public class TextureViewSurfaceTextureListenerC21611e implements TextureView.SurfaceTextureListener {
        public TextureViewSurfaceTextureListenerC21611e() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int width, int height) {
            if (Rk46LiveReplayActivity.this.f79797q == null) {
                Rk46LiveReplayActivity.this.f79797q = new Surface(surfaceTexture);
                if (C16632g.m64641a().m64656k()) {
                    C16632g.m64641a().m64647b().setSurface(Rk46LiveReplayActivity.this.f79797q);
                    C16632g.m64641a().m64647b().setVideoScalingMode(2);
                }
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            if (C16632g.m64641a().m64656k()) {
                C16632g.m64641a().m64647b().setSurface(null);
            }
            if (Rk46LiveReplayActivity.this.f79797q != null) {
                Rk46LiveReplayActivity.this.f79797q.release();
                Rk46LiveReplayActivity.this.f79797q = null;
                return true;
            }
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
            if (C16632g.m64641a().m64656k() && C16632g.m64641a().m64647b().isPlaying()) {
                C16632g.m64641a().m64647b().setVideoScalingMode(2);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LiveReplayActivity$f */
    public class C21612f implements RkDragContainer.InterfaceC21634a {
        public C21612f() {
        }

        @Override // com.chaoxing.mobile.rklive.RkDragContainer.InterfaceC21634a
        /* renamed from: a */
        public void mo85480a() {
            Rk46LiveReplayActivity.this.m85491L5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LiveReplayActivity$g */
    public class RunnableC21613g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$str;

        public RunnableC21613g(final String val$str) {
            this.val$str = val$str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (Rk46LiveReplayActivity.this.f79801u != null) {
                WebView webView = Rk46LiveReplayActivity.this.f79801u;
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LiveReplayActivity$h */
    public class RunnableC21614h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$show;

        public RunnableC21614h(final boolean val$show) {
            this.val$show = val$show;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.val$show) {
                if (Rk46LiveReplayActivity.this.f79799s != null) {
                    WebView webView = Rk46LiveReplayActivity.this.f79799s;
                    String str = "javascript:viewShowStatusChange('1')";
                    if (!C0264s.m968a(webView)) {
                        webView.loadUrl(str);
                    } else {
                        NBSWebLoadInstrument.loadUrl((View) webView, str);
                    }
                }
                Rk46LiveReplayActivity.this.f79800t.setVisibility(0);
            } else {
                if (Rk46LiveReplayActivity.this.f79799s != null) {
                    WebView webView2 = Rk46LiveReplayActivity.this.f79799s;
                    String str2 = "javascript:viewShowStatusChange('0')";
                    if (!C0264s.m968a(webView2)) {
                        webView2.loadUrl(str2);
                    } else {
                        NBSWebLoadInstrument.loadUrl((View) webView2, str2);
                    }
                }
                Rk46LiveReplayActivity.this.f79800t.setVisibility(8);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LiveReplayActivity$i */
    public class RunnableC21615i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC21615i() {
        }

        public /* synthetic */ RunnableC21615i(Rk46LiveReplayActivity rk46LiveReplayActivity, C21607a c21607a) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalStateException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Rk46LiveReplayActivity.this.m85534n6();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.Rk46LiveReplayActivity$j */
    public class C21616j implements InterfaceC16627f {
        public C21616j() {
        }

        public /* synthetic */ C21616j(Rk46LiveReplayActivity rk46LiveReplayActivity, C21607a c21607a) {
            this();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: o */
        public void mo63951o(int errorCode, int extra) throws IllegalStateException, SecurityException, IllegalArgumentException {
            if (errorCode != -10002 && errorCode != -10004) {
                Rk46LiveReplayActivity.this.m85506m6();
                return;
            }
            Rk46LiveReplayActivity.this.f79795o.m85972c(Rk46LiveReplayActivity.this.getResources().getString(C8207R.string.cc_connect_error) + "(" + errorCode + ")").m85973d(C8207R.string.cc_reload);
            Rk46LiveReplayActivity.this.f79795o.setVisibility(0);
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
            if (C16632g.m64641a().m64656k()) {
                C16632g.m64641a().m64647b().setVideoScalingMode(2);
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: p */
        public void mo63952p() throws IllegalStateException {
            Rk46LiveReplayActivity.this.f79793m.setVisibility(0);
            if (C16632g.m64641a().m64656k()) {
                C16632g.m64641a().m64647b().reload(C16632g.m64641a().m64647b().getDataSource(), false, KSYMediaPlayer.KSYReloadMode.KSY_RELOAD_MODE_ACCURATE);
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: q */
        public void mo63953q() {
            Rk46LiveReplayActivity.this.f79793m.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: r */
        public void mo63954r() {
            Rk46LiveReplayActivity.this.f79793m.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: s */
        public void mo63955s() {
            Rk46LiveReplayActivity.this.f79793m.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        public void onPrepared() throws IllegalStateException {
            C16632g.m64641a().m64670y(true);
            if (C16632g.m64641a().m64656k()) {
                C16632g.m64641a().m64645D(C16632g.m64641a().m64647b().getVideoWidth());
                C16632g.m64641a().m64644C(C16632g.m64641a().m64647b().getVideoHeight());
                C16632g.m64641a().m64647b().setVideoScalingMode(2);
                if (Rk46LiveReplayActivity.this.f79784L > 0) {
                    C16632g.m64641a().m64647b().seekTo(Rk46LiveReplayActivity.this.f79784L);
                }
                if (Rk46LiveReplayActivity.this.f79789Q) {
                    C16632g.m64641a().m64647b().start();
                } else if (C16632g.m64641a().m64657l()) {
                    C16632g.m64641a().m64647b().pause();
                }
            }
            Rk46LiveReplayActivity.this.f79793m.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: n */
        public void mo63950n() {
        }
    }

    @Override // com.chaoxing.mobile.rklive.RkToastLayout.InterfaceC21691a
    /* renamed from: S2 */
    public void mo85445S2(int operationAction) throws IllegalStateException {
        if (2 == operationAction) {
            this.f79789Q = true;
            m85535o6();
        } else if (1 == operationAction) {
            this.f79789Q = true;
            m85505k6();
        }
        this.f79795o.setVisibility(8);
        this.f79794n.setVisibility(0);
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: V */
    public boolean mo85524V() {
        return true;
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: p3 */
    public boolean mo85536p3() {
        return true;
    }

    /* renamed from: K5 */
    private void m85490K5() {
        if (!this.f79779G) {
            this.f79785M.m158744r("android.permission.CAMERA").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.rklive.c
                @Override // r40.InterfaceC39432g
                public final void accept(Object obj) throws Throwable {
                    Rk46LiveReplayActivity.m85507n5(this.f80129a, (C38875b) obj);
                }
            });
        } else {
            final ArrayList arrayList = new ArrayList(3);
            this.f79785M.m158744r("android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.rklive.b
                @Override // r40.InterfaceC39432g
                public final void accept(Object obj) throws Throwable {
                    Rk46LiveReplayActivity.m85508q5(this.f80125a, arrayList, (C38875b) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L5 */
    public void m85491L5() {
        if (this.f79792l.getChildAt(0) instanceof WebView) {
            this.f79792l.removeViewAt(0);
            this.f79800t.getBgContainer().removeViewAt(0);
            this.f79792l.addView(this.f79796p);
            this.f79800t.getBgContainer().addView(this.f79801u);
            mo85437H0(true);
            this.f79794n.m85924J(true);
            return;
        }
        this.f79792l.removeViewAt(0);
        this.f79800t.getBgContainer().removeViewAt(0);
        this.f79792l.addView(this.f79801u);
        this.f79800t.getBgContainer().addView(this.f79796p);
        mo85437H0(true);
        this.f79794n.m85924J(true);
    }

    /* renamed from: O5 */
    private String m85492O5(String url) {
        try {
            return "http://" + new URL(url).getHost() + "/js/share.html";
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: P5 */
    private String m85493P5() {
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

    /* renamed from: V5 */
    private String m85494V5() {
        String playback_url = this.f79803w.getPlayback_url();
        if (C26117w.m106865q(playback_url)) {
            return "";
        }
        try {
            String query = new URL(playback_url).getQuery();
            if (C26117w.m106865q(query)) {
                return playback_url + "?info=" + m85493P5();
            }
            StringBuilder sb2 = new StringBuilder();
            boolean z11 = false;
            for (String str : query.split("&")) {
                if (str.indexOf("info=") == 0) {
                    sb2.append("info=");
                    sb2.append(m85493P5());
                    sb2.append("&");
                    z11 = true;
                } else {
                    sb2.append(str);
                    sb2.append("&");
                }
            }
            if (z11) {
                return playback_url.split("\\?")[0] + "?" + sb2.substring(0, sb2.length() - 1);
            }
            return playback_url + "&info=" + m85493P5();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: W5 */
    private void m85495W5() {
        this.f79798r = (RelativeLayout) findViewById(C8207R.id.chat_container);
        WebView webView = new WebView(getApplicationContext());
        this.f79799s = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f79799s.getSettings().setSavePassword(false);
        this.f79799s.getSettings().setAllowFileAccessFromFileURLs(false);
        this.f79799s.getSettings().setUserAgentString(C32600h.m132534a(this.f79799s.getSettings().getUserAgentString() + C32600h.m132537d()));
        this.f79799s.getSettings().setDomStorageEnabled(true);
        this.f79799s.getSettings().setUseWideViewPort(true);
        this.f79799s.getSettings().setMixedContentMode(0);
        this.f79799s.getSettings().setSavePassword(false);
        WebView webView2 = this.f79799s;
        C21608b c21608b = new C21608b();
        if (C0264s.m968a(webView2)) {
            NBSWebLoadInstrument.setWebViewClient(webView2, c21608b);
        } else {
            webView2.setWebViewClient(c21608b);
        }
        this.f79799s.addJavascriptInterface(this.f79775C, "bridge");
        WebView webView3 = this.f79799s;
        if (webView3 != null) {
            String str = this.f79805y;
            if (C0264s.m968a(webView3)) {
                NBSWebLoadInstrument.loadUrl((View) webView3, str);
            } else {
                webView3.loadUrl(str);
            }
        }
        this.f79799s.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f79798r.addView(this.f79799s);
    }

    /* renamed from: X5 */
    private void m85496X5() {
        this.f79796p = new TextureView(this);
        this.f79792l.addView(this.f79796p, new RelativeLayout.LayoutParams(-1, -1));
        this.f79791k.setLayoutParams(new RelativeLayout.LayoutParams(-1, this.f79790j));
    }

    /* renamed from: Y5 */
    private void m85497Y5() {
        this.f79800t = (RkDragContainer) findViewById(C8207R.id.video_container);
        m85499a6();
        this.f79800t.getBgContainer().addView(this.f79801u);
        this.f79800t.setVisibility(4);
        this.f79777E.postDelayed(new RunnableC21609c(), 300L);
    }

    /* renamed from: Z5 */
    private void m85498Z5() {
        this.f79785M = new C38876c(this);
        boolean booleanExtra = getIntent().getBooleanExtra(f79769R, false);
        this.f79779G = booleanExtra;
        if (booleanExtra) {
            this.f79804x = (Rk46LocalParams) getIntent().getParcelableExtra(f79770S);
            this.f79805y = "file://" + this.f79804x.getFilePath() + "/index.html";
            this.f79780H = this.f79804x.getCourseName();
            this.f79781I = this.f79804x.getCourseId();
            this.f79782J = this.f79804x.getChapterId();
        } else {
            this.f79802v = (RkParams) getIntent().getParcelableExtra(RkBaseLiveActivity.f79813g);
            this.f79803w = (Rk46LiveParams) getIntent().getParcelableExtra(RkBaseLiveActivity.f79814h);
            this.f79781I = this.f79802v.getCourseId();
            this.f79782J = this.f79802v.getChapterId();
            this.f79805y = m85494V5();
            this.f79780H = this.f79803w.getTopic();
        }
        this.f79784L = m85522T5().getLong(m85523U5(), 0L);
        m85501c6();
    }

    /* renamed from: a6 */
    private void m85499a6() {
        WebView webView = new WebView(getApplicationContext());
        this.f79801u = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f79801u.getSettings().setSavePassword(false);
        this.f79801u.getSettings().setAllowFileAccessFromFileURLs(false);
        this.f79801u.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        this.f79801u.getSettings().setUserAgentString(C32600h.m132534a(this.f79801u.getSettings().getUserAgentString() + C32600h.m132537d()));
        this.f79801u.getSettings().setUseWideViewPort(true);
        this.f79801u.getSettings().setMixedContentMode(0);
        WebView webView2 = this.f79801u;
        C21610d c21610d = new C21610d();
        if (C0264s.m968a(webView2)) {
            NBSWebLoadInstrument.setWebViewClient(webView2, c21610d);
        } else {
            webView2.setWebViewClient(c21610d);
        }
        this.f79801u.addJavascriptInterface(this.f79775C, "bridge");
        if (!this.f79779G) {
            WebView webView3 = this.f79801u;
            if (webView3 != null) {
                String strM85492O5 = m85492O5(this.f79805y);
                if (C0264s.m968a(webView3)) {
                    NBSWebLoadInstrument.loadUrl((View) webView3, strM85492O5);
                    return;
                } else {
                    webView3.loadUrl(strM85492O5);
                    return;
                }
            }
            return;
        }
        WebView webView4 = this.f79801u;
        if (webView4 != null) {
            String str = "file://" + this.f79804x.getFilePath() + "/share.html";
            if (C0264s.m968a(webView4)) {
                NBSWebLoadInstrument.loadUrl((View) webView4, str);
            } else {
                webView4.loadUrl(str);
            }
        }
    }

    /* renamed from: b6 */
    private void m85500b6() {
        this.f79775C.m86064h(this, getWeakHandler());
        this.f79794n.setOnRkReplayOperationListener(this);
        this.f79795o.setOnRkToastListener(this);
        this.f79796p.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC21611e());
        this.f79800t.setOnDragClickListener(new C21612f());
    }

    /* renamed from: i6 */
    private void m85503i6() {
        WebView webView = this.f79799s;
        if (webView != null) {
            if (C0264s.m968a(webView)) {
                NBSWebLoadInstrument.loadDataWithBaseURL((View) webView, (String) null, "", "text/html", "utf-8", (String) null);
            } else {
                webView.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
            }
            this.f79799s.clearHistory();
            ViewParent parent = this.f79799s.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(this.f79799s);
            }
            this.f79799s.destroy();
            this.f79799s = null;
        }
    }

    private void initView() {
        this.f79791k = (RelativeLayout) findViewById(C8207R.id.rlo_doc);
        this.f79792l = (RelativeLayout) findViewById(C8207R.id.doc_container);
        m85496X5();
        this.f79793m = (ProgressBar) findViewById(C8207R.id.pb_loading);
        RkReplayOperationLayout rkReplayOperationLayout = (RkReplayOperationLayout) findViewById(C8207R.id.operation_layout);
        this.f79794n = rkReplayOperationLayout;
        rkReplayOperationLayout.setVisibility(0);
        this.f79794n.m85939x(this.f79780H).m85918D(true).m85919E(true);
        RkToastLayout rkToastLayout = (RkToastLayout) findViewById(C8207R.id.toast_layout);
        this.f79795o = rkToastLayout;
        rkToastLayout.setVisibility(8);
        m85495W5();
        m85497Y5();
    }

    /* renamed from: j6 */
    private void m85504j6() {
        WebView webView = this.f79801u;
        if (webView != null) {
            if (C0264s.m968a(webView)) {
                NBSWebLoadInstrument.loadDataWithBaseURL((View) webView, (String) null, "", "text/html", "utf-8", (String) null);
            } else {
                webView.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
            }
            this.f79801u.clearHistory();
            ViewParent parent = this.f79801u.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(this.f79801u);
            }
            this.f79801u.destroy();
            this.f79801u = null;
        }
    }

    /* renamed from: r6 */
    private void m85509r6() {
        this.f79778F = RkWindowStyle.LARGE;
        int i11 = this.f79773A;
        int i12 = this.f79806z;
        if (this.f79792l.getChildAt(0) instanceof WebView) {
            this.f79791k.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            mo85437H0(true);
            this.f79800t.m85614b((int) ((i11 - r2.getWidth()) - C6514d.m23592a(this, 20.0f)), (int) (((i12 - this.f79786N.top) - this.f79800t.getHeight()) - C6514d.m23592a(this, 50.0f)), (int) C6514d.m23592a(this, 20.0f), (int) C6514d.m23592a(this, 50.0f));
            this.f79798r.setVisibility(8);
        } else {
            if (this.f79792l.getChildCount() <= 0 || this.f79800t.getBgContainer().getChildCount() <= 0) {
                return;
            }
            this.f79792l.removeViewAt(0);
            this.f79800t.getBgContainer().removeViewAt(0);
            this.f79792l.addView(this.f79801u);
            this.f79800t.getBgContainer().addView(this.f79796p);
            this.f79791k.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            mo85437H0(true);
            this.f79800t.m85614b((int) ((i11 - r2.getWidth()) - C6514d.m23592a(this, 20.0f)), (int) (((i12 - this.f79786N.top) - this.f79800t.getHeight()) - C6514d.m23592a(this, 50.0f)), (int) C6514d.m23592a(this, 20.0f), (int) C6514d.m23592a(this, 50.0f));
            this.f79798r.setVisibility(8);
        }
        this.f79794n.m85917C(false).m85921G(false).m85919E(false).m85918D(true).m85924J(true);
    }

    /* renamed from: s6 */
    private void m85511s6() {
        this.f79778F = RkWindowStyle.NORMAL;
        int i11 = this.f79806z;
        int i12 = this.f79773A;
        if (!(this.f79792l.getChildAt(0) instanceof WebView)) {
            this.f79791k.setLayoutParams(new RelativeLayout.LayoutParams(-1, this.f79790j));
            mo85437H0(false);
            this.f79798r.setVisibility(0);
            RkDragContainer rkDragContainer = this.f79800t;
            int width = i11 - rkDragContainer.getWidth();
            int i13 = this.f79790j;
            rkDragContainer.m85614b(width, i13, 0, ((i12 - this.f79786N.top) - i13) - this.f79800t.getHeight());
        } else {
            if (this.f79792l.getChildCount() <= 0 || this.f79800t.getBgContainer().getChildCount() <= 0) {
                return;
            }
            this.f79792l.removeViewAt(0);
            this.f79800t.getBgContainer().removeViewAt(0);
            this.f79792l.addView(this.f79796p);
            this.f79800t.getBgContainer().addView(this.f79801u);
            this.f79791k.setLayoutParams(new RelativeLayout.LayoutParams(-1, this.f79790j));
            mo85437H0(false);
            this.f79798r.setVisibility(0);
            RkDragContainer rkDragContainer2 = this.f79800t;
            int width2 = i11 - rkDragContainer2.getWidth();
            int i14 = this.f79790j;
            rkDragContainer2.m85614b(width2, i14, 0, ((i12 - this.f79786N.top) - i14) - this.f79800t.getHeight());
        }
        this.f79794n.m85917C(false).m85921G(true).m85919E(true).m85918D(true).m85924J(true);
    }

    @Override // com.chaoxing.mobile.rklive.InterfaceC21719i
    /* renamed from: H0 */
    public void mo85437H0(boolean show) {
        runOnUiThread(new RunnableC21614h(show));
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: O */
    public void mo85519O(boolean isPlaying) throws IllegalStateException {
        if (isPlaying) {
            m85535o6();
        } else {
            m85528e6();
        }
    }

    /* renamed from: T5 */
    public final SharedPreferences m85522T5() {
        if (this.f79783K == null) {
            this.f79783K = getSharedPreferences(f79771T, 0);
        }
        return this.f79783K;
    }

    /* renamed from: U5 */
    public final String m85523U5() {
        return f79772U + AccountManager.m97946E().m97969F().getPuid() + "_" + this.f79781I + "_" + this.f79782J;
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: X */
    public void mo85525X() {
        if (this.f79792l.getChildAt(0) instanceof WebView) {
            this.f79792l.removeViewAt(0);
            this.f79800t.getBgContainer().removeViewAt(0);
            this.f79792l.addView(this.f79796p);
            this.f79800t.getBgContainer().addView(this.f79801u);
            mo85437H0(false);
            this.f79794n.m85924J(true);
            return;
        }
        this.f79792l.removeViewAt(0);
        this.f79800t.getBgContainer().removeViewAt(0);
        this.f79792l.addView(this.f79801u);
        this.f79800t.getBgContainer().addView(this.f79796p);
        mo85437H0(true);
        this.f79794n.m85924J(true);
    }

    @Override // com.chaoxing.mobile.rklive.InterfaceC21719i
    /* renamed from: Y1 */
    public void mo85452Y1(String str) {
        runOnUiThread(new RunnableC21613g(str));
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: b0 */
    public void mo85526b0(boolean isVideoVisible) {
        if (this.f79792l.getChildAt(0) instanceof WebView) {
            mo85437H0(true);
            this.f79800t.setVisibility(isVideoVisible ? 0 : 8);
            return;
        }
        this.f79792l.removeViewAt(0);
        this.f79800t.getBgContainer().removeViewAt(0);
        this.f79792l.addView(this.f79801u);
        this.f79800t.getBgContainer().addView(this.f79796p);
        mo85437H0(true);
        this.f79800t.setVisibility(isVideoVisible ? 0 : 8);
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: j0 */
    public void mo85531j0() {
        RkParams rkParams = this.f79802v;
        if (rkParams != null) {
            new ViewOnClickListenerC21751s1(this, rkParams.getShareParams()).m86081l();
        }
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: k0 */
    public void mo85532k0(float deltaX) throws IllegalStateException {
        long j11 = (long) (this.f79787O + (deltaX * 60.0f));
        this.f79787O = j11;
        if (j11 < 0) {
            this.f79787O = 0L;
        }
        if (C16632g.m64641a().m64656k()) {
            if (this.f79787O > C16632g.m64641a().m64647b().getDuration()) {
                this.f79787O = C16632g.m64641a().m64647b().getDuration();
            }
            String strM86083a = C21754t1.m86083a(this.f79787O);
            String strM86083a2 = C21754t1.m86083a(C16632g.m64641a().m64647b().getDuration());
            C16632g.m64641a().m64647b().seekTo(this.f79787O);
            this.f79794n.m85915A(strM86083a + "/" + strM86083a2).m85940y(this.f79787O).m85941z(C16632g.m64641a().m64647b().getDuration());
        }
    }

    /* renamed from: n6 */
    public final void m85534n6() throws IllegalStateException {
        this.f79776D.removeCallbacks(this.f79788P);
        if (C16632g.m64641a().m64657l() && C16632g.m64641a().m64656k() && C16632g.m64641a().m64647b().getDuration() > 0 && C16632g.m64641a().m64647b().getDuration() - C16632g.m64641a().m64647b().getCurrentPosition() < 500) {
            m85528e6();
            return;
        }
        if (C16632g.m64641a().m64656k()) {
            long currentPosition = C16632g.m64641a().m64647b().getCurrentPosition();
            long duration = C16632g.m64641a().m64647b().getDuration();
            if (currentPosition > 0 && duration > 0) {
                this.f79787O = currentPosition;
                this.f79784L = currentPosition;
                this.f79794n.m85940y(currentPosition).m85941z(duration);
                WebView webView = this.f79799s;
                if (webView != null) {
                    String str = "javascript:onPlaybackTurnseqCallback('" + (currentPosition / 1000) + "', '" + (duration / 1000) + "')";
                    if (C0264s.m968a(webView)) {
                        NBSWebLoadInstrument.loadUrl((View) webView, str);
                    } else {
                        webView.loadUrl(str);
                    }
                }
            }
        }
        this.f79776D.postDelayed(this.f79788P, 1000L);
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    public void onBack() throws IllegalStateException {
        if (this.f79778F == RkWindowStyle.NORMAL) {
            m85522T5().edit().putLong(m85523U5(), this.f79787O).commit();
            m85538q6();
            finish();
        } else if (this.f79821f.m85567m()) {
            this.f79821f.m85564j();
        } else {
            this.f79821f.m85563a();
        }
    }

    /* renamed from: p6 */
    public final void m85537p6() {
        this.f79776D.removeCallbacks(this.f79788P);
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: w */
    public void mo85539w() {
        this.f79821f.m85565k();
    }

    public Rk46LiveReplayActivity() {
        C21607a c21607a = null;
        this.f79774B = new C21616j(this, c21607a);
        this.f79788P = new RunnableC21615i(this, c21607a);
    }

    /* renamed from: c6 */
    private void m85501c6() {
        this.f79806z = C6515e.m23596a(this).getWidth();
        this.f79773A = C6515e.m23596a(this).getHeight();
        this.f79790j = (int) ((this.f79806z * 9.0f) / 16.0f);
    }

    /* renamed from: d6 */
    private void m85502d6() {
        C16632g.m64641a().m64651f(this);
        C16632g.m64641a().m64661p(this.f79774B);
    }

    private void init() {
        m85498Z5();
        initView();
        m85500b6();
        m85502d6();
        m85490K5();
    }

    /* renamed from: k6 */
    private void m85505k6() throws IllegalStateException {
        if (C16632g.m64641a().m64656k()) {
            C16632g.m64641a().m64647b().reload(C16632g.m64641a().m64647b().getDataSource(), false, KSYMediaPlayer.KSYReloadMode.KSY_RELOAD_MODE_ACCURATE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m6 */
    public void m85506m6() throws IllegalStateException, SecurityException, IllegalArgumentException {
        try {
            if (C16632g.m64641a().m64656k()) {
                C16632g.m64641a().m64647b().softReset();
                C16632g.m64641a().m64647b().setDataSource(C16632g.m64641a().m64647b().getDataSource());
                C16632g.m64641a().m64647b().prepareAsync();
                if (this.f79797q != null) {
                    C16632g.m64641a().m64647b().setSurface(this.f79797q);
                }
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: n5 */
    public static /* synthetic */ void m85507n5(Rk46LiveReplayActivity rk46LiveReplayActivity, C38875b c38875b) throws Throwable {
        rk46LiveReplayActivity.getClass();
        if (c38875b.f141759b) {
            if (rk46LiveReplayActivity.f79779G) {
                rk46LiveReplayActivity.m85530g6(rk46LiveReplayActivity.f79804x.getFilePath() + rk46LiveReplayActivity.m85520R5(rk46LiveReplayActivity.f79804x.getFilePath()));
                return;
            }
            rk46LiveReplayActivity.m85530g6(rk46LiveReplayActivity.f79803w.getM3u8_record_url());
            return;
        }
        C6518a.m23605j(rk46LiveReplayActivity, C8207R.string.public_permission_camera).m23623s();
    }

    /* renamed from: q5 */
    public static /* synthetic */ void m85508q5(Rk46LiveReplayActivity rk46LiveReplayActivity, List list, C38875b c38875b) throws Throwable {
        rk46LiveReplayActivity.getClass();
        list.add(Boolean.valueOf(c38875b.f141759b));
        if (list.size() == 2) {
            if (((Boolean) list.get(0)).booleanValue() && ((Boolean) list.get(1)).booleanValue()) {
                if (rk46LiveReplayActivity.f79779G) {
                    rk46LiveReplayActivity.m85530g6(rk46LiveReplayActivity.f79804x.getFilePath() + rk46LiveReplayActivity.m85520R5(rk46LiveReplayActivity.f79804x.getFilePath()));
                } else {
                    rk46LiveReplayActivity.m85530g6(rk46LiveReplayActivity.f79803w.getM3u8_record_url());
                }
            } else if ("android.permission.CAMERA".equals(c38875b.f141758a)) {
                C6518a.m23605j(rk46LiveReplayActivity, C8207R.string.public_permission_camera).m23623s();
            }
            list.clear();
        }
    }

    private void setSystemUI() {
        mo4116Z1(getWindow().getDecorView());
        mo4115L0().observe(this, new C21607a());
    }

    @Override // com.chaoxing.mobile.rklive.RkToastLayout.InterfaceC21691a
    /* renamed from: K3 */
    public void mo85440K3() throws IllegalStateException {
        m85522T5().edit().putLong(m85523U5(), this.f79787O).commit();
        m85538q6();
        finish();
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: L0 */
    public /* synthetic */ LiveData mo4115L0() {
        return C2929l.m4112a(this);
    }

    /* renamed from: R5 */
    public final String m85520R5(String filePath) {
        int iLastIndexOf;
        if (TextUtils.isEmpty(filePath) || (iLastIndexOf = filePath.lastIndexOf("/")) < 0) {
            return "";
        }
        return filePath.substring(iLastIndexOf) + ".mp4";
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: S3 */
    public void mo85521S3(float speed) throws IllegalStateException {
        if (C16632g.m64641a().m64656k()) {
            C16632g.m64641a().m64647b().setSpeed(speed);
            C16632g.m64641a().m64647b().prepareAsync();
        }
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: Z1 */
    public /* synthetic */ void mo4116Z1(View view) {
        C2929l.m4113b(this, view);
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity
    /* renamed from: e5 */
    public void mo85460e5() {
        super.mo85460e5();
        if (this.f79778F == RkWindowStyle.LARGE) {
            return;
        }
        m85509r6();
    }

    /* renamed from: e6 */
    public final void m85528e6() throws IllegalStateException {
        if (C16632g.m64641a().m64656k() && C16632g.m64641a().m64657l()) {
            C16632g.m64641a().m64647b().pause();
        }
        this.f79794n.m85922H(false);
        if (C16632g.m64641a().m64656k() && !C16632g.m64641a().m64647b().isPlaying() && C16632g.m64641a().m64647b().getDuration() - C16632g.m64641a().m64647b().getCurrentPosition() < 500) {
            this.f79794n.m85940y(C16632g.m64641a().m64647b().getDuration());
            this.f79787O = 0L;
        } else if (C16632g.m64641a().m64656k()) {
            this.f79787O = C16632g.m64641a().m64647b().getCurrentPosition();
        }
        this.f79784L = this.f79787O;
        if (C16632g.m64641a().m64656k()) {
            this.f79794n.m85941z(C16632g.m64641a().m64647b().getDuration());
        }
        m85537p6();
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: f2 */
    public void mo85529f2(long progress) throws IllegalStateException {
        if (C16632g.m64641a().m64656k() && !C16632g.m64641a().m64647b().isPlaying() && C16632g.m64641a().m64647b().getDuration() - progress < 500) {
            this.f79787O = 0L;
        } else {
            this.f79787O = progress;
        }
        if (C16632g.m64641a().m64656k()) {
            C16632g.m64641a().m64647b().seekTo(progress);
            this.f79794n.m85940y(progress).m85941z(C16632g.m64641a().m64647b().getDuration());
        }
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity
    /* renamed from: f5 */
    public void mo85462f5(boolean isConnected, boolean isMobileNetwork) throws IllegalStateException, SecurityException, IllegalArgumentException {
        super.mo85462f5(isConnected, isMobileNetwork);
        if (!this.f79779G) {
            if (!isConnected) {
                this.f79794n.setVisibility(8);
                this.f79795o.m85971b(C8207R.string.cc_no_network).m85973d(C8207R.string.cc_reload);
                this.f79795o.setVisibility(0);
                this.f79789Q = false;
                m85528e6();
                return;
            }
            if (isMobileNetwork) {
                this.f79794n.setVisibility(8);
                this.f79795o.m85971b(C8207R.string.cc_is_wifi).m85973d(C8207R.string.cc_go_on);
                this.f79795o.setVisibility(0);
                this.f79789Q = false;
                m85528e6();
                return;
            }
            this.f79794n.setVisibility(0);
            this.f79795o.setVisibility(8);
            this.f79789Q = true;
            m85535o6();
            if (C16632g.m64641a().m64658m()) {
                m85506m6();
            }
        }
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity
    /* renamed from: g5 */
    public void mo85463g5() {
        super.mo85463g5();
        if (this.f79778F == RkWindowStyle.NORMAL) {
            return;
        }
        m85511s6();
    }

    /* renamed from: g6 */
    public final void m85530g6(String source) throws Throwable {
        try {
            if (!TextUtils.isEmpty(source) && C16632g.m64641a().m64656k()) {
                if (this.f79779G) {
                    C16632g.m64641a().m64647b().setDataSource(this, Uri.parse(source));
                } else {
                    C16632g.m64641a().m64664s(source);
                }
                C16632g.m64641a().m64647b().prepareAsync();
                C16632g.m64641a().m64669x(true);
            }
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public int getBaseStatusBarColor() {
        return getResources().getColor(C8207R.color.black);
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity
    /* renamed from: h5 */
    public void mo85465h5() {
        super.mo85465h5();
        if (this.f79778F == RkWindowStyle.LARGE) {
            return;
        }
        m85509r6();
    }

    /* renamed from: o6 */
    public final void m85535o6() throws IllegalStateException {
        if (C16632g.m64641a().m64656k() && C16632g.m64641a().m64657l()) {
            C16632g.m64641a().m64647b().start();
        }
        if (this.f79787O > 0) {
            if (C16632g.m64641a().m64656k()) {
                C16632g.m64641a().m64647b().seekTo(this.f79787O);
            }
        } else if (C16632g.m64641a().m64656k()) {
            C16632g.m64641a().m64647b().seekTo(0L);
        }
        this.f79794n.m85922H(true);
        if (C16632g.m64641a().m64656k()) {
            this.f79794n.m85941z(C16632g.m64641a().m64647b().getDuration());
        }
        m85534n6();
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
        setContentView(C8207R.layout.activity_rk_replay);
        init();
        setSystemUI();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity, com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m85503i6();
        m85504j6();
        this.f79777E.removeCallbacksAndMessages(null);
        C16632g.m64641a().m64646E(this.f79774B);
        C16632g.m64641a().m64662q();
        getWindow().clearFlags(128);
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() throws IllegalStateException {
        super.onPause();
        m85528e6();
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity, android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalStateException {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        m85535o6();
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

    /* renamed from: q6 */
    public final void m85538q6() throws IllegalStateException {
        C16632g.m64641a().m64669x(false);
        C16632g.m64641a().m64670y(false);
        if (C16632g.m64641a().m64656k()) {
            C16632g.m64641a().m64647b().stop();
        }
    }

    @Override // com.chaoxing.mobile.rklive.InterfaceC21719i
    /* renamed from: L2 */
    public void mo85441L2(boolean isPushOk) {
    }

    @Override // com.chaoxing.mobile.rklive.InterfaceC21719i
    /* renamed from: X2 */
    public void mo85450X2(String str) {
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: c0 */
    public void mo85527c0(boolean isDanmakuOn) {
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: m0 */
    public void mo85533m0(boolean isVisible) {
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
