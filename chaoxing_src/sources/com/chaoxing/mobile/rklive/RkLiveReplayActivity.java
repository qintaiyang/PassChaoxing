package com.chaoxing.mobile.rklive;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ConsoleMessage;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.activity.C0264s;
import androidx.lifecycle.Observer;
import anet.channel.util.HttpConstant;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.live.C16632g;
import com.chaoxing.mobile.live.InterfaceC16627f;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.rklive.RkDragContainer;
import com.chaoxing.mobile.rklive.RkReloadLayout;
import com.chaoxing.mobile.rklive.RkReplayOperationLayout;
import com.chaoxing.mobile.rklive.RkToastLayout;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.webkit.WebLink;
import com.fanzhou.util.C26117w;
import com.ksyun.media.player.IMediaPlayer;
import com.ksyun.media.player.KSYMediaPlayer;
import com.ksyun.media.player.p329d.C28264d;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import cu.C32300a;
import de.C32518b;
import de.C32535s;
import ie.C33964j;
import java.io.IOException;
import java.net.URL;
import ng.C37952a;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.C0112b;
import p1063wv.C41243d;
import p517di.C32600h;
import p603gj.InterfaceC33361a;
import p664iw.C34979o;
import p879qb.C39268c;
import p963tb.C40267b;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RkLiveReplayActivity extends RkBaseLiveActivity implements InterfaceC21719i, RkReplayOperationLayout.InterfaceC21683d, RkToastLayout.InterfaceC21691a {

    /* renamed from: A */
    public int f79939A;

    /* renamed from: B */
    public int f79940B;

    /* renamed from: C */
    public final InterfaceC16627f f79941C;

    /* renamed from: J */
    public boolean f79948J;

    /* renamed from: K */
    public int f79949K;

    /* renamed from: L */
    public int f79950L;

    /* renamed from: O */
    public int f79953O;

    /* renamed from: P */
    public long f79954P;

    /* renamed from: Q */
    public long f79955Q;

    /* renamed from: S */
    public long f79957S;

    /* renamed from: T */
    public final RunnableC21656h f79958T;

    /* renamed from: k */
    public RelativeLayout f79962k;

    /* renamed from: l */
    public RelativeLayout f79963l;

    /* renamed from: m */
    public ProgressBar f79964m;

    /* renamed from: n */
    public RkReplayOperationLayout f79965n;

    /* renamed from: o */
    public RkToastLayout f79966o;

    /* renamed from: p */
    public TextureView f79967p;

    /* renamed from: q */
    public Surface f79968q;

    /* renamed from: r */
    public RelativeLayout f79969r;

    /* renamed from: s */
    public WebView f79970s;

    /* renamed from: t */
    public RkDragContainer f79971t;

    /* renamed from: u */
    public WebView f79972u;

    /* renamed from: v */
    public RkReloadLayout f79973v;

    /* renamed from: w */
    public RkReloadLayout f79974w;

    /* renamed from: x */
    public LiveParams f79975x;

    /* renamed from: y */
    public String f79976y;

    /* renamed from: j */
    public int f79961j = 600;

    /* renamed from: z */
    public String f79977z = "";

    /* renamed from: D */
    public final C21743q f79942D = new C21743q();

    /* renamed from: E */
    public final Handler f79943E = new Handler();

    /* renamed from: F */
    public final Handler f79944F = new Handler();

    /* renamed from: G */
    public final Handler f79945G = new Handler();

    /* renamed from: H */
    public final Handler f79946H = new Handler();

    /* renamed from: I */
    public RkWindowStyle f79947I = RkWindowStyle.NORMAL;

    /* renamed from: M */
    public int f79951M = 1;

    /* renamed from: N */
    public double f79952N = 0.9d;

    /* renamed from: R */
    public final Runnable f79956R = new Runnable() { // from class: com.chaoxing.mobile.rklive.r0
        @Override // java.lang.Runnable
        public final void run() {
            this.f80239a.m85753V6();
        }
    };

    /* renamed from: U */
    public boolean f79959U = false;

    /* renamed from: V */
    public boolean f79960V = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.RkLiveReplayActivity$a */
    public class C21649a extends C34979o {
        public C21649a() {
        }

        @Override // p664iw.C34979o, android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
            RkLiveReplayActivity.this.m85783t6("聊天页面崩溃");
            C6335d.m22919d().m23008u().mo22954v("直播回看聊天界面onRenderProcessGone，puid: " + AccountManager.m97946E().m97969F().getPuid());
            return super.onRenderProcessGone(view, detail);
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            C6335d.m22919d().m23008u().mo22905d(C21707e.f80136a, "直播回看聊天页面资源加载，url: " + url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            C6335d.m22919d().m23008u().mo22905d(C21707e.f80136a, "直播回看聊天页面加载结束，url：" + url);
            if (RkLiveReplayActivity.this.f79970s != null) {
                WebView webView = RkLiveReplayActivity.this.f79970s;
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
            C6335d.m22919d().m23008u().mo22905d(C21707e.f80136a, "直播回看聊天页面加载开始，url: " + url);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            String str;
            super.onReceivedError(view, request, error);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("sdk version: ");
            int i11 = Build.VERSION.SDK_INT;
            sb2.append(i11);
            String string = sb2.toString();
            if (i11 >= 23) {
                str = "errorCode: " + error.getErrorCode() + "\ndescription: " + ((Object) error.getDescription());
            } else {
                str = "";
            }
            String str2 = "直播回看：\n当前页面：聊天页面\n" + string + "\n" + str + "\n" + RkLiveReplayActivity.this.m85781s6(request);
            if (i11 >= 23) {
                RkLiveReplayActivity.this.m85783t6("聊天页面出错：\n" + str + "\n" + request.getUrl());
            }
            C6335d.m22919d().m23008u().mo22907e(C21707e.f80136a, str2);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            if (!C0112b.m563d() && !C0112b.m561b()) {
                handler.cancel();
            } else {
                handler.proceed();
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            if (!C0264s.m968a(view)) {
                view.loadUrl(url);
                return true;
            }
            NBSWebLoadInstrument.loadUrl((View) view, url);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkLiveReplayActivity$b */
    public class C21650b extends WebChromeClient {
        public C21650b() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            String strM85779r6 = RkLiveReplayActivity.this.m85779r6(consoleMessage);
            C6335d.m22919d().m23008u().mo22905d(C21707e.f80136a, "直播回看聊天页面控制台信息：" + strM85779r6);
            return super.onConsoleMessage(consoleMessage);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView view, int newProgress) {
            super.onProgressChanged(view, newProgress);
            if (newProgress % 10 == 0) {
                C6335d.m22919d().m23008u().mo22905d(C21707e.f80136a, "直播回看聊天页面加载进度：" + newProgress);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.RkLiveReplayActivity$c */
    public class C21651c extends C34979o {
        public C21651c() {
        }

        @Override // p664iw.C34979o, android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
            RkLiveReplayActivity.this.m85787v6("文档页面崩溃");
            C6335d.m22919d().m23008u().mo22954v("直播回看文档界面onRenderProcessGone，puid: " + AccountManager.m97946E().m97969F().getPuid());
            return super.onRenderProcessGone(view, detail);
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            C6335d.m22919d().m23008u().mo22905d(C21707e.f80136a, "直播回看文档页面资源加载，url: " + url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            C6335d.m22919d().m23008u().mo22905d(C21707e.f80136a, "直播回看文档页面加载结束, url: " + url);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            C6335d.m22919d().m23008u().mo22905d(C21707e.f80136a, "直播回看文档页面加载开始，url： " + url);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            String str;
            super.onReceivedError(view, request, error);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("sdk version: ");
            int i11 = Build.VERSION.SDK_INT;
            sb2.append(i11);
            String string = sb2.toString();
            if (i11 >= 23) {
                str = "errorCode: " + error.getErrorCode() + "\ndescription: " + ((Object) error.getDescription());
            } else {
                str = "";
            }
            String str2 = "直播回看: \n当前页面：文档页面\n" + string + "\n" + str + "\n" + RkLiveReplayActivity.this.m85781s6(request);
            if (i11 >= 23) {
                RkLiveReplayActivity.this.m85787v6("文档页面出错: \n" + str + "\n" + request.getUrl());
            }
            C6335d.m22919d().m23008u().mo22907e(C21707e.f80136a, str2);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            if (!C0112b.m563d() && !C0112b.m561b()) {
                handler.cancel();
            } else {
                handler.proceed();
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            if (!C0264s.m968a(view)) {
                view.loadUrl(url);
                return true;
            }
            NBSWebLoadInstrument.loadUrl((View) view, url);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkLiveReplayActivity$d */
    public class C21652d extends WebChromeClient {
        public C21652d() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            String strM85779r6 = RkLiveReplayActivity.this.m85779r6(consoleMessage);
            C6335d.m22919d().m23008u().mo22905d(C21707e.f80136a, "直播回看文档页面控制台信息：" + strM85779r6);
            return super.onConsoleMessage(consoleMessage);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView view, int newProgress) {
            super.onProgressChanged(view, newProgress);
            if (newProgress % 10 == 0) {
                C6335d.m22919d().m23008u().mo22905d(C21707e.f80136a, "直播回看文档页面加载进度：" + newProgress);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkLiveReplayActivity$e */
    public class ViewOnTouchListenerC21653e implements View.OnTouchListener {
        public ViewOnTouchListenerC21653e() {
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View v11, MotionEvent event) {
            return RkLiveReplayActivity.this.f79949K != 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkLiveReplayActivity$f */
    public class TextureViewSurfaceTextureListenerC21654f implements TextureView.SurfaceTextureListener {
        public TextureViewSurfaceTextureListenerC21654f() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int width, int height) {
            if (RkLiveReplayActivity.this.f79968q == null) {
                RkLiveReplayActivity.this.f79968q = new Surface(surfaceTexture);
                if (C16632g.m64641a().m64656k()) {
                    C16632g.m64641a().m64647b().setSurface(RkLiveReplayActivity.this.f79968q);
                    C16632g.m64641a().m64647b().setVideoScalingMode(2);
                }
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            if (C16632g.m64641a().m64656k()) {
                C16632g.m64641a().m64647b().setSurface(null);
            }
            if (RkLiveReplayActivity.this.f79968q != null) {
                RkLiveReplayActivity.this.f79968q.release();
                RkLiveReplayActivity.this.f79968q = null;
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
    /* renamed from: com.chaoxing.mobile.rklive.RkLiveReplayActivity$g */
    public class C21655g implements InterfaceC39534f<ResponseBody> {
        public C21655g() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseBody> apiResponse, Throwable t11) {
            C16632g.m64641a().m64668w(false);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseBody> call, C39533e0<ResponseBody> response) {
            C16632g.m64641a().m64668w(response.m160417g());
            if (response.m160417g()) {
                EventBus.getDefault().post(new C39268c(RkLiveReplayActivity.this.f79975x));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.RkLiveReplayActivity$h */
    public class RunnableC21656h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC21656h() {
        }

        public /* synthetic */ RunnableC21656h(RkLiveReplayActivity rkLiveReplayActivity, C21649a c21649a) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalStateException {
            NBSRunnableInstrumentation.preRunMethod(this);
            RkLiveReplayActivity.this.m85759Z6();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkLiveReplayActivity$i */
    public class C21657i implements InterfaceC16627f {
        public C21657i() {
        }

        public /* synthetic */ C21657i(RkLiveReplayActivity rkLiveReplayActivity, C21649a c21649a) {
            this();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: o */
        public void mo63951o(int errorCode, int extra) throws IllegalStateException, SecurityException, IllegalArgumentException {
            if (errorCode != -10002 && errorCode != -10004) {
                RkLiveReplayActivity.this.m85757Y6();
                return;
            }
            RkLiveReplayActivity.this.f79966o.m85972c(RkLiveReplayActivity.this.getResources().getString(C8207R.string.cc_connect_error) + "(" + errorCode + ")").m85973d(C8207R.string.cc_reload);
            RkLiveReplayActivity.this.f79966o.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        public void onPrepared() throws IllegalStateException {
            if (RkLiveReplayActivity.this.f79955Q > 0) {
                C16632g.m64641a().m64647b().seekTo(RkLiveReplayActivity.this.f79955Q, true);
                RkLiveReplayActivity.this.f79955Q = 0L;
            }
            C16632g.m64641a().m64670y(true);
            if (C16632g.m64641a().m64656k()) {
                C16632g.m64641a().m64645D(C16632g.m64641a().m64647b().getVideoWidth());
                C16632g.m64641a().m64644C(C16632g.m64641a().m64647b().getVideoHeight());
                C16632g.m64641a().m64647b().setVideoScalingMode(2);
                if (RkLiveReplayActivity.this.f79957S > 0) {
                    C16632g.m64641a().m64647b().seekTo(RkLiveReplayActivity.this.f79957S, true);
                }
                if (RkLiveReplayActivity.this.f79960V) {
                    C16632g.m64641a().m64647b().start();
                } else if (C16632g.m64641a().m64657l()) {
                    C16632g.m64641a().m64647b().pause();
                }
            }
            RkLiveReplayActivity.this.f79964m.setVisibility(8);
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
            RkLiveReplayActivity.this.f79964m.setVisibility(0);
            if (C16632g.m64641a().m64656k()) {
                C16632g.m64641a().m64647b().reload(C16632g.m64641a().m64647b().getDataSource(), false, KSYMediaPlayer.KSYReloadMode.KSY_RELOAD_MODE_ACCURATE);
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: q */
        public void mo63953q() {
            RkLiveReplayActivity.this.f79964m.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: r */
        public void mo63954r() {
            RkLiveReplayActivity.this.f79964m.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: s */
        public void mo63955s() {
            RkLiveReplayActivity.this.f79964m.setVisibility(8);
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
            this.f79960V = true;
            m85763c7();
        } else if (1 == operationAction) {
            this.f79960V = true;
            m85746R6();
        }
        this.f79966o.setVisibility(8);
        this.f79965n.setVisibility(0);
    }

    /* renamed from: W6 */
    public final void m85799W6() {
        m85800X6(false);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: A6 */
    private void m85723A6() {
        WebView webView = new WebView(getApplicationContext());
        this.f79970s = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f79970s.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        this.f79970s.getSettings().setAllowFileAccessFromFileURLs(false);
        this.f79970s.getSettings().setUserAgentString(m85772j6(this.f79970s.getSettings().getUserAgentString() + C32600h.m132537d()));
        this.f79970s.getSettings().setUseWideViewPort(true);
        this.f79970s.getSettings().setLoadWithOverviewMode(true);
        this.f79970s.getSettings().setDomStorageEnabled(true);
        this.f79970s.getSettings().setMixedContentMode(0);
        WebView webView2 = this.f79970s;
        C21649a c21649a = new C21649a();
        if (C0264s.m968a(webView2)) {
            NBSWebLoadInstrument.setWebViewClient(webView2, c21649a);
        } else {
            webView2.setWebViewClient(c21649a);
        }
        this.f79970s.setWebChromeClient(new C21650b());
        this.f79970s.addJavascriptInterface(this.f79942D, "bridge");
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: B6 */
    private void m85724B6() {
        WebView webView = new WebView(getApplicationContext());
        this.f79972u = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f79972u.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        this.f79972u.getSettings().setAllowFileAccessFromFileURLs(false);
        this.f79972u.getSettings().setUserAgentString(C32600h.m132534a(this.f79972u.getSettings().getUserAgentString() + C32600h.m132537d()));
        this.f79972u.getSettings().setUseWideViewPort(true);
        this.f79972u.getSettings().setLoadWithOverviewMode(true);
        this.f79972u.getSettings().setDomStorageEnabled(true);
        this.f79972u.getSettings().setMixedContentMode(0);
        WebView webView2 = this.f79972u;
        C21651c c21651c = new C21651c();
        if (C0264s.m968a(webView2)) {
            NBSWebLoadInstrument.setWebViewClient(webView2, c21651c);
        } else {
            webView2.setWebViewClient(c21651c);
        }
        this.f79972u.setWebChromeClient(new C21652d());
        this.f79972u.addJavascriptInterface(this.f79942D, "bridge");
    }

    /* renamed from: C5 */
    public static /* synthetic */ void m85725C5(RkLiveReplayActivity rkLiveReplayActivity) {
        RkDragContainer rkDragContainer = rkLiveReplayActivity.f79971t;
        int width = rkLiveReplayActivity.f79939A - rkDragContainer.getWidth();
        int i11 = rkLiveReplayActivity.f79961j;
        rkDragContainer.m85614b(width, i11, 0, ((rkLiveReplayActivity.f79940B - rkLiveReplayActivity.f79953O) - i11) - rkLiveReplayActivity.f79971t.getHeight());
        rkLiveReplayActivity.f79971t.setVisibility(0);
    }

    /* renamed from: D6 */
    private void m85726D6() {
        this.f79942D.m86064h(this, getWeakHandler());
        this.f79965n.setOnVideoProgressTouchListener(new ViewOnTouchListenerC21653e());
        this.f79965n.setOnRkReplayOperationListener(this);
        this.f79966o.setOnRkToastListener(this);
        this.f79967p.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC21654f());
        this.f79971t.setOnDragClickListener(new RkDragContainer.InterfaceC21634a() { // from class: com.chaoxing.mobile.rklive.a1
            @Override // com.chaoxing.mobile.rklive.RkDragContainer.InterfaceC21634a
            /* renamed from: a */
            public final void mo85480a() {
                this.f80124a.m85771i6();
            }
        });
        this.f79973v.setOnReloadListener(new RkReloadLayout.InterfaceC21679a() { // from class: com.chaoxing.mobile.rklive.b1
            @Override // com.chaoxing.mobile.rklive.RkReloadLayout.InterfaceC21679a
            /* renamed from: a */
            public final void mo85905a() {
                RkLiveReplayActivity.m85786v5(this.f80128a);
            }
        });
        this.f79974w.setOnReloadListener(new RkReloadLayout.InterfaceC21679a() { // from class: com.chaoxing.mobile.rklive.c1
            @Override // com.chaoxing.mobile.rklive.RkReloadLayout.InterfaceC21679a
            /* renamed from: a */
            public final void mo85905a() {
                RkLiveReplayActivity.m85782t5(this.f80131a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: G5 */
    public static /* synthetic */ void m85731G5(final RkLiveReplayActivity rkLiveReplayActivity, C32518b c32518b) throws IllegalStateException {
        if (c32518b == null) {
            if (rkLiveReplayActivity.f79948J) {
                long jM86065a = C21748r1.m86065a(rkLiveReplayActivity, rkLiveReplayActivity.f79975x.getLiveId());
                if (C21748r1.m86067c(rkLiveReplayActivity, rkLiveReplayActivity.f79975x.getLiveId())) {
                    rkLiveReplayActivity.f79955Q = rkLiveReplayActivity.f79954P;
                } else {
                    if (jM86065a <= 0) {
                        jM86065a = rkLiveReplayActivity.f79954P;
                    }
                    rkLiveReplayActivity.f79955Q = jM86065a;
                }
                rkLiveReplayActivity.getWeakHandler().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.rklive.v0
                    @Override // java.lang.Runnable
                    public final void run() throws IllegalStateException {
                        RkLiveReplayActivity.m85780s5(this.f80259a);
                    }
                }, 400L);
                return;
            }
            return;
        }
        rkLiveReplayActivity.getClass();
        if (!c32518b.m132376g()) {
            if (c32518b.m132373d() && rkLiveReplayActivity.f79948J) {
                long jM86065a2 = C21748r1.m86065a(rkLiveReplayActivity, rkLiveReplayActivity.f79975x.getLiveId());
                if (C21748r1.m86067c(rkLiveReplayActivity, rkLiveReplayActivity.f79975x.getLiveId())) {
                    rkLiveReplayActivity.f79955Q = rkLiveReplayActivity.f79954P;
                } else {
                    if (jM86065a2 <= 0) {
                        jM86065a2 = rkLiveReplayActivity.f79954P;
                    }
                    rkLiveReplayActivity.f79955Q = jM86065a2;
                }
                rkLiveReplayActivity.getWeakHandler().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.rklive.w0
                    @Override // java.lang.Runnable
                    public final void run() throws IllegalStateException {
                        RkLiveReplayActivity.m85784u5(this.f80290a);
                    }
                }, 400L);
                return;
            }
            return;
        }
        try {
            try {
                long jIntValue = c32518b.f125855c != 0 ? ((Integer) new JSONObject((String) c32518b.f125855c).get("videoStartTime")).intValue() * 1000 : 0L;
                if (rkLiveReplayActivity.f79948J) {
                    long jM86065a3 = C21748r1.m86065a(rkLiveReplayActivity, rkLiveReplayActivity.f79975x.getLiveId());
                    if (C21748r1.m86067c(rkLiveReplayActivity, rkLiveReplayActivity.f79975x.getLiveId())) {
                        long j11 = rkLiveReplayActivity.f79954P;
                        if (j11 > 0) {
                            jIntValue = j11;
                        }
                        rkLiveReplayActivity.f79955Q = jIntValue;
                    } else if (jM86065a3 > 0) {
                        rkLiveReplayActivity.f79955Q = jM86065a3;
                    } else {
                        long j12 = rkLiveReplayActivity.f79954P;
                        if (j12 > 0) {
                            rkLiveReplayActivity.f79955Q = j12;
                        } else {
                            rkLiveReplayActivity.f79955Q = jIntValue;
                        }
                    }
                } else {
                    rkLiveReplayActivity.f79955Q = jIntValue;
                }
                if (rkLiveReplayActivity.f79955Q <= 0 || !C16632g.m64641a().m64656k() || !C16632g.m64641a().m64658m()) {
                    return;
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                if (rkLiveReplayActivity.f79948J) {
                    long jM86065a4 = C21748r1.m86065a(rkLiveReplayActivity, rkLiveReplayActivity.f79975x.getLiveId());
                    if (C21748r1.m86067c(rkLiveReplayActivity, rkLiveReplayActivity.f79975x.getLiveId())) {
                        long j13 = rkLiveReplayActivity.f79954P;
                        if (j13 <= 0) {
                            j13 = 0;
                        }
                        rkLiveReplayActivity.f79955Q = j13;
                    } else if (jM86065a4 > 0) {
                        rkLiveReplayActivity.f79955Q = jM86065a4;
                    } else {
                        long j14 = rkLiveReplayActivity.f79954P;
                        if (j14 > 0) {
                            rkLiveReplayActivity.f79955Q = j14;
                        } else {
                            rkLiveReplayActivity.f79955Q = 0L;
                        }
                    }
                } else {
                    rkLiveReplayActivity.f79955Q = 0L;
                }
                if (rkLiveReplayActivity.f79955Q <= 0 || !C16632g.m64641a().m64656k() || !C16632g.m64641a().m64658m()) {
                    return;
                }
            }
            C16632g.m64641a().m64647b().seekTo(rkLiveReplayActivity.f79955Q, true);
            rkLiveReplayActivity.f79955Q = 0L;
        } catch (Throwable th2) {
            if (rkLiveReplayActivity.f79948J) {
                long jM86065a5 = C21748r1.m86065a(rkLiveReplayActivity, rkLiveReplayActivity.f79975x.getLiveId());
                if (C21748r1.m86067c(rkLiveReplayActivity, rkLiveReplayActivity.f79975x.getLiveId())) {
                    long j15 = rkLiveReplayActivity.f79954P;
                    if (j15 <= 0) {
                        j15 = 0;
                    }
                    rkLiveReplayActivity.f79955Q = j15;
                } else if (jM86065a5 > 0) {
                    rkLiveReplayActivity.f79955Q = jM86065a5;
                } else {
                    long j16 = rkLiveReplayActivity.f79954P;
                    if (j16 > 0) {
                        rkLiveReplayActivity.f79955Q = j16;
                    } else {
                        rkLiveReplayActivity.f79955Q = 0L;
                    }
                }
            } else {
                rkLiveReplayActivity.f79955Q = 0L;
            }
            if (rkLiveReplayActivity.f79955Q > 0 && C16632g.m64641a().m64656k() && C16632g.m64641a().m64658m()) {
                C16632g.m64641a().m64647b().seekTo(rkLiveReplayActivity.f79955Q, true);
                rkLiveReplayActivity.f79955Q = 0L;
            }
            throw th2;
        }
    }

    /* renamed from: H6 */
    private boolean m85733H6() {
        return this.f79975x == null;
    }

    /* renamed from: J5 */
    public static /* synthetic */ void m85735J5(RkLiveReplayActivity rkLiveReplayActivity, boolean z11) {
        if (z11) {
            WebView webView = rkLiveReplayActivity.f79970s;
            if (webView != null) {
                String str = "javascript:viewShowStatusChange('1')";
                if (C0264s.m968a(webView)) {
                    NBSWebLoadInstrument.loadUrl((View) webView, str);
                } else {
                    webView.loadUrl(str);
                }
            }
            rkLiveReplayActivity.f79971t.setVisibility(0);
            return;
        }
        WebView webView2 = rkLiveReplayActivity.f79970s;
        if (webView2 != null) {
            String str2 = "javascript:viewShowStatusChange('0')";
            if (C0264s.m968a(webView2)) {
                NBSWebLoadInstrument.loadUrl((View) webView2, str2);
            } else {
                webView2.loadUrl(str2);
            }
        }
        rkLiveReplayActivity.f79971t.setVisibility(8);
    }

    /* renamed from: P6 */
    private void m85743P6() {
        WebView webView = this.f79970s;
        if (webView != null) {
            if (C0264s.m968a(webView)) {
                NBSWebLoadInstrument.loadDataWithBaseURL((View) webView, (String) null, "", "text/html", "utf-8", (String) null);
            } else {
                webView.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
            }
            ViewParent parent = this.f79970s.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(this.f79970s);
            }
            this.f79970s.destroy();
            this.f79970s = null;
        }
    }

    /* renamed from: Q6 */
    private void m85744Q6() {
        WebView webView = this.f79972u;
        if (webView != null) {
            if (C0264s.m968a(webView)) {
                NBSWebLoadInstrument.loadDataWithBaseURL((View) webView, (String) null, "", "text/html", "utf-8", (String) null);
            } else {
                webView.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
            }
            ViewParent parent = this.f79972u.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(this.f79972u);
            }
            this.f79972u.destroy();
            this.f79972u = null;
        }
    }

    /* renamed from: T6 */
    private void m85749T6(String type, String roomId, String messageUid, String messageId, String message) {
        if (!C26117w.m106852d("cloudLiveBarrage", type)) {
            C6518a.m23606k(this, "举报类型不正确").m23623s();
            return;
        }
        Intent intent = new Intent(this, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", type);
        bundle.putString("sourceIdstr", messageId);
        bundle.putString("sourceContent", m85778q6(roomId, messageUid, messageId, message));
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z6 */
    public void m85759Z6() throws IllegalStateException {
        this.f79943E.removeCallbacks(this.f79958T);
        if (C16632g.m64641a().m64657l() && C16632g.m64641a().m64656k() && C16632g.m64641a().m64647b().getDuration() > 0 && C16632g.m64641a().m64647b().getDuration() - C16632g.m64641a().m64647b().getCurrentPosition() < 500) {
            m85739M6();
            return;
        }
        if (C16632g.m64641a().m64656k()) {
            long currentPosition = C16632g.m64641a().m64647b().getCurrentPosition();
            long duration = C16632g.m64641a().m64647b().getDuration();
            if (currentPosition > 0 && duration > 0) {
                this.f79957S = currentPosition;
                this.f79965n.m85940y(currentPosition).m85941z(duration);
                WebView webView = this.f79970s;
                if (webView != null) {
                    String str = "javascript:onPlaybackTurnseqCallback('" + (currentPosition / 1000) + "', '" + (duration / 1000) + "')";
                    if (C0264s.m968a(webView)) {
                        NBSWebLoadInstrument.loadUrl((View) webView, str);
                    } else {
                        webView.loadUrl(str);
                    }
                }
                if (currentPosition >= duration * this.f79952N) {
                    m85798K6();
                }
            }
        }
        this.f79943E.postDelayed(this.f79958T, 1000L);
    }

    /* renamed from: c7 */
    private void m85763c7() throws IllegalStateException {
        this.f79965n.m85922H(true);
        if (this.f79957S > 0) {
            if (C16632g.m64641a().m64656k()) {
                C16632g.m64641a().m64647b().seekTo(this.f79957S, true);
            }
        } else if (C16632g.m64641a().m64656k()) {
            C16632g.m64641a().m64647b().seekTo(0L, true);
        }
        if (C16632g.m64641a().m64656k()) {
            this.f79965n.m85941z(C16632g.m64641a().m64647b().getDuration());
        }
        if (C16632g.m64641a().m64656k() && C16632g.m64641a().m64657l()) {
            C16632g.m64641a().m64647b().start();
        }
        m85759Z6();
        m85753V6();
    }

    /* renamed from: e7 */
    private void m85766e7() {
        this.f79943E.removeCallbacks(this.f79958T);
    }

    /* renamed from: g6 */
    private void m85768g6() {
        this.f79944F.removeCallbacksAndMessages(null);
    }

    /* renamed from: g7 */
    private void m85769g7() {
        this.f79947I = RkWindowStyle.LARGE;
        int i11 = this.f79940B;
        int i12 = this.f79939A - this.f79953O;
        int iMin = Math.min((int) ((i12 * 16.0f) / 9.0f), i11);
        View childAt = this.f79963l.getChildAt(0);
        if (this.f79972u.getParent() != null) {
            ((ViewGroup) this.f79972u.getParent()).removeView(this.f79972u);
        }
        if (this.f79967p.getParent() != null) {
            ((ViewGroup) this.f79967p.getParent()).removeView(this.f79967p);
        }
        if (childAt instanceof WebView) {
            this.f79963l.addView(this.f79967p);
            this.f79971t.getBgContainer().addView(this.f79972u);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f79963l.getLayoutParams();
            layoutParams.width = iMin;
            layoutParams.height = i12;
            this.f79963l.setLayoutParams(layoutParams);
            this.f79962k.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            mo85437H0(true);
            this.f79971t.m85614b((int) ((i11 - r2.getWidth()) - C6514d.m23592a(this, 20.0f)), (int) (((r1 - this.f79953O) - this.f79971t.getHeight()) - C6514d.m23592a(this, 50.0f)), (int) C6514d.m23592a(this, 20.0f), (int) C6514d.m23592a(this, 50.0f));
            this.f79969r.setVisibility(8);
        } else {
            this.f79963l.addView(this.f79972u);
            this.f79971t.getBgContainer().addView(this.f79967p);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f79963l.getLayoutParams();
            layoutParams2.width = iMin;
            layoutParams2.height = i12;
            this.f79963l.setLayoutParams(layoutParams2);
            this.f79962k.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            mo85437H0(true);
            this.f79971t.m85614b((int) ((i11 - r2.getWidth()) - C6514d.m23592a(this, 20.0f)), (int) (((r1 - this.f79953O) - this.f79971t.getHeight()) - C6514d.m23592a(this, 50.0f)), (int) C6514d.m23592a(this, 20.0f), (int) C6514d.m23592a(this, 50.0f));
            this.f79969r.setVisibility(8);
        }
        this.f79965n.m85917C(false).m85921G(false).m85924J(true);
    }

    /* renamed from: h7 */
    private void m85770h7() {
        this.f79947I = RkWindowStyle.NORMAL;
        int i11 = this.f79939A;
        int i12 = this.f79940B;
        int i13 = (int) ((i11 * 9.0f) / 16.0f);
        View childAt = this.f79963l.getChildAt(0);
        if (this.f79972u.getParent() != null) {
            ((ViewGroup) this.f79972u.getParent()).removeView(this.f79972u);
        }
        if (this.f79967p.getParent() != null) {
            ((ViewGroup) this.f79967p.getParent()).removeView(this.f79967p);
        }
        if (childAt instanceof TextureView) {
            this.f79963l.addView(this.f79967p);
            this.f79971t.getBgContainer().addView(this.f79972u);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f79963l.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            this.f79963l.setLayoutParams(layoutParams);
            this.f79962k.setLayoutParams(new RelativeLayout.LayoutParams(-1, i13));
            mo85437H0(true);
            this.f79969r.setVisibility(0);
            RkDragContainer rkDragContainer = this.f79971t;
            rkDragContainer.m85614b(i11 - rkDragContainer.getWidth(), i13, 0, ((i12 - this.f79953O) - i13) - this.f79971t.getHeight());
        } else {
            this.f79963l.addView(this.f79972u);
            this.f79971t.getBgContainer().addView(this.f79967p);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f79963l.getLayoutParams();
            layoutParams2.width = -1;
            layoutParams2.height = -1;
            this.f79963l.setLayoutParams(layoutParams2);
            this.f79962k.setLayoutParams(new RelativeLayout.LayoutParams(-1, this.f79961j));
            mo85437H0(true);
            this.f79969r.setVisibility(0);
            RkDragContainer rkDragContainer2 = this.f79971t;
            rkDragContainer2.m85614b(i11 - rkDragContainer2.getWidth(), i13, 0, ((i12 - this.f79953O) - i13) - this.f79971t.getHeight());
        }
        this.f79965n.m85917C(false).m85921G(true).m85924J(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i6 */
    public void m85771i6() {
        View childAt = this.f79963l.getChildAt(0);
        if (this.f79972u.getParent() != null) {
            ((ViewGroup) this.f79972u.getParent()).removeView(this.f79972u);
        }
        if (this.f79967p.getParent() != null) {
            ((ViewGroup) this.f79967p.getParent()).removeView(this.f79967p);
        }
        if (childAt instanceof WebView) {
            this.f79963l.addView(this.f79967p);
            this.f79971t.getBgContainer().addView(this.f79972u);
        } else {
            this.f79963l.addView(this.f79972u);
            this.f79971t.getBgContainer().addView(this.f79967p);
        }
        mo85437H0(true);
        this.f79965n.m85924J(true);
    }

    private void initView() {
        this.f79969r = (RelativeLayout) findViewById(C8207R.id.chat_container);
        this.f79962k = (RelativeLayout) findViewById(C8207R.id.rlo_doc);
        this.f79963l = (RelativeLayout) findViewById(C8207R.id.doc_container);
        m85791x6();
        this.f79964m = (ProgressBar) findViewById(C8207R.id.pb_loading);
        RkReplayOperationLayout rkReplayOperationLayout = (RkReplayOperationLayout) findViewById(C8207R.id.operation_layout);
        this.f79965n = rkReplayOperationLayout;
        rkReplayOperationLayout.setVisibility(0);
        this.f79965n.m85939x(this.f79976y).m85918D(false).m85919E(false).m85920F(this.f79948J ? 8 : 0);
        RkToastLayout rkToastLayout = (RkToastLayout) findViewById(C8207R.id.toast_layout);
        this.f79966o = rkToastLayout;
        rkToastLayout.setVisibility(8);
        m85789w6();
        m85793y6();
        RkReloadLayout rkReloadLayout = (RkReloadLayout) findViewById(C8207R.id.doc_reload_layout);
        this.f79973v = rkReloadLayout;
        rkReloadLayout.m85904d(C8207R.color.white);
        this.f79973v.setVisibility(8);
        RkReloadLayout rkReloadLayout2 = (RkReloadLayout) findViewById(C8207R.id.chat_reload_layout);
        this.f79974w = rkReloadLayout2;
        rkReloadLayout2.m85904d(C8207R.color.color_474c59);
        this.f79974w.setVisibility(8);
    }

    /* renamed from: j6 */
    private String m85772j6(String userAgent) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = userAgent.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = userAgent.charAt(i11);
            if (cCharAt <= 31 || cCharAt >= 127) {
                stringBuffer.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                stringBuffer.append(cCharAt);
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: k6 */
    private String m85773k6(String url) {
        try {
            URL url2 = new URL(url);
            return url2.getProtocol() + HttpConstant.SCHEME_SPLIT + url2.getHost() + "/js/share.html";
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: p6 */
    private JSONObject m85776p6(String roomId, String messageUid, String messageId, String message) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("roomId", roomId);
            jSONObject.put("sendUid", messageUid);
            jSONObject.put("messageId", messageId);
            jSONObject.put("message", message);
            return jSONObject;
        } catch (Exception e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: q6 */
    private String m85778q6(String roomId, String messageUid, String messageId, String message) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("liveParams", this.f79975x);
            jSONObject.putOpt("message", m85776p6(roomId, messageUid, messageId, message));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r6 */
    public String m85779r6(ConsoleMessage consoleMessage) {
        if (consoleMessage == null) {
            return "控制台信息为空";
        }
        return "message: " + consoleMessage.message() + "\nsourceId: " + consoleMessage.sourceId() + "\nlineNumber: " + consoleMessage.lineNumber() + "\nlevel: " + consoleMessage.messageLevel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s6 */
    public String m85781s6(WebResourceRequest request) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("request url: ");
        sb2.append(request.getUrl());
        sb2.append("\n");
        sb2.append("request url method: ");
        sb2.append(request.getMethod());
        sb2.append("\n");
        sb2.append("isForMainFrame: ");
        sb2.append(request.isForMainFrame());
        sb2.append("\n");
        if (Build.VERSION.SDK_INT >= 24) {
            sb2.append("isRedirect: ");
            sb2.append(request.isRedirect());
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t6 */
    public void m85783t6(String errorInfo) {
        this.f79974w.m85903c(((Object) this.f79974w.getErrorInfo()) + "\n" + errorInfo);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.f79940B - this.f79961j);
        layoutParams.addRule(12);
        this.f79974w.setLayoutParams(layoutParams);
        this.f79974w.setVisibility(0);
    }

    /* renamed from: u6 */
    private void m85785u6(String option, String data) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(data);
        } catch (JSONException e11) {
            e11.printStackTrace();
            jSONObject = null;
        }
        if (jSONObject == null) {
            return;
        }
        if (!"CLIENT_OPEN_URL".equals(option)) {
            if ("CLIENT_OPEN_REPORT".equals(option)) {
                m85749T6(jSONObject.optString("type"), jSONObject.optString("roomId"), jSONObject.optString("messageUid"), jSONObject.optString("messageId"), jSONObject.optString("message"));
            }
        } else {
            final String strOptString = jSONObject.optString(C37952a.f140201d);
            final int iOptInt = jSONObject.optInt("toolbarType", 2);
            final String strOptString2 = jSONObject.optString("title");
            runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.rklive.p0
                @Override // java.lang.Runnable
                public final void run() {
                    RkLiveReplayActivity.m85777q5(this.f80224a, strOptString, iOptInt, strOptString2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v6 */
    public void m85787v6(String errorInfo) {
        this.f79973v.m85903c(((Object) this.f79973v.getErrorInfo()) + "\n" + errorInfo);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.f79961j);
        layoutParams.addRule(10);
        this.f79973v.setLayoutParams(layoutParams);
        this.f79973v.setVisibility(0);
    }

    /* renamed from: x5 */
    public static /* synthetic */ void m85790x5(RkLiveReplayActivity rkLiveReplayActivity, String str) {
        WebView webView = rkLiveReplayActivity.f79972u;
        if (webView != null) {
            String str2 = "javascript:onMsgRecive('" + str + "')";
            if (C0264s.m968a(webView)) {
                NBSWebLoadInstrument.loadUrl((View) webView, str2);
            } else {
                webView.loadUrl(str2);
            }
        }
    }

    /* renamed from: y6 */
    private void m85793y6() {
        this.f79971t = (RkDragContainer) findViewById(C8207R.id.video_container);
        this.f79967p = new TextureView(this);
        this.f79971t.getBgContainer().removeAllViews();
        this.f79971t.getBgContainer().addView(this.f79967p);
        this.f79971t.setVisibility(4);
        this.f79946H.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.rklive.t0
            @Override // java.lang.Runnable
            public final void run() {
                RkLiveReplayActivity.m85725C5(this.f80253a);
            }
        }, 300L);
    }

    /* renamed from: z5 */
    public static /* synthetic */ void m85794z5(RkLiveReplayActivity rkLiveReplayActivity, boolean z11, C32518b c32518b) {
        if (c32518b != null) {
            rkLiveReplayActivity.getClass();
            if (!c32518b.m132376g() && !c32518b.m132373d()) {
                return;
            }
        }
        rkLiveReplayActivity.f79945G.removeCallbacksAndMessages(null);
        if (z11) {
            return;
        }
        rkLiveReplayActivity.f79945G.postDelayed(new RunnableC21715g1(rkLiveReplayActivity), 30000L);
    }

    /* renamed from: C6 */
    public final void m85796C6() {
        String funconfig = this.f79975x.getFunconfig();
        if (C26117w.m106865q(funconfig)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(funconfig);
            String strOptString = jSONObject.optString("userId");
            String strOptString2 = jSONObject.optString("classId");
            String strOptString3 = jSONObject.optString("courseId");
            String strOptString4 = jSONObject.optString("rt");
            String strOptString5 = jSONObject.optString("jobId");
            if (C26117w.m106852d(jSONObject.optString("livesetenc"), C33964j.m137169c(strOptString + "_" + strOptString2 + "_" + strOptString3 + "_" + strOptString4 + "_" + strOptString5 + "_Lf2ria0vt2se1t")) && !C26117w.m106865q(strOptString4)) {
                this.f79952N = Double.parseDouble(strOptString4);
            }
            this.f79948J = Boolean.parseBoolean(jSONObject.optString("isjob", "false"));
            this.f79949K = jSONObject.optInt("isNotDrag", 0);
            this.f79950L = jSONObject.optInt(C28264d.f106600ap, 0);
            this.f79951M = jSONObject.optInt("ds", 1);
        } catch (NumberFormatException e11) {
            e = e11;
            e.printStackTrace();
        } catch (JSONException e12) {
            e = e12;
            e.printStackTrace();
        }
    }

    /* renamed from: G6 */
    public final boolean m85797G6() {
        return this.f79949K == 0;
    }

    @Override // com.chaoxing.mobile.rklive.InterfaceC21719i
    /* renamed from: H0 */
    public void mo85437H0(final boolean show) {
        runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.rklive.u0
            @Override // java.lang.Runnable
            public final void run() {
                RkLiveReplayActivity.m85735J5(this.f80254a, show);
            }
        });
    }

    /* renamed from: K6 */
    public final void m85798K6() {
        if (!this.f79948J || C16632g.m64641a().m64655j() || m85733H6()) {
            return;
        }
        String funconfig = this.f79975x.getFunconfig();
        if (C26117w.m106865q(funconfig)) {
            return;
        }
        try {
            String strOptString = new JSONObject(funconfig).optString("jobFinishedUrl");
            if (C26117w.m106865q(strOptString)) {
                return;
            }
            ((InterfaceC33361a) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC33361a.class)).m135222s(strOptString).mo160392i(new C21655g());
        } catch (JSONException e11) {
            e11.printStackTrace();
            C16632g.m64641a().m64668w(false);
        }
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: O */
    public void mo85519O(boolean isPlaying) throws IllegalStateException {
        if (isPlaying) {
            m85763c7();
        } else {
            m85739M6();
        }
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: V */
    public boolean mo85524V() {
        return this.f79951M == 1;
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: X */
    public void mo85525X() {
        View childAt = this.f79963l.getChildAt(0);
        if (this.f79972u.getParent() != null) {
            ((ViewGroup) this.f79972u.getParent()).removeView(this.f79972u);
        }
        if (this.f79967p.getParent() != null) {
            ((ViewGroup) this.f79967p.getParent()).removeView(this.f79967p);
        }
        if (childAt instanceof WebView) {
            this.f79963l.addView(this.f79967p);
            this.f79971t.getBgContainer().addView(this.f79972u);
            mo85437H0(false);
            this.f79965n.m85924J(true);
            return;
        }
        this.f79963l.addView(this.f79972u);
        this.f79971t.getBgContainer().addView(this.f79967p);
        mo85437H0(true);
        this.f79965n.m85924J(true);
    }

    @Override // com.chaoxing.mobile.rklive.InterfaceC21719i
    /* renamed from: X2 */
    public void mo85450X2(String str) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e11) {
            e11.printStackTrace();
            jSONObject = null;
        }
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("option");
        if (C26117w.m106865q(strOptString)) {
            return;
        }
        String strOptString2 = jSONObject.optString("data");
        if (C26117w.m106865q(strOptString2)) {
            return;
        }
        m85785u6(strOptString, strOptString2);
    }

    @Override // com.chaoxing.mobile.rklive.InterfaceC21719i
    /* renamed from: Y1 */
    public void mo85452Y1(final String str) {
        runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.rklive.f1
            @Override // java.lang.Runnable
            public final void run() {
                RkLiveReplayActivity.m85790x5(this.f80142a, str);
            }
        });
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: b0 */
    public void mo85526b0(boolean isVideoVisible) {
        View childAt = this.f79963l.getChildAt(0);
        if (this.f79972u.getParent() != null) {
            ((ViewGroup) this.f79972u.getParent()).removeView(this.f79972u);
        }
        if (this.f79967p.getParent() != null) {
            ((ViewGroup) this.f79967p.getParent()).removeView(this.f79967p);
        }
        if (childAt instanceof WebView) {
            this.f79963l.addView(this.f79967p);
            this.f79971t.getBgContainer().addView(this.f79972u);
        } else {
            this.f79963l.addView(this.f79972u);
            this.f79971t.getBgContainer().addView(this.f79967p);
        }
        mo85437H0(true);
        this.f79971t.setVisibility(isVideoVisible ? 0 : 8);
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: k0 */
    public void mo85532k0(float deltaX) throws IllegalStateException {
        if (this.f79948J && C16632g.m64641a().m64656k()) {
            String strM86083a = C21754t1.m86083a(C16632g.m64641a().m64647b().getCurrentPosition());
            String strM86083a2 = C21754t1.m86083a(C16632g.m64641a().m64647b().getDuration());
            this.f79965n.m85915A(strM86083a + "/" + strM86083a2);
            return;
        }
        long j11 = (long) (this.f79957S + (deltaX * 60.0f));
        this.f79957S = j11;
        if (j11 < 0) {
            this.f79957S = 0L;
        }
        if (C16632g.m64641a().m64656k()) {
            if (this.f79957S > C16632g.m64641a().m64647b().getDuration()) {
                this.f79957S = C16632g.m64641a().m64647b().getDuration();
            }
            String strM86083a3 = C21754t1.m86083a(this.f79957S);
            String strM86083a4 = C21754t1.m86083a(C16632g.m64641a().m64647b().getDuration());
            if (C16632g.m64641a().m64656k()) {
                C16632g.m64641a().m64647b().seekTo(this.f79957S, true);
            }
            this.f79965n.m85915A(strM86083a3 + "/" + strM86083a4).m85940y(this.f79957S).m85941z(C16632g.m64641a().m64647b().getDuration());
        }
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    public void onBack() throws IllegalStateException {
        if (this.f79947I != RkWindowStyle.NORMAL) {
            if (this.f79821f.m85567m()) {
                this.f79821f.m85564j();
                return;
            } else {
                this.f79821f.m85563a();
                return;
            }
        }
        this.f79959U = true;
        if (C16632g.m64641a().m64656k()) {
            C21748r1.m86068d(this, this.f79975x.getLiveId(), C16632g.m64641a().m64647b().getCurrentPosition());
        }
        m85767f7();
        finish();
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: p3 */
    public boolean mo85536p3() {
        return this.f79949K == 0;
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: w */
    public void mo85539w() {
        this.f79821f.m85565k();
    }

    public RkLiveReplayActivity() {
        C21649a c21649a = null;
        this.f79941C = new C21657i(this, c21649a);
        this.f79958T = new RunnableC21656h(this, c21649a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: E5 */
    public static /* synthetic */ void m85727E5(RkLiveReplayActivity rkLiveReplayActivity, C32518b c32518b) throws IllegalStateException {
        rkLiveReplayActivity.getClass();
        if (c32518b != null && c32518b.m132376g() && !C26117w.m106865q((String) c32518b.f125855c)) {
            try {
                LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(new JSONObject((String) c32518b.f125855c).getString("data")).optString("description"), LiveParams.class);
                rkLiveReplayActivity.f79954P = liveParams.getWatchMoment() * 1000;
                rkLiveReplayActivity.f79975x.setTransferLogo(liveParams.getTransferLogo());
                if (liveParams.getDeleteInfo() != 0) {
                    rkLiveReplayActivity.m85738L6();
                } else {
                    rkLiveReplayActivity.m85802o6();
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: E6 */
    private void m85728E6() {
        this.f79953O = C6515e.m23599d(this);
        this.f79939A = C6515e.m23596a(this).getWidth();
        this.f79940B = C6515e.m23596a(this).getHeight();
        this.f79961j = (int) ((this.f79939A * 9.0f) / 16.0f);
    }

    /* renamed from: F5 */
    public static /* synthetic */ void m85729F5(RkLiveReplayActivity rkLiveReplayActivity, DialogInterface dialogInterface, int i11) {
        rkLiveReplayActivity.getClass();
        dialogInterface.dismiss();
        rkLiveReplayActivity.finish();
    }

    /* renamed from: F6 */
    private void m85730F6() {
        C16632g.m64641a().m64651f(this);
        C16632g.m64641a().m64661p(this.f79941C);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: H5 */
    public static /* synthetic */ void m85732H5(RkLiveReplayActivity rkLiveReplayActivity, C32518b c32518b) {
        rkLiveReplayActivity.getClass();
        if (c32518b != null && c32518b.m132376g()) {
            String str = (String) c32518b.f125855c;
            if (!C26117w.m106865q(str)) {
                try {
                    String string = new JSONObject(str).getString("data");
                    if (!C26117w.m106865q(string)) {
                        String string2 = new JSONObject(string).getString("viewerUrl");
                        rkLiveReplayActivity.f79977z = string2;
                        if (!C26117w.m106865q(string2)) {
                            WebView webView = rkLiveReplayActivity.f79970s;
                            if (webView != null) {
                                String str2 = rkLiveReplayActivity.f79977z;
                                if (!C0264s.m968a(webView)) {
                                    webView.loadUrl(str2);
                                } else {
                                    NBSWebLoadInstrument.loadUrl((View) webView, str2);
                                }
                            }
                            WebView webView2 = rkLiveReplayActivity.f79972u;
                            if (webView2 != null) {
                                String strM85773k6 = rkLiveReplayActivity.m85773k6(rkLiveReplayActivity.f79977z);
                                if (!C0264s.m968a(webView2)) {
                                    webView2.loadUrl(strM85773k6);
                                } else {
                                    NBSWebLoadInstrument.loadUrl((View) webView2, strM85773k6);
                                }
                            }
                        }
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* renamed from: L6 */
    private void m85738L6() throws IllegalStateException {
        m85767f7();
        this.f79946H.removeCallbacksAndMessages(null);
        m85768g6();
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24878u(C8207R.string.live_tip);
        customerDialog.m24883z(C8207R.string.live_deleted);
        customerDialog.setCancelable(false);
        customerDialog.m24867L(C8207R.string.sure, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.rklive.s0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                RkLiveReplayActivity.m85729F5(this.f80242a, dialogInterface, i11);
            }
        });
        customerDialog.show();
    }

    /* renamed from: M6 */
    private void m85739M6() throws IllegalStateException {
        if (C16632g.m64641a().m64656k() && C16632g.m64641a().m64657l()) {
            C16632g.m64641a().m64647b().pause();
        }
        this.f79965n.m85922H(false);
        if (C16632g.m64641a().m64656k() && !C16632g.m64641a().m64647b().isPlaying() && C16632g.m64641a().m64647b().getDuration() > 0 && C16632g.m64641a().m64647b().getDuration() - C16632g.m64641a().m64647b().getCurrentPosition() < 500) {
            this.f79965n.m85940y(C16632g.m64641a().m64647b().getDuration());
            this.f79957S = 0L;
            if (!this.f79959U) {
                m85798K6();
            }
            m85800X6(true);
        } else if (C16632g.m64641a().m64656k()) {
            this.f79957S = C16632g.m64641a().m64647b().getCurrentPosition();
        }
        if (C16632g.m64641a().m64656k()) {
            this.f79965n.m85941z(C16632g.m64641a().m64647b().getDuration());
        }
        m85766e7();
        m85768g6();
    }

    /* renamed from: N6 */
    private void m85740N6(String source) throws IllegalStateException {
        if (!C26117w.m106865q(source) && C16632g.m64641a().m64656k()) {
            C16632g.m64641a().m64664s(source);
            C16632g.m64641a().m64647b().prepareAsync();
            C16632g.m64641a().m64669x(true);
        }
    }

    /* renamed from: R6 */
    private void m85746R6() throws IllegalStateException {
        if (C16632g.m64641a().m64656k()) {
            C16632g.m64641a().m64647b().reload(C16632g.m64641a().m64647b().getDataSource(), false, KSYMediaPlayer.KSYReloadMode.KSY_RELOAD_MODE_ACCURATE);
        }
    }

    /* renamed from: S6 */
    private void m85747S6() {
        m85743P6();
        m85744Q6();
        m85789w6();
        m85791x6();
        WebView webView = this.f79970s;
        if (webView != null) {
            String str = this.f79977z;
            if (!C0264s.m968a(webView)) {
                webView.loadUrl(str);
            } else {
                NBSWebLoadInstrument.loadUrl((View) webView, str);
            }
        }
        WebView webView2 = this.f79972u;
        if (webView2 != null) {
            String strM85773k6 = m85773k6(this.f79977z);
            if (!C0264s.m968a(webView2)) {
                webView2.loadUrl(strM85773k6);
            } else {
                NBSWebLoadInstrument.loadUrl((View) webView2, strM85773k6);
            }
        }
    }

    /* renamed from: U6 */
    private void m85751U6() {
        if (!m85733H6()) {
            String funconfig = this.f79975x.getFunconfig();
            if (!C26117w.m106865q(funconfig)) {
                try {
                    JSONObject jSONObject = new JSONObject(funconfig);
                    String strOptString = jSONObject.optString("userId");
                    String strOptString2 = jSONObject.optString("courseId");
                    String strOptString3 = jSONObject.optString("knowledgeId");
                    String strOptString4 = jSONObject.optString("jobId");
                    String strOptString5 = jSONObject.optString("classId");
                    if (!Boolean.parseBoolean(jSONObject.optString("isjob", "false"))) {
                        return;
                    }
                    ((InterfaceC33361a) C32535s.m132431c("https://zhibo.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135214k(Long.parseLong(strOptString2), strOptString3, strOptString4, this.f79975x.getLiveId(), Long.parseLong(strOptString), Long.parseLong(strOptString5)).observe(this, new Observer() { // from class: com.chaoxing.mobile.rklive.x0
                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object obj) {
                            RkLiveReplayActivity.m85775n5((C32518b) obj);
                        }
                    });
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V6 */
    public void m85753V6() {
        String pic;
        String name;
        String str;
        String courseId;
        if (!m85733H6() && !AccountManager.m97946E().m98012c0()) {
            InterfaceC33361a interfaceC33361a = (InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class);
            String streamName = this.f79975x.getStreamName();
            String vdoid = this.f79975x.getVdoid();
            String puid = AccountManager.m97946E().m97969F().getPuid();
            String funconfig = "";
            if (C26117w.m106865q(AccountManager.m97946E().m97969F().getPic())) {
                pic = "";
            } else {
                pic = AccountManager.m97946E().m97969F().getPic();
            }
            if (C26117w.m106865q(AccountManager.m97946E().m97969F().getName())) {
                name = "";
            } else {
                name = AccountManager.m97946E().m97969F().getName();
            }
            if (C16632g.m64641a().m64653h()) {
                str = "0";
            } else {
                str = "1";
            }
            if (C26117w.m106865q(this.f79975x.getCourseId())) {
                courseId = "";
            } else {
                courseId = this.f79975x.getCourseId();
            }
            if (!C26117w.m106865q(this.f79975x.getFunconfig())) {
                funconfig = this.f79975x.getFunconfig();
            }
            interfaceC33361a.m135225v(streamName, vdoid, puid, pic, name, str, courseId, funconfig).observe(this, new Observer() { // from class: com.chaoxing.mobile.rklive.y0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    RkLiveReplayActivity.m85788w5(this.f80308a, (C32518b) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y6 */
    public void m85757Y6() throws IllegalStateException, SecurityException, IllegalArgumentException {
        try {
            if (C16632g.m64641a().m64656k()) {
                C16632g.m64641a().m64647b().softReset();
                C16632g.m64641a().m64647b().setDataSource(C16632g.m64641a().m64647b().getDataSource());
                C16632g.m64641a().m64647b().prepareAsync();
                if (this.f79968q != null) {
                    C16632g.m64641a().m64647b().setSurface(this.f79968q);
                }
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: f7 */
    private void m85767f7() throws IllegalStateException {
        C16632g.m64641a().m64669x(false);
        C16632g.m64641a().m64670y(false);
        if (C16632g.m64641a().m64656k()) {
            C16632g.m64641a().m64647b().stop();
        }
    }

    private void init() throws IllegalStateException {
        m85795z6();
        initView();
        m85726D6();
        m85730F6();
        m85740N6(this.f79975x.getDownUrl().getM3u8Url());
        m85801n6();
        m85774m6();
        m85799W6();
        m85751U6();
    }

    /* renamed from: m6 */
    private void m85774m6() {
        if (m85733H6()) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135220q(this.f79975x.getStreamName(), this.f79975x.getVdoid()).observe(this, new Observer() { // from class: com.chaoxing.mobile.rklive.z0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws IllegalStateException {
                RkLiveReplayActivity.m85727E5(this.f80310a, (C32518b) obj);
            }
        });
    }

    /* renamed from: q5 */
    public static /* synthetic */ void m85777q5(RkLiveReplayActivity rkLiveReplayActivity, String str, int i11, String str2) {
        rkLiveReplayActivity.getClass();
        C32300a.m131644a().m131646b().mo4595a(rkLiveReplayActivity, new WebLink().setUrl(str).setToolbarType(i11).setTitle(str2));
    }

    /* renamed from: s5 */
    public static /* synthetic */ void m85780s5(RkLiveReplayActivity rkLiveReplayActivity) throws IllegalStateException {
        rkLiveReplayActivity.getClass();
        if (C16632g.m64641a().m64656k()) {
            C16632g.m64641a().m64647b().seekTo(rkLiveReplayActivity.f79955Q, true);
        }
    }

    /* renamed from: t5 */
    public static /* synthetic */ void m85782t5(RkLiveReplayActivity rkLiveReplayActivity) {
        rkLiveReplayActivity.m85747S6();
        rkLiveReplayActivity.f79973v.setVisibility(8);
        rkLiveReplayActivity.f79974w.setVisibility(8);
    }

    /* renamed from: u5 */
    public static /* synthetic */ void m85784u5(RkLiveReplayActivity rkLiveReplayActivity) throws IllegalStateException {
        rkLiveReplayActivity.getClass();
        if (C16632g.m64641a().m64656k()) {
            C16632g.m64641a().m64647b().seekTo(rkLiveReplayActivity.f79955Q, true);
        }
    }

    /* renamed from: v5 */
    public static /* synthetic */ void m85786v5(RkLiveReplayActivity rkLiveReplayActivity) {
        rkLiveReplayActivity.m85747S6();
        rkLiveReplayActivity.f79973v.setVisibility(8);
        rkLiveReplayActivity.f79974w.setVisibility(8);
    }

    /* renamed from: w5 */
    public static /* synthetic */ void m85788w5(RkLiveReplayActivity rkLiveReplayActivity, C32518b c32518b) {
        rkLiveReplayActivity.getClass();
        if (c32518b != null) {
            if (c32518b.m132376g()) {
                C16632g.m64641a().m64666u(false);
                rkLiveReplayActivity.f79944F.removeCallbacksAndMessages(null);
                rkLiveReplayActivity.f79944F.postDelayed(rkLiveReplayActivity.f79956R, 30000L);
            } else if (c32518b.m132373d()) {
                rkLiveReplayActivity.f79944F.removeCallbacksAndMessages(null);
                rkLiveReplayActivity.f79944F.postDelayed(rkLiveReplayActivity.f79956R, 30000L);
            }
        }
    }

    /* renamed from: w6 */
    private void m85789w6() {
        m85723A6();
        this.f79970s.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f79969r.removeAllViews();
        this.f79969r.addView(this.f79970s);
    }

    /* renamed from: x6 */
    private void m85791x6() {
        m85724B6();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (this.f79963l.getChildCount() == 0) {
            this.f79963l.removeAllViews();
            this.f79963l.addView(this.f79972u, layoutParams);
            this.f79962k.setLayoutParams(new RelativeLayout.LayoutParams(-1, this.f79961j));
            return;
        }
        this.f79971t.getBgContainer().addView(this.f79972u, layoutParams);
    }

    /* renamed from: z6 */
    private void m85795z6() {
        this.f79975x = (LiveParams) getIntent().getParcelableExtra(RkBaseLiveActivity.f79814h);
        if (!m85733H6()) {
            this.f79975x.setViewerUrl(this.f79977z);
        }
        this.f79976y = getIntent().getStringExtra("title");
        m85796C6();
        m85728E6();
    }

    @Override // com.chaoxing.mobile.rklive.RkToastLayout.InterfaceC21691a
    /* renamed from: K3 */
    public void mo85440K3() throws IllegalStateException {
        m85767f7();
        finish();
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: S3 */
    public void mo85521S3(float speed) throws IllegalStateException {
        if (C16632g.m64641a().m64656k()) {
            C16632g.m64641a().m64647b().setSpeed(speed);
            C16632g.m64641a().m64647b().prepareAsync();
        }
    }

    /* renamed from: X6 */
    public final void m85800X6(final boolean z11) {
        long j11;
        long jFloor;
        if (m85733H6() || !this.f79948J || !C16632g.m64641a().m64656k()) {
            return;
        }
        long currentPosition = 0;
        if (!z11) {
            if (C16632g.m64641a().m64656k()) {
                jFloor = (long) Math.floor(C16632g.m64641a().m64647b().getCurrentPosition() / 1000.0d);
            } else {
                jFloor = 0;
            }
            if (jFloor == 0) {
                this.f79945G.removeCallbacksAndMessages(null);
                this.f79945G.postDelayed(new RunnableC21715g1(this), 30000L);
                return;
            }
            j11 = jFloor;
        } else {
            j11 = 0;
        }
        if (C16632g.m64641a().m64656k()) {
            String liveId = this.f79975x.getLiveId();
            if (!z11) {
                currentPosition = C16632g.m64641a().m64647b().getCurrentPosition();
            }
            C21748r1.m86068d(this, liveId, currentPosition);
        }
        ((InterfaceC33361a) C32535s.m132431c("https://zhibo.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135206c(this.f79975x.getLiveId(), this.f79975x.getStreamName(), this.f79975x.getVdoid(), j11, this.f79948J ? 1 : 0).observe(this, new Observer() { // from class: com.chaoxing.mobile.rklive.q0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RkLiveReplayActivity.m85794z5(this.f80235a, z11, (C32518b) obj);
            }
        });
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
        if (this.f79947I == RkWindowStyle.LARGE) {
            return;
        }
        m85769g7();
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: f2 */
    public void mo85529f2(long progress) throws IllegalStateException {
        if (m85797G6()) {
            if (C16632g.m64641a().m64656k() && !C16632g.m64641a().m64647b().isPlaying() && C16632g.m64641a().m64647b().getDuration() > 0 && C16632g.m64641a().m64647b().getDuration() - progress < 500) {
                this.f79957S = 0L;
            } else {
                this.f79957S = progress;
            }
            if (C16632g.m64641a().m64656k()) {
                C16632g.m64641a().m64647b().seekTo(progress, true);
                this.f79965n.m85940y(progress).m85941z(C16632g.m64641a().m64647b().getDuration());
            }
        }
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity
    /* renamed from: f5 */
    public void mo85462f5(boolean isConnected, boolean isMobileNetwork) throws IllegalStateException, SecurityException, IllegalArgumentException {
        super.mo85462f5(isConnected, isMobileNetwork);
        if (!isConnected) {
            this.f79965n.setVisibility(8);
            this.f79966o.m85971b(C8207R.string.cc_no_network).m85973d(C8207R.string.cc_reload);
            this.f79966o.setVisibility(0);
            this.f79960V = false;
            m85739M6();
            return;
        }
        if (isMobileNetwork) {
            this.f79965n.setVisibility(8);
            this.f79966o.m85971b(C8207R.string.cc_is_wifi).m85973d(C8207R.string.cc_go_on);
            this.f79966o.setVisibility(0);
            this.f79960V = false;
            m85739M6();
            return;
        }
        this.f79965n.setVisibility(0);
        this.f79966o.setVisibility(8);
        this.f79960V = true;
        m85763c7();
        if (C16632g.m64641a().m64658m()) {
            m85757Y6();
        }
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity
    /* renamed from: g5 */
    public void mo85463g5() {
        super.mo85463g5();
        if (this.f79947I == RkWindowStyle.NORMAL) {
            return;
        }
        m85770h7();
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public int getBaseStatusBarColor() {
        return getResources().getColor(C8207R.color.black);
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity
    /* renamed from: h5 */
    public void mo85465h5() {
        super.mo85465h5();
        if (this.f79947I == RkWindowStyle.LARGE) {
            return;
        }
        m85769g7();
    }

    @Override // com.chaoxing.mobile.rklive.RkReplayOperationLayout.InterfaceC21683d
    /* renamed from: j0 */
    public void mo85531j0() {
        if (!AccountManager.m97946E().m98012c0() && !m85733H6()) {
            this.f79975x.setViewerUrl(this.f79977z);
            Attachment attachmentM51838a0 = C13449m.m51838a0(this.f79975x, this.f79976y);
            SourceData sourceData = new SourceData();
            sourceData.setSourceType(9);
            sourceData.setChatAttachment(attachmentM51838a0);
            C13449m.m51823M(this, sourceData);
        }
    }

    /* renamed from: n6 */
    public final void m85801n6() {
        if (m85733H6()) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132431c("https://zhibo.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135215l(this.f79975x.getLiveId()).observe(this, new Observer() { // from class: com.chaoxing.mobile.rklive.d1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RkLiveReplayActivity.m85732H5(this.f80135a, (C32518b) obj);
            }
        });
    }

    /* renamed from: o6 */
    public final void m85802o6() {
        if (m85733H6()) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132429a().m135171f(3000L).m135168c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135210g(this.f79975x.getStreamName()).observe(this, new Observer() { // from class: com.chaoxing.mobile.rklive.e1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws IllegalStateException {
                RkLiveReplayActivity.m85731G5(this.f80138a, (C32518b) obj);
            }
        });
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() throws IllegalStateException {
        onBack();
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws IllegalStateException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        getWindow().addFlags(128);
        setContentView(C8207R.layout.activity_rk_replay);
        init();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity, com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m85743P6();
        m85744Q6();
        this.f79946H.removeCallbacksAndMessages(null);
        m85768g6();
        C16632g.m64641a().m64646E(this.f79941C);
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
        m85739M6();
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
        m85763c7();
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

    /* renamed from: n5 */
    public static /* synthetic */ void m85775n5(C32518b c32518b) {
    }

    @Override // com.chaoxing.mobile.rklive.InterfaceC21719i
    /* renamed from: L2 */
    public void mo85441L2(boolean isPushOk) {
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
