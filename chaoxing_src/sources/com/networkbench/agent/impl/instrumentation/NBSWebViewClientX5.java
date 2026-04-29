package com.networkbench.agent.impl.instrumentation;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.webview.C29734j;
import com.tencent.smtt.export.external.interfaces.SslError;
import com.tencent.smtt.export.external.interfaces.SslErrorHandler;
import com.tencent.smtt.export.external.interfaces.WebResourceError;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.WebView;
import com.tencent.smtt.sdk.WebViewClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSWebViewClientX5 extends WebViewClient {
    private boolean isAddJavascript = false;
    private String mainPageUrl;

    public void onReceivedError(WebView webView, int i11, String str, String str2) {
        if (C29705p.m119822v().m119881af() && C29705p.m119822v().m119846X() && Build.VERSION.SDK_INT < 23) {
            try {
                if (Harvest.isWebView_enabled()) {
                    C29705p.f112214B.mo117454a("onReceivedError below23 errorcode:" + i11 + ", description:" + str + ", failingUrl:" + str2);
                    C29734j.m120292a(i11, str, str2);
                }
            } catch (Throwable th2) {
                C29245h.m117476d("onReceivedHttpError error:" + th2.getMessage());
            }
        }
        super.onReceivedError(webView, i11, str, str2);
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        try {
            this.mainPageUrl = str;
            C29245h.m117476d("onPageStarted: " + str);
            if (Harvest.isHttp_network_enabled() && Harvest.isWebView_enabled() && webView.getTag(NBSWebLoadInstrument.WEBVIEW_TAG) == null) {
                webView.addJavascriptInterface(new NBSJavaScriptBridge(), ConfigurationName.NBS_JS_BRIDGE_NAME);
                webView.addJavascriptInterface(new NBSJSBridgeDom(), "nbsDOMChanged");
                int i11 = NBSWebLoadInstrument.WEBVIEW_TAG;
                webView.setTag(i11, Integer.valueOf(i11));
            }
        } catch (Throwable th2) {
            C29245h.m117476d("onPageStarted error:" + th2.getMessage());
        }
    }

    @TargetApi(23)
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        if (C29705p.m119822v().m119881af() && C29705p.m119822v().m119846X()) {
            try {
                if (Harvest.isWebView_enabled()) {
                    InterfaceC29242e interfaceC29242e = C29705p.f112214B;
                    interfaceC29242e.mo117454a("onReceivedHttpError up 23 ");
                    C29734j.m120298a(webResourceRequest, webResourceResponse, this.mainPageUrl);
                    interfaceC29242e.mo117454a("WebResourceResponse : " + webResourceResponse.getStatusCode());
                    interfaceC29242e.mo117454a("WebResourceRequest : " + webResourceRequest.getUrl());
                }
            } catch (Throwable th2) {
                C29245h.m117476d("onReceivedHttpError error:" + th2.getMessage());
            }
        }
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (C29705p.m119822v().m119881af() && C29705p.m119822v().m119846X()) {
            try {
                if (Harvest.isWebView_enabled()) {
                    InterfaceC29242e interfaceC29242e = C29705p.f112214B;
                    interfaceC29242e.mo117454a("onReceivedSslError up 23 ");
                    interfaceC29242e.mo117454a("onReceivedSslError : " + sslError.toString());
                    C29734j.m120296a(sslError, webView.getUrl(), this.mainPageUrl);
                }
            } catch (Throwable th2) {
                C29245h.m117476d("onReceivedSslError error:" + th2.getMessage());
            }
        }
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (C29705p.m119822v().m119881af() && C29705p.m119822v().m119846X()) {
            try {
                if (Harvest.isWebView_enabled()) {
                    InterfaceC29242e interfaceC29242e = C29705p.f112214B;
                    interfaceC29242e.mo117454a("onReceivedError up 23 ");
                    C29734j.m120297a(webResourceRequest, webResourceError, this.mainPageUrl);
                    interfaceC29242e.mo117454a("WebResourceResponse : " + webResourceError.getErrorCode());
                    interfaceC29242e.mo117454a("WebResourceRequest : " + webResourceRequest.getUrl());
                }
            } catch (Throwable th2) {
                C29245h.m117476d("onReceivedHttpError error:" + th2.getMessage());
            }
        }
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Deprecated
    /* renamed from: a */
    public void m118558a() {
    }
}
