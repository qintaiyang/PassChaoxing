package p386w8;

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
public class C7702e extends C7703f {

    /* renamed from: e */
    public static String f23653e = "";

    /* renamed from: f */
    public static String f23654f = "";

    /* renamed from: d */
    public AbstractC7705h f23655d;

    public void onReceivedError(WebView webView, int i9, String str, String str2) {
        if (i9 == -1) {
            return;
        }
        AbstractC7705h abstractC7705h = this.f23655d;
        if (abstractC7705h != null) {
            abstractC7705h.mo18931e(webView, i9, str, str2);
        } else {
            super.onReceivedError(webView, i9, str, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return super/*android.webkit.WebViewClient*/.shouldInterceptRequest(webView, str);
    }

    /* renamed from: b */
    public void m25204b(AbstractC7705h abstractC7705h) {
        this.f23655d = abstractC7705h;
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        AbstractC7705h abstractC7705h = this.f23655d;
        if (abstractC7705h != null) {
            abstractC7705h.mo18932f(webView, sslErrorHandler, sslError);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return super/*android.webkit.WebViewClient*/.shouldInterceptRequest(webView, webResourceRequest);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        AbstractC7705h abstractC7705h = this.f23655d;
        if (abstractC7705h == null || !abstractC7705h.mo18928b(webView, str)) {
            return super/*android.webkit.WebViewClient*/.shouldOverrideUrlLoading(webView, str);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z9) {
        super/*android.webkit.WebViewClient*/.doUpdateVisitedHistory(webView, str, z9);
        AbstractC7705h abstractC7705h = this.f23655d;
        if (abstractC7705h != null) {
            abstractC7705h.m25209h(webView, str, z9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPageFinished(WebView webView, String str) {
        super/*android.webkit.WebViewClient*/.onPageFinished(webView, str);
        AbstractC7705h abstractC7705h = this.f23655d;
        if (abstractC7705h != null) {
            abstractC7705h.mo18929c(webView, str);
        }
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        AbstractC7705h abstractC7705h = this.f23655d;
        if (abstractC7705h != null) {
            abstractC7705h.mo18930d(webView, str, bitmap);
        }
    }
}
