package com.chaoxing.aivoiceui.p176ui.cache;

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
import androidx.activity.C0069s;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.cache.CacheWebView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import p259k7.C6107c;
import p384w6.AbstractC7690a;
import p386w8.C7702e;
import p386w8.C7703f;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CacheWebView extends ConstraintLayout {

    /* renamed from: h */
    public static final String f16009h = "androidjsbridge";

    /* renamed from: i */
    public static final String f16010i = "jsbridge://";

    /* renamed from: j */
    public static final String f16011j = "NotificationReady";

    /* renamed from: a */
    public WebView f16012a;

    /* renamed from: b */
    public TextView f16013b;

    /* renamed from: c */
    public TextView f16014c;

    /* renamed from: d */
    public String f16015d;

    /* renamed from: e */
    public AbstractC7690a f16016e;

    /* renamed from: f */
    public InterfaceC5471d f16017f;

    /* renamed from: g */
    public WebViewClient f16018g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.cache.CacheWebView$a */
    public class ViewOnClickListenerC5468a implements View.OnClickListener {
        public ViewOnClickListenerC5468a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            CacheWebView.this.f16012a.reload();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.cache.CacheWebView$b */
    public class ViewOnLongClickListenerC5469b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC5469b() {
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
    public class C5470c extends C7703f {
        public void onReceivedError(WebView webView, int i9, String str, String str2) {
            if (i9 == -1) {
                return;
            }
            CacheWebView.this.m17349p();
            super.onReceivedError(webView, i9, str, str2);
        }

        public C5470c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void onPageFinished(WebView webView, String str) {
            super/*android.webkit.WebViewClient*/.onPageFinished(webView, str);
            CacheWebView.this.f16014c.setVisibility(8);
            CacheWebView.this.f16012a.setVisibility(0);
            CacheWebView.this.m17352k();
            CacheWebView.this.m17354n();
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            CacheWebView.this.f16012a.setVisibility(4);
        }

        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            if (webResourceError.getErrorCode() == -1) {
                return;
            }
            CacheWebView.this.m17349p();
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // p386w8.C7703f
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            C6107c.m20485d().m20490f(CacheWebView.this.f16015d);
            return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }

        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            String string = webResourceRequest.getUrl().toString();
            if (string.startsWith(CacheWebView.f16010i)) {
                if (string.contains(CacheWebView.f16011j)) {
                    WebView webView2 = CacheWebView.this.f16012a;
                    if (!C0069s.m32a(webView2)) {
                        webView2.loadUrl("javascript:jsBridge.setDevice('android')");
                    } else {
                        NBSWebLoadInstrument.loadUrl(webView2, "javascript:jsBridge.setDevice('android')");
                    }
                }
                return true;
            }
            if (!string.startsWith("http:") && !string.startsWith("https:")) {
                return false;
            }
            if (string.matches("https?://[^/]+\\.chaoxing\\.com(/.*)?")) {
                WebView webView3 = CacheWebView.this.f16012a;
                if (!C0069s.m32a(webView3)) {
                    webView3.loadUrl(string);
                } else {
                    NBSWebLoadInstrument.loadUrl(webView3, string);
                }
                return false;
            }
            C7910b.m26178b().mo26173w(CacheWebView.this.getContext(), "", string);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.cache.CacheWebView$d */
    public interface InterfaceC5471d {
        /* renamed from: a */
        void mo17355a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.cache.CacheWebView$e */
    public class C5472e {
        public C5472e() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m17356a(C5472e c5472e, String str, String str2) {
            if (CacheWebView.this.f16016e != null) {
                CacheWebView.this.f16016e.m25189a(str, str2);
            }
        }

        @JavascriptInterface
        public void postNotification(final String str, final String str2) {
            CacheWebView.this.getHandler().post(new Runnable() { // from class: k7.b
                @Override // java.lang.Runnable
                public final void run() {
                    CacheWebView.C5472e.m17356a(this.f18872a, str, str2);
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
    public static /* synthetic */ void m17339a(CacheWebView cacheWebView) {
        InterfaceC5471d interfaceC5471d = cacheWebView.f16017f;
        if (interfaceC5471d != null) {
            interfaceC5471d.mo17355a();
        }
    }

    /* renamed from: o */
    private void m17348o() {
        WebSettings settings = this.f16012a.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setCacheMode(-1);
        settings.setDefaultTextEncodingName("utf-8");
        settings.setMixedContentMode(0);
        String str = settings.getUserAgentString() + C7702e.f23653e;
        C7702e.f23654f = str;
        settings.setUserAgentString(m17351j(str));
        this.f16012a.setHorizontalScrollBarEnabled(false);
        this.f16012a.setVerticalScrollBarEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m17349p() {
        TextView textView = this.f16013b;
        if (textView != null) {
            textView.setVisibility(0);
        }
    }

    public String getMsgId() {
        return this.f16015d;
    }

    public WebView getWebView() {
        return this.f16012a;
    }

    /* renamed from: i */
    public void m17350i() {
        WebView webView = this.f16012a;
        if (webView != null) {
            webView.destroy();
        }
    }

    /* renamed from: j */
    public final String m17351j(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i9 = 0; i9 < length; i9++) {
            char cCharAt = str.charAt(i9);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    /* renamed from: k */
    public final void m17352k() {
        TextView textView = this.f16013b;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public void loadUrl(String str) {
        WebView webView = this.f16012a;
        if (webView != null) {
            if (C0069s.m32a(webView)) {
                NBSWebLoadInstrument.loadUrl(webView, str);
            } else {
                webView.loadUrl(str);
            }
        }
    }

    /* renamed from: m */
    public void m17353m(boolean z9) {
        TextView textView = this.f16014c;
        if (textView != null && z9) {
            textView.setVisibility(0);
        }
        m17352k();
    }

    /* renamed from: n */
    public final void m17354n() {
        postDelayed(new Runnable() { // from class: k7.a
            @Override // java.lang.Runnable
            public final void run() {
                CacheWebView.m17339a(this.f18871a);
            }
        }, 200L);
    }

    public void setCallback(InterfaceC5471d interfaceC5471d) {
        this.f16017f = interfaceC5471d;
    }

    public void setJsProtocolController(AbstractC7690a abstractC7690a) {
        this.f16016e = abstractC7690a;
    }

    public void setWebView(String str) {
        this.f16015d = str;
        this.f16012a.addJavascriptInterface(new C5472e(), f16009h);
    }

    public CacheWebView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, 0);
    }

    /* renamed from: l */
    private void m17347l() {
        View.inflate(getContext(), C5421R.layout.cxai_iframe_webview, this);
        this.f16012a = (WebView) findViewById(C5421R.id.wv_content);
        this.f16013b = (TextView) findViewById(C5421R.id.tv_reload);
        this.f16014c = (TextView) findViewById(C5421R.id.tv_loading);
        this.f16013b.setVisibility(8);
        this.f16014c.setVisibility(0);
        this.f16014c.setText("正在加载中...");
        this.f16013b.setOnClickListener(new ViewOnClickListenerC5468a());
        m17348o();
        WebView webView = this.f16012a;
        WebViewClient webViewClient = this.f16018g;
        if (!C0069s.m32a(webView)) {
            webView.setWebViewClient(webViewClient);
        } else {
            NBSWebLoadInstrument.setWebViewClient(webView, webViewClient);
        }
        this.f16012a.setBackgroundColor(0);
        m17353m(true);
        this.f16012a.setOnLongClickListener(new ViewOnLongClickListenerC5469b());
    }

    public CacheWebView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.f16018g = new C5470c();
        m17347l();
    }
}
