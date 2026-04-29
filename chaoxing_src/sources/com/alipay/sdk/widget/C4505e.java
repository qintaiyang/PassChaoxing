package com.alipay.sdk.widget;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.JsPromptResult;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.C0264s;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.networkbench.agent.impl.instrumentation.NBSWebViewClient;
import java.lang.reflect.Method;
import p731l2.C37307a;
import p774n2.C37852h;
import p774n2.C37855k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.alipay.sdk.widget.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4505e extends LinearLayout {

    /* renamed from: m */
    public static Handler f9797m = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public ImageView f9798a;

    /* renamed from: b */
    public TextView f9799b;

    /* renamed from: c */
    public ImageView f9800c;

    /* renamed from: d */
    public ProgressBar f9801d;

    /* renamed from: e */
    public WebView f9802e;

    /* renamed from: f */
    public final e f9803f;

    /* renamed from: g */
    public f f9804g;

    /* renamed from: h */
    public g f9805h;

    /* renamed from: i */
    public h f9806i;

    /* renamed from: j */
    public final C37307a f9807j;

    /* renamed from: k */
    public View.OnClickListener f9808k;

    /* renamed from: l */
    public final float f9809l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alipay.sdk.widget.e$a */
    public class a implements View.OnClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.alipay.sdk.widget.e$a$a, reason: collision with other inner class name */
        public class RunnableC42044a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ View f9811a;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC42044a(View view) {
                this.f9811a = view;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.f9811a.setEnabled(true);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            h hVar = C4505e.this.f9806i;
            if (hVar != null) {
                view.setEnabled(false);
                C4505e.f9797m.postDelayed(new RunnableC42044a(view), 256L);
                if (view == C4505e.this.f9798a) {
                    hVar.mo12051i(C4505e.this);
                } else if (view == C4505e.this.f9800c) {
                    hVar.mo12050h(C4505e.this);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.widget.e$b */
    public class b implements DownloadListener {

        /* renamed from: a */
        public final /* synthetic */ Context f9813a;

        public b(Context context) {
            this.f9813a = context;
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j11) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                this.f9813a.startActivity(intent);
            } catch (Throwable unused) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.widget.e$c */
    public class c extends WebChromeClient {
        public c() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            return C4505e.this.f9804g.mo12044b(C4505e.this, str, str2, str3, jsPromptResult);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i11) {
            if (!C4505e.this.f9803f.f9818b) {
                C4505e.this.f9801d.setVisibility(8);
            } else {
                if (i11 > 90) {
                    C4505e.this.f9801d.setVisibility(4);
                    return;
                }
                if (C4505e.this.f9801d.getVisibility() == 4) {
                    C4505e.this.f9801d.setVisibility(0);
                }
                C4505e.this.f9801d.setProgress(i11);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            C4505e.this.f9804g.mo12045c(C4505e.this, str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alipay.sdk.widget.e$d */
    public class d extends NBSWebViewClient {
        public d() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            if (C4505e.this.f9805h.mo12049g(C4505e.this, str)) {
                return;
            }
            super.onPageFinished(webView, str);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            if (C4505e.this.f9805h.mo12043a(C4505e.this, i11, str, str2)) {
                return;
            }
            super.onReceivedError(webView, i11, str, str2);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            if (C4505e.this.f9805h.mo12046d(C4505e.this, sslErrorHandler, sslError)) {
                return;
            }
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (C4505e.this.f9805h.mo12048f(C4505e.this, str)) {
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            if (!C4505e.this.f9805h.mo12047e(C4505e.this, str)) {
                super.onPageFinished(webView, str);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.widget.e$e */
    public static final class e {

        /* renamed from: a */
        public boolean f9817a;

        /* renamed from: b */
        public boolean f9818b;

        public e(boolean z11, boolean z12) {
            this.f9817a = z11;
            this.f9818b = z12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.widget.e$f */
    public interface f {
        /* renamed from: b */
        boolean mo12044b(C4505e c4505e, String str, String str2, String str3, JsPromptResult jsPromptResult);

        /* renamed from: c */
        void mo12045c(C4505e c4505e, String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.widget.e$g */
    public interface g {
        /* renamed from: a */
        boolean mo12043a(C4505e c4505e, int i11, String str, String str2);

        /* renamed from: d */
        boolean mo12046d(C4505e c4505e, SslErrorHandler sslErrorHandler, SslError sslError);

        /* renamed from: e */
        boolean mo12047e(C4505e c4505e, String str);

        /* renamed from: f */
        boolean mo12048f(C4505e c4505e, String str);

        /* renamed from: g */
        boolean mo12049g(C4505e c4505e, String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.widget.e$h */
    public interface h {
        /* renamed from: h */
        void mo12050h(C4505e c4505e);

        /* renamed from: i */
        void mo12051i(C4505e c4505e);
    }

    public C4505e(Context context, C37307a c37307a, e eVar) {
        this(context, null, c37307a, eVar);
    }

    /* renamed from: a */
    public final int m12070a(int i11) {
        return (int) (i11 * this.f9809l);
    }

    public C4505e(Context context, AttributeSet attributeSet, C37307a c37307a, e eVar) {
        super(context, attributeSet);
        this.f9808k = new a();
        this.f9803f = eVar == null ? new e(false, false) : eVar;
        this.f9807j = c37307a;
        this.f9809l = context.getResources().getDisplayMetrics().density;
        setOrientation(1);
        m12072d(context);
        m12076j(context);
        m12077l(context);
    }

    /* renamed from: d */
    public final void m12072d(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setBackgroundColor(-218103809);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setVisibility(this.f9803f.f9817a ? 0 : 8);
        ImageView imageView = new ImageView(context);
        this.f9798a = imageView;
        imageView.setOnClickListener(this.f9808k);
        ImageView imageView2 = this.f9798a;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        this.f9798a.setImageDrawable(C37852h.m155720a(C37852h.f139774a, context));
        this.f9798a.setPadding(m12070a(12), 0, m12070a(12), 0);
        linearLayout.addView(this.f9798a, new LinearLayout.LayoutParams(-2, -2));
        View view = new View(context);
        view.setBackgroundColor(-2500135);
        linearLayout.addView(view, new LinearLayout.LayoutParams(m12070a(1), m12070a(25)));
        TextView textView = new TextView(context);
        this.f9799b = textView;
        textView.setTextColor(-15658735);
        this.f9799b.setTextSize(17.0f);
        this.f9799b.setMaxLines(1);
        this.f9799b.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(m12070a(17), 0, 0, 0);
        layoutParams.weight = 1.0f;
        linearLayout.addView(this.f9799b, layoutParams);
        ImageView imageView3 = new ImageView(context);
        this.f9800c = imageView3;
        imageView3.setOnClickListener(this.f9808k);
        this.f9800c.setScaleType(scaleType);
        this.f9800c.setImageDrawable(C37852h.m155720a(C37852h.f139775b, context));
        this.f9800c.setPadding(m12070a(12), 0, m12070a(12), 0);
        linearLayout.addView(this.f9800c, new LinearLayout.LayoutParams(-2, -2));
        addView(linearLayout, new LinearLayout.LayoutParams(-1, m12070a(48)));
    }

    /* renamed from: f */
    public void m12074f(String str) {
        WebView webView = this.f9802e;
        if (C0264s.m968a(webView)) {
            NBSWebLoadInstrument.loadUrl((View) webView, str);
        } else {
            webView.loadUrl(str);
        }
        AbstractC4503c.m12031j(this.f9802e);
    }

    /* renamed from: g */
    public void m12075g(String str, byte[] bArr) {
        this.f9802e.postUrl(str, bArr);
    }

    public ImageView getBackButton() {
        return this.f9798a;
    }

    public ProgressBar getProgressbar() {
        return this.f9801d;
    }

    public ImageView getRefreshButton() {
        return this.f9800c;
    }

    public TextView getTitle() {
        return this.f9799b;
    }

    public String getUrl() {
        return this.f9802e.getUrl();
    }

    public WebView getWebView() {
        return this.f9802e;
    }

    /* renamed from: j */
    public final void m12076j(Context context) {
        ProgressBar progressBar = new ProgressBar(context, null, R.style.Widget.ProgressBar.Horizontal);
        this.f9801d = progressBar;
        progressBar.setProgressDrawable(context.getResources().getDrawable(R.drawable.progress_horizontal));
        this.f9801d.setMax(100);
        this.f9801d.setBackgroundColor(-218103809);
        addView(this.f9801d, new LinearLayout.LayoutParams(-1, m12070a(2)));
    }

    /* renamed from: l */
    public final void m12077l(Context context) {
        WebView webView = new WebView(context);
        this.f9802e = webView;
        webView.setVerticalScrollbarOverlay(true);
        m12073e(this.f9802e, context);
        WebSettings settings = this.f9802e.getSettings();
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setSupportMultipleWindows(true);
        settings.setUseWideViewPort(true);
        settings.setAppCacheMaxSize(C28841g.f108546e);
        settings.setAppCachePath(context.getCacheDir().getAbsolutePath());
        settings.setAllowFileAccess(false);
        settings.setTextSize(WebSettings.TextSize.NORMAL);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setAppCacheEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setSavePassword(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setCacheMode(1);
        settings.setDomStorageEnabled(true);
        settings.setAllowContentAccess(false);
        this.f9802e.setVerticalScrollbarOverlay(true);
        this.f9802e.setDownloadListener(new b(context));
        try {
            try {
                this.f9802e.removeJavascriptInterface("searchBoxJavaBridge_");
                this.f9802e.removeJavascriptInterface("accessibility");
                this.f9802e.removeJavascriptInterface("accessibilityTraversal");
            } catch (Exception unused) {
                Method method = this.f9802e.getClass().getMethod("removeJavascriptInterface", null);
                if (method != null) {
                    method.invoke(this.f9802e, "searchBoxJavaBridge_");
                    method.invoke(this.f9802e, "accessibility");
                    method.invoke(this.f9802e, "accessibilityTraversal");
                }
            }
        } catch (Throwable unused2) {
        }
        AbstractC4503c.m12031j(this.f9802e);
        addView(this.f9802e, new LinearLayout.LayoutParams(-1, -1));
    }

    public void setChromeProxy(f fVar) {
        this.f9804g = fVar;
        if (fVar == null) {
            this.f9802e.setWebChromeClient(null);
        } else {
            this.f9802e.setWebChromeClient(new c());
        }
    }

    public void setWebClientProxy(g gVar) {
        this.f9805h = gVar;
        if (gVar == null) {
            WebView webView = this.f9802e;
            if (C0264s.m968a(webView)) {
                NBSWebLoadInstrument.setWebViewClient(webView, null);
                return;
            } else {
                webView.setWebViewClient(null);
                return;
            }
        }
        WebView webView2 = this.f9802e;
        d dVar = new d();
        if (C0264s.m968a(webView2)) {
            NBSWebLoadInstrument.setWebViewClient(webView2, dVar);
        } else {
            webView2.setWebViewClient(dVar);
        }
    }

    public void setWebEventProxy(h hVar) {
        this.f9806i = hVar;
    }

    /* renamed from: c */
    public void m12071c() {
        removeAllViews();
        this.f9802e.removeAllViews();
        WebView webView = this.f9802e;
        if (!C0264s.m968a(webView)) {
            webView.setWebViewClient(null);
        } else {
            NBSWebLoadInstrument.setWebViewClient(webView, null);
        }
        this.f9802e.setWebChromeClient(null);
        this.f9802e.destroy();
    }

    /* renamed from: e */
    public void m12073e(WebView webView, Context context) {
        String userAgentString = webView.getSettings().getUserAgentString();
        webView.getSettings().setUserAgentString(userAgentString + C37855k.m155750U(context));
    }
}
