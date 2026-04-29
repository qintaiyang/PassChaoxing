package com.networkbench.agent.impl.instrumentation;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.webview.C29734j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSWebViewClient extends WebViewClient {
    private boolean isAddJavascript = false;
    private String mainPageUrl;

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i11, String str, String str2) {
        try {
            if (Harvest.isHttp_network_enabled() && Harvest.isWebView_enabled() && Build.VERSION.SDK_INT < 23) {
                try {
                    if (Harvest.isWebView_enabled()) {
                        C29705p.f112214B.mo117454a("onReceivedError below23 errorcode:" + i11 + ", description:" + str + ", failingUrl:" + str2);
                        C29734j.m120292a(i11, str, str2);
                    }
                } catch (Throwable unused) {
                    C29705p.f112214B.mo117461e("onReceivedError processErrorBelow23 error!");
                }
            }
        } catch (Throwable th2) {
            C29245h.m117475c("onReceivedError has an error : ", th2);
        }
        super.onReceivedError(webView, i11, str, str2);
    }

    @RequiresApi(api = 19)
    public static void evaluateJs(WebView webView, String str) {
        try {
            webView.evaluateJavascript("javascript:(function() {var parent = document.getElementsByTagName('head').item(0);var script = document.createElement('script');script.type = 'text/javascript';script.innerHTML = " + str + ";if(!parent) return;parent.appendChild(script)})()", new ValueCallback<String>() { // from class: com.networkbench.agent.impl.instrumentation.NBSWebViewClient.1
                @Override // android.webkit.ValueCallback
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onReceiveValue(String str2) {
                }
            });
        } catch (Throwable th2) {
            C29245h.m117476d("onReceivedSslError error:" + th2.getMessage());
        }
    }

    @TargetApi(19)
    private static void injectScriptFile(WebView webView, String str) {
        try {
            C29245h.m117476d("injectScriptFile begin");
            if (TextUtils.isEmpty(C29705p.m119822v().m119974u())) {
                evaluateJs(webView, str);
                return;
            }
            evaluateJs(webView, str + getUserIdString());
        } catch (Throwable th2) {
            C29245h.m117475c("injectScriptFile has an error : ", th2);
        }
    }

    public static String getUserIdString() {
        try {
            return String.format("try{ window.localStorage.setItem('TY_USER_ID', '%s'); }catch(e){}", C29705p.m119822v().m119974u());
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // android.webkit.WebViewClient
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
            C29245h.m117475c("onPageStarted has an error : ", th2);
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(23)
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        if (C29705p.m119822v().m119881af() && C29705p.m119822v().m119846X()) {
            try {
                if (Harvest.isWebView_enabled()) {
                    C29705p.f112214B.mo117454a("onReceivedHttpError up 23 ");
                    C29734j.m120295a(webResourceRequest, webResourceResponse, this.mainPageUrl);
                }
            } catch (Throwable th2) {
                C29245h.m117475c("onReceivedHttpError has an error : ", th2);
            }
        }
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (C29705p.m119822v().m119881af() && C29705p.m119822v().m119846X()) {
            try {
                if (Harvest.isWebView_enabled()) {
                    C29705p.f112214B.mo117454a("onReceivedSslError up 23 ");
                    C29734j.m120293a(sslError, this.mainPageUrl);
                }
            } catch (Throwable th2) {
                C29245h.m117475c("onReceivedSslError has an error : ", th2);
            }
        }
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        try {
            if (C29705p.m119822v().m119881af() && C29705p.m119822v().m119846X()) {
                try {
                    if (Harvest.isWebView_enabled()) {
                        C29705p.f112214B.mo117454a("onReceivedError up 23 ");
                        C29734j.m120294a(webResourceRequest, webResourceError, this.mainPageUrl);
                    }
                } catch (Throwable unused) {
                    C29705p.f112214B.mo117461e("onReceivedError processErrorUp23 error!");
                }
            }
        } catch (Throwable th2) {
            C29245h.m117475c("onReceivedError has an error : ", th2);
        }
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Deprecated
    /* renamed from: a */
    public void m118556a() {
    }
}
