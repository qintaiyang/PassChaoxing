package com.networkbench.agent.impl.instrumentation.nebula;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.instrumentation.NBSJSBridgeDom;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.webview.C29734j;
import com.networkbench.agent.impl.webview.p431a.C29719c;
import com.uc.webview.export.SslErrorHandler;
import com.uc.webview.export.WebResourceError;
import com.uc.webview.export.WebResourceRequest;
import com.uc.webview.export.WebResourceResponse;
import com.uc.webview.export.WebView;
import com.uc.webview.export.WebViewClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSNebulaWebViewClient extends WebViewClient {
    private boolean isAddJavascript = false;
    private String mainPageUrl;

    public void onReceivedError(WebView webView, int i11, String str, String str2) {
        if (C29705p.m119822v().m119881af() && C29705p.m119822v().m119846X() && Build.VERSION.SDK_INT < 23) {
            try {
                if (C29705p.m119822v().m119881af() && C29705p.m119822v().m119846X()) {
                    C29705p.f112214B.mo117454a("onReceivedError below23 errorcode:" + i11 + ", description:" + str + ", failingUrl:" + str2);
                    C29734j.m120292a(i11, str, str2);
                }
            } catch (Exception unused) {
                C29705p.f112214B.mo117461e("onReceivedError processErrorBelow23 error!");
            }
        }
        super.onReceivedError(webView, i11, str, str2);
    }

    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        C29245h.m117476d("onPageFinished, str:" + str);
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.mainPageUrl = str;
        C29245h.m117476d("onPageStarted: " + str);
        if (Harvest.isHttp_network_enabled() && Harvest.isWebView_enabled() && webView.getTag(NBSWebLoadInstrument.WEBVIEW_TAG) == null) {
            webView.addJavascriptInterface(new NBSNebulaJsBridge(), ConfigurationName.NBS_JS_BRIDGE_NAME);
            int i11 = NBSWebLoadInstrument.WEBVIEW_TAG;
            webView.setTag(i11, Integer.valueOf(i11));
            webView.addJavascriptInterface(new NBSJSBridgeDom(), "nbsDOMChanged");
        }
    }

    @TargetApi(23)
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        if (C29705p.m119822v().m119881af() && C29705p.m119822v().m119846X()) {
            try {
                if (C29705p.m119822v().m119881af() && C29705p.m119822v().m119846X()) {
                    C29705p.f112214B.mo117454a("onReceivedHttpError up 23 ");
                    C29719c.m120129a(webResourceRequest, webResourceResponse, this.mainPageUrl);
                }
            } catch (Throwable unused) {
                C29705p.f112214B.mo117461e("onReceivedHttpError processHttpErrorUp23 error!");
            }
        }
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (C29705p.m119822v().m119881af() && C29705p.m119822v().m119846X()) {
            try {
                if (C29705p.m119822v().m119881af() && C29705p.m119822v().m119846X()) {
                    C29705p.f112214B.mo117454a("onReceivedSslError up 23 ");
                    C29734j.m120293a(sslError, this.mainPageUrl);
                }
            } catch (Throwable unused) {
                C29705p.f112214B.mo117461e("onReceivedSslError processSslError error!");
            }
        }
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (C29705p.m119822v().m119881af() && C29705p.m119822v().m119846X()) {
            try {
                if (C29705p.m119822v().m119881af() && C29705p.m119822v().m119846X()) {
                    C29705p.f112214B.mo117454a("onReceivedError up 23 ");
                    C29719c.m120128a(webResourceRequest, webResourceError, this.mainPageUrl);
                }
            } catch (Exception unused) {
                C29705p.f112214B.mo117461e("onReceivedError processErrorUp23 error!");
            }
        }
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Deprecated
    /* renamed from: a */
    public void m118586a() {
    }
}
