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
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.C0069s;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.networkbench.agent.impl.instrumentation.NBSWebViewClient;
import java.lang.reflect.Method;
import p179d1.C5684o;
import p264l2.C6120a;
import p284n2.C6275h;
import p284n2.C6278k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.alipay.sdk.widget.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3979e extends LinearLayout {

    /* renamed from: m */
    public static Handler f8070m = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public ImageView f8071a;

    /* renamed from: b */
    public TextView f8072b;

    /* renamed from: c */
    public ImageView f8073c;

    /* renamed from: d */
    public ProgressBar f8074d;

    /* renamed from: e */
    public WebView f8075e;

    /* renamed from: f */
    public final e f8076f;

    /* renamed from: g */
    public f f8077g;

    /* renamed from: h */
    public g f8078h;

    /* renamed from: i */
    public h f8079i;

    /* renamed from: j */
    public final C6120a f8080j;

    /* renamed from: k */
    public View.OnClickListener f8081k;

    /* renamed from: l */
    public final float f8082l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alipay.sdk.widget.e$a */
    public class a implements View.OnClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.alipay.sdk.widget.e$a$a, reason: collision with other inner class name */
        public class RunnableC7977a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ View f8084a;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC7977a(View view) {
                this.f8084a = view;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.f8084a.setEnabled(true);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            h hVar = C3979e.this.f8079i;
            if (hVar != null) {
                view.setEnabled(false);
                C3979e.f8070m.postDelayed(new RunnableC7977a(view), 256L);
                if (view == C3979e.this.f8071a) {
                    hVar.mo8769i(C3979e.this);
                } else if (view == C3979e.this.f8073c) {
                    hVar.mo8768h(C3979e.this);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.widget.e$b */
    public class b implements DownloadListener {

        /* renamed from: a */
        public final /* synthetic */ Context f8086a;

        public b(Context context) {
            this.f8086a = context;
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j9) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(C5684o.f17438p);
                this.f8086a.startActivity(intent);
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
            return C3979e.this.f8077g.mo8762b(C3979e.this, str, str2, str3, jsPromptResult);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i9) {
            if (!C3979e.this.f8076f.f8091b) {
                C3979e.this.f8074d.setVisibility(8);
            } else {
                if (i9 > 90) {
                    C3979e.this.f8074d.setVisibility(4);
                    return;
                }
                if (C3979e.this.f8074d.getVisibility() == 4) {
                    C3979e.this.f8074d.setVisibility(0);
                }
                C3979e.this.f8074d.setProgress(i9);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            C3979e.this.f8077g.mo8763c(C3979e.this, str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alipay.sdk.widget.e$d */
    public class d extends NBSWebViewClient {
        public d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void onPageFinished(WebView webView, String str) {
            if (C3979e.this.f8078h.mo8767g(C3979e.this, str)) {
                return;
            }
            super/*android.webkit.WebViewClient*/.onPageFinished(webView, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void onReceivedError(WebView webView, int i9, String str, String str2) {
            if (C3979e.this.f8078h.mo8761a(C3979e.this, i9, str, str2)) {
                return;
            }
            super/*android.webkit.WebViewClient*/.onReceivedError(webView, i9, str, str2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            if (C3979e.this.f8078h.mo8764d(C3979e.this, sslErrorHandler, sslError)) {
                return;
            }
            super/*android.webkit.WebViewClient*/.onReceivedSslError(webView, sslErrorHandler, sslError);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (C3979e.this.f8078h.mo8766f(C3979e.this, str)) {
                return true;
            }
            return super/*android.webkit.WebViewClient*/.shouldOverrideUrlLoading(webView, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            if (!C3979e.this.f8078h.mo8765e(C3979e.this, str)) {
                super/*android.webkit.WebViewClient*/.onPageFinished(webView, str);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.widget.e$e */
    public static final class e {

        /* renamed from: a */
        public boolean f8090a;

        /* renamed from: b */
        public boolean f8091b;

        public e(boolean z9, boolean z10) {
            this.f8090a = z9;
            this.f8091b = z10;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.widget.e$f */
    public interface f {
        /* renamed from: b */
        boolean mo8762b(C3979e c3979e, String str, String str2, String str3, JsPromptResult jsPromptResult);

        /* renamed from: c */
        void mo8763c(C3979e c3979e, String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.widget.e$g */
    public interface g {
        /* renamed from: a */
        boolean mo8761a(C3979e c3979e, int i9, String str, String str2);

        /* renamed from: d */
        boolean mo8764d(C3979e c3979e, SslErrorHandler sslErrorHandler, SslError sslError);

        /* renamed from: e */
        boolean mo8765e(C3979e c3979e, String str);

        /* renamed from: f */
        boolean mo8766f(C3979e c3979e, String str);

        /* renamed from: g */
        boolean mo8767g(C3979e c3979e, String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.sdk.widget.e$h */
    public interface h {
        /* renamed from: h */
        void mo8768h(C3979e c3979e);

        /* renamed from: i */
        void mo8769i(C3979e c3979e);
    }

    public C3979e(Context context, C6120a c6120a, e eVar) {
        this(context, null, c6120a, eVar);
    }

    /* renamed from: a */
    public final int m8789a(int i9) {
        return (int) (i9 * this.f8082l);
    }

    public C3979e(Context context, AttributeSet attributeSet, C6120a c6120a, e eVar) {
        super(context, attributeSet);
        this.f8081k = new a();
        this.f8076f = eVar == null ? new e(false, false) : eVar;
        this.f8080j = c6120a;
        this.f8082l = context.getResources().getDisplayMetrics().density;
        setOrientation(1);
        m8791d(context);
        m8795j(context);
        m8796l(context);
    }

    /* renamed from: d */
    public final void m8791d(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setBackgroundColor(-218103809);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setVisibility(this.f8076f.f8090a ? 0 : 8);
        ImageView imageView = new ImageView(context);
        this.f8071a = imageView;
        imageView.setOnClickListener(this.f8081k);
        ImageView imageView2 = this.f8071a;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        this.f8071a.setImageDrawable(C6275h.m20908a(C6275h.f19315a, context));
        this.f8071a.setPadding(m8789a(12), 0, m8789a(12), 0);
        linearLayout.addView(this.f8071a, new LinearLayout.LayoutParams(-2, -2));
        View view = new View(context);
        view.setBackgroundColor(-2500135);
        linearLayout.addView(view, new LinearLayout.LayoutParams(m8789a(1), m8789a(25)));
        TextView textView = new TextView(context);
        this.f8072b = textView;
        textView.setTextColor(-15658735);
        this.f8072b.setTextSize(17.0f);
        this.f8072b.setMaxLines(1);
        this.f8072b.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(m8789a(17), 0, 0, 0);
        layoutParams.weight = 1.0f;
        linearLayout.addView(this.f8072b, layoutParams);
        ImageView imageView3 = new ImageView(context);
        this.f8073c = imageView3;
        imageView3.setOnClickListener(this.f8081k);
        this.f8073c.setScaleType(scaleType);
        this.f8073c.setImageDrawable(C6275h.m20908a(C6275h.f19316b, context));
        this.f8073c.setPadding(m8789a(12), 0, m8789a(12), 0);
        linearLayout.addView(this.f8073c, new LinearLayout.LayoutParams(-2, -2));
        addView(linearLayout, new LinearLayout.LayoutParams(-1, m8789a(48)));
    }

    /* renamed from: f */
    public void m8793f(String str) {
        WebView webView = this.f8075e;
        if (C0069s.m32a(webView)) {
            NBSWebLoadInstrument.loadUrl(webView, str);
        } else {
            webView.loadUrl(str);
        }
        AbstractC3977c.m8749j(this.f8075e);
    }

    /* renamed from: g */
    public void m8794g(String str, byte[] bArr) {
        this.f8075e.postUrl(str, bArr);
    }

    public ImageView getBackButton() {
        return this.f8071a;
    }

    public ProgressBar getProgressbar() {
        return this.f8074d;
    }

    public ImageView getRefreshButton() {
        return this.f8073c;
    }

    public TextView getTitle() {
        return this.f8072b;
    }

    public String getUrl() {
        return this.f8075e.getUrl();
    }

    public WebView getWebView() {
        return this.f8075e;
    }

    /* renamed from: j */
    public final void m8795j(Context context) {
        ProgressBar progressBar = new ProgressBar(context, null, R.style.Widget.ProgressBar.Horizontal);
        this.f8074d = progressBar;
        progressBar.setProgressDrawable(context.getResources().getDrawable(R.drawable.progress_horizontal));
        this.f8074d.setMax(100);
        this.f8074d.setBackgroundColor(-218103809);
        addView(this.f8074d, new LinearLayout.LayoutParams(-1, m8789a(2)));
    }

    /* renamed from: l */
    public final void m8796l(Context context) {
        WebView webView = new WebView(context);
        this.f8075e = webView;
        webView.setVerticalScrollbarOverlay(true);
        m8792e(this.f8075e, context);
        WebSettings settings = this.f8075e.getSettings();
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setSupportMultipleWindows(true);
        settings.setUseWideViewPort(true);
        settings.setAppCacheMaxSize(5242880L);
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
        this.f8075e.setVerticalScrollbarOverlay(true);
        this.f8075e.setDownloadListener(new b(context));
        try {
            try {
                this.f8075e.removeJavascriptInterface("searchBoxJavaBridge_");
                this.f8075e.removeJavascriptInterface("accessibility");
                this.f8075e.removeJavascriptInterface("accessibilityTraversal");
            } catch (Exception unused) {
                Method method = this.f8075e.getClass().getMethod("removeJavascriptInterface", null);
                if (method != null) {
                    method.invoke(this.f8075e, "searchBoxJavaBridge_");
                    method.invoke(this.f8075e, "accessibility");
                    method.invoke(this.f8075e, "accessibilityTraversal");
                }
            }
        } catch (Throwable unused2) {
        }
        AbstractC3977c.m8749j(this.f8075e);
        addView(this.f8075e, new LinearLayout.LayoutParams(-1, -1));
    }

    public void setChromeProxy(f fVar) {
        this.f8077g = fVar;
        if (fVar == null) {
            this.f8075e.setWebChromeClient(null);
        } else {
            this.f8075e.setWebChromeClient(new c());
        }
    }

    public void setWebClientProxy(g gVar) {
        this.f8078h = gVar;
        if (gVar == null) {
            WebView webView = this.f8075e;
            if (C0069s.m32a(webView)) {
                NBSWebLoadInstrument.setWebViewClient(webView, (WebViewClient) null);
                return;
            } else {
                webView.setWebViewClient(null);
                return;
            }
        }
        WebView webView2 = this.f8075e;
        NBSWebViewClient dVar = new d();
        if (C0069s.m32a(webView2)) {
            NBSWebLoadInstrument.setWebViewClient(webView2, dVar);
        } else {
            webView2.setWebViewClient(dVar);
        }
    }

    public void setWebEventProxy(h hVar) {
        this.f8079i = hVar;
    }

    /* renamed from: c */
    public void m8790c() {
        removeAllViews();
        this.f8075e.removeAllViews();
        WebView webView = this.f8075e;
        if (!C0069s.m32a(webView)) {
            webView.setWebViewClient(null);
        } else {
            NBSWebLoadInstrument.setWebViewClient(webView, (WebViewClient) null);
        }
        this.f8075e.setWebChromeClient(null);
        this.f8075e.destroy();
    }

    /* renamed from: e */
    public void m8792e(WebView webView, Context context) {
        String userAgentString = webView.getSettings().getUserAgentString();
        webView.getSettings().setUserAgentString(userAgentString + C6278k.m20938U(context));
    }
}
