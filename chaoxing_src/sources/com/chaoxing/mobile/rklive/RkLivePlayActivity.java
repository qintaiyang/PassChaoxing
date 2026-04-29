package com.chaoxing.mobile.rklive;

import android.annotation.SuppressLint;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.util.Base64;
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
import android.widget.TextView;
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
import com.chaoxing.mobile.live.C16622e;
import com.chaoxing.mobile.live.C16636g3;
import com.chaoxing.mobile.live.InterfaceC16627f;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.rklive.RkDragContainer;
import com.chaoxing.mobile.rklive.RkLivePlayActivity;
import com.chaoxing.mobile.rklive.RkPlayOperationLayout;
import com.chaoxing.mobile.rklive.RkReloadLayout;
import com.chaoxing.mobile.rklive.RkToastLayout;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.webkit.WebLink;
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
import com.rongkecloud.multiVoice.RKCloudMeeting;
import com.rongkecloud.multiVoice.RKCloudMeetingRole;
import com.rongkecloud.multiVoice.RKCloudMeetingType;
import com.rongkecloud.multiVoice.RKCloudVMRslType;
import com.rongkecloud.multiVoice.interfaces.RKCloudMeetingStateCallBack;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.interfaces.InitCallBack;
import cu.C32300a;
import de.C32518b;
import de.C32535s;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import ng.C37952a;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.C0112b;
import p1063wv.C41243d;
import p1082xd.C41380a;
import p20.C38875b;
import p20.C38876c;
import p517di.C32600h;
import p603gj.InterfaceC33361a;
import p664iw.C34979o;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RkLivePlayActivity extends RkBaseLiveActivity implements InterfaceC21719i, RkPlayOperationLayout.InterfaceC21678e, RkToastLayout.InterfaceC21691a {

    /* renamed from: V */
    public static final int f79885V = 3856;

    /* renamed from: A */
    public String f79886A;

    /* renamed from: B */
    public String f79887B;

    /* renamed from: C */
    public int f79888C;

    /* renamed from: D */
    public int f79889D;

    /* renamed from: E */
    public final InterfaceC16627f f79890E;

    /* renamed from: L */
    public C38876c f79897L;

    /* renamed from: M */
    public C21645i f79898M;

    /* renamed from: N */
    public int f79899N;

    /* renamed from: T */
    public final RunnableC21647k f79905T;

    /* renamed from: k */
    public RelativeLayout f79908k;

    /* renamed from: l */
    public RelativeLayout f79909l;

    /* renamed from: m */
    public ProgressBar f79910m;

    /* renamed from: n */
    public RkPlayOperationLayout f79911n;

    /* renamed from: o */
    public RkToastLayout f79912o;

    /* renamed from: p */
    public TextureView f79913p;

    /* renamed from: q */
    public SurfaceTexture f79914q;

    /* renamed from: r */
    public Surface f79915r;

    /* renamed from: s */
    public RelativeLayout f79916s;

    /* renamed from: t */
    public WebView f79917t;

    /* renamed from: u */
    public RkDragContainer f79918u;

    /* renamed from: v */
    public WebView f79919v;

    /* renamed from: w */
    public TextView f79920w;

    /* renamed from: x */
    public RkReloadLayout f79921x;

    /* renamed from: y */
    public RkReloadLayout f79922y;

    /* renamed from: z */
    public LiveParams f79923z;

    /* renamed from: j */
    public int f79907j = 600;

    /* renamed from: F */
    public final C21743q f79891F = new C21743q();

    /* renamed from: G */
    public final Handler f79892G = new Handler();

    /* renamed from: H */
    public final Handler f79893H = new Handler();

    /* renamed from: I */
    public final Handler f79894I = new Handler();

    /* renamed from: J */
    public final Handler f79895J = new Handler();

    /* renamed from: K */
    public RkWindowStyle f79896K = RkWindowStyle.NORMAL;

    /* renamed from: O */
    public final CountDownTimer f79900O = new CountDownTimerC21642f(60000, 1000);

    /* renamed from: P */
    public final Runnable f79901P = new Runnable() { // from class: com.chaoxing.mobile.rklive.d0
        @Override // java.lang.Runnable
        public final void run() {
            this.f80134a.m85711o7();
        }
    };

    /* renamed from: Q */
    public final Runnable f79902Q = new Runnable() { // from class: com.chaoxing.mobile.rklive.e0
        @Override // java.lang.Runnable
        public final void run() {
            this.f80137a.m85657Z6();
        }
    };

    /* renamed from: R */
    public int f79903R = 0;

    /* renamed from: S */
    public long f79904S = 0;

    /* renamed from: U */
    public boolean f79906U = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.RkLivePlayActivity$a */
    public class C21637a extends C34979o {
        public C21637a() {
        }

        @Override // p664iw.C34979o, android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
            RkLivePlayActivity.this.m85699F6("聊天页面崩溃");
            C6335d.m22919d().m23008u().mo22954v("直播观看聊天页面onRenderProcessGone，puid: " + AccountManager.m97946E().m97969F().getPuid());
            return super.onRenderProcessGone(view, detail);
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            C6335d.m22919d().m23008u().mo22905d(C21707e.f80136a, "直播观看聊天页面资源加载，url: " + url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            C6335d.m22919d().m23008u().mo22905d(C21707e.f80136a, "直播观看聊天页面加载结束，url: " + url);
            if (RkLivePlayActivity.this.f79917t != null) {
                WebView webView = RkLivePlayActivity.this.f79917t;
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
            C6335d.m22919d().m23008u().mo22905d(C21707e.f80136a, "直播观看聊天页面加载开始，url: " + url);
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
            String str2 = "直播观看：\n当前页面：聊天页面\n" + string + "\n" + str + "\n" + RkLivePlayActivity.this.m85698E6(request);
            if (i11 >= 23) {
                RkLivePlayActivity.this.m85699F6("聊天页面出错：\n" + str + "\n" + request.getUrl());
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
    /* renamed from: com.chaoxing.mobile.rklive.RkLivePlayActivity$b */
    public class C21638b extends WebChromeClient {
        public C21638b() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            String strM85696D6 = RkLivePlayActivity.this.m85696D6(consoleMessage);
            C6335d.m22919d().m23008u().mo22905d(C21707e.f80136a, "直播观看聊天页面控制台信息：" + strM85696D6);
            return super.onConsoleMessage(consoleMessage);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView view, int newProgress) {
            super.onProgressChanged(view, newProgress);
            if (newProgress % 10 == 0) {
                C6335d.m22919d().m23008u().mo22905d(C21707e.f80136a, "直播观看聊天页面加载进度：" + newProgress);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.RkLivePlayActivity$c */
    public class C21639c extends C34979o {
        public C21639c() {
        }

        @Override // p664iw.C34979o, android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
            RkLivePlayActivity.this.m85701H6("文档页面崩溃");
            C6335d.m22919d().m23008u().mo22954v("直播观看文档页面onRenderProcessGone，puid: " + AccountManager.m97946E().m97969F().getPuid());
            return super.onRenderProcessGone(view, detail);
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            C6335d.m22919d().m23008u().mo22905d(C21707e.f80136a, "直播观看文档页面资源加载：url: " + url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            C6335d.m22919d().m23008u().mo22905d(C21707e.f80136a, "直播观看文档页面加载结束，url: " + url);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            C6335d.m22919d().m23008u().mo22905d(C21707e.f80136a, "直播观看文档页面加载开始，url: " + url);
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
            String str2 = "直播观看：\n当前页面：文档页面\n" + string + "\n" + str + "\n" + RkLivePlayActivity.this.m85698E6(request);
            if (i11 >= 23) {
                RkLivePlayActivity.this.m85701H6("文档页面出错: \n" + str + "\n" + request.getUrl());
            }
            C6335d.m22919d().m23008u().mo22905d(C21707e.f80136a, str2);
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
    /* renamed from: com.chaoxing.mobile.rklive.RkLivePlayActivity$d */
    public class C21640d extends WebChromeClient {
        public C21640d() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            String strM85696D6 = RkLivePlayActivity.this.m85696D6(consoleMessage);
            C6335d.m22919d().m23008u().mo22905d(C21707e.f80136a, "直播观看聊天页面控制台信息：" + strM85696D6);
            return super.onConsoleMessage(consoleMessage);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView view, int newProgress) {
            super.onProgressChanged(view, newProgress);
            if (newProgress % 10 == 0) {
                C6335d.m22919d().m23008u().mo22905d(C21707e.f80136a, "直播观看聊天页面加载进度：" + newProgress);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkLivePlayActivity$e */
    public class TextureViewSurfaceTextureListenerC21641e implements TextureView.SurfaceTextureListener {
        public TextureViewSurfaceTextureListenerC21641e() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int width, int height) {
            RkLivePlayActivity.this.f79914q = surfaceTexture;
            if (RkLivePlayActivity.this.f79915r == null) {
                RkLivePlayActivity.this.f79915r = new Surface(RkLivePlayActivity.this.f79914q);
                if (C16622e.m64612a().m64623j()) {
                    C16622e.m64612a().m64615b().setSurface(RkLivePlayActivity.this.f79915r);
                }
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            if (C16622e.m64612a().m64623j()) {
                C16622e.m64612a().m64615b().setSurface(null);
            }
            if (RkLivePlayActivity.this.f79915r != null) {
                RkLivePlayActivity.this.f79915r.release();
                RkLivePlayActivity.this.f79915r = null;
            }
            RkLivePlayActivity.this.f79914q = null;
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
    /* renamed from: com.chaoxing.mobile.rklive.RkLivePlayActivity$f */
    public class CountDownTimerC21642f extends CountDownTimer {
        public CountDownTimerC21642f(long millisInFuture, long countDownInterval) {
            super(millisInFuture, countDownInterval);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            RkLivePlayActivity.this.m85697D7(0);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkLivePlayActivity$g */
    public class C21643g implements InitCallBack {

        /* renamed from: a */
        public final /* synthetic */ String f79930a;

        public C21643g(final String val$roomId) {
            this.f79930a = val$roomId;
        }

        @Override // com.rongkecloud.sdkbase.interfaces.InitCallBack
        public void onFail(int what) {
            RkLivePlayActivity.this.getWeakHandler().post(new Runnable() { // from class: com.chaoxing.mobile.rklive.n0
                @Override // java.lang.Runnable
                public final void run() {
                    RkLivePlayActivity.C21643g c21643g = this.f80209a;
                    C6518a.m23606k(RkLivePlayActivity.this.getApplicationContext(), RkLivePlayActivity.this.getApplicationContext().getResources().getString(C8207R.string.ys_init_error)).m23623s();
                }
            });
        }

        /* renamed from: a */
        public static /* synthetic */ void m85720a() {
            if (C16622e.m64612a().m64623j()) {
                C16622e.m64612a().m64615b().setPlayerMute(1);
            }
        }

        @Override // com.rongkecloud.sdkbase.interfaces.InitCallBack
        public void onSuccess() {
            RKCloudMeeting.init();
            RkLivePlayActivity.this.getWeakHandler().post(new Runnable() { // from class: com.chaoxing.mobile.rklive.o0
                @Override // java.lang.Runnable
                public final void run() {
                    RkLivePlayActivity.C21643g.m85720a();
                }
            });
            RkLivePlayActivity.this.m85714s6(this.f79930a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkLivePlayActivity$h */
    public class C21644h implements RKCloudMeetingStateCallBack {
        @Override // com.rongkecloud.multiVoice.interfaces.RKCloudMeetingStateCallBack
        public void onCallStateCallback(int state, int stateReason) {
            if (state == 3) {
                RkLivePlayActivity.this.m85710n6();
                RkLivePlayActivity.this.m85697D7(2);
            } else {
                if (state != 4) {
                    return;
                }
                RkLivePlayActivity.this.m85697D7(0);
                if (C16622e.m64612a().m64623j()) {
                    C16622e.m64612a().m64615b().setPlayerMute(0);
                }
                RKCloudMeeting.unInit();
                RKCloud.unInit();
            }
        }

        public C21644h() {
        }

        @Override // com.rongkecloud.multiVoice.interfaces.RKCloudMeetingStateCallBack
        public void onConfStateChangeCallBack(int i11) {
        }

        @Override // com.rongkecloud.multiVoice.interfaces.RKCloudMeetingStateCallBack
        public void onConfStateSYNCallBack() {
        }

        @Override // com.rongkecloud.multiVoice.interfaces.RKCloudMeetingStateCallBack
        public void onConfControlResultCallBack(int i11, int i12) {
        }

        @Override // com.rongkecloud.multiVoice.interfaces.RKCloudMeetingStateCallBack
        public void onConfMemberStateChangeCallBack(String account, int state) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkLivePlayActivity$i */
    public class C21645i extends BroadcastReceiver {
        public C21645i() {
        }

        public /* synthetic */ C21645i(RkLivePlayActivity rkLivePlayActivity, C21637a c21637a) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.HEADSET_PLUG".equals(intent.getAction()) && RkLivePlayActivity.this.f79920w.getTag() != null && ((Integer) RkLivePlayActivity.this.f79920w.getTag()).intValue() == 2 && intent.hasExtra("state")) {
                int intExtra = intent.getIntExtra("state", 0);
                if (intExtra == 0) {
                    RkLivePlayActivity.this.m85717x7(true);
                } else if (intExtra == 1) {
                    RkLivePlayActivity.this.m85717x7(false);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkLivePlayActivity$j */
    public class C21646j implements InterfaceC16627f {
        public C21646j() {
        }

        public /* synthetic */ C21646j(RkLivePlayActivity rkLivePlayActivity, C21637a c21637a) {
            this();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: n */
        public void mo63950n() {
            RkLivePlayActivity.this.m85657Z6();
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: o */
        public void mo63951o(int errorCode, int extra) throws IllegalStateException, SecurityException, IllegalArgumentException {
            if (errorCode != -10002 && errorCode != -10004) {
                RkLivePlayActivity.this.m85657Z6();
                RkLivePlayActivity.this.m85677p7();
                return;
            }
            RkLivePlayActivity.this.f79912o.m85972c(RkLivePlayActivity.this.getResources().getString(C8207R.string.cc_connect_error) + errorCode).m85973d(C8207R.string.cc_reload);
            RkLivePlayActivity.this.f79912o.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        public void onPrepared() throws IllegalStateException {
            RkLivePlayActivity.this.f79910m.setVisibility(8);
            if (C16622e.m64612a().m64623j()) {
                C16622e.m64612a().m64613A(C16622e.m64612a().m64615b().getVideoWidth());
                C16622e.m64612a().m64639z(C16622e.m64612a().m64615b().getVideoHeight());
                C6335d.m22919d().mo22905d(C21707e.f80136a, "Video Width : " + C16622e.m64612a().m64618e() + " Height : " + C16622e.m64612a().m64617d());
                C16622e.m64612a().m64615b().setVideoScalingMode(2);
                if (RkLivePlayActivity.this.f79906U) {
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
            RkLivePlayActivity.this.f79910m.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: r */
        public void mo63954r() {
            RkLivePlayActivity.this.f79910m.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: p */
        public void mo63952p() {
            if (C16622e.m64612a().m64625l()) {
                RkLivePlayActivity.this.f79910m.setVisibility(0);
            }
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16627f
        /* renamed from: s */
        public void mo63955s() {
            if (C16622e.m64612a().m64625l()) {
                RkLivePlayActivity.this.f79910m.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.RkLivePlayActivity$k */
    public class RunnableC21647k implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC21647k() {
        }

        public /* synthetic */ RunnableC21647k(RkLivePlayActivity rkLivePlayActivity, C21637a c21637a) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            RkLivePlayActivity.m85653X5(RkLivePlayActivity.this);
            RkLivePlayActivity.this.f79920w.setText(C16636g3.m64673a(RkLivePlayActivity.this.f79904S * 1000));
            RkLivePlayActivity.this.m85713r7();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkLivePlayActivity$l */
    public static final class C21648l {

        /* renamed from: a */
        public static final int f79935a = 0;

        /* renamed from: b */
        public static final int f79936b = 1;

        /* renamed from: c */
        public static final int f79937c = 2;

        /* renamed from: d */
        public static final int f79938d = 3;
    }

    @Override // com.chaoxing.mobile.rklive.RkPlayOperationLayout.InterfaceC21678e
    /* renamed from: I2 */
    public boolean mo85438I2(String msg) {
        return false;
    }

    @Override // com.chaoxing.mobile.rklive.InterfaceC21719i
    /* renamed from: I3 */
    public void mo85439I3() {
        m85697D7(0);
    }

    @Override // com.chaoxing.mobile.rklive.RkToastLayout.InterfaceC21691a
    /* renamed from: S2 */
    public void mo85445S2(int operationAction) throws IllegalStateException, Resources.NotFoundException {
        if (2 == operationAction) {
            this.f79906U = true;
            m85684u7();
        } else if (1 == operationAction) {
            this.f79906U = true;
            m85670i7();
        } else if (3 == operationAction) {
            m85679r6();
        }
        this.f79912o.setVisibility(8);
        this.f79911n.setVisibility(0);
    }

    @Override // com.chaoxing.mobile.rklive.InterfaceC21719i
    /* renamed from: w4 */
    public void mo85478w4(int status) {
        if (status == 1) {
            m85697D7(0);
            return;
        }
        if (RKCloud.isSDKInitSuccess()) {
            RKCloudMeeting.rkCloudMeetingManager.hangup();
        }
        m85697D7(3);
        if (C16622e.m64612a().m64623j()) {
            C16622e.m64612a().m64615b().setPlayerMute(0);
        }
    }

    /* renamed from: C6 */
    private String m85627C6() {
        if (m85705W6()) {
            return "";
        }
        String viewerUrl = this.f79923z.getViewerUrl();
        if (C26117w.m106865q(viewerUrl)) {
            return "";
        }
        try {
            String query = new URL(viewerUrl).getQuery();
            if (C26117w.m106865q(query)) {
                return viewerUrl + "?info=" + m85690x6();
            }
            StringBuilder sb2 = new StringBuilder();
            boolean z11 = false;
            for (String str : query.split("&")) {
                if (str.indexOf("info=") == 0) {
                    sb2.append("info=");
                    sb2.append(m85690x6());
                    sb2.append("&");
                    z11 = true;
                } else {
                    sb2.append(str);
                    sb2.append("&");
                }
            }
            if (z11) {
                return viewerUrl.split("\\?")[0] + "?" + sb2.substring(0, sb2.length() - 1);
            }
            return viewerUrl + "&info=" + m85690x6();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: E7 */
    private void m85629E7() throws Resources.NotFoundException {
        this.f79896K = RkWindowStyle.LARGE;
        int i11 = this.f79889D;
        int i12 = this.f79888C - this.f79899N;
        int iMin = Math.min((int) ((i12 * 16.0f) / 9.0f), i11);
        View childAt = this.f79909l.getChildAt(0);
        if (this.f79919v.getParent() != null) {
            ((ViewGroup) this.f79919v.getParent()).removeView(this.f79919v);
        }
        if (this.f79913p.getParent() != null) {
            ((ViewGroup) this.f79913p.getParent()).removeView(this.f79913p);
        }
        if (childAt instanceof WebView) {
            this.f79909l.addView(this.f79913p);
            this.f79918u.getBgContainer().addView(this.f79919v);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f79909l.getLayoutParams();
            layoutParams.width = iMin;
            layoutParams.height = i12;
            this.f79909l.setLayoutParams(layoutParams);
            this.f79908k.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            mo85437H0(true);
            this.f79918u.m85614b((int) ((i11 - r2.getWidth()) - C6514d.m23592a(this, 20.0f)), (int) (((r1 - this.f79899N) - this.f79918u.getHeight()) - C6514d.m23592a(this, 50.0f)), (int) C6514d.m23592a(this, 20.0f), (int) C6514d.m23592a(this, 50.0f));
            this.f79916s.setVisibility(8);
        } else {
            this.f79909l.addView(this.f79919v);
            this.f79918u.getBgContainer().addView(this.f79913p);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f79909l.getLayoutParams();
            layoutParams2.width = iMin;
            layoutParams2.height = i12;
            this.f79909l.setLayoutParams(layoutParams2);
            this.f79908k.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            mo85437H0(true);
            this.f79918u.m85614b((int) ((i11 - r2.getWidth()) - C6514d.m23592a(this, 20.0f)), (int) (((r1 - this.f79899N) - this.f79918u.getHeight()) - C6514d.m23592a(this, 50.0f)), (int) C6514d.m23592a(this, 20.0f), (int) C6514d.m23592a(this, 50.0f));
            this.f79916s.setVisibility(8);
        }
        this.f79911n.m85871A(false).m85873C(false).m85875E(false).m85878H(false).m85877G(false).m85876F(false).m85881K(true);
    }

    /* renamed from: F5 */
    public static /* synthetic */ void m85630F5(RkLivePlayActivity rkLivePlayActivity) {
        RkDragContainer rkDragContainer = rkLivePlayActivity.f79918u;
        int width = rkLivePlayActivity.f79888C - rkDragContainer.getWidth();
        int i11 = rkLivePlayActivity.f79907j;
        rkDragContainer.m85614b(width, i11, 0, ((rkLivePlayActivity.f79889D - rkLivePlayActivity.f79899N) - i11) - rkLivePlayActivity.f79918u.getHeight());
        rkLivePlayActivity.f79918u.setVisibility(0);
    }

    /* renamed from: F7 */
    private void m85631F7() throws Resources.NotFoundException {
        this.f79896K = RkWindowStyle.NORMAL;
        int i11 = this.f79888C;
        int i12 = this.f79889D;
        int i13 = (int) ((i11 * 9.0f) / 16.0f);
        View childAt = this.f79909l.getChildAt(0);
        if (this.f79919v.getParent() != null) {
            ((ViewGroup) this.f79919v.getParent()).removeView(this.f79919v);
        }
        if (this.f79913p.getParent() != null) {
            ((ViewGroup) this.f79913p.getParent()).removeView(this.f79913p);
        }
        if (childAt instanceof TextureView) {
            this.f79909l.addView(this.f79913p);
            this.f79918u.getBgContainer().addView(this.f79919v);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f79909l.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            this.f79909l.setLayoutParams(layoutParams);
            this.f79908k.setLayoutParams(new RelativeLayout.LayoutParams(-1, i13));
            mo85437H0(true);
            this.f79916s.setVisibility(0);
            RkDragContainer rkDragContainer = this.f79918u;
            rkDragContainer.m85614b(i11 - rkDragContainer.getWidth(), i13, 0, ((i12 - this.f79899N) - i13) - this.f79918u.getHeight());
        } else {
            this.f79909l.addView(this.f79919v);
            this.f79918u.getBgContainer().addView(this.f79913p);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f79909l.getLayoutParams();
            layoutParams2.width = -1;
            layoutParams2.height = -1;
            this.f79909l.setLayoutParams(layoutParams2);
            this.f79908k.setLayoutParams(new RelativeLayout.LayoutParams(-1, i13));
            mo85437H0(true);
            this.f79916s.setVisibility(0);
            RkDragContainer rkDragContainer2 = this.f79918u;
            rkDragContainer2.m85614b(i11 - rkDragContainer2.getWidth(), i13, 0, ((i12 - this.f79899N) - i13) - this.f79918u.getHeight());
        }
        this.f79911n.m85871A(false).m85873C(false).m85875E(false).m85878H(true).m85877G(false).m85876F(false).m85881K(true);
    }

    /* renamed from: H5 */
    public static /* synthetic */ void m85633H5(RkLivePlayActivity rkLivePlayActivity, boolean z11) {
        if (z11) {
            WebView webView = rkLivePlayActivity.f79917t;
            if (webView != null) {
                String str = "javascript:viewShowStatusChange('1')";
                if (C0264s.m968a(webView)) {
                    NBSWebLoadInstrument.loadUrl((View) webView, str);
                } else {
                    webView.loadUrl(str);
                }
            }
            rkLivePlayActivity.f79918u.setVisibility(0);
            return;
        }
        WebView webView2 = rkLivePlayActivity.f79917t;
        if (webView2 != null) {
            String str2 = "javascript:viewShowStatusChange('0')";
            if (C0264s.m968a(webView2)) {
                NBSWebLoadInstrument.loadUrl((View) webView2, str2);
            } else {
                webView2.loadUrl(str2);
            }
        }
        rkLivePlayActivity.f79918u.setVisibility(8);
    }

    /* renamed from: N6 */
    private void m85640N6() {
        this.f79918u = (RkDragContainer) findViewById(C8207R.id.video_container);
        this.f79913p = new TextureView(this);
        this.f79918u.getBgContainer().removeAllViews();
        this.f79918u.getBgContainer().addView(this.f79913p);
        this.f79918u.setVisibility(4);
        this.f79892G.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.rklive.m0
            @Override // java.lang.Runnable
            public final void run() {
                RkLivePlayActivity.m85630F5(this.f80205a);
            }
        }, 300L);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: R6 */
    private void m85645R6() {
        WebView webView = new WebView(getApplicationContext());
        this.f79919v = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f79919v.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        this.f79919v.getSettings().setAllowFileAccessFromFileURLs(false);
        this.f79919v.getSettings().setUserAgentString(m85716v6(this.f79919v.getSettings().getUserAgentString() + C32600h.m132537d()));
        this.f79919v.getSettings().setUseWideViewPort(true);
        this.f79919v.getSettings().setLoadWithOverviewMode(true);
        this.f79919v.getSettings().setDomStorageEnabled(true);
        this.f79919v.getSettings().setMixedContentMode(0);
        WebView webView2 = this.f79919v;
        C21639c c21639c = new C21639c();
        if (C0264s.m968a(webView2)) {
            NBSWebLoadInstrument.setWebViewClient(webView2, c21639c);
        } else {
            webView2.setWebViewClient(c21639c);
        }
        this.f79919v.setWebChromeClient(new C21640d());
        this.f79919v.addJavascriptInterface(this.f79891F, "bridge");
        WebView webView3 = this.f79919v;
        String strM85688w6 = m85688w6(this.f79887B);
        if (C0264s.m968a(webView3)) {
            NBSWebLoadInstrument.loadUrl((View) webView3, strM85688w6);
        } else {
            webView3.loadUrl(strM85688w6);
        }
    }

    /* renamed from: S6 */
    private void m85646S6() {
        this.f79891F.m86064h(this, getWeakHandler());
        this.f79911n.setOnRkPlayOperationListener(this);
        this.f79912o.setOnRkToastListener(this);
        this.f79913p.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC21641e());
        this.f79918u.setOnDragClickListener(new RkDragContainer.InterfaceC21634a() { // from class: com.chaoxing.mobile.rklive.i0
            @Override // com.chaoxing.mobile.rklive.RkDragContainer.InterfaceC21634a
            /* renamed from: a */
            public final void mo85480a() throws Resources.NotFoundException {
                this.f80182a.m85682t6();
            }
        });
        this.f79920w.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.rklive.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RkLivePlayActivity.m85632G5(this.f80190a, view);
            }
        });
        this.f79921x.setOnReloadListener(new RkReloadLayout.InterfaceC21679a() { // from class: com.chaoxing.mobile.rklive.k0
            @Override // com.chaoxing.mobile.rklive.RkReloadLayout.InterfaceC21679a
            /* renamed from: a */
            public final void mo85905a() {
                RkLivePlayActivity.m85689x5(this.f80197a);
            }
        });
        this.f79922y.setOnReloadListener(new RkReloadLayout.InterfaceC21679a() { // from class: com.chaoxing.mobile.rklive.l0
            @Override // com.chaoxing.mobile.rklive.RkReloadLayout.InterfaceC21679a
            /* renamed from: a */
            public final void mo85905a() {
                RkLivePlayActivity.m85628E5(this.f80201a);
            }
        });
    }

    /* renamed from: X5 */
    public static /* synthetic */ long m85653X5(RkLivePlayActivity rkLivePlayActivity) {
        long j11 = rkLivePlayActivity.f79904S;
        rkLivePlayActivity.f79904S = 1 + j11;
        return j11;
    }

    /* renamed from: X6 */
    private boolean m85654X6(LiveParams params) {
        return params != null && C26117w.m106852d(m85719z6(params), AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: f7 */
    private void m85665f7() {
        this.f79898M = new C21645i(this, null);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        registerReceiver(this.f79898M, intentFilter, C41380a.m167629a(this), null);
    }

    /* renamed from: g7 */
    private void m85667g7() {
        WebView webView = this.f79917t;
        if (webView != null) {
            if (C0264s.m968a(webView)) {
                NBSWebLoadInstrument.loadDataWithBaseURL((View) webView, (String) null, "", "text/html", "utf-8", (String) null);
            } else {
                webView.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
            }
            ViewParent parent = this.f79917t.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(this.f79917t);
            }
            this.f79917t.destroy();
            this.f79917t = null;
        }
    }

    /* renamed from: h7 */
    private void m85668h7() {
        WebView webView = this.f79919v;
        if (webView != null) {
            if (C0264s.m968a(webView)) {
                NBSWebLoadInstrument.loadDataWithBaseURL((View) webView, (String) null, "", "text/html", "utf-8", (String) null);
            } else {
                webView.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
            }
            ViewParent parent = this.f79919v.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(this.f79919v);
            }
            this.f79919v.destroy();
            this.f79919v = null;
        }
    }

    private void initView() {
        this.f79916s = (RelativeLayout) findViewById(C8207R.id.chat_container);
        this.f79908k = (RelativeLayout) findViewById(C8207R.id.rlo_doc);
        this.f79909l = (RelativeLayout) findViewById(C8207R.id.doc_container);
        m85639M6();
        this.f79910m = (ProgressBar) findViewById(C8207R.id.pb_loading);
        RkPlayOperationLayout rkPlayOperationLayout = (RkPlayOperationLayout) findViewById(C8207R.id.operation_layout);
        this.f79911n = rkPlayOperationLayout;
        rkPlayOperationLayout.setVisibility(0);
        this.f79911n.m85900z(this.f79886A).m85877G(false).m85876F(false);
        RkToastLayout rkToastLayout = (RkToastLayout) findViewById(C8207R.id.toast_layout);
        this.f79912o = rkToastLayout;
        rkToastLayout.setVisibility(8);
        m85638L6();
        m85640N6();
        TextView textView = (TextView) findViewById(C8207R.id.microphone);
        this.f79920w = textView;
        textView.setBackground(getResources().getDrawable(C8207R.drawable.cc_conn_micro_phone));
        this.f79920w.setText(C8207R.string.ys_conn_micro_phone);
        this.f79920w.setVisibility(8);
        RkReloadLayout rkReloadLayout = (RkReloadLayout) findViewById(C8207R.id.doc_reload_layout);
        this.f79921x = rkReloadLayout;
        rkReloadLayout.m85904d(C8207R.color.white);
        this.f79921x.setVisibility(8);
        RkReloadLayout rkReloadLayout2 = (RkReloadLayout) findViewById(C8207R.id.chat_reload_layout);
        this.f79922y = rkReloadLayout2;
        rkReloadLayout2.m85904d(C8207R.color.color_474c59);
        this.f79922y.setVisibility(8);
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: o6 */
    private void m85675o6() {
        this.f79897L.m158744r("android.permission.RECORD_AUDIO").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.rklive.y
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                RkLivePlayActivity.m85680s5(this.f80307a, (C38875b) obj);
            }
        });
    }

    /* renamed from: p6 */
    private void m85676p6() {
        this.f79893H.removeCallbacksAndMessages(null);
    }

    /* renamed from: q5 */
    public static /* synthetic */ void m85678q5(RkLivePlayActivity rkLivePlayActivity, C32518b c32518b) {
        if (c32518b == null) {
            rkLivePlayActivity.f79894I.removeCallbacksAndMessages(null);
            rkLivePlayActivity.f79894I.postDelayed(rkLivePlayActivity.f79901P, 30000L);
            return;
        }
        rkLivePlayActivity.getClass();
        if (c32518b.m132376g()) {
            C16622e.m64612a().m64633t(false);
            rkLivePlayActivity.f79894I.removeCallbacksAndMessages(null);
            rkLivePlayActivity.f79894I.postDelayed(rkLivePlayActivity.f79901P, 30000L);
        } else if (c32518b.m132373d()) {
            rkLivePlayActivity.f79894I.removeCallbacksAndMessages(null);
            rkLivePlayActivity.f79894I.postDelayed(rkLivePlayActivity.f79901P, 30000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t6 */
    public void m85682t6() throws Resources.NotFoundException {
        View childAt = this.f79909l.getChildAt(0);
        if (this.f79919v.getParent() != null) {
            ((ViewGroup) this.f79919v.getParent()).removeView(this.f79919v);
        }
        if (this.f79913p.getParent() != null) {
            ((ViewGroup) this.f79913p.getParent()).removeView(this.f79913p);
        }
        if (childAt instanceof WebView) {
            this.f79909l.addView(this.f79913p);
            this.f79918u.getBgContainer().addView(this.f79919v);
        } else {
            this.f79909l.addView(this.f79919v);
            this.f79918u.getBgContainer().addView(this.f79913p);
        }
        mo85437H0(true);
        this.f79911n.m85881K(true);
    }

    /* renamed from: u5 */
    public static /* synthetic */ void m85683u5(RkLivePlayActivity rkLivePlayActivity, String str) {
        WebView webView = rkLivePlayActivity.f79919v;
        if (webView != null) {
            String str2 = "javascript:onMsgRecive('" + str + "')";
            if (C0264s.m968a(webView)) {
                NBSWebLoadInstrument.loadUrl((View) webView, str2);
            } else {
                webView.loadUrl(str2);
            }
        }
    }

    /* renamed from: w6 */
    private String m85688w6(String url) {
        try {
            URL url2 = new URL(url);
            return url2.getProtocol() + HttpConstant.SCHEME_SPLIT + url2.getHost() + "/js/share.html";
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: x6 */
    private String m85690x6() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uid", AccountManager.m97946E().m97969F().getUid());
            jSONObject.put("name", AccountManager.m97946E().m97969F().getName());
            jSONObject.put("avatar", AccountManager.m97946E().m97969F().getPic());
            return Base64.encodeToString(jSONObject.toString().getBytes(StandardCharsets.UTF_8), 0);
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: y7 */
    private void m85692y7() {
        C21645i c21645i = this.f79898M;
        if (c21645i != null) {
            unregisterReceiver(c21645i);
        }
    }

    /* renamed from: A6 */
    public final JSONObject m85694A6(String roomId, String messageUid, String messageId, String message) {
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

    /* renamed from: B6 */
    public final String m85695B6(String roomId, String messageUid, String messageId, String message) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("liveParams", this.f79923z);
            jSONObject.putOpt("message", m85694A6(roomId, messageUid, messageId, message));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: D6 */
    public final String m85696D6(ConsoleMessage consoleMessage) {
        if (consoleMessage == null) {
            return "控制台信息为空";
        }
        return "message: " + consoleMessage.message() + "\nsourceId: " + consoleMessage.sourceId() + "\nlineNumber: " + consoleMessage.lineNumber() + "\nlevel: " + consoleMessage.messageLevel();
    }

    /* renamed from: D7 */
    public final void m85697D7(int status) {
        this.f79920w.setTag(Integer.valueOf(status));
        if (status == 0) {
            this.f79900O.cancel();
            m85715u6();
            this.f79920w.setBackground(getResources().getDrawable(C8207R.drawable.cc_conn_micro_phone));
            this.f79920w.setText(C8207R.string.ys_conn_micro_phone);
            this.f79920w.setVisibility(0);
            return;
        }
        if (status == 1) {
            this.f79900O.start();
            m85715u6();
            this.f79920w.setBackground(getResources().getDrawable(C8207R.drawable.cc_disconn_micro_phone));
            this.f79920w.setText(C8207R.string.ys_disconn_micro_phone);
            this.f79920w.setVisibility(0);
            return;
        }
        if (status != 2) {
            if (status != 3) {
                return;
            }
            this.f79900O.cancel();
            m85715u6();
            this.f79920w.setVisibility(8);
            return;
        }
        this.f79900O.cancel();
        m85713r7();
        this.f79920w.setBackground(getResources().getDrawable(C8207R.drawable.cc_connecting));
        this.f79920w.setText("00:00");
        this.f79920w.setVisibility(0);
    }

    /* renamed from: E6 */
    public final String m85698E6(WebResourceRequest request) {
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

    /* renamed from: F6 */
    public final void m85699F6(String errorInfo) {
        this.f79922y.m85903c(((Object) this.f79922y.getErrorInfo()) + "\n" + errorInfo);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.f79889D - this.f79907j);
        layoutParams.addRule(12);
        this.f79922y.setLayoutParams(layoutParams);
        this.f79922y.setVisibility(0);
    }

    /* renamed from: G6 */
    public final void m85700G6(String option, String data) {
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
                m85708k7(jSONObject.optString("type"), jSONObject.optString("roomId"), jSONObject.optString("messageUid"), jSONObject.optString("messageId"), jSONObject.optString("message"));
            }
        } else {
            final String strOptString = jSONObject.optString(C37952a.f140201d);
            final int iOptInt = jSONObject.optInt("toolbarType", 2);
            final String strOptString2 = jSONObject.optString("title");
            runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.rklive.x
                @Override // java.lang.Runnable
                public final void run() {
                    RkLivePlayActivity.m85691y5(this.f80303a, strOptString, iOptInt, strOptString2);
                }
            });
        }
    }

    @Override // com.chaoxing.mobile.rklive.InterfaceC21719i
    /* renamed from: H0 */
    public void mo85437H0(final boolean show) {
        runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.rklive.h0
            @Override // java.lang.Runnable
            public final void run() {
                RkLivePlayActivity.m85633H5(this.f80175a, show);
            }
        });
    }

    /* renamed from: H6 */
    public final void m85701H6(String errorInfo) {
        this.f79921x.m85903c(((Object) this.f79921x.getErrorInfo()) + "\n" + errorInfo);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.f79907j);
        layoutParams.addRule(10);
        this.f79921x.setLayoutParams(layoutParams);
        this.f79921x.setVisibility(0);
    }

    /* renamed from: K6 */
    public final void m85702K6(String liveId, int status) throws IllegalStateException {
        this.f79903R = status;
        if (C26119y.m106919e0(this) || m85705W6() || !C26117w.m106852d(liveId, this.f79923z.getStreamName())) {
            return;
        }
        if (status != 3856) {
            if (m85654X6(this.f79923z)) {
                return;
            }
            if (status == 0) {
                this.f79910m.setVisibility(0);
                m85686v7();
            } else if (status == 1) {
                if (!C16622e.m64612a().m64625l()) {
                    this.f79910m.setVisibility(0);
                    m85664e7();
                    this.f79910m.setVisibility(8);
                }
            } else if (status == 3) {
                this.f79910m.setVisibility(8);
                this.f79912o.m85971b(C8207R.string.ys_lining).m85973d(C8207R.string.cc_reload);
                this.f79912o.setVisibility(0);
                m85686v7();
            } else if (status == 4) {
                this.f79910m.setVisibility(8);
                this.f79912o.m85971b(C8207R.string.ys_live_finish).m85973d(C8207R.string.comment_closed);
                this.f79912o.setVisibility(0);
                this.f79918u.setShadeVisible(true);
                m85712q6();
                m85686v7();
            }
        }
        if (status == 1 || status == 4) {
            return;
        }
        this.f79893H.removeCallbacksAndMessages(null);
        this.f79893H.postDelayed(this.f79902Q, 10000L);
    }

    @Override // com.chaoxing.mobile.rklive.RkPlayOperationLayout.InterfaceC21678e
    /* renamed from: O */
    public void mo85442O(boolean isPlaying) throws IllegalStateException {
        if (isPlaying) {
            if (C16622e.m64612a().m64623j()) {
                C16622e.m64612a().m64615b().start();
            }
        } else if (C16622e.m64612a().m64623j()) {
            C16622e.m64612a().m64615b().pause();
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: Q6 */
    public final void m85703Q6() {
        WebView webView = new WebView(getApplicationContext());
        this.f79917t = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f79917t.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        this.f79917t.getSettings().setAllowFileAccessFromFileURLs(false);
        this.f79917t.getSettings().setUserAgentString(m85716v6(this.f79917t.getSettings().getUserAgentString() + C32600h.m132537d()));
        this.f79917t.getSettings().setUseWideViewPort(true);
        this.f79917t.getSettings().setLoadWithOverviewMode(true);
        this.f79917t.getSettings().setDomStorageEnabled(true);
        this.f79917t.getSettings().setMixedContentMode(0);
        WebView webView2 = this.f79917t;
        C21637a c21637a = new C21637a();
        if (C0264s.m968a(webView2)) {
            NBSWebLoadInstrument.setWebViewClient(webView2, c21637a);
        } else {
            webView2.setWebViewClient(c21637a);
        }
        this.f79917t.setWebChromeClient(new C21638b());
        this.f79917t.addJavascriptInterface(this.f79891F, "bridge");
        WebView webView3 = this.f79917t;
        String str = this.f79887B;
        if (C0264s.m968a(webView3)) {
            NBSWebLoadInstrument.loadUrl((View) webView3, str);
        } else {
            webView3.loadUrl(str);
        }
    }

    /* renamed from: V6 */
    public final void m85704V6(String roomId, String userName, String pwd) {
        RKCloud.setRootHost("meetingapi1-rk.chaoxing.com", 443);
        RKCloud.init(getApplicationContext(), userName, pwd, new C21643g(roomId));
    }

    /* renamed from: W6 */
    public final boolean m85705W6() {
        return this.f79923z == null;
    }

    @Override // com.chaoxing.mobile.rklive.RkPlayOperationLayout.InterfaceC21678e
    /* renamed from: X */
    public void mo85449X() throws Resources.NotFoundException {
        View childAt = this.f79909l.getChildAt(0);
        if (this.f79919v.getParent() != null) {
            ((ViewGroup) this.f79919v.getParent()).removeView(this.f79919v);
        }
        if (this.f79913p.getParent() != null) {
            ((ViewGroup) this.f79913p.getParent()).removeView(this.f79913p);
        }
        if (childAt instanceof WebView) {
            this.f79909l.addView(this.f79913p);
            this.f79918u.getBgContainer().addView(this.f79919v);
            mo85437H0(false);
            this.f79911n.m85881K(true);
            return;
        }
        this.f79909l.addView(this.f79919v);
        this.f79918u.getBgContainer().addView(this.f79913p);
        mo85437H0(true);
        this.f79911n.m85881K(true);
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
        m85700G6(strOptString, strOptString2);
    }

    @Override // com.chaoxing.mobile.rklive.InterfaceC21719i
    /* renamed from: Y1 */
    public void mo85452Y1(final String str) {
        runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.rklive.g0
            @Override // java.lang.Runnable
            public final void run() {
                RkLivePlayActivity.m85683u5(this.f80159a, str);
            }
        });
    }

    @Override // com.chaoxing.mobile.rklive.RkPlayOperationLayout.InterfaceC21678e
    /* renamed from: b0 */
    public void mo85455b0(boolean isVideoVisible) {
        View childAt = this.f79909l.getChildAt(0);
        if (this.f79919v.getParent() != null) {
            ((ViewGroup) this.f79919v.getParent()).removeView(this.f79919v);
        }
        if (this.f79913p.getParent() != null) {
            ((ViewGroup) this.f79913p.getParent()).removeView(this.f79913p);
        }
        if (childAt instanceof WebView) {
            this.f79909l.addView(this.f79913p);
            this.f79918u.getBgContainer().addView(this.f79919v);
        } else {
            this.f79909l.addView(this.f79919v);
            this.f79918u.getBgContainer().addView(this.f79913p);
        }
        mo85437H0(true);
        this.f79918u.setVisibility(isVideoVisible ? 0 : 8);
    }

    /* renamed from: k7 */
    public final void m85708k7(String type, String roomId, String messageUid, String messageId, String message) {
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
        bundle.putString("sourceContent", m85695B6(roomId, messageUid, messageId, message));
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* renamed from: m7 */
    public final void m85709m7() {
        LiveParams liveParams = this.f79923z;
        if (liveParams == null) {
            return;
        }
        String funconfig = liveParams.getFunconfig();
        if (C26117w.m106865q(funconfig)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(funconfig);
            String strOptString = jSONObject.optString("userId");
            String strOptString2 = jSONObject.optString("courseId");
            String strOptString3 = jSONObject.optString("knowledgeId");
            String strOptString4 = jSONObject.optString("jobId");
            String strOptString5 = jSONObject.optString("classId");
            if (Boolean.parseBoolean(jSONObject.optString("isjob", "false"))) {
                ((InterfaceC33361a) C32535s.m132431c("https://zhibo.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135214k(Long.parseLong(strOptString2), strOptString3, strOptString4, this.f79923z.getLiveId(), Long.parseLong(strOptString), Long.parseLong(strOptString5)).observe(this, new Observer() { // from class: com.chaoxing.mobile.rklive.v
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        RkLivePlayActivity.m85625A5((C32518b) obj);
                    }
                });
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.rklive.RkPlayOperationLayout.InterfaceC21678e
    public void onBack() throws IllegalStateException {
        if (this.f79896K == RkWindowStyle.NORMAL) {
            m85686v7();
            finish();
        } else if (this.f79821f.m85567m()) {
            this.f79821f.m85564j();
        } else {
            this.f79821f.m85563a();
        }
    }

    /* renamed from: q6 */
    public final void m85712q6() {
        this.f79894I.removeCallbacksAndMessages(null);
    }

    /* renamed from: r7 */
    public final void m85713r7() {
        this.f79895J.removeCallbacksAndMessages(null);
        this.f79895J.postDelayed(this.f79905T, 1000L);
    }

    /* renamed from: s6 */
    public final void m85714s6(String roomId) {
        RKCloudMeeting.rkCloudMeetingManager.dial(roomId, RKCloudMeetingRole.RKMEETING_ROLE_GUEST, RKCloudMeetingType.MEETING_TYPE_AUDIO, RKCloudVMRslType.VIDEO_MEETING_RSL_NULL, new C21644h());
    }

    /* renamed from: u6 */
    public final void m85715u6() {
        this.f79895J.removeCallbacksAndMessages(null);
        this.f79904S = 0L;
    }

    /* renamed from: v6 */
    public final String m85716v6(String userAgent) {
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

    @Override // com.chaoxing.mobile.rklive.RkPlayOperationLayout.InterfaceC21678e
    /* renamed from: w */
    public void mo85476w() {
        this.f79821f.m85565k();
    }

    @Override // com.chaoxing.mobile.rklive.InterfaceC21719i
    /* renamed from: w3 */
    public void mo85477w3(String jsonInfo) {
        try {
            JSONObject jSONObject = new JSONObject(jsonInfo);
            String strOptString = jSONObject.optString("roomid");
            String strOptString2 = jSONObject.optString("uid");
            m85704V6(strOptString, strOptString2, strOptString2);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: x7 */
    public final void m85717x7(boolean isOpenSpeaker) {
        AudioManager audioManager = (AudioManager) getSystemService("audio");
        if (audioManager == null) {
            return;
        }
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        if (Build.VERSION.SDK_INT >= 24 && notificationManager != null && !notificationManager.isNotificationPolicyAccessGranted()) {
            startActivity(new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS"));
            return;
        }
        if (isOpenSpeaker) {
            if (audioManager.isSpeakerphoneOn()) {
                return;
            }
            audioManager.setSpeakerphoneOn(true);
            audioManager.setMode(0);
            audioManager.setStreamVolume(1, audioManager.getStreamVolume(1), 0);
            return;
        }
        if (audioManager.isSpeakerphoneOn()) {
            audioManager.setSpeakerphoneOn(false);
            audioManager.setMode(3);
            audioManager.setStreamVolume(0, audioManager.getStreamMaxVolume(0), 0);
        }
    }

    /* renamed from: z6 */
    public final String m85719z6(LiveParams params) {
        if (params == null) {
            return null;
        }
        return params.getPuid() + "";
    }

    public RkLivePlayActivity() {
        C21637a c21637a = null;
        this.f79890E = new C21646j(this, c21637a);
        this.f79905T = new RunnableC21647k(this, c21637a);
    }

    /* renamed from: E5 */
    public static /* synthetic */ void m85628E5(RkLivePlayActivity rkLivePlayActivity) {
        rkLivePlayActivity.m85707j7();
        rkLivePlayActivity.f79921x.setVisibility(8);
        rkLivePlayActivity.f79922y.setVisibility(8);
    }

    /* renamed from: G5 */
    public static /* synthetic */ void m85632G5(final RkLivePlayActivity rkLivePlayActivity, View view) {
        rkLivePlayActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        int iIntValue = ((Integer) view.getTag()).intValue();
        if (iIntValue == 0) {
            if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
                C6518a.m23605j(rkLivePlayActivity, C8207R.string.vl_is_recording).m23623s();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            WebView webView = rkLivePlayActivity.f79917t;
            if (webView != null) {
                if (!C0264s.m968a(webView)) {
                    webView.loadUrl("javascript:RKLBAttendee.applyConnect('1')");
                } else {
                    NBSWebLoadInstrument.loadUrl((View) webView, "javascript:RKLBAttendee.applyConnect('1')");
                }
            }
            rkLivePlayActivity.m85697D7(1);
        } else if (iIntValue == 1) {
            WebView webView2 = rkLivePlayActivity.f79917t;
            if (webView2 != null) {
                if (!C0264s.m968a(webView2)) {
                    webView2.loadUrl("javascript:RKLBAttendee.applyConnect('0')");
                } else {
                    NBSWebLoadInstrument.loadUrl((View) webView2, "javascript:RKLBAttendee.applyConnect('0')");
                }
            }
            rkLivePlayActivity.m85697D7(0);
        } else if (iIntValue == 2) {
            CustomerDialog customerDialog = new CustomerDialog(rkLivePlayActivity);
            customerDialog.m24883z(C8207R.string.ys_end_micro_phone);
            customerDialog.setCancelable(false);
            customerDialog.m24862G(C8207R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.rklive.a0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    dialogInterface.dismiss();
                }
            });
            customerDialog.m24867L(C8207R.string.ys_end, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.rklive.b0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    RkLivePlayActivity.m85681t5(this.f80127a, dialogInterface, i11);
                }
            });
            customerDialog.show();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: I5 */
    public static /* synthetic */ void m85634I5(RkLivePlayActivity rkLivePlayActivity, C32518b c32518b) throws IllegalStateException {
        rkLivePlayActivity.getClass();
        if (c32518b != null && c32518b.m132376g() && !C26117w.m106867s((String) c32518b.f125855c)) {
            try {
                String strOptString = new JSONObject((String) c32518b.f125855c).optString("livestatus");
                if (!C26117w.m106865q(strOptString)) {
                    rkLivePlayActivity.m85702K6(rkLivePlayActivity.f79923z.getStreamName(), Integer.parseInt(strOptString));
                    return;
                } else {
                    rkLivePlayActivity.m85702K6(rkLivePlayActivity.f79923z.getStreamName(), 3856);
                    return;
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return;
            }
        }
        if (c32518b != null && c32518b.m132373d()) {
            rkLivePlayActivity.m85702K6(rkLivePlayActivity.f79923z.getStreamName(), 3856);
        }
    }

    /* renamed from: L6 */
    private void m85638L6() {
        m85703Q6();
        this.f79917t.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f79916s.removeAllViews();
        this.f79916s.addView(this.f79917t);
    }

    /* renamed from: M6 */
    private void m85639M6() {
        m85645R6();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (this.f79909l.getChildCount() == 0) {
            this.f79909l.removeAllViews();
            this.f79909l.addView(this.f79919v, layoutParams);
            this.f79908k.setLayoutParams(new RelativeLayout.LayoutParams(-1, this.f79907j));
            return;
        }
        this.f79918u.getBgContainer().addView(this.f79919v, layoutParams);
    }

    /* renamed from: P6 */
    private void m85643P6() {
        this.f79923z = (LiveParams) getIntent().getParcelableExtra(RkBaseLiveActivity.f79814h);
        this.f79887B = m85627C6();
        this.f79886A = getIntent().getStringExtra("title");
        this.f79897L = new C38876c(this);
        m85648T6();
    }

    /* renamed from: T6 */
    private void m85648T6() {
        this.f79899N = C6515e.m23599d(this);
        this.f79888C = C6515e.m23596a(this).getWidth();
        this.f79889D = C6515e.m23596a(this).getHeight();
        this.f79907j = (int) ((this.f79888C * 9.0f) / 16.0f);
    }

    /* renamed from: U6 */
    private void m85650U6() {
        C16622e.m64612a().m64619f(this);
        C16622e.m64612a().m64627n(this.f79890E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z6 */
    public void m85657Z6() {
        if (m85705W6()) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135217n(this.f79923z.getStreamName(), this.f79923z.getVdoid()).observe(this, new Observer() { // from class: com.chaoxing.mobile.rklive.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws IllegalStateException {
                RkLivePlayActivity.m85634I5(this.f80309a, (C32518b) obj);
            }
        });
    }

    /* renamed from: c7 */
    private void m85661c7() throws IllegalStateException, Resources.NotFoundException {
        if (C16622e.m64612a().m64623j() && C16622e.m64612a().m64625l()) {
            C16622e.m64612a().m64615b().pause();
            C16622e.m64612a().m64636w(true);
        }
        this.f79911n.m85879I(false);
        m85676p6();
        m85712q6();
    }

    /* renamed from: e7 */
    private void m85664e7() throws IllegalStateException {
        if (!m85705W6() && !C26117w.m106867s(this.f79923z.getPullUrl().getRtmpPullUrl()) && C16622e.m64612a().m64623j()) {
            C16622e.m64612a().m64631r(this.f79923z.getPullUrl().getRtmpPullUrl());
            C16622e.m64612a().m64615b().prepareAsync();
            C16622e.m64612a().m64637x(true);
        }
    }

    /* renamed from: i7 */
    private void m85670i7() throws IllegalStateException {
        if (C16622e.m64612a().m64623j()) {
            C16622e.m64612a().m64615b().reload(C16622e.m64612a().m64615b().getDataSource(), false, KSYMediaPlayer.KSYReloadMode.KSY_RELOAD_MODE_ACCURATE);
        }
    }

    private void init() {
        m85643P6();
        initView();
        m85646S6();
        m85650U6();
        m85665f7();
        m85675o6();
        m85718y6();
        m85709m7();
    }

    /* renamed from: n5 */
    public static /* synthetic */ void m85674n5(RkLivePlayActivity rkLivePlayActivity, DialogInterface dialogInterface, int i11) {
        rkLivePlayActivity.getClass();
        dialogInterface.dismiss();
        rkLivePlayActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p7 */
    public void m85677p7() throws IllegalStateException, SecurityException, IllegalArgumentException {
        try {
            if (C16622e.m64612a().m64623j()) {
                C16622e.m64612a().m64615b().softReset();
                C16622e.m64612a().m64615b().setDataSource(C16622e.m64612a().m64615b().getDataSource());
                C16622e.m64612a().m64615b().prepareAsync();
                if (this.f79915r != null) {
                    C16622e.m64612a().m64615b().setSurface(this.f79915r);
                }
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: r6 */
    private void m85679r6() throws IllegalStateException {
        m85686v7();
        finish();
    }

    /* renamed from: s5 */
    public static /* synthetic */ void m85680s5(RkLivePlayActivity rkLivePlayActivity, C38875b c38875b) {
        rkLivePlayActivity.getClass();
        if (!c38875b.f141759b) {
            C6518a.m23605j(rkLivePlayActivity, C8207R.string.public_permission_record_audio).m23623s();
        }
    }

    /* renamed from: t5 */
    public static /* synthetic */ void m85681t5(RkLivePlayActivity rkLivePlayActivity, DialogInterface dialogInterface, int i11) {
        rkLivePlayActivity.getClass();
        dialogInterface.dismiss();
        rkLivePlayActivity.m85697D7(0);
        if (RKCloud.isSDKInitSuccess()) {
            RKCloudMeeting.rkCloudMeetingManager.hangup();
        }
    }

    /* renamed from: u7 */
    private void m85684u7() throws IllegalStateException, Resources.NotFoundException {
        if (C16622e.m64612a().m64623j() && C16622e.m64612a().m64625l()) {
            C16622e.m64612a().m64615b().start();
            C16622e.m64612a().m64636w(false);
        }
        this.f79911n.m85879I(true);
        m85657Z6();
        m85711o7();
    }

    /* renamed from: v7 */
    private void m85686v7() throws IllegalStateException {
        if (!C16622e.m64612a().m64625l()) {
            return;
        }
        if (C16622e.m64612a().m64623j()) {
            C16622e.m64612a().m64615b().stop();
        }
        C16622e.m64612a().m64637x(false);
    }

    /* renamed from: x5 */
    public static /* synthetic */ void m85689x5(RkLivePlayActivity rkLivePlayActivity) {
        rkLivePlayActivity.m85707j7();
        rkLivePlayActivity.f79921x.setVisibility(8);
        rkLivePlayActivity.f79922y.setVisibility(8);
    }

    /* renamed from: y5 */
    public static /* synthetic */ void m85691y5(RkLivePlayActivity rkLivePlayActivity, String str, int i11, String str2) {
        rkLivePlayActivity.getClass();
        C32300a.m131644a().m131646b().mo4595a(rkLivePlayActivity, new WebLink().setUrl(str).setToolbarType(i11).setTitle(str2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: z5 */
    public static /* synthetic */ void m85693z5(RkLivePlayActivity rkLivePlayActivity, C32518b c32518b) throws IllegalStateException {
        rkLivePlayActivity.getClass();
        if (c32518b != null && c32518b.m132376g() && !C26117w.m106867s((String) c32518b.f125855c)) {
            try {
                LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(new JSONObject((String) c32518b.f125855c).getString("data")).optString("description"), LiveParams.class);
                if (liveParams.getDeleteInfo() != 0) {
                    rkLivePlayActivity.m85706Y6();
                }
                rkLivePlayActivity.f79923z.setTransferLogo(liveParams.getTransferLogo());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.rklive.RkToastLayout.InterfaceC21691a
    /* renamed from: K3 */
    public void mo85440K3() throws IllegalStateException {
        m85679r6();
    }

    /* renamed from: Y6 */
    public final void m85706Y6() throws IllegalStateException {
        m85686v7();
        this.f79892G.removeCallbacksAndMessages(null);
        m85676p6();
        m85712q6();
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24878u(C8207R.string.live_tip);
        customerDialog.m24883z(C8207R.string.live_deleted);
        customerDialog.setCancelable(false);
        customerDialog.m24867L(C8207R.string.sure, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.rklive.c0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                RkLivePlayActivity.m85674n5(this.f80130a, dialogInterface, i11);
            }
        });
        customerDialog.show();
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
        if (this.f79896K == RkWindowStyle.LARGE) {
            return;
        }
        m85629E7();
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity
    /* renamed from: f5 */
    public void mo85462f5(boolean isConnected, boolean isMobileNetwork) throws IllegalStateException, Resources.NotFoundException {
        super.mo85462f5(isConnected, isMobileNetwork);
        if (!isConnected) {
            this.f79911n.setVisibility(8);
            this.f79912o.m85971b(C8207R.string.cc_no_network).m85973d(C8207R.string.cc_reload);
            this.f79912o.setVisibility(0);
            this.f79906U = false;
            m85661c7();
            return;
        }
        if (isMobileNetwork) {
            this.f79911n.setVisibility(8);
            this.f79912o.m85971b(C8207R.string.cc_is_wifi).m85973d(C8207R.string.cc_go_on);
            this.f79912o.setVisibility(0);
            this.f79906U = false;
            m85661c7();
            return;
        }
        this.f79911n.setVisibility(0);
        this.f79912o.setVisibility(8);
        this.f79906U = true;
        m85684u7();
        m85670i7();
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity
    /* renamed from: g5 */
    public void mo85463g5() throws Resources.NotFoundException {
        super.mo85463g5();
        if (this.f79896K == RkWindowStyle.NORMAL) {
            return;
        }
        m85631F7();
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public int getBaseStatusBarColor() {
        return getResources().getColor(C8207R.color.black);
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity
    /* renamed from: h5 */
    public void mo85465h5() throws Resources.NotFoundException {
        super.mo85465h5();
        if (this.f79896K == RkWindowStyle.LARGE) {
            return;
        }
        m85629E7();
    }

    @Override // com.chaoxing.mobile.rklive.RkPlayOperationLayout.InterfaceC21678e
    /* renamed from: j0 */
    public void mo85467j0() {
        if (!AccountManager.m97946E().m98012c0() && !m85705W6()) {
            Attachment attachmentM51838a0 = C13449m.m51838a0(this.f79923z, this.f79886A);
            SourceData sourceData = new SourceData();
            sourceData.setSourceType(9);
            sourceData.setChatAttachment(attachmentM51838a0);
            C13449m.m51823M(this, sourceData);
        }
    }

    /* renamed from: j7 */
    public final void m85707j7() {
        m85667g7();
        m85668h7();
        m85638L6();
        m85639M6();
    }

    /* renamed from: n6 */
    public final void m85710n6() {
        PackageManager packageManager = getPackageManager();
        AudioManager audioManager = (AudioManager) getSystemService("audio");
        if (Build.VERSION.SDK_INT >= 23) {
            if (packageManager.hasSystemFeature("android.hardware.audio.output") && audioManager != null) {
                boolean z11 = false;
                for (AudioDeviceInfo audioDeviceInfo : audioManager.getDevices(3)) {
                    if (audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 4) {
                        z11 = true;
                        break;
                    }
                }
                m85717x7(!z11);
                return;
            }
            return;
        }
        m85717x7(true);
    }

    /* renamed from: o7 */
    public final void m85711o7() {
        String pic;
        String name;
        String str;
        String courseId;
        if (!m85705W6() && !AccountManager.m97946E().m98012c0()) {
            int i11 = this.f79903R;
            if (i11 != 0 && i11 != 3856) {
                InterfaceC33361a interfaceC33361a = (InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class);
                String streamName = this.f79923z.getStreamName();
                String vdoid = this.f79923z.getVdoid();
                String puid = AccountManager.m97946E().m97969F().getPuid();
                String funconfig = "";
                if (C26117w.m106867s(AccountManager.m97946E().m97969F().getPic())) {
                    pic = "";
                } else {
                    pic = AccountManager.m97946E().m97969F().getPic();
                }
                if (C26117w.m106867s(AccountManager.m97946E().m97969F().getName())) {
                    name = "";
                } else {
                    name = AccountManager.m97946E().m97969F().getName();
                }
                if (C16622e.m64612a().m64621h()) {
                    str = "0";
                } else {
                    str = "1";
                }
                if (C26117w.m106867s(this.f79923z.getCourseId())) {
                    courseId = "";
                } else {
                    courseId = this.f79923z.getCourseId();
                }
                if (!C26117w.m106867s(this.f79923z.getFunconfig())) {
                    funconfig = this.f79923z.getFunconfig();
                }
                interfaceC33361a.m135225v(streamName, vdoid, puid, pic, name, str, courseId, funconfig).observe(this, new Observer() { // from class: com.chaoxing.mobile.rklive.f0
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        RkLivePlayActivity.m85678q5(this.f80141a, (C32518b) obj);
                    }
                });
                return;
            }
            this.f79894I.removeCallbacksAndMessages(null);
            this.f79894I.postDelayed(this.f79901P, 30000L);
        }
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
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity, com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        WebView webView;
        super.onDestroy();
        if (this.f79920w.getTag() != null && ((Integer) this.f79920w.getTag()).intValue() == 1 && (webView = this.f79917t) != null) {
            if (!C0264s.m968a(webView)) {
                webView.loadUrl("javascript:RKLBAttendee.applyConnect('0')");
            } else {
                NBSWebLoadInstrument.loadUrl((View) webView, "javascript:RKLBAttendee.applyConnect('0')");
            }
        }
        m85667g7();
        m85668h7();
        this.f79892G.removeCallbacksAndMessages(null);
        this.f79900O.cancel();
        m85697D7(3);
        if (RKCloud.isSDKInitSuccess()) {
            RKCloudMeeting.rkCloudMeetingManager.hangup();
        }
        RKCloud.unInit();
        m85676p6();
        m85712q6();
        C16622e.m64612a().m64614B(this.f79890E);
        C16622e.m64612a().m64638y(true);
        if (C16622e.m64612a().m64626m()) {
            C16622e.m64612a().m64628o();
        }
        m85692y7();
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
        m85661c7();
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity, android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.mobile.rklive.RkBaseLiveActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalStateException, Resources.NotFoundException {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        m85684u7();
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

    /* renamed from: y6 */
    public final void m85718y6() {
        if (m85705W6()) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135220q(this.f79923z.getStreamName(), this.f79923z.getVdoid()).observe(this, new Observer() { // from class: com.chaoxing.mobile.rklive.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws IllegalStateException {
                RkLivePlayActivity.m85693z5(this.f80289a, (C32518b) obj);
            }
        });
    }

    /* renamed from: A5 */
    public static /* synthetic */ void m85625A5(C32518b c32518b) {
    }

    @Override // com.chaoxing.mobile.rklive.InterfaceC21719i
    /* renamed from: L2 */
    public void mo85441L2(boolean isPushOk) {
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
}
