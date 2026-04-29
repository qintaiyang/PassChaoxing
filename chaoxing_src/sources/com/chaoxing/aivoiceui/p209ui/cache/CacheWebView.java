package com.chaoxing.aivoiceui.p209ui.cache;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;
import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.cache.CacheWebView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import p1040w6.AbstractC41137a;
import p1042w8.C41151e;
import p1042w8.C41152f;
import p1147z6.C41879b;
import p709k7.C35281c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CacheWebView extends ConstraintLayout {

    /* renamed from: h */
    public static final String f17736h = "androidjsbridge";

    /* renamed from: i */
    public static final String f17737i = "jsbridge://";

    /* renamed from: j */
    public static final String f17738j = "NotificationReady";

    /* renamed from: a */
    public WebView f17739a;

    /* renamed from: b */
    public TextView f17740b;

    /* renamed from: c */
    public TextView f17741c;

    /* renamed from: d */
    public String f17742d;

    /* renamed from: e */
    public AbstractC41137a f17743e;

    /* renamed from: f */
    public InterfaceC5997d f17744f;

    /* renamed from: g */
    public WebViewClient f17745g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.cache.CacheWebView$a */
    public class ViewOnClickListenerC5994a implements View.OnClickListener {
        public ViewOnClickListenerC5994a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            CacheWebView.this.f17739a.reload();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.cache.CacheWebView$b */
    public class ViewOnLongClickListenerC5995b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC5995b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.cache.CacheWebView$c */
    public class C5996c extends C41152f {
        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            if (i11 == -1) {
                return;
            }
            CacheWebView.this.m20608p();
            super.onReceivedError(webView, i11, str, str2);
        }

        public C5996c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            CacheWebView.this.f17741c.setVisibility(8);
            CacheWebView.this.f17739a.setVisibility(0);
            CacheWebView.this.m20611k();
            CacheWebView.this.m20613n();
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            CacheWebView.this.f17739a.setVisibility(4);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            if (webResourceError.getErrorCode() == -1) {
                return;
            }
            CacheWebView.this.m20608p();
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // p1042w8.C41152f, android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            C35281c.m140425d().m140430f(CacheWebView.this.f17742d);
            return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            String string = webResourceRequest.getUrl().toString();
            if (string.startsWith("jsbridge://")) {
                if (string.contains("NotificationReady")) {
                    WebView webView2 = CacheWebView.this.f17739a;
                    if (!C0264s.m968a(webView2)) {
                        webView2.loadUrl("javascript:jsBridge.setDevice('android')");
                    } else {
                        NBSWebLoadInstrument.loadUrl((View) webView2, "javascript:jsBridge.setDevice('android')");
                    }
                }
                return true;
            }
            if (!string.startsWith("http:") && !string.startsWith("https:")) {
                return false;
            }
            if (string.matches("https?://[^/]+\\.chaoxing\\.com(/.*)?")) {
                WebView webView3 = CacheWebView.this.f17739a;
                if (!C0264s.m968a(webView3)) {
                    webView3.loadUrl(string);
                } else {
                    NBSWebLoadInstrument.loadUrl((View) webView3, string);
                }
                return false;
            }
            C41879b.m169325b().mo91651w(CacheWebView.this.getContext(), "", string);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.cache.CacheWebView$d */
    public interface InterfaceC5997d {
        /* renamed from: a */
        void mo20614a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.cache.CacheWebView$e */
    public class C5998e {
        public C5998e() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m20615a(C5998e c5998e, String str, String str2) {
            if (CacheWebView.this.f17743e != null) {
                CacheWebView.this.f17743e.mo91686a(str, str2);
            }
        }

        @JavascriptInterface
        public void postNotification(final String str, final String str2) {
            CacheWebView.this.getHandler().post(new Runnable() { // from class: k7.b
                @Override // java.lang.Runnable
                public final void run() {
                    CacheWebView.C5998e.m20615a(this.f133256a, str, str2);
                }
            });
        }
    }

    public CacheWebView(@NonNull Context context) {
        this(context, null);
    }

    public CacheWebView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public static /* synthetic */ void m20598a(CacheWebView cacheWebView) {
        InterfaceC5997d interfaceC5997d = cacheWebView.f17744f;
        if (interfaceC5997d != null) {
            interfaceC5997d.mo20614a();
        }
    }

    /* renamed from: o */
    private void m20607o() {
        WebSettings settings = this.f17739a.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setCacheMode(-1);
        settings.setDefaultTextEncodingName("utf-8");
        settings.setMixedContentMode(0);
        String str = settings.getUserAgentString() + C41151e.f149437e;
        C41151e.f149438f = str;
        settings.setUserAgentString(m20610j(str));
        this.f17739a.setHorizontalScrollBarEnabled(false);
        this.f17739a.setVerticalScrollBarEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m20608p() {
        TextView textView = this.f17740b;
        if (textView != null) {
            textView.setVisibility(0);
        }
    }

    public String getMsgId() {
        return this.f17742d;
    }

    public WebView getWebView() {
        return this.f17739a;
    }

    /* renamed from: i */
    public void m20609i() {
        WebView webView = this.f17739a;
        if (webView != null) {
            webView.destroy();
        }
    }

    /* renamed from: j */
    public final String m20610j(String str) {
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb2.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    /* renamed from: k */
    public final void m20611k() {
        TextView textView = this.f17740b;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public void loadUrl(String str) {
        WebView webView = this.f17739a;
        if (webView != null) {
            if (C0264s.m968a(webView)) {
                NBSWebLoadInstrument.loadUrl((View) webView, str);
            } else {
                webView.loadUrl(str);
            }
        }
    }

    /* renamed from: m */
    public void m20612m(boolean z11) {
        TextView textView = this.f17741c;
        if (textView != null && z11) {
            textView.setVisibility(0);
        }
        m20611k();
    }

    /* renamed from: n */
    public final void m20613n() {
        postDelayed(new Runnable() { // from class: k7.a
            @Override // java.lang.Runnable
            public final void run() {
                CacheWebView.m20598a(this.f133255a);
            }
        }, 200L);
    }

    public void setCallback(InterfaceC5997d interfaceC5997d) {
        this.f17744f = interfaceC5997d;
    }

    public void setJsProtocolController(AbstractC41137a abstractC41137a) {
        this.f17743e = abstractC41137a;
    }

    public void setWebView(String str) {
        this.f17742d = str;
        this.f17739a.addJavascriptInterface(new C5998e(), "androidjsbridge");
    }

    public CacheWebView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    /* renamed from: l */
    private void m20606l() {
        View.inflate(getContext(), C5947R.layout.cxai_iframe_webview, this);
        this.f17739a = (WebView) findViewById(C5947R.id.wv_content);
        this.f17740b = (TextView) findViewById(C5947R.id.tv_reload);
        this.f17741c = (TextView) findViewById(C5947R.id.tv_loading);
        this.f17740b.setVisibility(8);
        this.f17741c.setVisibility(0);
        this.f17741c.setText("正在加载中...");
        this.f17740b.setOnClickListener(new ViewOnClickListenerC5994a());
        m20607o();
        WebView webView = this.f17739a;
        WebViewClient webViewClient = this.f17745g;
        if (!C0264s.m968a(webView)) {
            webView.setWebViewClient(webViewClient);
        } else {
            NBSWebLoadInstrument.setWebViewClient(webView, webViewClient);
        }
        this.f17739a.setBackgroundColor(0);
        m20612m(true);
        this.f17739a.setOnLongClickListener(new ViewOnLongClickListenerC5995b());
    }

    public CacheWebView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f17745g = new C5996c();
        m20606l();
    }
}
