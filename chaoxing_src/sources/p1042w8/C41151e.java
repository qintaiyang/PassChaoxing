package p1042w8;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w8.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41151e extends C41152f {

    /* renamed from: e */
    public static String f149437e = "";

    /* renamed from: f */
    public static String f149438f = "";

    /* renamed from: d */
    public AbstractC41154h f149439d;

    @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i11, String str, String str2) {
        if (i11 == -1) {
            return;
        }
        AbstractC41154h abstractC41154h = this.f149439d;
        if (abstractC41154h != null) {
            abstractC41154h.mo22170e(webView, i11, str, str2);
        } else {
            super.onReceivedError(webView, i11, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return super.shouldInterceptRequest(webView, str);
    }

    /* renamed from: b */
    public void m166502b(AbstractC41154h abstractC41154h) {
        this.f149439d = abstractC41154h;
    }

    @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        AbstractC41154h abstractC41154h = this.f149439d;
        if (abstractC41154h != null) {
            abstractC41154h.mo22171f(webView, sslErrorHandler, sslError);
        }
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        AbstractC41154h abstractC41154h = this.f149439d;
        if (abstractC41154h == null || !abstractC41154h.mo22167b(webView, str)) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z11) {
        super.doUpdateVisitedHistory(webView, str, z11);
        AbstractC41154h abstractC41154h = this.f149439d;
        if (abstractC41154h != null) {
            abstractC41154h.m166507h(webView, str, z11);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        AbstractC41154h abstractC41154h = this.f149439d;
        if (abstractC41154h != null) {
            abstractC41154h.mo22168c(webView, str);
        }
    }

    @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        AbstractC41154h abstractC41154h = this.f149439d;
        if (abstractC41154h != null) {
            abstractC41154h.mo22169d(webView, str, bitmap);
        }
    }
}
