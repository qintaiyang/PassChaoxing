package p664iw;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.fanzhou.p295ui.AbstractC26089e;
import p662iu.C34959b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: iw.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C34977m extends C34966b {
    @Override // android.webkit.WebViewClient
    @Nullable
    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
        try {
            return super.shouldInterceptRequest(view, url);
        } catch (Throwable unused) {
            return super.shouldInterceptRequest(view, url);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, String url) {
        AbstractC26089e abstractC26089e = this.f132331d;
        if (abstractC26089e == null || !abstractC26089e.onOverridUrlLoading(view, url)) {
            return super.shouldOverrideUrlLoading(view, url);
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView view, String url, boolean isReload) {
        super.doUpdateVisitedHistory(view, url, isReload);
        AbstractC26089e abstractC26089e = this.f132331d;
        if (abstractC26089e != null) {
            abstractC26089e.onUpdateVisitedHistory(view, url, isReload);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        super.onPageFinished(view, url);
        AbstractC34985u abstractC34985u = this.f132332e;
        if (abstractC34985u != null) {
            abstractC34985u.mo138933e();
        }
        AbstractC26089e abstractC26089e = this.f132331d;
        if (abstractC26089e != null) {
            abstractC26089e.onPageFinished(view, url);
        }
    }

    @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        super.onPageStarted(view, url, favicon);
        AbstractC34985u abstractC34985u = this.f132332e;
        if (abstractC34985u != null) {
            abstractC34985u.mo138937j("", false);
        }
        AbstractC26089e abstractC26089e = this.f132331d;
        if (abstractC26089e != null) {
            abstractC26089e.onPageStarted(view, url, favicon);
        }
    }

    @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
    public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
        String str = String.format("errorCode=%d,\ndescription=%s,\nfailingUrl=%s", Integer.valueOf(errorCode), description, failingUrl);
        if (errorCode == -1) {
            return;
        }
        AbstractC34985u abstractC34985u = this.f132332e;
        if (abstractC34985u != null) {
            abstractC34985u.mo138938k(str);
        }
        AbstractC26089e abstractC26089e = this.f132331d;
        if (abstractC26089e != null) {
            abstractC26089e.onReceivedError(view, errorCode, description, failingUrl);
        } else {
            super.onReceivedError(view, errorCode, description, failingUrl);
        }
    }

    @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
    public void onReceivedSslError(final WebView view, final SslErrorHandler handler, SslError error) {
        String.format("sslError=%s", Integer.valueOf(error.getPrimaryError()));
        AbstractC26089e abstractC26089e = this.f132331d;
        if (abstractC26089e != null) {
            abstractC26089e.onReceivedSslError(view, handler, error);
        }
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
        try {
            Uri url = request.getUrl();
            if (C34959b.m138851a(url)) {
                WebResourceResponse webResourceResponseM138854d = C34959b.m138854d(view.getContext().getApplicationContext(), url);
                return webResourceResponseM138854d == null ? super.shouldInterceptRequest(view, request) : webResourceResponseM138854d;
            }
            return super.shouldInterceptRequest(view, request);
        } catch (Throwable unused) {
            return super.shouldInterceptRequest(view, request);
        }
    }
}
